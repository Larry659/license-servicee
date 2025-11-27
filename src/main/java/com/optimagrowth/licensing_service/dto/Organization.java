package com.optimagrowth.licensing_service.dto;

import jakarta.persistence.Column;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class Organization {

    private String name;

    private String contactName;

    private String contactEmail;

    private String contactPhone;
}
