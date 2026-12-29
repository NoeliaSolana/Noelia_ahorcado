/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.noelia_ahorcado;

import java.util.Scanner;
import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Random;

/*Nombre: Noelia Solana Guia
 Fecha: 16-12-2026
 Grupo: Mulweb1
 Nombre del fichero: Noelia_UT4P1
 Descripción: Arrays uni dimensionales
 */
public class Noelia_ahorcado {

    static public Random random = new Random();
    static public Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int repetir;
        do {
            String[] palabras = {"GOMINOLA", "DELFIN", "CUCHILLA", "OVILLO", "PICAS"};
            String palabra = "GOMINOLA"; //era la palabra de prueba
            char letra;
            boolean esLetra = false;
            int intentos = 6;
            boolean correcta = false;
            boolean repetida = false;
            char[] letras = new char[26];

            int posLetra = 0;
            boolean encontrada = false;
            int modo = 0;
            boolean aceptada = true;
            String revision;
            int randomPalabra = -1;
/*Un swicth para elegir el modo de juego*/
            System.out.println("-----Preparaciones-----");
            do {
                System.out.println("""
                               ¿Quieres jugar otra vez?
                               1.Palabra preseleccionada
                               2.Palabra puesta por otra persona. Multijugador.
                               """);
                modo = pedirInt();
                
                switch (modo) {
                    /*Modo 1. Con Math.random elige una palabra de un array de palabras*/
                    case 1:
                        randomPalabra = (int) (Math.random() * palabras.length);
                        palabra = palabras[randomPalabra];
                        break;
                    /*Modo 2. Deja al usuario introducir una palabra*/
                    case 2:
                        do {
                            /*Como el usuario es lo mas tonto que hay o puede ir con malicia 
                            hacemos una serie de comprobaciones. */
                            aceptada = true;
                            System.out.println("¿Cual va a ser la palabra? No acepta numeros o espacios en blaco");
                            revision = sc.nextLine().toUpperCase();
                            /*Que meta una palabra y no deje un hueco en blanco(la facil de revisar)*/
                            if (revision.isEmpty()) {
                                aceptada = false;
                            }
                            /*Que no meta espacios en blaco o numeros(Hay que revisar caracter por caracter)*/
                            for (int i = 0; i < revision.length(); i++) {
                                if (!Character.isLetter(revision.charAt(i))) {
                                    aceptada = false;
                                }
                            }
                            /*Si se detecta cualquier error la palabra dejara de ser aceptada y saldra un mensaje*/
                            if (!aceptada) {
                                System.out.println("""
                                                   Introduce una palabra. Lo que has introducido o no era una palabra,\n 
                                                   tenia espacios en blanco o numeros.  
                                                   """);
                            }

                        } while (!aceptada);
                        palabra = revision;

                        break;
                    default:
                        System.out.println("Introduce una opcion valida");

                }
            } while (modo != 1 && modo != 2);
            /*Cuando ya tenemos la palabra la convertimos en array y creamos el array hermano pista
            Este nos indicara que letras hemos acertado*/
            char[] clave = palabra.toCharArray();
            char[] pista = new char[palabra.length()];
            for (int i = 0; i < palabra.length(); i++) {
                pista[i] = '*';
            }
            /*Aqui empieza el juego*/
            System.out.println("-----El juego de ahorcado-----");
            System.out.println("La palabra secreta es de " + palabra.length() + "caracteres");
            print(pista);

            do {
                System.out.println("----------------------------------------------");
                System.out.println("Tines " + intentos + " intentos");
                System.out.println("Has dicho esta letras");
                System.out.println(Arrays.toString(letras));
                System.out.println("PISTA");
                System.out.println(Arrays.toString(pista));
                System.out.println("Poniendo 0 puedes abandonar el juego en cualquier momento");
                System.out.println("Introduce tu letra");
                /*Pedimos la letra*/
                do {
                    repetida = false;
                    do {/*Comprobaciones de que es una letra con el isLetter
                        Aparte tenemos la opcion de salida, que es el 0, va la primera, para evitar 
                        conflictos con isLetter*/
                        esLetra = false;
                        letra = sc.next().toUpperCase().trim().charAt(0);
                        if (letra == '0') {
                            System.out.println("Bye Bye");
                            return;
                        } else if (Character.isLetter(letra)) {
                            esLetra = true;
                        } else {
                            System.out.println("Debe ser una letra");
                        }
                    } while (!esLetra);
                    /*Ahora que sabemos que es una letra valida comprobamos si esta repetida revisando
                    array de letras. Si esta repetida la rechaza y se reinicia el proceso*/
                    for (int i = 0; i < letras.length; i++) {
                        if (letra == letras[i]) {
                            System.out.println("Ya has dicho esa letra");
                            repetida = true;
                            System.out.println("Di otra letra");
                        }
                    }
                } while (repetida);
                /*Ha pasado los filtros la guardamos en el array de letras*/
                letras[posLetra] = letra;
                posLetra++;
                /*Revisamos que si la letra esta en el array de la palabra oculta*/
                encontrada = false;
                for (int i = 0; i < clave.length; i++) {
                    /*Si la encuentra la pone en su posicion correspondiente en pista*/
                    if (letra == clave[i]) {
                        pista[i] = letra;
                        encontrada = true;
                    }
                }
                
                if (encontrada) {
                    System.out.println("Contiene la letra");
                    print(pista);
                    /*Si no la encuentra aqui nos resta el numero de intentos*/
                } else {
                    System.out.println("No contiene la letra");
                    print(pista);
                    intentos--;
                }
                /*Revisamos si ya tenemos la palabra completa,
                si no son iguales, salta un false que hace que el juego continue*/
                correcta = true;
                for (int i = 0; i < clave.length; i++) {
                    if (clave[i] != pista[i]) {
                        correcta = false;
                    }

                }
                /*Ultimos mensajes. Para los casos en los que se acaben los intentos o 
                se haya acertado la palabra*/
                if (intentos == 0) {
                    System.out.println("No has acetrado");
                    System.out.println(Arrays.toString(clave));
                }
                if (correcta == true) {
                    System.out.println("Felicidades");
                }
                /*Ampliacion grafica con undibujito que se printea por un switch segun el 
                numero de intentos restantes*/
                switch (intentos) {
                    case 0:
                        System.out.println(
                                """
                                       +---+
                                        |  |
                                        O  |
                                       /|\\|
                                       / \\|
                                        |
                                       =========
                                       """);
                        break;
                    case 1:
                        System.out.println(
                                """
                                       +---+
                                        |  |
                                        O  |
                                       /l\\|  
                                       /   |
                                        |
                                       =========
                                       """);
                        break;
                    case 2:
                        System.out.println(
                                """
                                       +---+
                                        |  |
                                        O  |
                                       /|\\|
                                           |
                                        |
                                       =========
                                       """);
                        break;
                    case 3:
                        System.out.println("""
                                       +---+
                                        |  |
                                        O  |
                                       /|  |
                                           |
                                        |
                                       =========
                                       """);
                        break;
                    case 4:
                        System.out.println("""
                                       +---+
                                        |  |
                                        O  |
                                       /   |
                                           |
                                        |
                                       =========
                                       """);
                        break;
                    case 5:
                        System.out.println("""
                                       +---+
                                        |  |
                                        O  |
                                           |
                                           |
                                        |
                                       =========
                                       """);
                        break;
                    case 6:
                        System.out.println("""
                                       +---+
                                        |  |
                                           |
                                           |
                                           |
                                        |
                                       =========
                                       """);
                        break;

                }

            } while (!correcta && intentos > 0);
            do {
                System.out.println("""
                               ¿Quieres jugar otra vez?
                               1.Si
                               2.No
                               """);
                repetir = pedirInt();
                switch (repetir) {
                    case 1:
                        System.out.println("A por otra ronda");
                        System.out.println("----------------------------------------------");
                        break;
                    case 2:
                        System.out.println("Chaito");
                        break;
                    default:
                        System.out.println("Introduce una opcion valida");

                }
            } while (repetir != 1 && repetir != 2);

        } while (repetir != 2);
    }
/*Metodo para printear los arrays*/
    public static void print(char... t) {
        for (int i = 0; i < t.length; i++) {
            System.out.print(" " + t[i] + " ");
        }
        System.out.println("");
    }
/*Metodo para asegurarnos de que meten un int*/
    public static int pedirInt() {
        int num = -1;
        boolean valido = false;
        do {
            try {
                System.out.println("Dame el numero que deseas introducir");
                num = sc.nextInt();
                sc.nextLine();
                valido = true;

            } catch (InputMismatchException e) {
                System.out.println("Debe de ser un int.");
                sc.nextLine();
            }
        } while (!valido);
        return num;
    }
}
