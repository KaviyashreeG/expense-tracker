package com.expenser.demo.service;




import com.expenser.demo.dto.DashboardDTO;

import java.util.Map;

public interface DashboardService {

    DashboardDTO getDashboardData(Long userId);

    Map<String, Double> getCategoryWiseExpense(Long userId);
}
