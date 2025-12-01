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
public class Libro extends ArchivosBiblioteca implements IPrestamo{
    
    Scanner sc = new Scanner(System.in);
    private String editorial;
    private String categoria;
    private int nPaginas;
    private String estado = "Pendiente de asignacion"; 
    private int multa = 0;
    
    public Libro() {
    }

    public Libro(String titulo, String autor, int anioPublicacion, String editorial, String categoria, int nPaginas, String estado) {
        super(titulo, autor, anioPublicacion);
        this.editorial = editorial;
        this.categoria = categoria;
        this.nPaginas = nPaginas;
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

    public int getnPaginas() {
        return nPaginas;
    }

    public void setnPaginas(int nPaginas) {
        this.nPaginas = nPaginas;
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
    public void calcularMulta(int diasRetraso) throws Exception{
        if(diasRetraso <= 0){
            throw new Exception("La cantidad de dias debe ser mayor a cero.");
        }else if(diasRetraso >= 100){
            throw new Exception("La cantidad maxima de dias no debe sobrepasar los 100.");
        }
        multa = diasRetraso * 5;
        System.out.println("\nSe le cobraran $5 de multa por dia de retraso!!");
        System.out.println("Dias de retraso en la devolucion: " + diasRetraso);
        System.out.println("Su multa es de: $" + multa);
    }

    public void registroLibro() throws Exception{
        System.out.println("\n_____Ingreso de datos del libro_____");
        System.out.print("Ingrese el titulo del libro: ");
        titulo = sc.nextLine();
        System.out.print("Ingrese el/los autor/s del libro: ");
        autor = sc.nextLine();
        System.out.print("Ingrese el anio de publicacion del libro: ");
        anioPublicacion = sc.nextInt();
        sc.nextLine();
        if(anioPublicacion <= 1800 || anioPublicacion > 2025){
            throw new Exception("El anio de publicacion debe ser mayor a 1800 y menor o igual a 2025.");
        }
        System.out.print("Ingrese la editorial del libro: ");
        editorial = sc.nextLine();
        System.out.print("Ingrese la categoria a la que pertenece el libro: ");
        categoria = sc.nextLine();
        System.out.print("Ingrese el numero de paginas que tiene el libro: ");
        nPaginas = sc.nextInt();
        sc.nextLine();
        if(nPaginas <= 0 || nPaginas > 1000000){
            throw new Exception("El numero de paginas debe ser mayor a cero, pero menor a un millon.");
        }
        System.out.print("Ingrese el estado del libro: ");
        estado = sc.nextLine();
        if(!estado.equalsIgnoreCase("Disponible") && !estado.equalsIgnoreCase("Prestado")){
            throw new Exception("El estado del libro debe ser 'Disponible' o 'Prestado', intente de nuevo.");
        }
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("\nTitulo del libro: "+titulo);
        System.out.println("Autor/s del libro: "+autor);
        System.out.println("Anio de publicacion: "+anioPublicacion);
        System.out.println("Editorial del libro: "+editorial);
        System.out.println("Categoria del libro: "+categoria);
        System.out.println("Numero de paginas del libro: "+nPaginas);
        System.out.println("Estado del libro: "+estado);
    }

    @Override
    public void prestar() {
        if (estado.equals("Disponible")){
            estado = "Prestado";
            System.out.println("Libro prestado correcamente!!");
        }
    }

    @Override
    public void devolver() {
        if(multa > 0){
            System.out.println("Para devolver el libro debe pagar la multa.");
        }else{
            estado = "Disponible";
            System.out.println("Libro devuelto!!");}
    }
    
    public void pagarMultaL(){
        multa = 0;
        System.out.println("La multa ha sido pagada correctamente.");
    }  
}

