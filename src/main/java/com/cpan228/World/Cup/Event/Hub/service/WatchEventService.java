package com.cpan228.World.Cup.Event.Hub.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.cpan228.World.Cup.Event.Hub.model.WatchEvent;

@Service
public class WatchEventService {

    private final List<WatchEvent> watchEvents = new ArrayList<>();
    private Long nextId = 1L;

    public List<WatchEvent> getWatchEvents() {
        return watchEvents;
    }

    public void addWatchEvent(WatchEvent watchEvent) {
        watchEvent.setId(nextId++);
        watchEvents.add(watchEvent);
    }
}
