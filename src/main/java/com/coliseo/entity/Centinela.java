package com.coliseo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Centinela
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idPlayer;
    private String name;
    private int life;
    private int damage;
    private int habilidadDamage;
    private int habilidadStone;
    private int state;
    private String type;
    private String descripcion;
}
