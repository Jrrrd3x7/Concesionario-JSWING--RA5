/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Doqq777
 */
public class Gerente extends Empleado {

    private final double bonusGestion;

    public Gerente(String nombre, String id) {
        super(nombre, id, 1200, 6);
        this.bonusGestion = 1000;
    }

    @Override
    public String trabajar() {
        return ": El gerente trabaja " + horasTrabajo + " horas";
    }

    @Override
    public double calcularSueldo() {
        return sueldoBase + bonusGestion;
    }
    public String totalSueldo() {
        return ": Cobra " + calcularSueldo() + " €";
    }
}
