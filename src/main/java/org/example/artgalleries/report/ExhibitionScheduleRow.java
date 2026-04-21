package org.example.artgalleries.report;

import java.time.LocalDate;

public class ExhibitionScheduleRow {
    private final Integer exhibitionID;
    private final String exhibitionTitle;
    private final LocalDate startDate;
    private final LocalDate endDate;
    private final Integer durationDays;
    private final Integer curatorID;
    private final String exhibitionTheme;
    private final Integer totalAssignedArtworks;

    public ExhibitionScheduleRow(Integer exhibitionID, String exhibitionTitle, LocalDate startDate,
                                 LocalDate endDate, Integer durationDays, Integer curatorID,
                                 String exhibitionTheme, Integer totalAssignedArtworks) {
        this.exhibitionID = exhibitionID;
        this.exhibitionTitle = exhibitionTitle;
        this.startDate = startDate;
        this.endDate = endDate;
        this.durationDays = durationDays;
        this.curatorID = curatorID;
        this.exhibitionTheme = exhibitionTheme;
        this.totalAssignedArtworks = totalAssignedArtworks;
    }

    public Integer getExhibitionID() { return exhibitionID; }
    public String getExhibitionTitle() { return exhibitionTitle; }
    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate() { return endDate; }
    public Integer getDurationDays() { return durationDays; }
    public Integer getCuratorID() { return curatorID; }
    public String getExhibitionTheme() { return exhibitionTheme; }
    public Integer getTotalAssignedArtworks() { return totalAssignedArtworks; }
}