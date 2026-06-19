package com.cpan228.World.Cup.Event.Hub.service;

import com.cpan228.World.Cup.Event.Hub.model.WatchEvent;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class WatchEventService {

    private List<WatchEvent> watchEvents = new ArrayList<>();
    private Long nextId = 1L;

    public List<WatchEvent> getAllEvents() {
        return watchEvents;
    }

    public void addEvent(WatchEvent watchEvent) {
        watchEvent.setId(nextId++);
        watchEvents.add(watchEvent);
    }
}