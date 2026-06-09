/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Doqq777
 */
public class Vendedor extends Empleado implements Trabajo {

    private final double comision;

    public Vendedor(String nombre, String id) {
        super(nombre, id, 1200, 8);
        this.comision = 400;
    }

    @Override
    public String trabajar() {
        return ": El vendedor trabaja" + horasTrabajo + " horas";
    }

    @Override
    public double calcularSueldo() {
        return sueldoBase + comision;
    }
}
