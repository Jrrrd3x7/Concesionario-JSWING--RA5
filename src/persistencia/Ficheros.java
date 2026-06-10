/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistencia;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import model.Empleado;
import model.Gerente;
import model.Mecanico;
import model.Vendedor;

/**
 *
 * @author Doqq777
 */
public class Ficheros {

    public static String rutaCarpeta = System.getProperty("user.dir") + File.separator + "data";
    public static String rutaArchivo = rutaCarpeta + File.separator + "CarDealer.txt";

    static BufferedReader br;
    static BufferedWriter bw;
    static FileReader fr;
    static FileWriter fw;
    static String line;

    public static ArrayList<Empleado> cargar() throws IOException {
        List<Empleado> empleados = new ArrayList();
        File carpeta = new File(rutaCarpeta);
        try {
            if (!carpeta.exists()) {
                carpeta.mkdir();
            }
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error al crear carpeta");
        }
        try {
            File archivo = new File(rutaArchivo);
            if (!archivo.exists()) {
                archivo.createNewFile();
                br = new BufferedReader(new FileReader(archivo));
                while ((line = br.readLine()) != null) {
                    String[] datos = line.split(";");
                    Empleado emp = switch (datos[0]) {
                        case "Gerente" ->
                            new Gerente(datos[1], datos[2]);
                        case "Mecanico" ->
                            new Mecanico(datos[1], datos[2]);
                        case "Vendedor" ->
                            new Vendedor(datos[1], datos[2]);
                        default ->
                            null;
                    };
                    if (emp != null) {
                        empleados.add(emp);
                    }

                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error al crear archivo");
        }
        return (ArrayList<Empleado>) empleados;

    }

    public static void guardar(ArrayList<Empleado> empleados) {
        try {
            bw = new BufferedWriter(new FileWriter(rutaArchivo, false));
            for (Empleado e : empleados) {
                bw.write(e + System.getProperty("line.separator"));
                bw.flush();
            }
            bw.close();
        } catch (IOException ex) {
            System.getLogger(Ficheros.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

}
