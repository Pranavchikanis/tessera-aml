package com.tessera.service.impl;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class DashboardServiceDebug {

    @Autowired
    private DashboardService dashboardService;

    @Test
    public void debugMetrics() {
        try {
            System.out.println("TEST_START_DEBUG");
            dashboardService.getMetrics();
            System.out.println("TEST_SUCCESS");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
