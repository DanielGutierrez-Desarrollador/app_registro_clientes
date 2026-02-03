package com.example.app.registro.service;

import com.example.app.registro.entity.Ciudad;
import jakarta.persistence.criteria.CriteriaBuilder;

import java.util.List;

public interface ICiudadService {

    //Alta
    public void crearCiudad(Ciudad ciudad);

    //Lectura de un Objeto
    public Ciudad traerCiudad(Integer idCiudad);

    //Lectura de la lista de Objetos
    public List<Ciudad> traerCiudades();

    //Borrar
    public void borrarCiudad(Integer idCiudad);

    //Modificar
    public Ciudad editarCiudad(Integer idCiudad, Ciudad ciudad);

}
