package com.ntg.sms.Entities.Dtos.Response;

import lombok.Data;

@Data
public class AttendanceOverviewResponse {

    private String period;

    private Double attendancePercentage;

}