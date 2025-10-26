/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.uvpalmira.fpoe.exfinal.entities;

import co.edu.uvpalmira.fpoe.persistence.jpalib.AbstractEntity;
import jakarta.persistence.Column;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;

/**
 *
 * @author Sala Sistemas
 */
public class Libro extends AbstractEntity  {
    @Column(nullable = false)
    private long lsbn;
    
    @Column(nullable = false)    
    private String titulo;
    
    @Column(nullable = false)
    private String autor;
    
    @OneToOne(fetch = FetchType.LAZY, optional=false)
    private Editorial editorial;

    public Libro(long lsbn, String titulo, String autor, Editorial editorial) {
        this.lsbn = lsbn;
        this.titulo = titulo;
        this.autor = autor;
        this.editorial = editorial;
    }

    public long getLsbn() {
        return lsbn;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public Editorial getEditorial() {
        return editorial;
    }
    
    
    
    
    
}
