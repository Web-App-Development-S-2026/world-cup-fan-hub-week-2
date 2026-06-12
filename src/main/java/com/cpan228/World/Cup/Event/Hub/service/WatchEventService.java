package com.cpan228.World.Cup.Event.Hub.service;

import com.cpan228.World.Cup.Event.Hub.model.WatchEvent;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class WatchEventService {

    private final List<WatchEvent> watchEvents = new ArrayList<>();
    private Long eventId = 1L;

    public List<WatchEvent> getWatchEvents() {
        return watchEvents;
    }

    public void addWatchEvent(WatchEvent watchEvent) {
        watchEvent.setId(eventId++);
        watchEvents.add(watchEvent);
    }
}