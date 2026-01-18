package software.ulpgc.project.service;

import software.ulpgc.project.application.HistogramAdapter;
import software.ulpgc.project.architecture.viewmode.Histogram;

public interface HistogramService {
    Histogram generate(HistogramAdapter.Request request);
}
