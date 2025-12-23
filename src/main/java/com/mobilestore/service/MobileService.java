package com.mobilestore.service;

import com.mobilestore.entity.Mobile;
import java.util.List;
import org.springframework.data.domain.Page;


public interface MobileService
{

    Mobile addMobile(Mobile mobile);

    List<Mobile> getAllMobiles();

    Mobile getMobileById(Long id);

    Mobile updateMobile(Long id, Mobile mobile);

    void deleteMobile(Long id);

    Page<Mobile> getMobilesPage(int page, int size, String sortBy);

}
