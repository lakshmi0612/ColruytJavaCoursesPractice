package com.pluralsight.ApplicationSession;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final StatisticsService statisticsService;

    public ProductController(StatisticsService statisticsService) {
        this.statisticsService = statisticsService;
    }

    @GetMapping
    public String viewProducts() {

        statisticsService.recordProductView();

        return "Products viewed successfully!";
    }

    @GetMapping("/statistics")
    public String getStatistics() {

        return "Total product views: "
                + statisticsService.getTotalViews();
    }
}
