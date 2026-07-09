package com.ntg.sms.Entities.Dtos.Response;

import lombok.Data;

@Data
public class EvaluationStudentInfoResponse {

    private Long id;

    private String fullName;

    private String studentCode;

    private String grade;

    private String className;

}