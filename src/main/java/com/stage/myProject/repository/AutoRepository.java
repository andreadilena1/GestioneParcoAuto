package com.stage.myProject.repository;

import com.stage.myProject.entity.Auto;


import java.util.List;

public interface AutoRepository {
    Auto addAuto(Auto auto);
    Auto findById(long id);
    List<Auto> getAllAuto();
    Auto updateAuto(long id,Auto auto);
    void deleteAuto(long id);
}
