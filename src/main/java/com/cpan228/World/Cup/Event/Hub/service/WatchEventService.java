package com.cpan228.World.Cup.Event.Hub.service;

import com.cpan228.World.Cup.Event.Hub.model.WatchEvent;
import lombok.Getter;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@Getter
public class WatchEventService {

    private List<WatchEvent> watchEvents = new ArrayList<>();
    private Long eventId = 1L;

    public WatchEventService(MatchService matchService) {
        // Add 3 default watch events for 3 opening games
        WatchEvent watchEvent1 = new WatchEvent();
        watchEvent1.setTitle("FIFA Fan Festival™ – Millennium Park (Chicago)");
        watchEvent1.setVenue("Millennium Park (Jay Pritzker Pavilion & Great Lawn), Chicago, Illinois, USA");
        watchEvent1.setCapacity(40000);
        watchEvent1.setMatch(matchService.getMatchById(1L)); // USA vs Canada
        addEvent(watchEvent1);

        WatchEvent watchEvent2 = new WatchEvent();
        watchEvent2.setTitle("FIFA Fan Festival™ – Mexico City Zócalo");
        watchEvent2.setVenue("El Zócalo (Plaza de la Constitución), Centro Histórico, Mexico City, Mexico");
        watchEvent2.setCapacity(55000);
        watchEvent2.setMatch(matchService.getMatchById(2L)); // Mexico vs Costa Rica
        addEvent(watchEvent2);

        WatchEvent watchEvent3 = new WatchEvent();
        watchEvent3.setTitle("FIFA Fan Festival™ – Miami (Bayfront Park)");
        watchEvent3.setVenue("Bayfront Park, Downtown Miami, Florida, USA");
        watchEvent3.setCapacity(30000);
        watchEvent3.setMatch(matchService.getMatchById(3L)); // Panama vs Jamaica
        addEvent(watchEvent3);
    }

    public void addEvent(WatchEvent watchEvent) {

        watchEvent.setId(eventId++);
        watchEvent.setEventTime(watchEvent.getMatch().getMatchTime().minusHours(2));

        watchEvents.add(watchEvent);
    }
}
