package com.techelevator.model;

public class SlideStain {
    private int slideId;
    private int stainTypeId;

    public SlideStain() {}

    public SlideStain(int slideId, int stainTypeId) {
        this.slideId = slideId;
        this.stainTypeId = stainTypeId;
    }

    public int getSlideId() {
        return slideId;
    }
    public void setSlideId(int slideId) {
        this.slideId = slideId;
    }
    public int getStainTypeId() {
        return stainTypeId;
    }
    public void setStainTypeId() {
        this.stainTypeId = stainTypeId;
    }

    @Override
    public String toString() {
        return "SlideStain{" +
                "slideId=" + slideId +
                ", stainTypeID=" + stainTypeId +
                '}';
    }
}
