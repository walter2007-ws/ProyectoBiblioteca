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
public class Revista extends ArchivosBiblioteca implements IPrestamo{

    Scanner sc = new Scanner(System.in);
    private String editorial;
    private String categoria;
    private int nEdicion;
    private String estado = "Pendiente de asignacion"; 
    private int multa = 0;
    
    public Revista() {
    }

    public Revista(String titulo, String autor, int anioPublicacion, String editorial, String categoria, int nEdicion, String estado) {
        super(titulo, autor, anioPublicacion);
        this.editorial = editorial;
        this.categoria = categoria;
        this.nEdicion = nEdicion;
        this.estado = estado;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getAnioPublicacion() {
        return anioPublicacion;
    }

    public void setAnioPublicacion(int anioPublicacion) {
        this.anioPublicacion = anioPublicacion;
    }
    
    public String getEditorial() {
        return editorial;
    }

    public void setEditorial(String editorial) {
        this.editorial = editorial;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public int getnEdicion() {
        return nEdicion;
    }

    public void setnEdicion(int nEdicion) {
        this.nEdicion = nEdicion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public int getMulta() {
        return multa;
    }

    public void setMulta(int multa) {
        this.multa = multa;
    }

    @Override
    public void calcularMulta(int diasRetraso) throws Exception {
        if(diasRetraso <= 0){
            throw new Exception("La cantidad de dias debe ser mayor a cero.");
        }else if(diasRetraso >= 100){
            throw new Exception("La cantidad maxima de dias no debe sobrepasar los 100.");
    }
        multa = diasRetraso * 10;
        System.out.println("\nSe le cobraran $10 de multa por dia de retraso!!");
        System.out.println("Dias de retraso en la devolucion: " + diasRetraso);
        System.out.println("Su multa es de: $" + multa);
    }
    
    public void registrarRevista() throws Exception{
        System.out.println("\n_____Ingreso de datos de la revista_____");
        System.out.print("Ingrese el titulo de la revista: ");
        titulo = sc.nextLine();
        System.out.print("Ingrese el/los editor/s de la revista: ");
        autor = sc.nextLine();
        System.out.print("Ingrese el anio de publicacion de la revista: ");
        anioPublicacion = sc.nextInt();
        sc.nextLine();
        if(anioPublicacion <= 1800 || anioPublicacion > 2025){
            throw new Exception("El anio de publicacion debe ser mayor a 1800 y menor o igual a 2025.");
        }
        System.out.print("Ingrese la editorial de la revista: ");
        editorial = sc.nextLine();
        System.out.print("Ingrese la categoria a la que pertenece la revista: ");
        categoria = sc.nextLine();
        System.out.print("Ingrese el numero de edicion de la revista: ");
        nEdicion = sc.nextInt();
        sc.nextLine();
        if(nEdicion <= 0 || nEdicion > 1000){
            throw new Exception("El numero de paginas debe ser mayor a cero, pero menor a mill.");
        }
        System.out.print("Ingrese el estado de la revista: ");
        estado = sc.nextLine();
        if(!estado.equalsIgnoreCase("Disponible") && !estado.equalsIgnoreCase("Prestado")){
            throw new Exception("El estado de la revista debe ser 'Disponible' o 'Prestado', intente de nuevo.");
        }
        
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("\nTitulo de la revista: "+titulo);
        System.out.println("Editor de la revista: "+autor);
        System.out.println("Anio de publicacion de la revista: "+anioPublicacion);
        System.out.println("Editorial de la revista: "+editorial);
        System.out.println("Categoria de la revista: "+categoria);
        System.out.println("Numero de edicion de la revista: "+nEdicion);
        System.out.println("Estado de la revista: "+estado);
    }

    @Override
    public void prestar() {
        if (estado.equals("Disponible")){
            estado = "Prestado";
            System.out.println("Revista prestada correcamente!!");
        }
    }

    @Override
    public void devolver() {
        if(multa > 0){
            System.out.println("Para devolver la revista debe pagar la multa.");
        }else{
            estado = "Disponible";
            System.out.println("Revista devuelta!!");}
    }
    
    public void pagarMultaR(){
        multa = 0;
        System.out.println("La multa ha sido pagada correctamente.");
    }

    
    
}

