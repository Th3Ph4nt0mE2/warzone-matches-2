package com.example.warzonematches.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "`match`") // 'match' es una palabra reservada en SQL, por eso las comillas invertidas.
@Getter
@Setter
public class Match {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_match")
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "id_tournament_registration", referencedColumnName = "id_tournament_registration")
    private TournamentRegistration tournamentRegistration;

    @Column(name = "round")
    private int round;

    @Column(name = "top")
    private Integer top;

    @Column(name = "kills")
    private int kills;

    @Column(name = "total")
    private float total;
}
