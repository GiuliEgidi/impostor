package com.giuli.jueguito;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class Categorias {
    public static final String[] COSAS={
            "Pito", "Árbol", "Cine", "Cuchillo", "Teléfono", "Facultad", "Teta", "Reloj",
            "Libro", "Televisor", "Cama", "Sangre", "Auto"
    };
    public static final String[] ANIMALES={
            "Perro", "Gato", "Elefante", "Tigre", "León", "Cebra", "Caballo", "Mono", "Jirafa",
            "Pez", "Delfín", "Ballena", "Serpiente", "Oso", "Conejo", "Gallina", "Toro",
            "Cocodrilo", "Mariposa", "Tortuga", "Koala"
    };
    public static final String[] PELICULAS={
            "Titanic", "Avatar", "Harry Potter", "Los Simpson", "Avengers",
            "Spider-Man", "Toy Story", "Frozen", "Shrek", "Star Wars", "La Casa de Papel"
    };
    public static final String[] FUTBOL={
            "Messi", "Cristiano Ronaldo", "Neymar", "Mbappé", "Julian Alvarez", "Tevez",
            "Maradona", "Pelé", "Gallardo", "Haaland", "Dibu Martínez", "Ponzio"
    };
    public static final String[] COMIDA={
            "Pizza", "Hamburguesa", "Empanada", "Helado", "Milanesa", "Sushi", "Fideos", "Asado",
            "Pancho", "Lasaña", "Sopa", "Panqueques", "Cereal"
    };
    public static final String[] PAISES={
            "Argentina", "Brasil", "Chile", "Uruguay", "Paraguay", "Bolivia", "México",
            "Colombia", "Venezuela", "Ecuador", "Estados Unidos", "España", "Italia",
            "Francia", "Alemania", "China", "Australia", "Egipto"
    };
    public static final String[] concatArrays(String[]...arrays){
        List<String> lista=new ArrayList<>();
        for(String[] arr:arrays){
            lista.addAll(Arrays.asList(arr));
        }
        return lista.toArray(new String[0]);
    };

    public static final String[] ALEATORIO= concatArrays(FUTBOL, PAISES, COMIDA, COSAS, PELICULAS, ANIMALES);

    private static final Random random=new Random();

    public static String obtenerPalabraAleatoria(String[] categoria){
        int indice=random.nextInt(categoria.length);
        return categoria[indice];
    };
};
