/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestionbiblioteca;
/**
 *
 * @author Admin
 */
public class Prestamo {
    private String nombreUsuario;
    private String nombreArchivo;
    private String fechaPrestamo;
    private String fechaDevolucion;
    private double multa;

    public Prestamo() {
        this.multa = 0.0;
    }

    public Prestamo(String nombreUsuario, String nombreArchivo, String fechaPrestamo, String fechaDevolucion) {
        this.nombreUsuario = nombreUsuario;
        this.nombreArchivo = nombreArchivo;
        this.fechaPrestamo = fechaPrestamo;
        this.fechaDevolucion = fechaDevolucion;
        this.multa = 0.0;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getNombreArchivo() {
        return nombreArchivo;
    }

    public void setNombreArchivo(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    public String getFechaPrestamo() {
        return fechaPrestamo;
    }

    public void setFechaPrestamo(String fechaPrestamo) {
        this.fechaPrestamo = fechaPrestamo;
    }

    public String getFechaDevolucion() {
        return fechaDevolucion;
    }

    public void setFechaDevolucion(String fechaDevolucion) {
        this.fechaDevolucion = fechaDevolucion;
    }

    public double getMulta() {
        return multa;
    }

    public void setMulta(double multa) {
        this.multa = multa;
    }

    public void mostrarInformacionPrestamo() {
        System.out.println("\n--- Información del Préstamo ---");
        System.out.println("Usuario: " + nombreUsuario);
        System.out.println("Material: " + nombreArchivo);
        System.out.println("Fecha de préstamo: " + fechaPrestamo);
        System.out.println("Fecha de devolución: " + fechaDevolucion);
        if (multa > 0) {
            System.out.println("Multa: $" + multa);
        }
    }
}