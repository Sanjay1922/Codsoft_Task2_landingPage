package com.mycompany.mavenproject3;

import java.util.List;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.Table;


@Entity
public class Empl {
    @Id
    private int Emp_id;
    private String Emp_name;
    
  @ManyToMany
  @JoinTable(
        name = "empl_task", 
        joinColumns = @JoinColumn(name = "Emp_id"),  
        inverseJoinColumns = @JoinColumn(name = "Task_id")
    )
    private List<Task> t;

    public List<Task> getT() {
        return t;
    }

    public void setT(List<Task> t) {
        this.t = t;
    }
    public int getEmp_id() {
        return Emp_id;
    }

    public void setEmp_id(int Emp_id) {
        this.Emp_id = Emp_id;
    }

    public String getEmp_name() {
        return Emp_name;
    }

    public void setEmp_name(String Emp_name) {
        this.Emp_name = Emp_name;
    }

        
}
