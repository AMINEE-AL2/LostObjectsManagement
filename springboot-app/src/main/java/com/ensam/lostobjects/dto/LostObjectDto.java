package com.ensam.lostobjects.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LostObjectDto {
    private Long id;
    private String description;
    private String location;
    private LocalDate foundDate;
    private String type;         // String instead of Enum
    private String imagePath;

    // Instead of entire Student object, just the important info
    private String foundByName;  // Student's full name
    private String foundByEmail; // For contact
    private Long foundById;      // For permission checks
}