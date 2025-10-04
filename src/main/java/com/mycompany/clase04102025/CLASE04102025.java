/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.clase04102025;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author Herlin
 */
public class CLASE04102025 {

    public static void main(String[] args) {
        Cliente cliente = new Cliente(1, "Jorge", 96);
        Cliente cliente2 = new Cliente(2, "Daniel", 80);
        
//        System.out.println("1." + cliente.getCodigo());
//        System.out.println("2." + cliente.getNombre());
//        System.out.println("3." + cliente.getEdad());
//        System.out.println("+++++++++++++++++++++++++++++++");
//        System.out.println("1." + cliente2.getCodigo());
//        System.out.println("2." + cliente2.getNombre());
////        System.out.println("3." + cliente2.getEdad());
//List<Cliente> listaCliente = new ArrayList<>();
//        listaCliente.add(new Cliente(1, "Maria", 33));
//        listaCliente.add(new Cliente(2, "Fernanda", 23));
//        listaCliente.add(new Cliente(3, "Luis David", 43));
//
//        for (Cliente clienteVer : listaCliente) {
//            System.out.println("ID " + clienteVer.getCodigo());
//            System.out.println("Nombre " + clienteVer.getNombre());
//            System.out.println("Edad " + clienteVer.getEdad());
//
//        }
List<Cliente> listaCliente = new ArrayList<>();
        String nombre, pregunta;
        Integer codigo, edad;
        Scanner lector = new Scanner(System.in);
        do {
            System.out.println("Ingrese codigo");
            codigo = lector.nextInt();
            lector.nextLine();
            System.out.println("Ingrese Nombre");
            nombre = lector.nextLine();
            System.out.println("Ingrese edad");
            edad = lector.nextInt();
            listaCliente.add(new Cliente(codigo, nombre, edad));
            System.out.println("Desea Repetir");
            pregunta = lector.next();
        } while (pregunta.equals("si"));
        for (Cliente clienteVer : listaCliente) {
            System.out.println("ID " + clienteVer.getCodigo());
            System.out.println("Nombre " + clienteVer.getNombre());
            System.out.println("Edad " + clienteVer.getEdad());

        }
    }
}
