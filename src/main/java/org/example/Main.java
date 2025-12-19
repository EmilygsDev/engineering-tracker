package org.example;

public class Main {
    public static void main(String[] args) {
        System.out.println("Iniciando prueba de carga en el STACK...");
        buildFloor(1); // Llamamos al primer piso
    }

    public static void buildFloor(int level) {
        // Cada vez que llamamos a esta función, se crea un nuevo "piso" en la memoria Stack
        System.out.println("Construyendo piso número: " + level);

        // ¡CUIDADO! Se llama a sí misma sin parar
        buildFloor(level + 1);
    }
}