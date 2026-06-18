package com.cpan228.World.Cup.Event.Hub.controllers;

import com.cpan228.World.Cup.Event.Hub.model.Match;
import com.cpan228.World.Cup.Event.Hub.model.WatchEvent;
import com.cpan228.World.Cup.Event.Hub.service.MatchService;
import com.cpan228.World.Cup.Event.Hub.service.WatchEventService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class WatchEventController {

    private WatchEventService watchEventService;
    private MatchService matchService;

    public WatchEventController(
            WatchEventService watchEventService,
            MatchService matchService) {

        this.watchEventService = watchEventService;
        this.matchService = matchService;
    }

    @GetMapping("/create-event")
    public String displayCreateEvent(Model model) {

        model.addAttribute("watchEvent", new WatchEvent());
        model.addAttribute("matches", matchService.getMatchList());

        return "create-event";
    }

    @PostMapping("/create-event")
    public String createEvent(
            @ModelAttribute WatchEvent watchEvent,
            @RequestParam Long matchId) {

        Match selectedMatch =
                matchService.getMatchById(matchId);

        watchEvent.setMatch(selectedMatch);

        watchEventService.addEvent(watchEvent);

        return "redirect:/events";
    }

    @GetMapping("/events")
    public String displayEvents(Model model) {

        model.addAttribute(
                "events",
                watchEventService.getAllEvents());

        return "events";
    }
}