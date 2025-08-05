/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.poo;

import java.util.List;

/**
 *
 * @author GMIPC
 */
public interface Salida {
    void mostrar(List<Documento> documentos);
}

class SalidaSearchUI implements Salida {
    public void mostrar(List<Documento> documentos) {
        System.out.println("Mostrando " + documentos.size() + " documentos en la UI de búsqueda.");
    }
}

class SalidaDashboard implements Salida {
    public void mostrar(List<Documento> documentos) {
        System.out.println("Mostrando resumen de " + documentos.size() + " documentos en el dashboard.");
    }
}