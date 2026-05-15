package org.example.praticeon15may2027.Entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;

    String  name;
    int sal;
    String destin;
    @ManyToOne
    @JoinColumn(name = "dept_deptid")
    Dept dept;


}
