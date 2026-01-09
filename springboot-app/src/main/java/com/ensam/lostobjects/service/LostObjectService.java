package com.ensam.lostobjects.service;

import com.ensam.lostobjects.dao.entities.LostObject;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.Optional;

public interface LostObjectService {
    LostObject addLostObject(LostObject lostObject);
    LostObject updateLostObject(LostObject lostObject);
    void deleteLostObject(Long id);
    Optional<LostObject> getLostObjectById(Long id);
    List<LostObject> getAllLostObjects();

    Page<LostObject> getAllLostObjects(int page, int size);
}