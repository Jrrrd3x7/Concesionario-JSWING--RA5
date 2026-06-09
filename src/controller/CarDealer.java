/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package controller;

import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import model.Empleado;

/**
 *
 * @author Doqq777
 */
public class CarDealer {

    public List<Empleado> empleados = new ArrayList<>();

    public void agregarEmpleado(Empleado e) {
        if (buscarPorNombre(e.getNombre()) != null) {
            JOptionPane.showMessageDialog(null, "El empleado ya existe");
            return;

        } else {
            JOptionPane.showMessageDialog(null, "Empleado añadido correctamente");
            empleados.add(e);

        }
    }

    public void eliminarEmpleado(Empleado e) {
        if (buscarPorNombre(e.getNombre()) != null) {
            JOptionPane.showMessageDialog(null, "Empleado eliminado correctamente");
            empleados.remove(e);
        } else {
            JOptionPane.showMessageDialog(null, "El empleado no existe");
            return;
        }
    }

    public void modificarEmpleado(String nombre, String nuevoNombre) {
        Empleado e = buscarPorNombre(nombre);
        if (e != null) {
            JOptionPane.showMessageDialog(null, "Empleado modificado correctamente!");
            e.setNombre(nuevoNombre);
        } else if (e == null) {
            JOptionPane.showMessageDialog(null, "El empleado no existe");
            return;
        }

    }

    public String trabajarTodos() {
        String horario = "";
        for (Empleado e : empleados) {
            horario += e.getNombre() + e.trabajar() + " €" + "\n";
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
