/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.uvpalmira.fpoe.exfinal.entities;

import co.edu.uvpalmira.fpoe.persistence.jpalib.AbstractEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;

/**
 *
 * @author Univalle
 * 
 * 
 * 
 * 
 */
@Entity
@NamedQueries({
    @NamedQuery(name = "Editorial.findByNIT",query="SELECT e FROM Editorial AS e WHERE e.nit =:nit")
})



public class Editorial extends AbstractEntity {
    @Column(nullable = false,unique=true,length=100)
    private  long nit;
    @Column(nullable = false)
    private String nombre;

    public Editorial(long nit, String nombre) {
        this.nit = nit;
        this.nombre = nombre;
    }
       public Editorial() {
    }

    public long getNit() {
        return nit;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNit(long nit) {
        this.nit = nit;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
       


}
