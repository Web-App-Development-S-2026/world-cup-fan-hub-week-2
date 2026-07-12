package com.cpan228.World.Cup.Event.Hub.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cpan228.World.Cup.Event.Hub.model.Match;

@Repository
public interface MatchRepository extends JpaRepository<Match, Long> {
}