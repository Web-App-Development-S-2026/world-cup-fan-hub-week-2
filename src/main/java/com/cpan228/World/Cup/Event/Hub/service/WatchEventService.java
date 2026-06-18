package com.cpan228.World.Cup.Event.Hub.service;

import com.cpan228.World.Cup.Event.Hub.model.WatchEvent;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class WatchEventService {
    private final List<WatchEvent> watchEvents = new ArrayList<>();
    private long eventId = 1;

    public List<WatchEvent> getAllEvents() {

        return watchEvents;
    }

    public void addEvent(WatchEvent event) {

        event.setId(eventId++);
        watchEvents.add(event);
    }
}
