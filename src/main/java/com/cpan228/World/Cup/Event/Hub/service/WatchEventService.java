package com.cpan228.World.Cup.Event.Hub.service;

import com.cpan228.World.Cup.Event.Hub.model.Match;
import com.cpan228.World.Cup.Event.Hub.model.WatchEvent;
import lombok.Getter;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@Getter
public class WatchEventService {

    private List<WatchEvent> watchEventList = new ArrayList<>();
    private Long watchEventId = 1L;

//    public WatchEventService(MatchService matchService) {
//        // Add 3 default watch events for the 3 default opening matches of 2026 World Cup
//        WatchEvent watchEvent1 = new WatchEvent();
//        watchEvent1.setTitle("Event 1");
//        watchEvent1.setVenue("Venue 1");
//        watchEvent1.setCapacity(100);
//        watchEvent1.setEventTime(LocalDateTime.of(2026, 6, 11, 17, 0));
//        watchEvent1.setMatch(matchService.getMatchById(1L)); // USA vs. Canada
//        addWatchEvent(watchEvent1);
//
//        WatchEvent watchEvent2 = new WatchEvent();
//        watchEvent2.setTitle("Event 2");
//        watchEvent2.setVenue("Venue 2");
//        watchEvent2.setCapacity(150);
//        watchEvent2.setEventTime(LocalDateTime.of(2026, 6, 12, 19, 0));
//        watchEvent2.setMatch(matchService.getMatchById(2L)); // Mexico vs. Costa Rica
//        addWatchEvent(watchEvent2);
//
//        WatchEvent watchEvent3 = new WatchEvent();
//        watchEvent3.setTitle("Event 3");
//        watchEvent3.setVenue("Venue 3");
//        watchEvent3.setCapacity(200);
//        watchEvent3.setEventTime(LocalDateTime.of(2026, 6, 13, 14, 0));
//        watchEvent3.setMatch(matchService.getMatchById(3L)); // Panama vs. Jamaica
//        addWatchEvent(watchEvent3);
//    }

    public void addWatchEvent(WatchEvent watchEvent){
        watchEvent.setId(watchEventId++);
        watchEventList.add(watchEvent);
    }
}
