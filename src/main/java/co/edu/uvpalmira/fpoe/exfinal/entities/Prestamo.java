/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.uvpalmira.fpoe.exfinal.entities;

import java.time.LocalDate;
import java.util.List;

/**
 *
 * @author Sala Sistemas
 */
public class Prestamo {
    
    private LocalDate f_realizaion;
    private LocalDate f_devolucion;
    private List<Estudiante> lEstudianes;
    private Libro libro;

    public LocalDate getF_realizaion() {
        return f_realizaion;
    }

    public LocalDate getF_devolucion() {
        return f_devolucion;
    }

    public List<Estudiante> getlEstudianes() {
        return lEstudianes;
    }

    public Libro getLibro() {
        return libro;
    }

    public void setF_realizaion(LocalDate f_realizaion) {
        this.f_realizaion = f_realizaion;
    }

    public void setF_devolucion(LocalDate f_devolucion) {
        this.f_devolucion = f_devolucion;
    }

    public void setlEstudianes(List<Estudiante> lEstudianes) {
        this.lEstudianes = lEstudianes;
    }

    public void setLibro(Libro libro) {
        this.libro = libro;
    }
    
    
    
    
}
