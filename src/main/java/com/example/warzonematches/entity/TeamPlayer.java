package com.example.warzonematches.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "team_player")
@Getter
@Setter
public class TeamPlayer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_team_player")
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "id_team", referencedColumnName = "id_team")
    private Team team;

    @ManyToOne
    @JoinColumn(name = "id_player", referencedColumnName = "id_player")
    private Player player;

    @Column(name = "player_role")
    private String playerRole;
}
