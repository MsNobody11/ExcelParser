package org.example.excelparser.dao.response;

public record FindNumberResponse(
    Integer result,
    Boolean error,
    String errorText
){}
