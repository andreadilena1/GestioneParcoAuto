package com.stage.myProject.repository;

import com.stage.myProject.entity.Auto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public class AutoRepositoryImpl implements AutoRepository {


    private JdbcTemplate jdbcTemplate;

    @Autowired
    public AutoRepositoryImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public Auto addAuto(Auto auto) {
        String sql = "INSERT INTO auto (targa, marca, modello, data_immatricolazione, data_inserimento) VALUES (?, ?, ?, ?, ?)";
        jdbcTemplate.update(sql,
                auto.getTarga(),
                auto.getMarca(),
                auto.getModello(),
                auto.getDataImmatricolazione(),
                auto.getDataInserimento());
        return auto;
    }

    @Override
    public Auto findById(long id) {
        String sql = "SELECT idAuto, " +
                " targa," +
                " marca, " +
                " modello, " +
                " data_immatricolazione AS dataImmatricolazione, " +
                " data_inserimento AS dataInserimento  FROM auto WHERE idAuto = ?";
        try{
            return jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(Auto.class), id);
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    @Override
    public List<Auto> getAllAuto() {
        String sql = "SELECT idAuto, " +
                " targa," +
                " marca, " +
                " modello, " +
                " data_immatricolazione AS dataImmatricolazione, " +
                " data_inserimento AS dataInserimento  FROM auto";

        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Auto.class));
    }

    @Override
    public Auto updateAuto(long id, Auto auto) {

        String sql = "UPDATE auto SET targa = ?, marca = ?, modello = ?, data_immatricolazione = ? WHERE idAuto = ?";
        jdbcTemplate.update( sql, auto.getTarga(), auto.getMarca(), auto.getModello(), auto.getDataImmatricolazione(), id);

        return findById(id);
    }

    @Override
    public void deleteAuto(long id) {
        String sql = "DELETE FROM auto WHERE idAuto = ?";
        jdbcTemplate.update(sql, id);
    }
}
