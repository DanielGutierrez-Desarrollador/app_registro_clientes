package com.example.app.registro.service;

import com.example.app.registro.entity.Ciudad;
import com.example.app.registro.repository.CiudadRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CiudadService implements ICiudadService{

    private final CiudadRepository ciudadRepo;

    @Autowired
    public CiudadService(CiudadRepository ciudadRepo) {
        this.ciudadRepo = ciudadRepo;
    }

    @Override
    public void crearCiudad(Ciudad ciudad) {
        ciudadRepo.save(ciudad);
    }

    @Override
    public Ciudad traerCiudad(Integer idCiudad) {
        Ciudad ciudadBd = ciudadRepo.findById(idCiudad).orElse(null);
        return ciudadBd;
    }

    @Override
    public List<Ciudad> traerCiudades() {
        return (List<Ciudad>) ciudadRepo.findAll();
    }

    @Override
    public void borrarCiudad(Integer idCiudad) {
        ciudadRepo.deleteById(idCiudad);
    }

    @Override
    public Ciudad editarCiudad(Integer idCiudad, Ciudad ciudad) {

        Ciudad ciudadEdit = this.traerCiudad(idCiudad);

        ciudadEdit.setCiudad(ciudad.getCiudad());

        this.crearCiudad(ciudadEdit);

        return ciudadEdit;
    }
}
