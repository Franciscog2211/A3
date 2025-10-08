/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.algoritmo3;

/**
 *
 * @author franc
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Algoritmo3{

    public static List<String> generarSecuenciasTransformadas(String secuenciaEntrada) {
        int largoSecuencia = secuenciaEntrada.length();
        int[] numeros = new int[(int) Math.pow(2, largoSecuencia)];
        for (int i = 0; i < Math.pow(2, largoSecuencia); i++) {
            numeros[i] = i;
        }

        List<String> secuenciasTransformadas = new ArrayList<>();

        for (int num : numeros) {
            // Paso 1
            System.out.println("Paso 1: " + num);

            // Paso 2
            String representacionBinaria = String.format("%" + largoSecuencia + "s", Integer.toBinaryString(num)).replace(' ', '0');
            System.out.println("Paso 2: " + representacionBinaria);

            // Paso 3
            StringBuilder nuevaSecuencia = new StringBuilder();
            for (int idx = 0; idx < largoSecuencia; idx++) {
                char caracter = secuenciaEntrada.charAt(idx);
                nuevaSecuencia.append((representacionBinaria.charAt(idx) == '1') ? 'X' : caracter);
            }
            System.out.println("Paso 3: " + nuevaSecuencia);

            // Paso 4
            int contadorX = 0;
            StringBuilder nuevaSecuenciaConNumeros = new StringBuilder();
            for (int i = 0; i < nuevaSecuencia.length(); i++) {
                char caracter = nuevaSecuencia.charAt(i);
                if (caracter == 'X') {
                    contadorX++;
                } else {
                    if (contadorX > 0) {
                        nuevaSecuenciaConNumeros.append(contadorX);
                        contadorX = 0;
                    }
                    nuevaSecuenciaConNumeros.append(caracter);
                }
            }
            if (contadorX > 0) {
                nuevaSecuenciaConNumeros.append(contadorX);
            }
            System.out.println("Paso 4: " + nuevaSecuenciaConNumeros);

            // Paso 5
            StringBuilder nuevaSecuenciaFinal = new StringBuilder();
            for (int i = 0; i < nuevaSecuenciaConNumeros.length(); i++) {
                char caracter = nuevaSecuenciaConNumeros.charAt(i);
                if (Character.isDigit(caracter)) {
                    int valorContador = Integer.parseInt(String.valueOf(caracter));
                    if (valorContador > 0 && i > 0 && i < nuevaSecuenciaConNumeros.length() - 1 &&
                            !Character.isDigit(nuevaSecuenciaConNumeros.charAt(i - 1)) &&
                            !Character.isDigit(nuevaSecuenciaConNumeros.charAt(i + 1))) {
                        nuevaSecuenciaFinal.append(caracter);
                    }
                } else {
                    nuevaSecuenciaFinal.append(caracter);
                }
            }
            System.out.println("Paso 5: " + nuevaSecuenciaFinal);

            secuenciasTransformadas.add(nuevaSecuenciaFinal.toString());
            System.out.println();
        }

        return secuenciasTransformadas;
    }

    
    public static List<String> procesarLista(List<String> listaCoincidencia) {
        List<String> resultado = new ArrayList<>();

        for (String cadena : listaCoincidencia) {
            StringBuilder sb = new StringBuilder(); // Utilizamos StringBuilder para construir la cadena de resultado

            for (char c : cadena.toCharArray()) {
                if (c != '0') {
                    sb.append(c); // Agregamos el carácter al StringBuilder a menos que sea '0'
                } else {
                    break; // Detenemos el bucle si encontramos un '0'
                }
            }

            resultado.add(sb.toString());
        }

        return resultado;
    }

     
    
    public static List<String> sumarValoresLista(List<String> listaCoincidencia) {
        List<String> resultado = new ArrayList<>();

        for (String cadena : listaCoincidencia) {
            StringBuilder sb = new StringBuilder(); // Utilizamos StringBuilder para construir la cadena de resultado
            char letra = 0;
            int suma = 0;

            for (char c : cadena.toCharArray()) {
                if (Character.isLetter(c)) {
                    if (letra != 0) {
                        sb.append(letra).append(suma); // Agregamos la letra y la suma acumulada a la cadena de resultado
                        suma = 0; // Reiniciamos la suma
                    }
                    letra = c; // Guardamos la nueva letra
                } else if (Character.isDigit(c)) {
                    suma += Character.getNumericValue(c); // Sumamos el valor numérico al acumulador
                }
            }

            sb.append(letra).append(suma); // Agregamos la última letra y la última suma acumulada a la cadena de resultado

            resultado.add(sb.toString());
        }

        return resultado;
    }
    
    public static List<String> compararSecuencias(String sec1, String sec2){
        List<String> nuevaSecuencia = new ArrayList<>();
        String secuencia1 = sec1;
        String secuencia2 = sec2;

        StringBuilder nuevaSubsecuencia = new StringBuilder();

        int len = Math.min(secuencia1.length(), secuencia2.length());

        for (int j = 0; j < len; j++) {
            char char1 = secuencia1.charAt(j);
            char char2 = secuencia2.charAt(j);

            if (Character.isLetter(char1) && Character.isLetter(char2)) {
                if (char1 == char2) {
                    // Si ambos caracteres son iguales, agrega uno solo a la nueva subsecuencia.
                    if(j != 0){
                        nuevaSubsecuencia.append("-").append(char1);
                    }else{
                        nuevaSubsecuencia.append(char1);
                    }

                } else {
                    char menor = (char1 < char2) ? char1 : char2;
                    char mayor = (char1 > char2) ? char1 : char2;
                    nuevaSubsecuencia.append("-X").append("(").append(menor).append(",").append(mayor).append(")");
                }
            } else if (Character.isDigit(char1) && Character.isDigit(char2)) {
                if (char1 == char2) {
                    // Si ambos dígitos son iguales, agrega uno solo a la nueva subsecuencia.
                    nuevaSubsecuencia.append("-X").append("(").append(char1).append(")");
                } else {
                    int num1 = Character.getNumericValue(char1);
                    int num2 = Character.getNumericValue(char2);
                    int menor = Math.min(num1, num2);
                    int mayor = Math.max(num1, num2);
                    nuevaSubsecuencia.append("-X").append("(").append(menor).append(",").append(mayor).append(")");
                }
            }
        }

        nuevaSecuencia.add(nuevaSubsecuencia.toString());
        return nuevaSecuencia;
    }
    
    public static List<Integer> sumaStrings(List<String> listaStrings, int len) {
        List<Integer> resultados = new ArrayList<>();
        int aux = len;
        
        for (String s : listaStrings) {
            // Buscar números entre paréntesis
            Pattern pattern = Pattern.compile("X\\((\\d+)(?:,(\\d+))?\\)");
            Matcher matcher = pattern.matcher(s);

            int suma = 0;

            while (matcher.find()) {
                int valor1 = Integer.parseInt(matcher.group(1));
                int valor2 = matcher.group(2) != null ? Integer.parseInt(matcher.group(2)) : valor1;

                // Sumar el mayor valor dentro del rango
                suma += Math.max(valor1, valor2);
            }

            // Contar caracteres distintos a X
            for (char c : s.toCharArray()) {
                if (Character.isLetter(c) && c != 'X') {
                    suma += len;
                }
            }

            resultados.add(suma);
        }

        return resultados;
    }
    
    public static List<String> ordenarListaConNumeros(List<String> listaStrings, List<Integer> listaNumeros) {
        List<String> listaOrdenada = new ArrayList<>();
        
        // Crear una lista de índices para preservar el orden original
        List<Integer> indices = new ArrayList<>();
        for (int i = 0; i < listaStrings.size(); i++) {
            indices.add(i);
        }

        // Ordenar la lista de índices según los números de mayor a menor
        Collections.sort(indices, Comparator.comparingInt(listaNumeros::get).reversed());

        // Crear la lista ordenada de cadenas
        for (int indice : indices) {
            listaOrdenada.add(listaStrings.get(indice));
        }

        return listaOrdenada;
    }

    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese la primera secuencia: ");
        String sec3 = scanner.nextLine();

        System.out.print("Ingrese la segunda secuencia: ");
        String sec4 = scanner.nextLine();
        
        int lens1 = sec3.length();
        int lens2 = sec4.length();
        
        List<String> listaPatrones = new ArrayList<>();
        
        List<String> lista1 = generarSecuenciasTransformadas(sec3);
        List<String> lista2 = generarSecuenciasTransformadas(sec4);

        long startTime = System.nanoTime(); // Start the timer
        
        for (String subsequence1 : lista1) {
            for (String subsequence2 : lista2) {
                if (subsequence1.equals(subsequence2)) {
                    StringBuilder nuevaSubsecuencia = new StringBuilder();
                    int len = subsequence1.length();
                    for (int j = 0; j < len; j++) {
                        char char1 = subsequence1.charAt(j);                        
                        if (Character.isLetter(char1) ) {
                            if(j != 0){
                                    nuevaSubsecuencia.append("-").append(char1);
                                }else{
                                    nuevaSubsecuencia.append(char1);
                                }                       
                        } else if (Character.isDigit(char1)) {                           
                            nuevaSubsecuencia.append("-X").append("(").append(char1).append(")");                          
                        }
                    }
                    
                    String resultado = nuevaSubsecuencia.toString();
                    listaPatrones.add(resultado);
                }else{
                    
                    String Ss1SinNumeros = subsequence1.replaceAll("\\d", "");
                    String Ss2SinNumeros = subsequence2.replaceAll("\\d", "");
                    if (Ss1SinNumeros.equals(Ss2SinNumeros)) {
                        List<String> patrones = new ArrayList<>();
                        patrones = compararSecuencias(subsequence1, subsequence2);
                        String resultado = patrones.get(0);
                        listaPatrones.add(resultado);
                    }
                    
                }
                
            }
        }

        
        if(lens1 >= lens2){
            List<Integer> resultados = sumaStrings(listaPatrones,lens1);
            System.out.println(resultados);
            List<String> listaOrdenada = ordenarListaConNumeros(listaPatrones, resultados);
            System.out.println("Patron final:"+listaOrdenada.get(0));
            
        }else{
            List<Integer> resultados = sumaStrings(listaPatrones, lens2);
            System.out.println(resultados);
            List<String> listaOrdenada = ordenarListaConNumeros(listaPatrones, resultados);
            System.out.println("Patron final:"+listaOrdenada.get(0));
        }

        long endTime = System.nanoTime(); // End the timer
        
        long duration = (endTime - startTime) / 1000000; // Convert to milliseconds
        System.out.println("Tiempo para encontrar el patrón: " + duration + " ms");
    }

}