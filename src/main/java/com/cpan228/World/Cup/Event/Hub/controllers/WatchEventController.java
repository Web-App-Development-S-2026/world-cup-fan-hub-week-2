package com.cpan228.World.Cup.Event.Hub.controllers;

import org.springframework.stereotype.Controller;

import com.cpan228.World.Cup.Event.Hub.model.Match;
import com.cpan228.World.Cup.Event.Hub.model.WatchEvent;
import com.cpan228.World.Cup.Event.Hub.service.MatchService;
import com.cpan228.World.Cup.Event.Hub.service.WatchEventService;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class WatchEventController {

    private final WatchEventService watchEventService;
    private final MatchService matchService;

    public WatchEventController(WatchEventService watchEventService, MatchService matchService) {
        this.watchEventService = watchEventService;
        this.matchService = matchService;
    }

    @GetMapping("/events")
    public String getEvents(Model model) {
        model.addAttribute("events", watchEventService.getAll());
        return "events";
    }

    @GetMapping("/create-event")
    public String getForm(Model model) {
        model.addAttribute("watchEvent", new WatchEvent());
        model.addAttribute("matches", matchService.getMatchList());
        return "create-event";
    }

    @PostMapping("/create-event")
    public String processForm(@ModelAttribute("watchEvent") WatchEvent watchEvent) {
        Long selectedMatchId = watchEvent.getMatch().getId();
        Match fullMatch = matchService.getMatchById(selectedMatchId);
        watchEvent.setMatch(fullMatch);
        watchEventService.addEvent(watchEvent);
        return "redirect:/events";
    }

}
