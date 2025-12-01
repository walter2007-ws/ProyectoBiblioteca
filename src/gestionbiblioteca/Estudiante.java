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
public class Estudiante extends Usuario {
    private String carrera;
    private String nivel;

    public Estudiante() {
    }

    public Estudiante(String cedula, String nombres, int edad, String direccionDomicilio, String carrera, String nivel) {
        super(cedula, nombres, edad, direccionDomicilio);
        this.carrera = carrera;
        this.nivel = nivel;
    }

    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    public String getNivel() {
        return nivel;
    }

    public void setNivel(String nivel) {
        this.nivel = nivel;
    }

    public void registrarEstudiante() throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.println("\n_____ Registro de Estudiante _____");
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
        if (edad < 16 || edad > 100) {
            throw new Exception("La edad debe estar entre 16 y 100 anios.");
        }
        System.out.print("Ingrese la direccion de domicilio: ");
        direccionDomicilio = sc.nextLine();
        System.out.print("Ingrese la carrera: ");
        carrera = sc.nextLine();
        System.out.print("Ingrese el nivel (ejemplo: 3ro, 5to): ");
        nivel = sc.nextLine();
    }

    @Override
    public void consultarMateriales() {
        System.out.println("\n--- Consulta de Materiales ---");
        System.out.println("Estudiante: " + nombres);
        System.out.println("Los estudiantes pueden consultar Libros, Revistas y Tesis disponibles en la biblioteca.");
    }

    @Override
    public void solicitarPrestamo() {
        System.out.println("Solicitando prestamo para el estudiante " + nombres);
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("\n--- Informacion del Estudiante ---");
        System.out.println("Cedula: " + cedula);
        System.out.println("Nombres: " + nombres);
        System.out.println("Edad: " + edad);
        System.out.println("Direccion: " + direccionDomicilio);
        System.out.println("Carrera: " + carrera);
        System.out.println("Nivel: " + nivel);
    }
}