package com.example.demosql;

public class Estudiante {

    public int ID;
    public String NOMBRE;
    public String APELLIDOS;
    public int EDAD; // Basado en tu CREATE TABLE

    // 2. Constructor Vacío (¡Soluciona el error de "no arguments"!)
    public Estudiante() {
        // No se requiere lógica específica aquí
    }

    // 3. Constructor con Argumentos (Puedes mantenerlo)
    public Estudiante(int id, String nombre, String apellidos, int edad) {
        this.ID = id;
        this.NOMBRE = nombre;
        this.APELLIDOS = apellidos;
        this.EDAD = edad;
    }

    // NOTA: Los métodos 'get' ya no son necesarios si usas los campos públicos
    // directamente, pero puedes mantenerlos si los necesitas en otro lugar.
    // public int getID() { return ID; }
    // public String getNOMBRE() { return NOMBRE; }
    // public String getAPELLIDOS() { return APELLIDOS; }
}
