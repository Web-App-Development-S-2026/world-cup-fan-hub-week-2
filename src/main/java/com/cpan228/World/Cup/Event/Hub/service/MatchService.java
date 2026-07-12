package com.cpan228.World.Cup.Event.Hub.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.cpan228.World.Cup.Event.Hub.model.Match;
import com.cpan228.World.Cup.Event.Hub.repository.MatchRepository;

@Service
public class MatchService {

    private final MatchRepository matchRepository;
    private final TeamService teamService;

    public MatchService(
            MatchRepository matchRepository,
            TeamService teamService) {

        this.matchRepository = matchRepository;
        this.teamService = teamService;

        if (matchRepository.count() == 0) {

            Match match1 = new Match();
            match1.setHomeTeam(teamService.getTeamById(1L));
            match1.setAwayTeam(teamService.getTeamById(2L));
            match1.setMatchTime(LocalDateTime.of(2026, 6, 11, 18, 0));
            addMatch(match1);

            Match match2 = new Match();
            match2.setHomeTeam(teamService.getTeamById(3L));
            match2.setAwayTeam(teamService.getTeamById(4L));
            match2.setMatchTime(LocalDateTime.of(2026, 6, 12, 20, 0));
            addMatch(match2);

            Match match3 = new Match();
            match3.setHomeTeam(teamService.getTeamById(5L));
            match3.setAwayTeam(teamService.getTeamById(6L));
            match3.setMatchTime(LocalDateTime.of(2026, 6, 13, 15, 0));
            addMatch(match3);
        }
    }

    public List<Match> getMatchList() {
        return matchRepository.findAll();
    }

    public Match addMatch(Match match) {

        if (match.getStatus() == null || match.getStatus().isEmpty()) {
            match.setStatus("SCHEDULED");
        }

        return matchRepository.save(match);
    }

    public Match getMatchById(Long id) {
        return matchRepository.findById(id).orElse(null);
    }
}