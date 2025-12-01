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
public class Tesis extends ArchivosBiblioteca implements IPrestamo{

    Scanner sc = new Scanner(System.in);
    private String departamento;
    private String pAcademico;
    private String tipoTesis;
    private String estado = "Pendiente de asignacion";
    private int multa = 0;
    
    public Tesis() {
    }

    public Tesis(String titulo, String autor, int anioPublicacion, String departamento, String pAcademico, String tipoTesis, String estado) {
        super(titulo, autor, anioPublicacion);
        this.departamento = departamento;
        this.pAcademico = pAcademico;
        this.tipoTesis = tipoTesis;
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

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public String getpAcademico() {
        return pAcademico;
    }

    public void setpAcademico(String pAcademico) {
        this.pAcademico = pAcademico;
    }

    public String getTipoTesis() {
        return tipoTesis;
    }

    public void setTipoTesis(String tipoTesis) {
        this.tipoTesis = tipoTesis;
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
        multa = diasRetraso * 15;
        System.out.println("\nSe le cobraran $15 de multa por dia de retraso!!");
        System.out.println("Dias de retraso en la devolucion: " + diasRetraso);
        System.out.println("Su multa es de: $" + multa);
    }
    
    public void registrarTesis() throws Exception{
        System.out.println("\n_____Ingreso de datos de la tesis_____");
        System.out.print("Ingrese el titulo de la tesis: ");
        titulo = sc.nextLine();
        System.out.print("Ingrese el/los autor/s de la tesis: ");
        autor = sc.nextLine();
        System.out.print("Ingrese el anio de publicacion de la tesis: ");
        anioPublicacion = sc.nextInt();
        sc.nextLine();
        if(anioPublicacion <= 1994 || anioPublicacion > 2025){
            throw new Exception("El anio de publicacion debe ser mayor a 1994 y menor o igual a 2025.");
        }
        System.out.print("Ingrese el departamento al que pertenece la tesis: ");
        departamento = sc.nextLine();
        System.out.print("Ingrese el programa academico al que pertenece la tesis: ");
        pAcademico =sc.nextLine();
        System.out.print("Ingrese el tipo de tesis: ");
        tipoTesis = sc.nextLine();
        if(!tipoTesis.equals("Pregrado") && !tipoTesis.equals("Posgrado") && !tipoTesis.equals("Master") && !tipoTesis.equals("Doctorado") && !tipoTesis.equals("PhD")){
            throw new Exception("La tesis solo puede ser de Pregrado, Postgrado, Master, Doctorado o PhD.");
        }
        System.out.print("Ingrese el estado de la tesis: ");
        estado = sc.nextLine();
        if(!estado.equalsIgnoreCase("Disponible") && !estado.equalsIgnoreCase("Prestado")){
            throw new Exception("El estado de la tesis debe ser 'Disponible' o 'Prestado', intente de nuevo.");
        }
    }
    
    @Override
    public void mostrarInformacion() {
        System.out.println("\nTitulo de la tesis: "+titulo);
        System.out.println("Autor/s de la tesis: "+autor);
        System.out.println("Anio de publicacion de la tesis: "+anioPublicacion);
        System.out.println("Departamento al que pertenece la tesis: "+departamento);
        System.out.println("Programa academico de la tesis: "+pAcademico);
        System.out.println("Tipo de tesis: "+tipoTesis);
        System.out.println("Estado de la tesis: "+estado);
    }

    @Override
    public void prestar() {
        if (estado.equals("Disponible")){
            estado = "Prestado";
            System.out.println("Tesis prestada correcamente!!");
        }
    }

    @Override
    public void devolver() {
        if(multa > 0){
            System.out.println("Para devolver la tesis debe pagar la multa.");
        }else{
            estado = "Disponible";
            System.out.println("Tesis devuelta!!");}
    }
    
    public void pagarMultaT(){
        multa = 0;
        System.out.println("La multa ha sido pagada correctamente.");
    } 
}

