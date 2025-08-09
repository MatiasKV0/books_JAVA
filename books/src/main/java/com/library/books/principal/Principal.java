package com.library.books.principal;

import com.library.books.model.BookData;
import com.library.books.model.Data;
import com.library.books.service.ConsumoAPI;
import com.library.books.service.Conversor;

import java.util.Comparator;
import java.util.Optional;
import java.util.Scanner;

public class Principal {

    private ConsumoAPI consulta = new ConsumoAPI();
    private Conversor conversor = new Conversor();
    private Scanner scanner = new Scanner(System.in);
    private static final String BASE_URL = "http://gutendex.com/books/";
    private static final String SEARCH = "?search=";

    public void programa(){
        var json = consulta.consultarAPI(BASE_URL);
        System.out.println(json);
        var datos = conversor.obtenerDatos(json, Data.class);

        System.out.printf("\n5 LIBROS\n");
        datos.resultados().parallelStream()
                .limit(5)
                .forEach(System.out::println);

        System.out.printf("\nTOP 10 CON MAS DESCARGAS\n");
        datos.resultados().stream()
                .sorted(Comparator.comparing(BookData::numeroDeDescargas).reversed())
                .limit(10)
                .forEach(e-> System.out.println(e.titulo() + " - " + e.numeroDeDescargas()));


        System.out.println("Ingrese el nombre del libro que desee buscar:");
        var libroBuscado = scanner.nextLine().toLowerCase().replace(" ","+");

        json = consulta.consultarAPI(BASE_URL + SEARCH + libroBuscado);
        datos = conversor.obtenerDatos(json, Data.class);

        Optional<BookData> libroEncontrado = datos.resultados().stream()
                .findFirst();

        if(libroEncontrado.isPresent()){
            System.out.println(libroEncontrado);
        }else{
            System.out.println("Libro no encontrado");
        }
    }
}
