package com.ntg.sms.Entities.Dtos.Response;

import lombok.Data;

@Data
public class MonthlyScoreResponse {

    private Integer monthNumber;

    private String monthName;

    private Double averageScore;

    private Double averageMaxScore;

    private Double calculatedAverageScore;

    private Double calculatedAverageMaxScore;
}