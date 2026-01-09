package com.ensam.lostobjects.dao.repositories;

import com.ensam.lostobjects.dao.entities.LostObject;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface LostObjectRepository extends JpaRepository<LostObject, Long> {
    List<LostObject> findAllByOrderByFoundDateDesc();
}