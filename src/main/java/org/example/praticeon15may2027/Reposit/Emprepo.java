package org.example.praticeon15may2027.Reposit;

import org.example.praticeon15may2027.Entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Emprepo extends JpaRepository <Employee,Integer> {
}
