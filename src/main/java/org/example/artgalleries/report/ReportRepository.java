package org.example.artgalleries.report;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ReportRepository {

    private final JdbcTemplate jdbcTemplate;

    public ReportRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<ArtistDirectoryRow> getArtistDirectory() {
        return jdbcTemplate.query("""
                SELECT artistID, artistFirstName, artistLastName, artistEmail, biographyNote
                FROM Artist
                ORDER BY artistID
                """,
                (rs, rowNum) -> new ArtistDirectoryRow(
                        rs.getInt("artistID"),
                        rs.getString("artistFirstName"),
                        rs.getString("artistLastName"),
                        rs.getString("artistEmail"),
                        rs.getString("biographyNote")
                )
        );
    }

    public List<ExhibitionScheduleRow> getExhibitionSchedule() {
        return jdbcTemplate.query("""
                SELECT exhibitionID, exhibitionTitle, startDate, endDate, durationDays,
                       curatorID, exhibitionTheme, totalAssignedArtworks
                FROM Exhibition
                ORDER BY startDate, exhibitionID
                """,
                (rs, rowNum) -> new ExhibitionScheduleRow(
                        rs.getInt("exhibitionID"),
                        rs.getString("exhibitionTitle"),
                        rs.getDate("startDate").toLocalDate(),
                        rs.getDate("endDate").toLocalDate(),
                        rs.getInt("durationDays"),
                        rs.getInt("curatorID"),
                        rs.getString("exhibitionTheme"),
                        rs.getObject("totalAssignedArtworks", Integer.class)
                )
        );
    }

    public List<ArtistStyleReportRow> getArtistStylesReport() {
        return jdbcTemplate.query("""
                SELECT artistID, styleName
                FROM ArtistStyle
                ORDER BY artistID, styleName
                """,
                (rs, rowNum) -> new ArtistStyleReportRow(
                        rs.getInt("artistID"),
                        rs.getString("styleName")
                )
        );
    }

    public List<CuratorSummaryRow> getCuratorSummary() {
        return jdbcTemplate.query("""
                SELECT curatorID,
                       COUNT(*) AS exhibitionCount,
                       COALESCE(SUM(totalAssignedArtworks), 0) AS totalArtworks
                FROM Exhibition
                GROUP BY curatorID
                ORDER BY curatorID
                """,
                (rs, rowNum) -> new CuratorSummaryRow(
                        rs.getInt("curatorID"),
                        rs.getInt("exhibitionCount"),
                        rs.getInt("totalArtworks")
                )
        );
    }
}