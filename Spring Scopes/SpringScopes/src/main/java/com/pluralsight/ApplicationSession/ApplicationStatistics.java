package com.pluralsight.ApplicationSession;

import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.ApplicationScope;

import java.util.concurrent.atomic.AtomicInteger;

@Component
@ApplicationScope
public class ApplicationStatistics {

    private final AtomicInteger totalProductViews = //AtomicInteger provides thread-safe increment and retrieval operations for this counter.
            new AtomicInteger(0);

    public void incrementProductViews() {
        totalProductViews.incrementAndGet();
    }

    public int getTotalProductViews() {
        return totalProductViews.get();
    }
}
