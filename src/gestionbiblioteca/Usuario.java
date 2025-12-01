/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestionbiblioteca;
/**
 *
 * @author Admin
 */
public class Usuario {
    protected String cedula;
    protected String nombres;
    protected int edad;
    protected String direccionDomicilio;

    public Usuario() {
    }

    public Usuario(String cedula, String nombres, int edad, String direccionDomicilio) {
        this.cedula = cedula;
        this.nombres = nombres;
        this.edad = edad;
        this.direccionDomicilio = direccionDomicilio;
    }

   
    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getDireccionDomicilio() {
        return direccionDomicilio;
    }

    public void setDireccionDomicilio(String direccionDomicilio) {
        this.direccionDomicilio = direccionDomicilio;
    }

    public void consultarMateriales() {
        System.out.println("\nConsultando materiales disponibles...");
    }
    
    public void solicitarPrestamo() {
        System.out.println("Solicitando préstamo...");
    }
    
    public void mostrarInformacion() {
        System.out.println("\n--- Información del Usuario ---");
        System.out.println("Cédula: " + cedula);
        System.out.println("Nombres: " + nombres);
        System.out.println("Edad: " + edad);
        System.out.println("Dirección: " + direccionDomicilio);
    }
}