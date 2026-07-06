package com.cctv.dto.request;

public class CompanyStatsDto {

    private long totalCompanies;
    private long totalCameras;
    private long amcActive;
    private long amcExpired;
    private long warrantyExpiringSoon;

    public CompanyStatsDto() {
    }

    public CompanyStatsDto(long totalCompanies, long totalCameras, long amcActive,
                           long amcExpired, long warrantyExpiringSoon) {
        this.totalCompanies = totalCompanies;
        this.totalCameras = totalCameras;
        this.amcActive = amcActive;
        this.amcExpired = amcExpired;
        this.warrantyExpiringSoon = warrantyExpiringSoon;
    }

    public long getTotalCompanies() {
        return totalCompanies;
    }

    public void setTotalCompanies(long totalCompanies) {
        this.totalCompanies = totalCompanies;
    }

    public long getTotalCameras() {
        return totalCameras;
    }

    public void setTotalCameras(long totalCameras) {
        this.totalCameras = totalCameras;
    }

    public long getAmcActive() {
        return amcActive;
    }

    public void setAmcActive(long amcActive) {
        this.amcActive = amcActive;
    }

    public long getAmcExpired() {
        return amcExpired;
    }

    public void setAmcExpired(long amcExpired) {
        this.amcExpired = amcExpired;
    }

    public long getWarrantyExpiringSoon() {
        return warrantyExpiringSoon;
    }

    public void setWarrantyExpiringSoon(long warrantyExpiringSoon) {
        this.warrantyExpiringSoon = warrantyExpiringSoon;
    }
}