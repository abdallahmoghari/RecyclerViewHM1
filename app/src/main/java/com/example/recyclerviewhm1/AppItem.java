package com.example.recyclerviewhm1;

public class AppItem {

    private final int rank;
    private final int iconImage;
    private final String title;
    private final String category;
    private final String rating;
    private final String size;
    private final String event;
    private final String endText;

    public AppItem(
            int rank,
            int iconImage,
            String title,
            String category,
            String rating,
            String size,
            String event,
            String endText
    ) {
        this.rank = rank;
        this.iconImage = iconImage;
        this.title = title;
        this.category = category;
        this.rating = rating;
        this.size = size;
        this.event = event;
        this.endText = endText;
    }

    public int getRank() {
        return rank;
    }

    public int getIconImage() {
        return iconImage;
    }

    public String getTitle() {
        return title;
    }

    public String getCategory() {
        return category;
    }

    public String getRating() {
        return rating;
    }

    public String getSize() {
        return size;
    }

    public String getEvent() {
        return event;
    }

    public String getEndText() {
        return endText;
    }
}