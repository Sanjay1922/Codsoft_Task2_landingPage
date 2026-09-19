

/*
 * To change this license header, choose License Headers in Task Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.mavenproject3;

import java.util.List;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.ManyToMany;
import javax.persistence.Table;

@Entity

public class Task {
    @Id
    private int Task_id;
    private String Task_name;

    
    @ManyToMany(mappedBy = "t")
    private List<Empl> e;

    public int getTask_id() {
        return Task_id;
    }

    public void setTask_id(int Task_id) {
        this.Task_id = Task_id;
    }

    public String getTask_name() {
        return Task_name;
    }

    public void setTask_name(String Task_name) {
        this.Task_name = Task_name;
    }
    
    public List<Empl> getE() {
        return e;
    }

    public void setE(List<Empl> e) {
        this.e = e;
    }
      
}
