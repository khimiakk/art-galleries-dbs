package org.example.artgalleries.report;

public class ArtistDirectoryRow {
    private final Integer artistID;
    private final String artistFirstName;
    private final String artistLastName;
    private final String artistEmail;
    private final String biographyNote;

    public ArtistDirectoryRow(Integer artistID, String artistFirstName, String artistLastName,
                              String artistEmail, String biographyNote) {
        this.artistID = artistID;
        this.artistFirstName = artistFirstName;
        this.artistLastName = artistLastName;
        this.artistEmail = artistEmail;
        this.biographyNote = biographyNote;
    }

    public Integer getArtistID() { return artistID; }
    public String getArtistFirstName() { return artistFirstName; }
    public String getArtistLastName() { return artistLastName; }
    public String getArtistEmail() { return artistEmail; }
    public String getBiographyNote() { return biographyNote; }
}