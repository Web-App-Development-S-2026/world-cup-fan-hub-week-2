package com.cpan228.World.Cup.Event.Hub.service;

import com.cpan228.World.Cup.Event.Hub.model.WatchEvent;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class WatchEventService {
    private List<WatchEvent> eventList = new ArrayList<>();

    public List<WatchEvent> getAll() {
        return eventList;
    }

    public void addEvent(WatchEvent event) {
        eventList.add(event);
    }
}
