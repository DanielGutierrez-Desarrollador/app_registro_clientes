package com.example.app.registro.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.*;

import java.io.Serializable;

@Getter @Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor

@Entity
@Table(name="clientes")
public class Cliente implements Serializable {


    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Integer idCliente;
    @NotEmpty
    private String nombre;
    @NotEmpty
    private String apellido;
    @NotEmpty
    @Pattern(regexp = "[0-9]{3}-[0-9]{7}")
    private String telefono;
    @NotEmpty
    @Email
    private String email;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "ciudades_idCiudad")
    private Ciudad ciudad;

}
