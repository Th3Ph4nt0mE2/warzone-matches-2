package com.example.warzonematches.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "team")
@Getter
@Setter
public class Team {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_team")
    private Integer id;

    @Column(name = "name")
    private String name;

    @Lob
    @Column(name = "logo")
    private byte[] logo;
}
