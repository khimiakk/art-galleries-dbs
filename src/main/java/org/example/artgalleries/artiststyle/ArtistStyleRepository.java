package org.example.artgalleries.artiststyle;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ArtistStyleRepository {
    private final JdbcTemplate jdbcTemplate;

    public ArtistStyleRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<ArtistStyle> findAll() {
        return jdbcTemplate.query("""
                SELECT artistID, styleName
                FROM ArtistStyle
                ORDER BY artistID, styleName
                """,
                (rs, rowNum) -> new ArtistStyle(
                        rs.getInt("artistID"),
                        rs.getString("styleName")
                )
        );
    }

    public void delete(Integer artistID, String styleName) {
        jdbcTemplate.update("""
                DELETE FROM ArtistStyle
                WHERE artistID = ? AND styleName = ?
                """,
                artistID, styleName
        );
    }
}