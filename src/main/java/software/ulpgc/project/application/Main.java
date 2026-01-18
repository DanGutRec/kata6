package software.ulpgc.project.application;

import io.javalin.Javalin;
import software.ulpgc.project.application.Swing.Destop;
import software.ulpgc.project.architecture.io.MovieLoader;
import software.ulpgc.project.architecture.model.Movie;
import software.ulpgc.project.architecture.viewmode.HistogramBuilder;
import software.ulpgc.project.service.HistogramService;

import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Main {
    static void main(String[] args) {
        Javalin app= Javalin.create();
        app.get("/", context ->
                context.result("El patron que tiene que seguir es el siguiente /histogram/genre o /histogram/startYear" +
                        " despues añadiremos sus parametros ? que seran genre, minYear,maxYear  ejemplos " +
                        ": /histogram/genre?minYear=2000"));
        HistogramService histogramService = new MovieHistogramService(new RemoteMovieLoader(Desarilazer::fromTsv).loadMovies().limit(50000));
        HistogramAdapter histogramAdapter = new HistogramAdapter(histogramService);
        app.get("/histogram/{orden}", histogramAdapter::handle);
        app.start(8080);

    }
}
