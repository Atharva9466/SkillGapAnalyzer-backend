package com.skillforge.skillgap_analyzer.dto;

public class CodeSubmitRequest {
    
    private Long taskId;
    private String code;
    private String email;

    public String getEmail() {
        return email;
    }

    public Long getTaskId() {
        return taskId;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCode() {
        return code;
    }

    public void setTaskId(Long taskId) {
        this.taskId = taskId;
    }

    public void setCode(String code){
        this.code = code;
    }
}
