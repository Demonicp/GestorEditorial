/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.uvpalmira.fpoe.exfinal.entities;

/**
 *
 * @author Sala Sistemas
 */
public class Estudiante extends Persona{
    private long codigo;

    public Estudiante(long codigo, long nuip, String nombres, String apellidos) {
        super(nuip, nombres, apellidos);
        this.codigo = codigo;
    }
    
    
}
