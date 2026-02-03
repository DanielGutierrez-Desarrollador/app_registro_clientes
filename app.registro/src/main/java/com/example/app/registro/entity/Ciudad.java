package com.example.app.registro.entity;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;

@Getter @Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor

@Entity
@Table(name="ciudades")
public class Ciudad implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Integer idCiudad;
    private String ciudad;

}
