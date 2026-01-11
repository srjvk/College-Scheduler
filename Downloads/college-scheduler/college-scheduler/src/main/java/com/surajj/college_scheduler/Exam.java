package com.surajj.college_scheduler;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter@Setter
@NoArgsConstructor
public class Exam extends ScheduleItem{
    private String location;
}
