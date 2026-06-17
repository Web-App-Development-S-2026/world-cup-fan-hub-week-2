package com.cpan228.World.Cup.Event.Hub.controllers;

import com.cpan228.World.Cup.Event.Hub.model.Match;
import com.cpan228.World.Cup.Event.Hub.model.WatchEvent;
import com.cpan228.World.Cup.Event.Hub.service.MatchService;
import com.cpan228.World.Cup.Event.Hub.service.WatchEventService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

@Controller
public class WatchEventController {
    private final WatchEventService watchEventService;
    private final MatchService matchService;

    public WatchEventController(WatchEventService watchEventService, MatchService matchService) {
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
    public String processCreateEvent(@ModelAttribute("watchEvent") WatchEvent watchEvent,
                                     @RequestParam("matchId") long matchId) {

        Match selectedMatch = null;

        for (Match m : matchService.getMatchList()) {
            if (m.getId() == matchId) {
                selectedMatch = m;
                break;
            }
        }

        watchEvent.setMatch(selectedMatch);
        watchEventService.addEvent(watchEvent);

        return "redirect:/events";
    }

    @GetMapping("/events")
    public String listEvents(Model model) {
        model.addAttribute("events", watchEventService.getAllEvents());
        return "events";
    }
}
