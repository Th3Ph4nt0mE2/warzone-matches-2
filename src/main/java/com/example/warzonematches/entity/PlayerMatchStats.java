package com.example.warzonematches.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "player_match_stats")
@Getter
@Setter
public class PlayerMatchStats {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_player_match_stats")
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "id_match", referencedColumnName = "id_match")
    private Match match;

    @ManyToOne
    @JoinColumn(name = "id_player", referencedColumnName = "id_player")
    private Player player;

    @Column(name = "kills")
    private int kills;
}
