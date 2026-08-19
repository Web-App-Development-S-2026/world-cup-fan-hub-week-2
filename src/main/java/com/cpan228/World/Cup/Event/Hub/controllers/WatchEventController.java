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

    private WatchEventService watchEventService;
    private MatchService matchService;

    public WatchEventController(WatchEventService watchEventService,
                                MatchService matchService) {
        this.watchEventService = watchEventService;
        this.matchService = matchService;
    }

    @GetMapping("/create-event")
    public String displayCreateEvent(Model model) {

        model.addAttribute("watchEvent", new WatchEvent());

        model.addAttribute(
                "matches",
                matchService.getMatchList()
        );

        return "create-event";
    }

    @PostMapping("/create-event")
    public String createEvent(WatchEvent watchEvent) {

        if (watchEvent.getMatch() != null
                && watchEvent.getMatch().getId() != null) {

            Match selectedMatch =
                    matchService.getMatchById(
                            watchEvent.getMatch().getId()
                    );

            watchEvent.setMatch(selectedMatch);
        }

        watchEventService.addWatchEvent(watchEvent);

        return "redirect:/events";
    }

    @GetMapping("/events")
    public String displayEvents(Model model) {

        model.addAttribute(
                "events",
                watchEventService.getWatchEventList()
        );

        return "events";
    }
}