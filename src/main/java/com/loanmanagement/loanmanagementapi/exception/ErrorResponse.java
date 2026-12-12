package com.loanmanagement.loanmanagementapi.exception;

import java.util.List;

public class ErrorResponse {
    private int status;
    private List<String> message;

    public ErrorResponse(int status,List<String> message)
    {
        this.status = status;
        this.message = message;
    }

    public List<String> getMessage() {
        return message;
    }

    public int getStatus() {
        return status;
    }
}
