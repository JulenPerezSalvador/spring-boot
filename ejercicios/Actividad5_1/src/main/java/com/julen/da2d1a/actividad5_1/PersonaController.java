package com.julen.da2d1a.actividad5_1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/personas")
public class PersonaController {
    @Autowired //Lo que hace esto es que se cree un objeto directamente y no hacerlo mediante new inyeccion en campo
    private PersonaService personaService;

    //Model es el intermediario necesario para que el HTML "sepa" qué datos tiene que mostrar.
    @GetMapping("")
    public String listar(Model model) {
        model.addAttribute("personas", personaService.find(10));
        return "lista-personas";
    }
    /** Lo que hace es agregarlo al contenedor
     * model mediante el metodo que nosotros le
     * demos y lo retorna al archivo que le indiquemos
     * */
    @GetMapping("/una")
    public String detalle(Model model) {
        model.addAttribute("p", personaService.findOne());
        return "detalle-persona";
    }
}
