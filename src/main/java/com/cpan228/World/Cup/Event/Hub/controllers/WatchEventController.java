package com.cpan228.World.Cup.Event.Hub.controllers;
import com.cpan228.World.Cup.Event.Hub.model.*;
import com.cpan228.World.Cup.Event.Hub.service.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
@Controller
public class WatchEventController {
 private final WatchEventService watchEventService;
 private final MatchService matchService;
 public WatchEventController(WatchEventService w, MatchService m){this.watchEventService=w;this.matchService=m;}
 @GetMapping("/create-event")
 public String showCreateEventForm(Model model){model.addAttribute("watchEvent",new WatchEvent());model.addAttribute("matches",matchService.getMatchList());return "create-event";}
 @PostMapping("/create-event")
 public String createEvent(@ModelAttribute WatchEvent watchEvent,@RequestParam Long matchId){watchEvent.setMatch(matchService.getMatchById(matchId));watchEventService.addWatchEvent(watchEvent);return "redirect:/events";}
 @GetMapping("/events")
 public String showEvents(Model model){model.addAttribute("events",watchEventService.getWatchEvents());return "events";}
}
