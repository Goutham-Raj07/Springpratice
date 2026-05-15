package org.example.praticeon15may2027.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Dept {

    @Id
    @GeneratedValue
    int deptid;

    String deptname;
//    for it or non it
    String type;
}
