package org.example.artgalleries.report;

public class CuratorSummaryRow {
    private final Integer curatorID;
    private final Integer exhibitionCount;
    private final Integer totalArtworks;

    public CuratorSummaryRow(Integer curatorID, Integer exhibitionCount, Integer totalArtworks) {
        this.curatorID = curatorID;
        this.exhibitionCount = exhibitionCount;
        this.totalArtworks = totalArtworks;
    }

    public Integer getCuratorID() { return curatorID; }
    public Integer getExhibitionCount() { return exhibitionCount; }
    public Integer getTotalArtworks() { return totalArtworks; }
}