/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package EjercicioPrac_co1_Fernando_Davila.controller;


import EjercicioPrac_co1_Fernando_Davila.domain;
import EjercicioPrac_co1_Fernando_Davila.service;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/libros")
public class controller2 {
    private final CategoriaService service;
    public controller2(CategoriaService service) { this.service = service; }

    @GetMapping
    public String listar(Model model){
        model.addAttribute("libros", service.findAll());
        model.addAttribute("titulo", "Libros");
        return "libros";
    }

    @GetMapping("/nuevo")
    public String nuevoForm(Model model){
        model.addAttribute("libro", new Book());
        return "libro-form";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Book libro){
        service.save(libro);
        return "redirect:/libros";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model){
        model.addAttribute("libro", service.findById(id));
        return "libro-form";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id){
        service.deleteById(id);
        return "redirect:/libros";
    }
}
