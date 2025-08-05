/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.poo;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author GMIPC
 */
public class POO {

    public static void main(String[] args) {
        // Instanciamos las fuentes
        List<FuenteDatos> fuentes = List.of(
                new FuenteArchivo(),
                new FuenteWeb(),
                new FuenteBaseDatos()
        );

        // Obtenemos documentos de todas las fuentes
        List<Documento> todosLosDocumentos = new ArrayList<>();
        for (FuenteDatos fuente : fuentes) {
            todosLosDocumentos.addAll(fuente.obtenerDocumentos());
        }

        // Mostrar resultados con distintas salidas
        List<Salida> salidas = List.of(
                new SalidaSearchUI(),
                new SalidaDashboard()
        );
        for (Salida salida : salidas) {
            salida.mostrar(todosLosDocumentos);
        }

        // Simular búsqueda
        Buscador buscador = new Buscador();
        List<Documento> resultadoBusqueda = buscador.buscar("inteligencia artificial", todosLosDocumentos);

        System.out.println("Resultados simulados:");
        for (Documento doc : resultadoBusqueda) {
            System.out.println(doc);
        }
    }
}
