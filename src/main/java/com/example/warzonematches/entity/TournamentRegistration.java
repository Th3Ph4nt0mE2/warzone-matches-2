package com.example.warzonematches.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "tournament_registration")
@Getter
@Setter
public class TournamentRegistration {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_tournament_registration")
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "id_tournament", referencedColumnName = "id_tournament")
    private Tournament tournament;

    @ManyToOne
    @JoinColumn(name = "id_team", referencedColumnName = "id_team")
    private Team team;
}
