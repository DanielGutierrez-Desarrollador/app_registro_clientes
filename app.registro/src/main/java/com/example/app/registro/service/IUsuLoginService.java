package com.example.app.registro.service;

import com.example.app.registro.entity.Usuario;

public interface IUsuLoginService {

    //Traer Usuario
    public boolean loginValido(String nombreUsuario, String contrasena);


}
