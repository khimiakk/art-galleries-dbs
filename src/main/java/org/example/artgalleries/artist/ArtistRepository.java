package org.example.artgalleries.artist;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ArtistRepository {

    private final JdbcTemplate jdbcTemplate;

    public ArtistRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Artist> findAll() {
        return jdbcTemplate.query("""
                SELECT artistID, artistFirstName, artistLastName, artistEmail, biographyNote
                FROM Artist
                ORDER BY artistID
                """,
                (rs, rowNum) -> new Artist(
                        rs.getInt("artistID"),
                        rs.getString("artistFirstName"),
                        rs.getString("artistLastName"),
                        rs.getString("artistEmail"),
                        rs.getString("biographyNote")
                )
        );
    }

    public void save(Artist artist) {
        jdbcTemplate.update("""
                INSERT INTO Artist (artistID, artistFirstName, artistLastName, artistEmail, biographyNote)
                VALUES (?, ?, ?, ?, ?)
                """,
                artist.getArtistID(),
                artist.getArtistFirstName(),
                artist.getArtistLastName(),
                artist.getArtistEmail(),
                artist.getBiographyNote()
        );
    }

    public void deleteById(Integer artistID) {
        jdbcTemplate.update("""
            DELETE FROM Artist
            WHERE artistID = ?
            """, artistID);
    }

    public Artist findById(Integer artistID) {
        return jdbcTemplate.queryForObject("""
            SELECT artistID, artistFirstName, artistLastName, artistEmail, biographyNote
            FROM Artist
            WHERE artistID = ?
            """,
                (rs, rowNum) -> new Artist(
                        rs.getInt("artistID"),
                        rs.getString("artistFirstName"),
                        rs.getString("artistLastName"),
                        rs.getString("artistEmail"),
                        rs.getString("biographyNote")
                ),
                artistID
        );
    }

    public void update(Artist artist) {
        jdbcTemplate.update("""
            UPDATE Artist
            SET artistFirstName = ?, artistLastName = ?, artistEmail = ?, biographyNote = ?
            WHERE artistID = ?
            """,
                artist.getArtistFirstName(),
                artist.getArtistLastName(),
                artist.getArtistEmail(),
                artist.getBiographyNote(),
                artist.getArtistID()
        );
    }
}