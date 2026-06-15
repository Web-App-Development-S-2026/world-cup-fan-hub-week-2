package com.cpan228.World.Cup.Event.Hub.controllers;

import com.cpan228.World.Cup.Event.Hub.model.Match;
import com.cpan228.World.Cup.Event.Hub.model.WatchEvent;
import com.cpan228.World.Cup.Event.Hub.service.MatchService;
import com.cpan228.World.Cup.Event.Hub.service.WatchEventService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class WatchEventController {

    private MatchService matchService;
    private WatchEventService watchEventService;

    public WatchEventController(MatchService matchService, WatchEventService watchEventService) {
        this.matchService = matchService;
        this.watchEventService = watchEventService;
    }

    @GetMapping("/create-event")
    public String displayCreateEvent(Model model) {
        model.addAttribute("event", new WatchEvent());
        model.addAttribute("matches", matchService.getMatchList());
        return "create-event";
    }

    @PostMapping("/create-event")
    public String createEvent(WatchEvent watchEvent) {
        Match match = matchService.getMatchById(watchEvent.getMatch().getId());
        watchEvent.setMatch(match);
        watchEventService.addEvent(watchEvent);
        return "redirect:/events";
    }

    @GetMapping("/events")
    public String displayEvents(Model model) {
        model.addAttribute("events", watchEventService.getEvents());
        return "events";
    }
}