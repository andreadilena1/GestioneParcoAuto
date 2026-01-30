package com.stage.myProject.service;

import com.stage.myProject.entity.Auto;

import java.util.List;

public interface AutoService {
    Auto addAuto(Auto auto);
    Auto getAutoById(long id);
    List<Auto> readAllAuto();
    Auto updateAuto(long id, Auto auto);
    void deleteAuto(long auto);
}
