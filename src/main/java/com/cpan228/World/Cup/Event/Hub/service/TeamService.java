package com.cpan228.World.Cup.Event.Hub.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.cpan228.World.Cup.Event.Hub.model.Team;
import com.cpan228.World.Cup.Event.Hub.repository.TeamRepository;

@Service
public class TeamService {

    private final TeamRepository teamRepository;

    public TeamService(TeamRepository teamRepository) {

        this.teamRepository = teamRepository;

        if (teamRepository.count() == 0) {

            List<Team> teams = new ArrayList<>();

            // Hosts and CONCACAF
            teams.add(new Team(null, "USA", "M", "CONCACAF", 13,
                    "https://flagcdn.com/w320/us.png"));

            teams.add(new Team(null, "Canada", "M", "CONCACAF", 39,
                    "https://flagcdn.com/w320/ca.png"));

            teams.add(new Team(null, "Mexico", "M", "CONCACAF", 15,
                    "https://flagcdn.com/w320/mx.png"));

            teams.add(new Team(null, "Costa Rica", "M", "CONCACAF", 40,
                    "https://flagcdn.com/w320/cr.png"));

            teams.add(new Team(null, "Panama", "M", "CONCACAF", 41,
                    "https://flagcdn.com/w320/pa.png"));

            teams.add(new Team(null, "Jamaica", "M", "CONCACAF", 42,
                    "https://flagcdn.com/w320/jm.png"));

            // CONMEBOL
            teams.add(new Team(null, "Argentina", "M", "CONMEBOL", 3,
                    "https://flagcdn.com/w320/ar.png"));

            teams.add(new Team(null, "Brazil", "M", "CONMEBOL", 6,
                    "https://flagcdn.com/w320/br.png"));

            teams.add(new Team(null, "Uruguay", "M", "CONMEBOL", 11,
                    "https://flagcdn.com/w320/uy.png"));

            teams.add(new Team(null, "Colombia", "M", "CONMEBOL", 14,
                    "https://flagcdn.com/w320/co.png"));

            teams.add(new Team(null, "Ecuador", "M", "CONMEBOL", 29,
                    "https://flagcdn.com/w320/ec.png"));

            teams.add(new Team(null, "Chile", "M", "CONMEBOL", 31,
                    "https://flagcdn.com/w320/cl.png"));

            // UEFA
            teams.add(new Team(null, "France", "M", "UEFA", 1,
                    "https://flagcdn.com/w320/fr.png"));

            teams.add(new Team(null, "Germany", "M", "UEFA", 10,
                    "https://flagcdn.com/w320/de.png"));

            teams.add(new Team(null, "Spain", "M", "UEFA", 2,
                    "https://flagcdn.com/w320/es.png"));

            teams.add(new Team(null, "England", "M", "UEFA", 4,
                    "https://flagcdn.com/w320/gb-eng.png"));

            teams.add(new Team(null, "Portugal", "M", "UEFA", 5,
                    "https://flagcdn.com/w320/pt.png"));

            teams.add(new Team(null, "Netherlands", "M", "UEFA", 7,
                    "https://flagcdn.com/w320/nl.png"));

            teams.add(new Team(null, "Italy", "M", "UEFA", 16,
                    "https://flagcdn.com/w320/it.png"));

            teams.add(new Team(null, "Croatia", "M", "UEFA", 12,
                    "https://flagcdn.com/w320/hr.png"));

            teams.add(new Team(null, "Belgium", "M", "UEFA", 9,
                    "https://flagcdn.com/w320/be.png"));

            teams.add(new Team(null, "Denmark", "M", "UEFA", 21,
                    "https://flagcdn.com/w320/dk.png"));

            teams.add(new Team(null, "Switzerland", "M", "UEFA", 19,
                    "https://flagcdn.com/w320/ch.png"));

            teams.add(new Team(null, "Serbia", "M", "UEFA", 25,
                    "https://flagcdn.com/w320/rs.png"));

            teams.add(new Team(null, "Poland", "M", "UEFA", 26,
                    "https://flagcdn.com/w320/pl.png"));

            teams.add(new Team(null, "Sweden", "M", "UEFA", 27,
                    "https://flagcdn.com/w320/se.png"));

            teams.add(new Team(null, "Wales", "M", "UEFA", 28,
                    "https://flagcdn.com/w320/gb-wls.png"));

            teams.add(new Team(null, "Ukraine", "M", "UEFA", 24,
                    "https://flagcdn.com/w320/ua.png"));

            // CAF
            teams.add(new Team(null, "Morocco", "M", "CAF", 8,
                    "https://flagcdn.com/w320/ma.png"));

            teams.add(new Team(null, "Senegal", "M", "CAF", 17,
                    "https://flagcdn.com/w320/sn.png"));

            teams.add(new Team(null, "Egypt", "M", "CAF", 32,
                    "https://flagcdn.com/w320/eg.png"));

            teams.add(new Team(null, "Nigeria", "M", "CAF", 33,
                    "https://flagcdn.com/w320/ng.png"));

            teams.add(new Team(null, "Cameroon", "M", "CAF", 34,
                    "https://flagcdn.com/w320/cm.png"));

            teams.add(new Team(null, "Algeria", "M", "CAF", 35,
                    "https://flagcdn.com/w320/dz.png"));

            teams.add(new Team(null, "Tunisia", "M", "CAF", 36,
                    "https://flagcdn.com/w320/tn.png"));

            teams.add(new Team(null, "Ivory Coast", "M", "CAF", 37,
                    "https://flagcdn.com/w320/ci.png"));

            teams.add(new Team(null, "Ghana", "M", "CAF", 47,
                    "https://flagcdn.com/w320/gh.png"));

            // AFC
            teams.add(new Team(null, "Japan", "M", "AFC", 18,
                    "https://flagcdn.com/w320/jp.png"));

            teams.add(new Team(null, "South Korea", "M", "AFC", 22,
                    "https://flagcdn.com/w320/kr.png"));

            teams.add(new Team(null, "Iran", "M", "AFC", 20,
                    "https://flagcdn.com/w320/ir.png"));

            teams.add(new Team(null, "Australia", "M", "AFC", 23,
                    "https://flagcdn.com/w320/au.png"));

            teams.add(new Team(null, "Saudi Arabia", "M", "AFC", 43,
                    "https://flagcdn.com/w320/sa.png"));

            teams.add(new Team(null, "Qatar", "M", "AFC", 44,
                    "https://flagcdn.com/w320/qa.png"));

            teams.add(new Team(null, "UAE", "M", "AFC", 45,
                    "https://flagcdn.com/w320/ae.png"));

            teams.add(new Team(null, "Iraq", "M", "AFC", 46,
                    "https://flagcdn.com/w320/iq.png"));

            // OFC and additional teams
            teams.add(new Team(null, "New Zealand", "M", "OFC", 48,
                    "https://flagcdn.com/w320/nz.png"));

            teams.add(new Team(null, "Peru", "M", "CONMEBOL", 30,
                    "https://flagcdn.com/w320/pe.png"));

            teams.add(new Team(null, "Mali", "M", "CAF", 38,
                    "https://flagcdn.com/w320/ml.png"));

            teamRepository.saveAll(teams);
        }
    }

    public List<Team> getTeams() {
        return teamRepository.findAll();
    }

    public Team getTeamById(Long id) {

        if (id == null) {
            return null;
        }

        return teamRepository.findById(id).orElse(null);
    }

    public Team addTeam(Team team) {
        return teamRepository.save(team);
    }
}