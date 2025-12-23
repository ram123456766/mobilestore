package com.mobilestore.service.impl;

import com.mobilestore.entity.Mobile;
import com.mobilestore.repository.MobileRepository;
import com.mobilestore.service.MobileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class MobileServiceImpl implements MobileService {

    private static final Logger log = LoggerFactory.getLogger(MobileServiceImpl.class);

    @Autowired
    private MobileRepository mobileRepository;

    @Override
    public Mobile addMobile(Mobile mobile) {
        log.info("Adding new mobile: brand={}, model={}, price={}, stock={}",
                mobile.getBrand(), mobile.getModel(), mobile.getPrice(), mobile.getStock());

        return mobileRepository.save(mobile);
    }

    @Override
    public List<Mobile> getAllMobiles() {
        log.info("Fetching all mobiles");
        return mobileRepository.findAll();
    }

    @Override
    public Mobile getMobileById(Long id) {
        log.info("Fetching mobile with ID {}", id);

        return mobileRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Mobile not found with ID {}", id);
                    return new RuntimeException("Mobile not found");
                });
    }

    @Override
    public Mobile updateMobile(Long id, Mobile updatedMobile) {
        log.info("Updating mobile ID {}", id);

        Mobile mobile = mobileRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Cannot update — Mobile not found with ID {}", id);
                    return new RuntimeException("Mobile not found");
                });

        log.debug("Old Mobile Data: {}", mobile);
        log.debug("New Mobile Data: {}", updatedMobile);

        mobile.setBrand(updatedMobile.getBrand());
        mobile.setModel(updatedMobile.getModel());
        mobile.setPrice(updatedMobile.getPrice());
        mobile.setStock(updatedMobile.getStock());

        return mobileRepository.save(mobile);
    }

    @Override
    public void deleteMobile(Long id) {
        log.warn("Deleting mobile ID {}", id);

        if (!mobileRepository.existsById(id)) {
            log.error("Cannot delete — Mobile not found with ID {}", id);
            throw new RuntimeException("Mobile not found");
        }

        mobileRepository.deleteById(id);

        log.info("Mobile ID {} deleted successfully", id);
    }
    @Override
    public Page<Mobile> getMobilesPage(int page, int size, String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
        return mobileRepository.findAll(pageable);
    }

}
