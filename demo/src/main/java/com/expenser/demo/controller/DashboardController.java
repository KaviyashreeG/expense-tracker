package com.expenser.demo.controller;




import com.expenser.demo.dto.DashboardDTO;
import com.expenser.demo.service.DashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    @Autowired
    private DashboardService dashboardService;

    @GetMapping("/{userId}")
    public DashboardDTO getDashboard(@PathVariable Long userId) {
        return dashboardService.getDashboardData(userId);
    }

    @GetMapping("/category/{userId}")
    public Map<String, Double> getCategoryExpense(@PathVariable Long userId) {
        return dashboardService.getCategoryWiseExpense(userId);
    }
}
