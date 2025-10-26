/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.uvpalmira.fpoe.exfinal.entities;

/**
 *
 * @author Sala Sistemas
 */
public class Persona {
    private long nuip;
    private String nombres;
    private String apellidos;

    public Persona(long nuip, String nombres, String apellidos) {
        this.nuip = nuip;
        this.nombres = nombres;
        this.apellidos = apellidos;
    }

    public long getNuip() {
        return nuip;
    }

    public String getNombres() {
        return nombres;
    }

    public String getApellidos() {
        return apellidos;
    }
 
    
    
    
}
