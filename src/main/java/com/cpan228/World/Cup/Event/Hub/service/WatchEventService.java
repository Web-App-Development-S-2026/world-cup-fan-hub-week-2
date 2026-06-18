package com.cpan228.World.Cup.Event.Hub.service;

import com.cpan228.World.Cup.Event.Hub.model.WatchEvent;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class WatchEventService {

    private final List<WatchEvent> watchEvents = new ArrayList<>();

    public void addWatchEvent(WatchEvent watchEvent) {
        watchEvents.add(watchEvent);
    }

    public List<WatchEvent> getAllWatchEvents() {
        return watchEvents;
    }
}