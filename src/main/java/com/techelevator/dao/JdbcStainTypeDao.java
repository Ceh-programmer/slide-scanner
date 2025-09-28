package com.techelevator.dao;

import com.techelevator.model.StainType;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;

import javax.sql.DataSource;
import java.util.ArrayList;
import java.util.List;

public class JdbcStainTypeDao implements StainTypeDao {
    private final JdbcTemplate jdbcTemplate;

    public JdbcStainTypeDao(DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
    }

    @Override
    public List<StainType> getAllStainTypes() {
        List<StainType> stains = new ArrayList<>();
        String sql = "SELECT stain_type_id, name, description, cost FROM stain_type ORDER BY name;";
        SqlRowSet results = jdbcTemplate.queryForRowSet(sql);
        while (results.next()) {
            stains.add(mapRowToStainType(results));
        }
        return stains;
    }

    @Override
    public StainType getStainTypeById(int stainTypeId) {
        String sql = "Select stain_type_id, name, description, cost FROM stain_type WHERE stain_type_id = ?;";
        SqlRowSet results = jdbcTemplate.queryForRowSet(sql, stainTypeId);
        if (results.next()) {
            return mapRowToStainType(results);
        }
        return null;
    }
    private StainType mapRowToStainType(SqlRowSet row) {
        StainType stain = new StainType();
        stain.setStainTypeId(row.getInt("stain_type_id"));
        stain.setName(row.getString("name"));
        stain.setDescription(row.getString("description"));
        stain.setCost(row.getBigDecimal("cost"));
        return stain;
    }
}
