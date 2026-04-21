package org.example.artgalleries.exhibition;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ExhibitionRepository {

    private final JdbcTemplate jdbcTemplate;

    public ExhibitionRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Exhibition> findAll() {
        return jdbcTemplate.query("""
                SELECT exhibitionID, exhibitionTitle, startDate, endDate, durationDays,
                       curatorID, exhibitionTheme, totalAssignedArtworks
                FROM Exhibition
                ORDER BY exhibitionID
                """,
                (rs, rowNum) -> new Exhibition(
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

    public Exhibition findById(Integer id) {
        return jdbcTemplate.queryForObject("""
                SELECT exhibitionID, exhibitionTitle, startDate, endDate, durationDays,
                       curatorID, exhibitionTheme, totalAssignedArtworks
                FROM Exhibition
                WHERE exhibitionID = ?
                """,
                (rs, rowNum) -> new Exhibition(
                        rs.getInt("exhibitionID"),
                        rs.getString("exhibitionTitle"),
                        rs.getDate("startDate").toLocalDate(),
                        rs.getDate("endDate").toLocalDate(),
                        rs.getInt("durationDays"),
                        rs.getInt("curatorID"),
                        rs.getString("exhibitionTheme"),
                        rs.getObject("totalAssignedArtworks", Integer.class)
                ),
                id
        );
    }

    public void update(Exhibition exhibition) {
        jdbcTemplate.update("""
                UPDATE Exhibition
                SET exhibitionTitle = ?, startDate = ?, endDate = ?, durationDays = ?,
                    curatorID = ?, exhibitionTheme = ?, totalAssignedArtworks = ?
                WHERE exhibitionID = ?
                """,
                exhibition.getExhibitionTitle(),
                exhibition.getStartDate(),
                exhibition.getEndDate(),
                exhibition.getDurationDays(),
                exhibition.getCuratorID(),
                exhibition.getExhibitionTheme(),
                exhibition.getTotalAssignedArtworks(),
                exhibition.getExhibitionID()
        );
    }

    public void save(Exhibition exhibition) {
        jdbcTemplate.update("""
            INSERT INTO Exhibition (
                exhibitionID, exhibitionTitle, startDate, endDate, durationDays,
                curatorID, exhibitionTheme, totalAssignedArtworks
            )
            VALUES (?, ?, ?, ?, ?, ?, ?, ?)
            """,
                exhibition.getExhibitionID(),
                exhibition.getExhibitionTitle(),
                exhibition.getStartDate(),
                exhibition.getEndDate(),
                exhibition.getDurationDays(),
                exhibition.getCuratorID(),
                exhibition.getExhibitionTheme(),
                exhibition.getTotalAssignedArtworks()
        );
    }

    public void deleteById(Integer id) {
        jdbcTemplate.update("""
            DELETE FROM Exhibition
            WHERE exhibitionID = ?
            """,
                id
        );
    }
}