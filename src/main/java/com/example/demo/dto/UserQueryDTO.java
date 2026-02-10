package com.example.demo.dto;

import java.time.LocalDateTime;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "用户查询条件DTO")
public class UserQueryDTO {
    
    @Schema(description = "用户名（模糊查询）", example = "john")
    private String username;
    
    @Schema(description = "邮箱（模糊查询）", example = "example.com")
    private String email;
    
    @Schema(description = "开始时间", example = "2024-01-01T00:00:00")
    private LocalDateTime startDate;
    
    @Schema(description = "结束时间", example = "2024-12-31T23:59:59")
    private LocalDateTime endDate;
    
    @Schema(description = "页码", example = "1")
    private Integer pageNum = 1;
    
    @Schema(description = "每页大小", example = "10")
    private Integer pageSize = 10;
    
    @Schema(description = "排序字段", example = "createdAt")
    private String sortField = "createdAt";
    
    @Schema(description = "排序方向", example = "desc", allowableValues = {"asc", "desc"})
    private String sortOrder = "desc";
    
    // 构造方法
    public UserQueryDTO() {
    }
    
    public UserQueryDTO(String username, String email) {
        this.username = username;
        this.email = email;
    }
    
    // Getter和Setter方法
    public String getUsername() {
        return username;
    }
    
    public void setUsername(String username) {
        this.username = username;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public LocalDateTime getStartDate() {
        return startDate;
    }
    
    public void setStartDate(LocalDateTime startDate) {
        this.startDate = startDate;
    }
    
    public LocalDateTime getEndDate() {
        return endDate;
    }
    
    public void setEndDate(LocalDateTime endDate) {
        this.endDate = endDate;
    }
    
    public Integer getPageNum() {
        return pageNum;
    }
    
    public void setPageNum(Integer pageNum) {
        this.pageNum = pageNum;
    }
    
    public Integer getPageSize() {
        return pageSize;
    }
    
    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }
    
    public String getSortField() {
        return sortField;
    }
    
    public void setSortField(String sortField) {
        this.sortField = sortField;
    }
    
    public String getSortOrder() {
        return sortOrder;
    }
    
    public void setSortOrder(String sortOrder) {
        this.sortOrder = sortOrder;
    }
    
    /**
     * 转换为Map用于MyBatis查询
     */
    public java.util.Map<String, Object> toConditionMap() {
        java.util.Map<String, Object> map = new java.util.HashMap<>();
        map.put("username", username);
        map.put("email", email);
        map.put("startDate", startDate);
        map.put("endDate", endDate);
        return map;
    }
    
    @Override
    public String toString() {
        return "UserQueryDTO{" +
                "username='" + username + '\'' +
                ", email='" + email + '\'' +
                ", startDate=" + startDate +
                ", endDate=" + endDate +
                ", pageNum=" + pageNum +
                ", pageSize=" + pageSize +
                ", sortField='" + sortField + '\'' +
                ", sortOrder='" + sortOrder + '\'' +
                '}';
    }
}