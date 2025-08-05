/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.poo;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author GMIPC
 */
public interface FuenteDatos {
    List<Documento> obtenerDocumentos();
}

class FuenteArchivo implements FuenteDatos {
    public List<Documento> obtenerDocumentos() {
        System.out.println("Obteniendo documentos desde archivos...");
        List<Documento> docs = new ArrayList<>();
        docs.add(new Documento("Archivo1", "Contenido archivo 1", "Archivo"));
        docs.add(new Documento("Archivo2", "Contenido archivo 2", "Archivo"));
        return docs;
    }
}

class FuenteWeb implements FuenteDatos {
    public List<Documento> obtenerDocumentos() {
        System.out.println("Obteniendo documentos desde la web...");
        List<Documento> docs = new ArrayList<>();
        docs.add(new Documento("Web1", "Contenido web 1", "Web"));
        return docs;
    }
}

class FuenteBaseDatos implements FuenteDatos {
    public List<Documento> obtenerDocumentos() {
        System.out.println("Obteniendo documentos desde base de datos...");
        List<Documento> docs = new ArrayList<>();
        docs.add(new Documento("BD1", "Contenido BD 1", "BaseDatos"));
        docs.add(new Documento("BD2", "Contenido BD 2", "BaseDatos"));
        return docs;
    }
}
