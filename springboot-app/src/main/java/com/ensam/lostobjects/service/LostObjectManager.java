package com.ensam.lostobjects.service;

import com.ensam.lostobjects.dao.entities.LostObject;
import com.ensam.lostobjects.dao.repositories.LostObjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class LostObjectManager implements LostObjectService {

    @Autowired
    private LostObjectRepository lostObjectRepository;

    @Override
    public LostObject addLostObject(LostObject lostObject) {
        return lostObjectRepository.save(lostObject);
    }

    @Override
    public LostObject updateLostObject(LostObject lostObject) {
        return lostObjectRepository.save(lostObject);
    }

    @Override
    public void deleteLostObject(Long id) {
        lostObjectRepository.deleteById(id);
    }

    @Override
    public Optional<LostObject> getLostObjectById(Long id) {
        return lostObjectRepository.findById(id);
    }

    @Override
    public List<LostObject> getAllLostObjects() {
        return lostObjectRepository.findAllByOrderByFoundDateDesc();
    }

    @Override
    public Page<LostObject> getAllLostObjects(int page, int size) {
        // Sort by foundDate descending (most recent first)
        return lostObjectRepository.findAll(
                PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "foundDate"))
        );
    }
}