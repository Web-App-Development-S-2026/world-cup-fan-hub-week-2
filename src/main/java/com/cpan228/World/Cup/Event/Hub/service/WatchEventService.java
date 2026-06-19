package com.cpan228.World.Cup.Event.Hub.service;

import org.springframework.stereotype.Service;
import com.cpan228.World.Cup.Event.Hub.model.WatchEvent;

import java.util.ArrayList;
import java.util.List;

@Service

public class WatchEventService {
    private List<WatchEvent> watchEventList = new ArrayList<>();
    private long watchEventId = 1;

    public void addWatchEvent(WatchEvent watchEvent) {
        watchEvent.setId(watchEventId++);
        watchEventList.add(watchEvent);
    }

    public List<WatchEvent> getAllWatchEvents() {
        return watchEventList;
    }

    public WatchEvent getWatchEventById(Long id) {
        return watchEventList.stream()
                .filter(watchEvent -> watchEvent.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}
