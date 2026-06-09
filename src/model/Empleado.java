/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Doqq777
 */
public abstract class Empleado implements Trabajo {

    protected String nombre;
    protected String id;
    protected double sueldoBase = 1200;
    protected int horasTrabajo = 8;

    public Empleado(String nombre, String id, double sueldoBase, int horasTrabajo) {
        this.nombre = nombre;
        this.id = id;
        this.sueldoBase = sueldoBase;
        this.horasTrabajo = horasTrabajo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public double getSueldoBase() {
        return sueldoBase;
    }

    public void setSueldoBase(double sueldoBase) {
        this.sueldoBase = sueldoBase;
    }

    public int getHorasTrabajo() {
        return horasTrabajo;
    }

    public void setHorasTrabajo(int horasTrabajo) {
        this.horasTrabajo = horasTrabajo;
    }

    @Override
    public abstract String trabajar();

    @Override
    public abstract double calcularSueldo();
}
