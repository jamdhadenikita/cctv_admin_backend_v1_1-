package com.cctv.dto.response;

public class LastVisitResponse {
    private boolean hasPreviousVisit;
    private String date;   // ISO yyyy-MM-dd
    private String time;   // HH:mm, from createdAt
    private boolean sameDayConflict;

    public boolean isHasPreviousVisit() { return hasPreviousVisit; }
    public void setHasPreviousVisit(boolean hasPreviousVisit) { this.hasPreviousVisit = hasPreviousVisit; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getTime() { return time; }
    public void setTime(String time) { this.time = time; }

    public boolean isSameDayConflict() { return sameDayConflict; }
    public void setSameDayConflict(boolean sameDayConflict) { this.sameDayConflict = sameDayConflict; }
}