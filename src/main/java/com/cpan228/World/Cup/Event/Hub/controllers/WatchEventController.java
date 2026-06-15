package com.cpan228.World.Cup.Event.Hub.controllers;

import com.cpan228.World.Cup.Event.Hub.model.Match;
import com.cpan228.World.Cup.Event.Hub.model.WatchEvent;
import com.cpan228.World.Cup.Event.Hub.service.MatchService;
import com.cpan228.World.Cup.Event.Hub.service.TeamService;
import com.cpan228.World.Cup.Event.Hub.service.WatchEventService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class WatchEventController {

    private WatchEventService watchEventService;
    private MatchService matchService;

    public WatchEventController(WatchEventService watchEventService, MatchService matchService) {
        this.watchEventService = watchEventService;
        this.matchService = matchService;
    }

    @GetMapping("/create-event")
    public String displayCreateWatchEvent(Model model){
        model.addAttribute("watchEvent", new WatchEvent());
        model.addAttribute("matchList", matchService.getMatchList());

        return "create-event";
    }

    @PostMapping("/create-event")
    public String createWatchEvent(@ModelAttribute WatchEvent watchEvent, @RequestParam(required = false) Long matchId) {
        Match selectedMatch = matchService.getMatchById(matchId);

        if (selectedMatch == null) {
            return "redirect:/events";
        }

        watchEvent.setMatch(selectedMatch);
        watchEventService.addWatchEvent(watchEvent);

        return "redirect:/events";
    }

    @GetMapping("/events")
    public String displayWatchEvents(Model model) {
        model.addAttribute("watchEventList", this.watchEventService.getWatchEventList());

        return "events";
    }
}