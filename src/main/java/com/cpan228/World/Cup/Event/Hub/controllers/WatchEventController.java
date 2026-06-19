package com.cpan228.World.Cup.Event.Hub.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.cpan228.World.Cup.Event.Hub.model.Match;
import com.cpan228.World.Cup.Event.Hub.model.WatchEvent;
import com.cpan228.World.Cup.Event.Hub.service.MatchService;
import com.cpan228.World.Cup.Event.Hub.service.WatchEventService;

@Controller
public class WatchEventController {

    private final WatchEventService watchEventService;
    private final MatchService matchService;

    public WatchEventController(WatchEventService watchEventService,
                                MatchService matchService) {
        this.watchEventService = watchEventService;
        this.matchService = matchService;
    }

    // GET create form
    @GetMapping("/create-event")
    public String showCreateEventForm(Model model) {
        model.addAttribute("watchEvent", new WatchEvent());
        model.addAttribute("matches", matchService.getMatchList());
        return "create-event";
    }

    // POST submit form
    @PostMapping("/create-event")
    public String submitEvent(@ModelAttribute WatchEvent watchEvent) {

        Match selectedMatch = matchService.getMatchList()
                .stream()
                .filter(m -> m.getId().equals(watchEvent.getMatchId()))
                .findFirst()
                .orElse(null);

        watchEvent.setMatch(selectedMatch);

        watchEventService.addEvent(watchEvent);

        return "redirect:/events";
    }

    // GET all events
    @GetMapping("/events")
    public String showEvents(Model model) {
        model.addAttribute("events", watchEventService.getAllEvents());
        return "events";
    }
}