package com.mobilestore.mapper;

import com.mobilestore.dto.MobileDto;
import com.mobilestore.entity.Mobile;

public class MobileMapper {

    public static MobileDto toDTO(Mobile m) {
        MobileDto dto = new MobileDto();
        dto.setId(m.getId());
        dto.setBrand(m.getBrand());
        dto.setModel(m.getModel());
        dto.setPrice(m.getPrice());
        dto.setStock(m.getStock());
        return dto;
    }

    public static Mobile toEntity(MobileDto dto) {
        Mobile m = new Mobile();
        m.setId(dto.getId());
        m.setBrand(dto.getBrand());
        m.setModel(dto.getModel());
        m.setPrice(dto.getPrice());
        m.setStock(dto.getStock());
        return m;
    }
}
