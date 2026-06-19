package com.cpan228.World.Cup.Event.Hub.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.cpan228.World.Cup.Event.Hub.model.WatchEvent;

@Service
public class WatchEventService {

    private final List<WatchEvent> eventList = new ArrayList<>();
    private long eventId = 1;

    public List<WatchEvent> getAllEvents() {
        return eventList;
    }

    public void addEvent(WatchEvent event) {
        event.setId(eventId++);
        eventList.add(event);
    }
}