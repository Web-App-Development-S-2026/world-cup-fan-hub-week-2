package com.cpan228.World.Cup.Event.Hub.service;

import com.cpan228.World.Cup.Event.Hub.model.WatchEvent;
import lombok.Getter;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@Getter
public class WatchEventService {

    private List<WatchEvent> watchEventList = new ArrayList<>();

    private long eventId = 1;

    public void addWatchEvent(WatchEvent watchEvent) {

        watchEvent.setId(eventId++);

        watchEventList.add(watchEvent);
    }
}