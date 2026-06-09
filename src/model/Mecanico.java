/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Doqq777
 */
public class Mecanico extends Empleado implements Trabajo {

    private final double bonoReparacion = 500;

    public Mecanico(String nombre, String id) {
        super(nombre, id, 1200, 8);
    }

    @Override
    public String trabajar() {
        return ": El mecanico trabaja " + horasTrabajo + " horas.";
    }

    @Override
    public double calcularSueldo() {
        return sueldoBase + bonoReparacion;
    }

}
