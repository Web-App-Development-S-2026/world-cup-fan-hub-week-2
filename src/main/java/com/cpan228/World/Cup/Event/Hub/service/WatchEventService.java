package com.cpan228.World.Cup.Event.Hub.service;
import com.cpan228.World.Cup.Event.Hub.model.WatchEvent;
import org.springframework.stereotype.Service;
import java.util.*;
@Service
public class WatchEventService {
 private List<WatchEvent> watchEvents=new ArrayList<>();
 private Long eventId=1L;
 public List<WatchEvent> getWatchEvents(){return watchEvents;}
 public void addWatchEvent(WatchEvent watchEvent){watchEvent.setId(eventId++);watchEvents.add(watchEvent);}
}
