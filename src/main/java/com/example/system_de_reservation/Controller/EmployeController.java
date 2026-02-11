package com.example.system_de_reservation.Controller;

import com.example.system_de_reservation.Model.Employe;
import com.example.system_de_reservation.Service.EmployeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController("/Employee")
@RequiredArgsConstructor
public class EmployeController {


    private final EmployeService emplserv;

    @GetMapping("/all")
    List<Employe> affichertoutempl(){
        return emplserv.AfficherAllEmpl();
    }

    Employe ajouterEmpl(Employe empl){
        return emplserv.ajoutEmpl(empl);
    }

}
