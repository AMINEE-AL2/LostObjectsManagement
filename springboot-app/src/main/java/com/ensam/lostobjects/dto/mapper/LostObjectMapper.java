package com.ensam.lostobjects.dto.mapper;

import com.ensam.lostobjects.dao.entities.LostObject;
import com.ensam.lostobjects.dto.LostObjectDto;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

@Component
public class LostObjectMapper {

    /**
     * Convert LostObject Entity to LostObjectDto (for responses)
     */
    public LostObjectDto toDto(LostObject lostObject) {
        if (lostObject == null) {
            return null;
        }

        LostObjectDto dto = new LostObjectDto();

        // Copy common properties (id, description, location, foundDate, imagePath)
        BeanUtils.copyProperties(lostObject, dto);

        // Convert enum to string
        dto.setType(lostObject.getType() != null ? lostObject.getType().name() : null);

        // Flatten the Student relationship - only include necessary info
        if (lostObject.getFoundBy() != null) {
            dto.setFoundById(lostObject.getFoundBy().getId());
            dto.setFoundByName(lostObject.getFoundBy().getFullName());
            dto.setFoundByEmail(lostObject.getFoundBy().getEmail());
        }

        return dto;
    }

    /**
     * Convert LostObjectDto to LostObject Entity (for requests)
     */
    public LostObject toEntity(LostObjectDto dto) {
        if (dto == null) {
            return null;
        }

        LostObject lostObject = new LostObject();

        // Copy common properties (id, description, location, foundDate, imagePath)
        BeanUtils.copyProperties(dto, lostObject, "type", "foundById", "foundByName", "foundByEmail");

        // Convert string to enum
        if (dto.getType() != null) {
            lostObject.setType(LostObject.ObjectType.valueOf(dto.getType()));
        }

        // Note: foundBy Student must be set separately in the service layer

        return lostObject;
    }
}