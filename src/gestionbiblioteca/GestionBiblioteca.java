/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gestionbiblioteca;

import java.util.Scanner;
import java.util.ArrayList;
/**
 *
 * @author Admin
 */
public class GestionBiblioteca {

    public static void main(String[] args) {

        Libro b = new Libro();
        Revista r = new Revista();
        Tesis t = new Tesis();

        ArrayList<Usuario> usuarios = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        boolean seguirUsuarios = true;
        int opUser = 0;
        System.out.println("===== Bienveni@s al Sistema de Gestion de Bibliotecas de la ESPE =====");
        do {
            System.out.println("\n========= Registro de Usuarios =========");
            System.out.println("1. Registrar Estudiante");
            System.out.println("2. Registrar Docente");
            System.out.println("3. Continuar");
            System.out.print("Seleccione una opcion: ");
            opUser = sc.nextInt();
            sc.nextLine();

            switch (opUser) {
                case 1:
                    try {
                        Estudiante est = new Estudiante();
                        est.registrarEstudiante();
                        usuarios.add(est);
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case 2:
                    try {
                        Docente doc = new Docente();
                        doc.registrarDocente();
                        usuarios.add(doc);
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                default:
                    seguirUsuarios = false;
                    break;
            }
        } while (seguirUsuarios);

        int opMaterial = 0;
        boolean registrarMaterial = true;

        do {
            System.out.println("\n========= Registro de Materiales =========");
            System.out.println("1. Registrar Libro");
            System.out.println("2. Registrar Revista");
            System.out.println("3. Registrar Tesis");
            System.out.println("4. Continuar");
            System.out.print("Seleccione una opcion: ");
            opMaterial = sc.nextInt();
            sc.nextLine();

            switch (opMaterial) {
                case 1:
                    try {
                        b.registroLibro();
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case 2:
                    try {
                        r.registrarRevista();
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case 3:
                    try {
                        t.registrarTesis();
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                default:
                    registrarMaterial = false;
                    break;
            }
        } while (registrarMaterial);

        String op1;
        int op2 = 0;
        boolean continuar = true;

        do {
            System.out.println("\n========= Menu de opciones =========");
            System.out.println("1. Gestionar Libros");
            System.out.println("2. Gestionar Revistas");
            System.out.println("3. Gestionar Tesis");
            System.out.println("4. Mostrar Materiales");
            System.out.println("5. Salir");
            System.out.print("\nDigite una opcion: ");
            op2 = sc.nextInt();
            sc.nextLine();

            switch (op2) {

                case 1:
                    if (b.getEstado().equalsIgnoreCase("Disponible")) {
                        System.out.print("\nEl libro esta disponible, desea prestarlo (s/n)? ");
                        op1 = sc.nextLine();
                        if (op1.equalsIgnoreCase("s")) {
                            b.prestar();
                        }
                    } else {
                        System.out.print("\nEl libro esta prestado, desea devolver(s/n)? ");
                        op1 = sc.nextLine();
                        if (op1.equalsIgnoreCase("n")) {
                            boolean diasValidos = false;
                            do {
                                try {
                                    System.out.print("¿Cuantos dias lleva de retraso? ");
                                    b.calcularMulta(sc.nextInt());
                                    sc.nextLine();
                                    diasValidos = true;
                                } catch (Exception e) {
                                    System.out.println("Error: " + e.getMessage());
                                }
                            } while (!diasValidos);

                            System.out.print("\nDesea pagar la multa y devolver el libro (s/n)? ");
                            op1 = sc.nextLine();
                            if (op1.equalsIgnoreCase("s")) {
                                b.pagarMultaL();
                                b.devolver();
                            } else {
                                System.out.println("Debe pagar la multa para devolver el libro.");
                            }
                        } else {
                            b.devolver();
                        }
                    }
                    break;

                case 2:
                    if (r.getEstado().equalsIgnoreCase("Disponible")) {
                        System.out.print("\nLa revista esta disponible, desea prestarla (s/n)? ");
                        op1 = sc.nextLine();
                        if (op1.equalsIgnoreCase("s")) {
                            r.prestar();
                        }
                    } else {
                        System.out.print("\nLa revista esta prestada, desea devolver (s/n)? ");
                        op1 = sc.nextLine();
                        if (op1.equalsIgnoreCase("n")) {
                            boolean diasValidos2 = false;
                            do {
                                try {
                                    System.out.print("Cuantos dias lleva de retraso? ");
                                    r.calcularMulta(sc.nextInt());
                                    sc.nextLine();
                                    diasValidos2 = true;
                                } catch (Exception e) {
                                    System.out.println("Error: " + e.getMessage());
                                }
                            } while (!diasValidos2);

                            System.out.print("\nDesea pagar la multa y devolver la revista (s/n)? ");
                            op1 = sc.nextLine();
                            if (op1.equalsIgnoreCase("s")) {
                                r.pagarMultaR();
                                r.devolver();
                            } else {
                                System.out.println("Debe pagar la multa para devolver la revista.");
                            }
                        } else {
                            r.devolver();
                        }
                    }
                    break;

                case 3:
                    if (t.getEstado().equalsIgnoreCase("Disponible")) {
                        System.out.print("\nLa tesis esta disponible, desea prestarla (s/n)? ");
                        op1 = sc.nextLine();
                        if (op1.equalsIgnoreCase("s")) {
                            t.prestar();
                        }
                    } else {
                        System.out.print("\nLa tesis esta prestada, desea devolver (s/n)? ");
                        op1 = sc.nextLine();
                        if (op1.equalsIgnoreCase("n")) {
                            boolean diasValidos3 = false;
                            do {
                                try {
                                    System.out.print("Cuantos dias lleva de retraso? ");
                                    t.calcularMulta(sc.nextInt());
                                    sc.nextLine();
                                    diasValidos3 = true;
                                } catch (Exception e) {
                                    System.out.println("Error: " + e.getMessage());
                                }
                            } while (!diasValidos3);

                            System.out.print("\nDesea pagar la multa y devolver la tesis (s/n)? ");
                            op1 = sc.nextLine();
                            if (op1.equalsIgnoreCase("s")) {
                                t.pagarMultaT();
                                t.devolver();
                            } else {
                                System.out.println("Debe pagar la multa para devolver la tesis.");
                            }
                        } else {
                            t.devolver();
                        }
                    }
                    break;

                case 4:
                 int sub;
                 do {
                 System.out.println("\n===== Menu de Informacion =====");
                 System.out.println("1. Mostrar Libro");
                 System.out.println("2. Mostrar Revista");
                 System.out.println("3. Mostrar Tesis");
                 System.out.println("4. Mostrar Usuarios");
                 System.out.println("5. Volver");
                 System.out.print("Elija una opcion: ");
                 sub = sc.nextInt();

                 switch (sub) {
                     case 1:
                     System.out.println("\n======= Informacion Libro =======");
                     b.mostrarInformacion();
                     break;
                     case 2:
                     System.out.println("\n======= Informacion Revista =======");
                     r.mostrarInformacion();
                     break;
                     case 3:
                     System.out.println("\n======= Informacion Tesis =======");
                     t.mostrarInformacion();
                     break;
                     case 4:
                     System.out.println("\n======= Usuarios Registrados =======");
                     for (Usuario u : usuarios) {
                     u.mostrarInformacion();
                }
                break;
            case 5:
                break;
            default:
                System.out.println("Opcion invalida");
        }
    } while (sub != 5);
    break;


                default:
                    continuar = false;
                    break;
            }

        } while (continuar);
    }
}
