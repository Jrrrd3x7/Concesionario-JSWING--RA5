/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import model.Empleado;
import persistencia.Ficheros;

/**
 *
 * @author Doqq777
 */
public class CarDealer {

    public String nombre;
    public static List<Empleado> empleados = new ArrayList<>();

    public static void cargar() {
        try {
            empleados = Ficheros.cargar();
        } catch (IOException ex) {
            System.getLogger(CarDealer.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    public static void guardar() {
        Ficheros.guardar((ArrayList<Empleado>) empleados);
    }

    public void agregarEmpleado(Empleado e) {
        if (buscarPorNombre(e.getNombre()) != null) {
            JOptionPane.showMessageDialog(null, "El empleado ya existe");
            return;

        } else {
            JOptionPane.showMessageDialog(null, "Empleado añadido correctamente");
            empleados.add(e);
            guardar();

        }
    }

    public void eliminarEmpleado(Empleado e) {
        if (buscarPorNombre(e.getNombre()) != null) {
            JOptionPane.showMessageDialog(null, "Empleado eliminado correctamente");
            empleados.remove(e);
            guardar();
        } else {
            JOptionPane.showMessageDialog(null, "El empleado no existe");
        }
    }

    public void modificarEmpleado(Empleado e, String nuevoNombre) {
        if (e != null) {
            JOptionPane.showMessageDialog(null, "Empleado modificado correctamente!");
            e.setNombre(nuevoNombre);
            guardar();
        } else if (e == null) {
            JOptionPane.showMessageDialog(null, "El empleado no existe");
            return;
        }

    }

    public String trabajarTodos() {
        String horario = "";
        for (Empleado e : empleados) {
            horario += e.getNombre() + e.trabajar() + " horas" + "\n";
        }
        return horario;
    }

    public String mostrarSueldos() {
        String sueldo = "";
        for (Empleado e : empleados) {
            sueldo += e.getNombre() + e.calcularSueldo() + " €" + "\n";
        }
        return sueldo;
    }

    public Empleado buscarPorNombre(String nombre) {
        for (Empleado e : empleados) {
            if (e.getNombre().equalsIgnoreCase(nombre)) {
                return e;
            }
        }
        return null;
    }

    public Empleado buscarPorId(String id) {
        for (Empleado e : empleados) {
            if (e.getId().equalsIgnoreCase(id)) {
                return e;
            }
        }
        return null;
    }

}
