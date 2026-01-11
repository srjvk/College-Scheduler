package com.surajj.college_scheduler.controller;

import com.surajj.college_scheduler.ScheduleItem;
import com.surajj.college_scheduler.services.OverviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/overview")
@RequiredArgsConstructor
public class OverviewController {
    private final OverviewService service;

    @GetMapping
    public List<ScheduleItem> getOverview(
            @RequestParam(defaultValue = "dueDate") String sort
    ) {
        return service.getOverview(sort);
    }

}
