package com.example.system_de_reservation.Repository;

import com.example.system_de_reservation.Model.Employe;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeRepository extends JpaRepository<Employe,Integer> {
    Employe findEmployeById(int id);
}
