package com.cpan228.World.Cup.Event.Hub.service;

import com.cpan228.World.Cup.Event.Hub.model.WatchEvent;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class WatchEventService {

    private final List<WatchEvent> events = new ArrayList<>();
    private long nextId = 1;

    public List<WatchEvent> getAllEvents() {
        return events;
    }

    public void addEvent(WatchEvent event) {
        event.setId(nextId++);
        events.add(event);
    }
}
