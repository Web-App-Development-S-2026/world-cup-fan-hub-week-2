package com.cpan228.World.Cup.Event.Hub.controllers;

import com.cpan228.World.Cup.Event.Hub.model.WatchEvent;
import com.cpan228.World.Cup.Event.Hub.service.WatchEventService;
import com.cpan228.World.Cup.Event.Hub.service.MatchService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class WatchEventController {

    private final WatchEventService watchEventService;
    private final MatchService matchService;

    public WatchEventController(WatchEventService watchEventService,
                                MatchService matchService) {
        this.watchEventService = watchEventService;
        this.matchService = matchService;
    }

    @GetMapping("/create-event")
    public String showCreateEventForm(Model model) {
        model.addAttribute("watchEvent", new WatchEvent());
        model.addAttribute("matches", matchService.getMatchList());
        return "create-event";
    }

    @PostMapping("/create-event")
    public String handleCreateEvent(@ModelAttribute WatchEvent watchEvent,
                                    @RequestParam Long matchId) {
        matchService.getMatchList().stream()
                .filter(m -> m.getId().equals(matchId))
                .findFirst()
                .ifPresent(watchEvent::setMatch);
        watchEventService.addEvent(watchEvent);
        return "redirect:/events";
    }

    @GetMapping("/events")
    public String listEvents(Model model) {
        model.addAttribute("events", watchEventService.getAllEvents());
        return "events";
    }
}