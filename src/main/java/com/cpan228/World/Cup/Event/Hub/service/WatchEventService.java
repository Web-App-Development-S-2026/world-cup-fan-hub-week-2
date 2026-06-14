package com.cpan228.World.Cup.Event.Hub.service;

import com.cpan228.World.Cup.Event.Hub.model.WatchEvent;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class WatchEventService {

    private List<WatchEvent> watchEvents = new ArrayList<>();
    private long watchEventId = 1;

    public void addWatchEvent(WatchEvent watchEvent) {
        watchEvent.setId(watchEventId++);
        watchEvents.add(watchEvent);
    }

    public List<WatchEvent> getWatchEvents() {
        return watchEvents;
    }
}