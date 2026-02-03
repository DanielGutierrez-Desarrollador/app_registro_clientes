package com.example.app.registro.controller;

import com.example.app.registro.entity.Ciudad;
import com.example.app.registro.entity.Cliente;
import com.example.app.registro.service.ClienteExcelService;
import com.example.app.registro.service.ClientePdfService;
import com.example.app.registro.service.ICiudadService;
import com.example.app.registro.service.IClienteService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.List;

@Controller
@RequestMapping("/views/clientes")
public class ClienteController {

    private final IClienteService clienteService;
    private final ICiudadService ciudadService;
    private final ClientePdfService clientePdfService;
    private final ClienteExcelService clienteExcelService;

    @Autowired
    public ClienteController(IClienteService clienteService, ICiudadService ciudadService, ClientePdfService clientePdfService, ClienteExcelService clienteExcelService) {
        this.clienteService = clienteService;
        this.ciudadService = ciudadService;
        this.clientePdfService = clientePdfService;
        this.clienteExcelService = clienteExcelService;
    }

    @GetMapping("/listar")
    public String listarClientes(Model model){

        List<Cliente> listadoClientes = clienteService.traerListaClientes();

        model.addAttribute("titulo", "Lista de Clientes");
        model.addAttribute("clientes", listadoClientes);

        return "/views/clientes/listar";
    }


    @GetMapping("/crear/")
    public String crearCliente(Model model){

        Cliente cliente = new Cliente();
        List<Ciudad> listaCiudades = ciudadService.traerCiudades();

        model.addAttribute("titulo", "Formulario: Nuevo Cliente");
        model.addAttribute("cliente", cliente);
        model.addAttribute("ciudades", listaCiudades);

        return "views/clientes/frmCrear";
    }

    //Endpoint que te permite almacenar los datos
    @PostMapping("/guardar/")
    public String crearNuevoCliente(@Valid @ModelAttribute Cliente cliente, BindingResult result,
                                    Model model, RedirectAttributes attribute){

        List<Ciudad> listaCiudades = ciudadService.traerCiudades();

        if(result.hasErrors()){
            model.addAttribute("titulo", "Formulario: Nuevo Cliente");
            model.addAttribute("cliente", cliente);
            model.addAttribute("ciudades", listaCiudades);
            System.out.println("No se agrego correctamente los datos en el formulario");
            return "views/clientes/frmCrear";
        }

        clienteService.crearCliente(cliente);
        System.out.println("Los datos del cliente se guardaron correctamente");
        attribute.addFlashAttribute("success", "Los datos del cliente se guardaron correctamente");
        return "redirect:/views/clientes/listar";
    }

    //Endpoint que te permite editar el objeto seleccionado
    @GetMapping("/editar/{idCliente}")
    public String editarCliente(@PathVariable("idCliente") Integer idCliente,
                                Model model, RedirectAttributes attribute){

        Cliente clienteBd = null;

        if (idCliente > 0){
            clienteBd = clienteService.traerCliente(idCliente);

            if (clienteBd == null){
                System.out.println("Error: El ID del cliente ingresado no existe");
                attribute.addFlashAttribute("error", "ATENCIÓN: El ID del cliente ingresado no existe");
                return "redirect:/views/clientes/listar";
            }
        } else {
            System.out.println("Error con el ID del cliente");
            attribute.addFlashAttribute("error", "ATENCIÓN: Error con el ID del cliente");
            return "redirect:/views/clientes/listar";
        }

        Cliente cliente = clienteService.traerCliente(idCliente);
        List<Ciudad> listaCiudades = ciudadService.traerCiudades();

        model.addAttribute("titulo", "Formulario: Editar Cliente");
        model.addAttribute("cliente", cliente);
        model.addAttribute("ciudades", listaCiudades);


        return "views/clientes/frmCrear";
    }

    //Endpoint que elimina el objeto seleccionado
    @GetMapping("/eliminar/{idCliente}")
    public String eliminarCliente(@PathVariable("idCliente") Integer idCliente,
                                  RedirectAttributes attribute){

        Cliente clienteBd = null;

        if (idCliente > 0){
            clienteBd = clienteService.traerCliente(idCliente);

            if (clienteBd == null){
                System.out.println("Error: El ID del cliente ingresado no existe");
                attribute.addFlashAttribute("error", "ATENCIÓN: El ID del cliente ingresado no existe");
                return "redirect:/views/clientes/listar";
            }
        } else {
            System.out.println("Error con el ID cliente");
            attribute.addFlashAttribute("error", "ATENCIÓN: El ID del cliente ingresado no existe");
            return "redirect:/views/clientes/listar";
        }

        clienteService.borrarCliente(idCliente);
        System.out.println("Los Datos del Cliente se eliminaron correctamente");
        attribute.addFlashAttribute("warning", "Los Datos del Cliente se eliminaron correctamente");

        return "redirect:/views/clientes/listar";
    }


    //Endpoint que devuelve el PDF
    @GetMapping("/pdf/")
    public ResponseEntity<byte[]> descargarPdf() throws Exception {

        List<Cliente> clientes = clienteService.traerListaClientes();
        byte[] pdf = clientePdfService.generarPdf(clientes);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=clientes.pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);
    }

    //Endpoint que devuelve la lista en Archivo Excel
    @GetMapping("/excel/")
    public ResponseEntity<byte[]> exportarClientesExcel() {

        // Obtener los datos
        List<Cliente> clientes = clienteService.traerListaClientes();

        // Generar el Excel
        byte[] excel = clienteExcelService.generarExcel(clientes);

        // Configurar headers
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(
                MediaType.parseMediaType(
                        "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"
                )
        );

        headers.set(HttpHeaders.CONTENT_DISPOSITION,
                "attachment; filename=clientes.xlsx");

        // Retornar el archivo
        return new ResponseEntity<>(excel, headers, HttpStatus.OK);
    }


}
