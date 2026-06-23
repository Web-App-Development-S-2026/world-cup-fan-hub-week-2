package com.cpan228.World.Cup.Event.Hub.controllers;

import com.cpan228.World.Cup.Event.Hub.model.WatchEvent;
import com.cpan228.World.Cup.Event.Hub.service.MatchService;
import com.cpan228.World.Cup.Event.Hub.service.WatchEventService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class WatchEventController {

    private WatchEventService eventService;
    private MatchService matchService;

    public WatchEventController(WatchEventService eventService, MatchService matchService) {
        this.eventService = eventService;
        this.matchService = matchService;
    }

    @GetMapping("/create-event")
    public String displayCreateEvent(Model model) {
        model.addAttribute("event", new WatchEvent());
        model.addAttribute("matches", matchService.getMatchList());
        return "create-event";
    }

    @PostMapping("/create-event")
    public String createEvent(WatchEvent watchEvent) {
        if (watchEvent.getTitle() != null) {
            watchEvent.setTitle(watchEvent.getTitle());
        }
        if (watchEvent.getMatch() != null) {
            watchEvent.setMatch(matchService.getMatchById(watchEvent.getMatch().getId()));
        }
        if (watchEvent.getVenue() != null) {
            watchEvent.setVenue(watchEvent.getVenue());
        }
        if (watchEvent.getCapacity() != null) {
            watchEvent.setCapacity(watchEvent.getCapacity());
        }
        eventService.addEvent(watchEvent);
        return "redirect:/events";
    }

    @GetMapping("/events")
    public String displayEvents(Model model) {
        model.addAttribute("events", eventService.getWatchEvents());
        return "events";
    }
}
