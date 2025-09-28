package com.techelevator.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class SlideOrder {
    private int slideId;
    private int userId;
    private String notes;
    private LocalDateTime dateReceived;
    private String scanStatus;
    private LocalDateTime dateScanned;
    private String resultUrl;
    private boolean isReturned;
    private List<StainType> stains;

    public int getSlideId() {
        return slideId;
    }
    public void setSlideId(int slideId) {
        this.slideId = slideId;
    }
    public int getUserId() {
        return userId;
    }
    public void setUserId(int userId) {
        this.userId = userId;
    }
    public String getNotes() {
        return notes;
    }
    public void setNotes(String notes) {
        this.notes = notes;
    }
    public LocalDateTime getDateReceived() {
        return dateReceived;
    }
    public void setDateReceived(LocalDateTime dateReceived) {
        this.dateReceived = dateReceived;
    }
    public String getScanStatus() {
        return scanStatus;
    }
    public void setScanStatus(String scanStatus) {
        this.scanStatus = scanStatus;
    }
    public LocalDateTime getDateScanned() {
        return dateScanned;
    }
    public void setDateScanned(LocalDateTime dateScanned) {
        this.dateScanned = dateScanned;
    }
    public String getResultUrl() {
        return resultUrl;
    }
    public void setResultUrl(String resultUrl) {
        this.resultUrl = resultUrl;
    }
    public boolean isReturned() {
        return isReturned;
    }
    public void setIsReturned(boolean isReturned) {
        this.isReturned = isReturned;
    }
    public List<StainType> getStains() {
        return stains;
    }
    public void setStains(List<StainType> stains) {
        this.stains = stains;
    }
}
