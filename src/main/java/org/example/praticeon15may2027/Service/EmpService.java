package org.example.praticeon15may2027.Service;

import org.example.praticeon15may2027.Entity.Dept;
import org.example.praticeon15may2027.Entity.Employee;
import org.example.praticeon15may2027.Reposit.Deptrepo;
import org.example.praticeon15may2027.Reposit.Emprepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmpService {
    @Autowired
    Emprepo erepo;

    @Autowired
    Deptrepo drepo;

    public void addemp(String name,int sal,String destin,String deptname,String deptType){

        Dept dept=drepo.findBydeptname(deptname);
        if(dept==null){
            dept=new Dept();
            dept.setDeptname(deptname);
            dept.setType(deptType);
            drepo.saveAndFlush(dept);


        }
        Employee e=new Employee();
        e.setName(name);
        e.setDestin(destin);
        e.setSal(sal);
        e.setDept(dept);
        erepo.saveAndFlush(e);

        System.out.println("Added emp sucesssfuily");


    }
    public List<Employee> listall(){
       return erepo.findAll();
    }
}
