package com.example.app.registro.controller;

import com.example.app.registro.service.IUsuLoginService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/views/clientes")
public class UsuLoginController {

    private final IUsuLoginService usuLoginServ;

    public UsuLoginController(IUsuLoginService usuLoginServ) {
        this.usuLoginServ = usuLoginServ;
    }

    //Mostrar login
    @GetMapping("/inicio")
    public String mostrarLogin(){
        return "/views/clientes/inicio";
    }

    //Procesar login
    @PostMapping("/ingresar")
    public String verificaLogin(
            @RequestParam String nombreUsuario,
            @RequestParam String contrasena,
            Model model) {
        boolean valido = usuLoginServ.loginValido(nombreUsuario, contrasena);

        if(!valido) {
            model.addAttribute("error", true);
            return "/views/clientes/inicio";
        }
        return "redirect:/views/clientes/listar";
    }

}
