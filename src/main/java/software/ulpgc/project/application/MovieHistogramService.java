package software.ulpgc.project.application;

import software.ulpgc.project.architecture.model.Movie;
import software.ulpgc.project.architecture.viewmode.Histogram;
import software.ulpgc.project.architecture.viewmode.HistogramBuilder;
import software.ulpgc.project.service.HistogramService;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class MovieHistogramService implements HistogramService {
    private final Stream<Movie> movieStream;

    public MovieHistogramService(Stream<Movie> movies) {
        this.movieStream = movies;
    }

    @Override
    public Histogram generate(HistogramAdapter.Request request) {
        return generateHistogram(request);
    }

    private Histogram generateHistogram(HistogramAdapter.Request request) {
        if( request.orden().equals("genre")) return HistogramBuilder.create(AdaptMovies(request)).addTitle("Order by "+request.orden()).addX(request.orden())
                .addY("count").addLegend("").classifyMultiple(Movie::genres);
        return HistogramBuilder.create(AdaptMovies(request)).addTitle("Order by "+request.orden()).addX(request.orden())
                .addY("count").addLegend("").classifySingular(Movie::startYear);
    }

    private Stream<Movie> AdaptMovies(HistogramAdapter.Request request) {

        return movieStream.filter(movie -> request.genre() == null
                || Arrays.stream(movie.genres())
                .anyMatch(genre -> genre.equalsIgnoreCase(request.genre())))
                .filter(movie -> (request.maxYear() == 0) || (request.maxYear() > movie.endYear()))
                .filter(movie ->  (request.minYear() == 0) || (request.minYear() < movie.endYear())).toList().stream();
    }
}
