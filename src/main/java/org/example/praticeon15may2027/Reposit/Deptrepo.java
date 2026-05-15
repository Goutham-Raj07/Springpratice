package org.example.praticeon15may2027.Reposit;

import org.example.praticeon15may2027.Entity.Dept;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Deptrepo extends JpaRepository <Dept,Integer> {

    public Dept findBydeptname(String deptname);
}
