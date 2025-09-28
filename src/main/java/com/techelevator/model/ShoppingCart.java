package com.techelevator.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {
    public static class Slide {
        private List<StainType> stains = new ArrayList<>();

        public Slide(List<StainType> stains) {
            this.stains = stains;
        }

        public Slide() {
            this.stains = new ArrayList<>();
        }

        public List<StainType> getStains() {
            return stains;
        }

        public BigDecimal getCost() {
            BigDecimal total = new BigDecimal("0");
            for (StainType stain : stains) {
                total = total.add(stain.getCost());
            }
            return total;
        }
        @Override
        public String toString() {
            return "Slide with stains: " + stains.toString() + ", Cost: " + getCost();
        }
    }

    private List<Slide> slides = new ArrayList<>();

    public void addSlide(List<StainType> stainsForSlide) {
        slides.add(new Slide(stainsForSlide));
    }

    public List<Slide> getSlides() {
        return slides;
    }

    public BigDecimal getTotalCost() {
        BigDecimal total = new BigDecimal("0");
        for (Slide slide : slides) {
            total = total.add(slide.getCost());
        }
        return total;
    }
}
