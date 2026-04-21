package org.example.artgalleries.artiststyle;

public class ArtistStyle {
    private Integer artistID;
    private String styleName;

    public ArtistStyle() {
    }

    public ArtistStyle(Integer artistID, String styleName) {
        this.artistID = artistID;
        this.styleName = styleName;
    }

    public Integer getArtistID() {
        return artistID;
    }

    public void setArtistID(Integer artistID) {
        this.artistID = artistID;
    }

    public String getStyleName() {
        return styleName;
    }

    public void setStyleName(String styleName) {
        this.styleName = styleName;
    }
}