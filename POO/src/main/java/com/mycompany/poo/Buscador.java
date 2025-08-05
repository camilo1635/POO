/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.poo;

import java.util.List;

/**
 *
 * @author GMIPC
 */
public class Buscador {
    public List<Documento> buscar(String termino, List<Documento> documentos) {
        System.out.println("Buscando término: " + termino + " en " + documentos.size() + " documentos.");
        // Retorna primeros 2 documentos simuladamente
        return documentos.subList(0, Math.min(2, documentos.size()));
    }
}
