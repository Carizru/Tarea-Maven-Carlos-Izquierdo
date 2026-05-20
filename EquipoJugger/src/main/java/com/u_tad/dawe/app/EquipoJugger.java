package com.u_tad.dawe.app;



import com.u_tad.dawe.model.JugadorJugger; // Traemos al guerrero

public class EquipoJugger {

    public static void main(String[] args) {
        // 1. Creamos los dos guerreros (Misión 7)
        JugadorJugger g1 = new JugadorJugger("Asdrubal El Rompedor", 7);
        JugadorJugger g2 = new JugadorJugger("Valeria La Veloz", 11);

        System.out.println("=== ¡INICIAN LAS 10 JORNADAS EN LA ARENA! ===");
        System.out.println();

        // 2. Bucle para simular las 10 jornadas de clase 
        for (int jornada = 1; jornada <= 10; jornada++) {
            
            // Calculamos puntos aleatorios usando Math.random()
            // (int)(Math.random() * 5) nos da un número entero entre 0 y 4
            int kilosG1 = (int) (Math.random() * 5);
            int paradasG1 = (int) (Math.random() * 4);
            int tiempoG1 = (int) (Math.random() * 15); // Minutos enteros para no liar

            int kilosG2 = (int) (Math.random() * 5);
            int paradasG2 = (int) (Math.random() * 4);
            int tiempoG2 = (int) (Math.random() * 15);

            // Sumamos los nuevos puntos a los que ya tenían guardados (acumulador +=) [cite: 96, 97, 98, 99, 100, 101]
            g1.setKilosGolpeados(g1.getKilosGolpeados() + kilosG1);
            g1.setParadas(g1.getParadas() + paradasG1);
            g1.setTiempoEnCampo(g1.getTiempoEnCampo() + tiempoG1);

            g2.setKilosGolpeados(g2.getKilosGolpeados() + kilosG2);
            g2.setParadas(g2.getParadas() + paradasG2);
            g2.setTiempoEnCampo(g2.getTiempoEnCampo() + tiempoG2);

            // 3. Si estamos en la jornada 5 o en la 10, mostramos los datos 
            if (jornada == 5 || jornada == 10) {
                System.out.println("ESTADÍSTICAS EN LA JORNADA " + jornada);
                
                // Imprimimos usando el toString() que creamos en el Capítulo II 
                System.out.println(g1.toString()); 
                System.out.println(g2.toString());
                System.out.println(); // Espacio en blanco para que quede ordenado
            }
        }
    }
}