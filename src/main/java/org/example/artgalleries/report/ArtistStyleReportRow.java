package org.example.artgalleries.report;

public class ArtistStyleReportRow {
    private final Integer artistID;
    private final String styleName;

    public ArtistStyleReportRow(Integer artistID, String styleName) {
        this.artistID = artistID;
        this.styleName = styleName;
    }

    public Integer getArtistID() { return artistID; }
    public String getStyleName() { return styleName; }
}