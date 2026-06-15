package com.cpan228.World.Cup.Event.Hub.service;

import com.cpan228.World.Cup.Event.Hub.model.Match;
import com.cpan228.World.Cup.Event.Hub.model.WatchEvent;
import lombok.Getter;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

@Service
@Getter
public class WatchEventService {

    private final MatchService matchService;
    private List<WatchEvent> events = new ArrayList<>();
    private Long eventId = 1L;

    public WatchEventService(MatchService matchService) {
        this.matchService = matchService;
        Match match = matchService.getMatchList().get(0);
        events.add(new WatchEvent(1L, "Pre-show Event", "Sankofa Square", LocalDateTime.now(), 1000, match));
    }

    public void addEvent(WatchEvent event) {
        event.setId(eventId++);
        events.add(event);
    }
}