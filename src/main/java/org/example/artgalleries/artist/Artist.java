package org.example.artgalleries.artist;

public class Artist {
    private Integer artistID;
    private String artistFirstName;
    private String artistLastName;
    private String artistEmail;
    private String biographyNote;

    public Artist() {
    }

    public Artist(Integer artistID, String artistFirstName, String artistLastName, String artistEmail, String biographyNote) {
        this.artistID = artistID;
        this.artistFirstName = artistFirstName;
        this.artistLastName = artistLastName;
        this.artistEmail = artistEmail;
        this.biographyNote = biographyNote;
    }

    public Integer getArtistID() {
        return artistID;
    }

    public void setArtistID(Integer artistID) {
        this.artistID = artistID;
    }

    public String getArtistFirstName() {
        return artistFirstName;
    }

    public void setArtistFirstName(String artistFirstName) {
        this.artistFirstName = artistFirstName;
    }

    public String getArtistLastName() {
        return artistLastName;
    }

    public void setArtistLastName(String artistLastName) {
        this.artistLastName = artistLastName;
    }

    public String getArtistEmail() {
        return artistEmail;
    }

    public void setArtistEmail(String artistEmail) {
        this.artistEmail = artistEmail;
    }

    public String getBiographyNote() {
        return biographyNote;
    }

    public void setBiographyNote(String biographyNote) {
        this.biographyNote = biographyNote;
    }
}