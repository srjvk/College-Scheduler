package com.surajj.college_scheduler.services;

import com.surajj.college_scheduler.Assignment;
import com.surajj.college_scheduler.ScheduleItem;
import com.surajj.college_scheduler.repositories.AssignmentRepository;
import com.surajj.college_scheduler.repositories.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
@Service
@RequiredArgsConstructor
public class OverviewService {
    private final AssignmentRepository exams;
    private final AssignmentRepository assignments;
    private final TaskRepository tasks;

    public List<ScheduleItem> getOverview(String sortBy){
        List<ScheduleItem> all = new ArrayList<>();
        all.addAll(assignments.findAll());
        all.addAll(exams.findAll());
        all.addAll(tasks.findAll());

        return sortItems(all, sortBy);
    }

    private List<ScheduleItem> sortItems(List<ScheduleItem> items, String sortBy){
        return switch (sortBy) {
            case "name" -> items.stream()
                    .sorted(Comparator.comparing(ScheduleItem::getName))
                    .toList();
            case "course" -> items.stream()
                    .sorted(Comparator.comparing(ScheduleItem::getCourse))
                    .toList();
            default -> items.stream()
                    .sorted(Comparator.comparing(ScheduleItem::getDueDate))
                    .toList();
        };
    }
}
