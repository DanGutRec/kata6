package software.ulpgc.project.application;

import io.javalin.http.Context;
import software.ulpgc.project.Adapter.Adapter;
import software.ulpgc.project.architecture.viewmode.Histogram;
import software.ulpgc.project.service.HistogramService;

public class HistogramAdapter implements Adapter {
    private final HistogramService histogramServices;

    public HistogramAdapter(HistogramService histogramServices) {
        this.histogramServices = histogramServices;
    }

    @Override
    public void handle(Context context) {
        String orden= context.pathParam("orden");
        int minYear= context.queryParam("minYear")==null?0:Integer.parseInt(context.pathParam("minYear"));
        int maxYear= context.queryParam("maxYear")==null?0:Integer.parseInt(context.pathParam("maxYear"));
        String genre= context.queryParam("genre");
        System.out.println(minYear+" "+maxYear+" "+genre);
        Request request = new Request(orden,minYear,maxYear,genre);
        Histogram histogram = histogramServices.generate(request);
        context.json(histogram);

    }

    public record Request(String orden, int minYear, int maxYear, String genre) {}
}
