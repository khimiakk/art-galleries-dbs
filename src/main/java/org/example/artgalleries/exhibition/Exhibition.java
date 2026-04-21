package org.example.artgalleries.exhibition;

import java.time.LocalDate;

public class Exhibition {
    private Integer exhibitionID;
    private String exhibitionTitle;
    private LocalDate startDate;
    private LocalDate endDate;
    private Integer durationDays;
    private Integer curatorID;
    private String exhibitionTheme;
    private Integer totalAssignedArtworks;

    public Exhibition() {
    }

    public Exhibition(Integer exhibitionID, String exhibitionTitle, LocalDate startDate, LocalDate endDate,
                      Integer durationDays, Integer curatorID, String exhibitionTheme, Integer totalAssignedArtworks) {
        this.exhibitionID = exhibitionID;
        this.exhibitionTitle = exhibitionTitle;
        this.startDate = startDate;
        this.endDate = endDate;
        this.durationDays = durationDays;
        this.curatorID = curatorID;
        this.exhibitionTheme = exhibitionTheme;
        this.totalAssignedArtworks = totalAssignedArtworks;
    }

    public Integer getExhibitionID() {
        return exhibitionID;
    }

    public void setExhibitionID(Integer exhibitionID) {
        this.exhibitionID = exhibitionID;
    }

    public String getExhibitionTitle() {
        return exhibitionTitle;
    }

    public void setExhibitionTitle(String exhibitionTitle) {
        this.exhibitionTitle = exhibitionTitle;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public Integer getDurationDays() {
        return durationDays;
    }

    public void setDurationDays(Integer durationDays) {
        this.durationDays = durationDays;
    }

    public Integer getCuratorID() {
        return curatorID;
    }

    public void setCuratorID(Integer curatorID) {
        this.curatorID = curatorID;
    }

    public String getExhibitionTheme() {
        return exhibitionTheme;
    }

    public void setExhibitionTheme(String exhibitionTheme) {
        this.exhibitionTheme = exhibitionTheme;
    }

    public Integer getTotalAssignedArtworks() {
        return totalAssignedArtworks;
    }

    public void setTotalAssignedArtworks(Integer totalAssignedArtworks) {
        this.totalAssignedArtworks = totalAssignedArtworks;
    }
}