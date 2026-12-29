package com.pluralsight.ApplicationSession;

import com.pluralsight.ApplicationSession.ApplicationStatistics;
import org.springframework.stereotype.Service;

@Service
public class StatisticsService {

    private final ApplicationStatistics statistics;

    public StatisticsService(ApplicationStatistics statistics) {
        this.statistics = statistics;
    }

    public void recordProductView() {
        statistics.incrementProductViews();
    }

    public int getTotalViews() {
        return statistics.getTotalProductViews();
    }
}