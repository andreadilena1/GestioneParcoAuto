package com.stage.myProject.service;

import com.stage.myProject.entity.Auto;
import com.stage.myProject.repository.AutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;


@Service
@Transactional
public class AutoServiceImpl implements AutoService {

    //private long id = 1;

    private final AutoRepository autoRepository;
    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public AutoServiceImpl(AutoRepository autoRepository, JdbcTemplate jdbcTemplate) {
        this.autoRepository = autoRepository;
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public Auto addAuto(Auto auto) {

        auto.setDataInserimento(LocalDate.now());

        autoRepository.addAuto(auto);

        // Recupera l'ultimo ID generato (idAuto nel tuo schema SQL)
        Long nuovoId = jdbcTemplate.queryForObject("SELECT MAX(idAuto) FROM auto", Long.class);

        // Restituisci l'auto completa rileggendola dal DB
        return autoRepository.findById(nuovoId);
    }

    @Override
    public Auto getAutoById(long id) {
        return autoRepository.findById(id);
    }

    @Override
    public List<Auto> readAllAuto() {
        return autoRepository.getAllAuto();
    }

    @Override
    public Auto updateAuto(long id, Auto auto) {
        Auto autoPresente = autoRepository.findById(id);
        if (autoPresente == null) {
            System.out.println("Auto con id "+ id + " non trovato");
        } else {
            autoPresente.setTarga(auto.getTarga());
            autoPresente.setMarca(auto.getMarca());
            autoPresente.setModello(auto.getModello());
            autoPresente.setDataImmatricolazione(auto.getDataImmatricolazione());
            // NON modifico la dataInserimento
        }
        autoRepository.updateAuto(id, autoPresente);
        return autoPresente;
    }

    @Override
    public void deleteAuto(long id) {

        autoRepository.deleteAuto(id);
    }
}
