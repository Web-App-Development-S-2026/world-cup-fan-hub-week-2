package com.cpan228.World.Cup.Event.Hub.model;

public class Team {

    private Long id;
    private String name;
    private String group;
    private String confederation;
    private int rank;
    private String flagUrl;

    public Team() {
    }

    public Team(Long id, String name, String group, String confederation, int rank, String flagUrl) {
        this.id = id;
        this.name = name;
        this.group = group;
        this.confederation = confederation;
        this.rank = rank;
        this.flagUrl = flagUrl;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getGroup() {
        return group;
    }

    public String getConfederation() {
        return confederation;
    }

    public int getRank() {
        return rank;
    }

    public String getFlagUrl() {
        return flagUrl;
    }
}