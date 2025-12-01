/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestionbiblioteca;

import java.util.Scanner;
/**
 *
 * @author Admin
 */
public class Docente extends Usuario {
    private String departamento;
    private String especialidad;

    public Docente() {
    }

    public Docente(String cedula, String nombres, int edad, String direccionDomicilio, String departamento, String especialidad) {
        super(cedula, nombres, edad, direccionDomicilio);
        this.departamento = departamento;
        this.especialidad = especialidad;
    }


    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public void registrarDocente() throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.println("\n_____ Registro de Docente _____");
        System.out.print("Ingrese la cedula: ");
        cedula = sc.nextLine();
        if (cedula.length() != 10) {
            throw new Exception("La cedula debe tener 10 digitos.");
        }
        System.out.print("Ingrese los nombres completos: ");
        nombres = sc.nextLine();
        System.out.print("Ingrese la edad: ");
        edad = sc.nextInt();
        sc.nextLine();
        if (edad < 25 || edad > 100) {
            throw new Exception("La edad del docente debe estar entre 25 y 100 anios.");
        }
        System.out.print("Ingrese la direccion de domicilio: ");
        direccionDomicilio = sc.nextLine();
        System.out.print("Ingrese el departamento: ");
        departamento = sc.nextLine();
        System.out.print("Ingrese la especialidad: ");
        especialidad = sc.nextLine();
    }

    @Override
    public void consultarMateriales() {
        System.out.println("\n--- Consulta de Materiales ---");
        System.out.println("Docente: " + nombres);
        System.out.println("Los docentes tienen acceso prioritario a todos los materiales de la biblioteca.");
    }

    @Override
    public void solicitarPrestamo() {
        System.out.println("Solicitando prestamo para el docente " + nombres);
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("\n--- Informacion del Docente ---");
        System.out.println("Cedula: " + cedula);
        System.out.println("Nombres: " + nombres);
        System.out.println("Edad: " + edad);
        System.out.println("Direccion: " + direccionDomicilio);
        System.out.println("Departamento: " + departamento);
        System.out.println("Especialidad: " + especialidad);
    }
}