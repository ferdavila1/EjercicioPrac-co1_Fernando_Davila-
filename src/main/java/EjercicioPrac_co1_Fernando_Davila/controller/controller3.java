/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package EjercicioPrac_co1_Fernando_Davila.controller;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class controller3 {
    @GetMapping("/feedback")
    public String feedbackForm(){ return "feedback"; }

    @PostMapping("/feedback/enviar")
    public String enviarFeedback(@RequestParam String nombre, @RequestParam String email, @RequestParam String mensaje){
        System.out.println("Feedback recibido: " + nombre + " - " + email + " - " + mensaje);
        return "redirect:/?feedbackSuccess";
    }
}
