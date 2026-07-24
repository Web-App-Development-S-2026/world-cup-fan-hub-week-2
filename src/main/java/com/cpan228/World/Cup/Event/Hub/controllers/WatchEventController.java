package com.cpan228.World.Cup.Event.Hub.controllers;

import com.cpan228.World.Cup.Event.Hub.model.Match;
import com.cpan228.World.Cup.Event.Hub.model.WatchEvent;
import com.cpan228.World.Cup.Event.Hub.repository.WatchEventRepository;
import com.cpan228.World.Cup.Event.Hub.service.MatchService;
import com.cpan228.World.Cup.Event.Hub.service.WatchEventService;

import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class WatchEventController {

    private final WatchEventService watchEventService;
    private final WatchEventRepository watchEventRepository;
    private final MatchService matchService;

    public WatchEventController(
            WatchEventService watchEventService,
            WatchEventRepository watchEventRepository,
            MatchService matchService) {

        this.watchEventService = watchEventService;
        this.watchEventRepository = watchEventRepository;
        this.matchService = matchService;
    }

    @GetMapping("/create-event")
    public String showCreateEventForm(Model model) {

        model.addAttribute("watchEvent", new WatchEvent());
        model.addAttribute("matches", matchService.getMatchList());

        return "create-event";
    }

    @PostMapping("/create-event")
    public String createEvent(
            @Valid @ModelAttribute("watchEvent") WatchEvent watchEvent,
            BindingResult bindingResult,
            @RequestParam Long matchId,
            Model model) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("matches", matchService.getMatchList());
            return "create-event";
        }

        Match selectedMatch = matchService.getMatchById(matchId);
        watchEvent.setMatch(selectedMatch);

        watchEventService.addEvent(watchEvent);

        return "redirect:/events";
    }

    @GetMapping("/events")
    public String showEvents(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "id") String sort,
            @RequestParam(defaultValue = "ASC") String direction,
            @RequestParam(required = false, defaultValue = "") String search,
            @RequestParam(defaultValue = "all") String filterType,
            Model model) {

        if (!isValidSortField(sort)) {
            sort = "id";
        }

        Sort.Direction sortDirection;

        if (direction.equalsIgnoreCase("DESC")) {
            sortDirection = Sort.Direction.DESC;
            direction = "DESC";
        } else {
            sortDirection = Sort.Direction.ASC;
            direction = "ASC";
        }

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(sortDirection, sort)
        );

        Page<WatchEvent> eventPage;

        switch (filterType) {
            case "title":
                eventPage =
                        watchEventRepository.findByTitleContainingIgnoreCase(
                                search,
                                pageable
                        );
                break;

            case "capacity":
                int capacity;

                try {
                    capacity = Integer.parseInt(search);
                } catch (NumberFormatException exception) {
                    capacity = 0;
                }

                eventPage =
                        watchEventRepository.findByCapacityGreaterThan(
                                capacity,
                                pageable
                        );
                break;

            case "largest":
                eventPage =
                        watchEventRepository.findLargestEvents(pageable);
                break;

            case "venueCapacity":
                eventPage =
                        watchEventRepository.findEventsByVenueAndCapacity(
                                search,
                                10,
                                pageable
                        );
                break;

            default:
                eventPage = watchEventRepository.findAll(pageable);
                filterType = "all";
                break;
        }

        model.addAttribute("events", eventPage.getContent());
        model.addAttribute("totalPages", eventPage.getTotalPages());
        model.addAttribute("totalElements", eventPage.getTotalElements());
        model.addAttribute("currentPage", eventPage.getNumber());
        model.addAttribute("pageSize", eventPage.getSize());
        model.addAttribute("hasPrevious", eventPage.hasPrevious());
        model.addAttribute("hasNext", eventPage.hasNext());

        model.addAttribute("search", search);
        model.addAttribute("sort", sort);
        model.addAttribute("direction", direction);
        model.addAttribute("filterType", filterType);

        return "events";
    }

    private boolean isValidSortField(String sort) {

        return sort.equals("id")
                || sort.equals("title")
                || sort.equals("venue")
                || sort.equals("capacity")
                || sort.equals("eventTime");
    }
}