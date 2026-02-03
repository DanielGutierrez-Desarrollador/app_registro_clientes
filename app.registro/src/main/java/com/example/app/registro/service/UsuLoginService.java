package com.example.app.registro.service;

import com.example.app.registro.entity.Usuario;
import com.example.app.registro.repository.UsuLoginRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UsuLoginService implements IUsuLoginService{


    public final UsuLoginRepository usuLogRepo;

    public UsuLoginService(UsuLoginRepository usuLogRepo) {
        this.usuLogRepo = usuLogRepo;
    }

    @Override
    public boolean loginValido(String nombreUsuario, String contrasena) {

        Optional<Usuario> usuarioOpt = usuLogRepo.findByNombreUsuario(nombreUsuario);

        if (nombreUsuario.isEmpty()){
            return false;
        }

        Usuario usuario = usuarioOpt.get();

        return usuario.getContrasena().equals(contrasena);
    }
}
