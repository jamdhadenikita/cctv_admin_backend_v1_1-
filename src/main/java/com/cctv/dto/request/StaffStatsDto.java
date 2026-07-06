package com.cctv.dto.request;

public class StaffStatsDto {

    private long totalStaff;
    private long active;
    private long inactive;
    private long engineers;

    public StaffStatsDto() {}

    public StaffStatsDto(long totalStaff, long active, long inactive, long engineers) {
        this.totalStaff = totalStaff;
        this.active = active;
        this.inactive = inactive;
        this.engineers = engineers;
    }

    // Getters and Setters
    public long getTotalStaff() { return totalStaff; }
    public void setTotalStaff(long totalStaff) { this.totalStaff = totalStaff; }

    public long getActive() { return active; }
    public void setActive(long active) { this.active = active; }

    public long getInactive() { return inactive; }
    public void setInactive(long inactive) { this.inactive = inactive; }

    public long getEngineers() { return engineers; }
    public void setEngineers(long engineers) { this.engineers = engineers; }
}