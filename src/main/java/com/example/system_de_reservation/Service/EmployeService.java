package com.example.system_de_reservation.Service;

import com.example.system_de_reservation.Model.Employe;
import com.example.system_de_reservation.Repository.EmployeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeService {
    @Autowired
    EmployeRepository employrep;

    public List<Employe> AfficherAllEmpl(){
        return employrep.findAll();
    }

    public Employe ajoutEmpl(Employe e){
        return employrep.save(e);
    }
}
