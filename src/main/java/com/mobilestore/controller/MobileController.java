package com.mobilestore.controller;

import com.mobilestore.entity.Mobile;
import com.mobilestore.service.MobileService;
import com.mobilestore.service.S3Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/mobile")
public class MobileController {

    @Autowired
    private MobileService mobileService;

    @Autowired
    private S3Service s3Service;

    // CREATE
    @PostMapping("/add")
    public Mobile addMobile(@RequestBody Mobile mobile) {
        return mobileService.addMobile(mobile);
    }

    // GET BY ID
    @GetMapping("/{id}")
    public Mobile getMobileById(@PathVariable Long id) {
        return mobileService.getMobileById(id);
    }

    // GET ALL
    @GetMapping("/all")
    public List<Mobile> getAllMobiles() {
        return mobileService.getAllMobiles();
    }

    // PAGINATION
    @GetMapping("/page")
    public Page<Mobile> getMobilesPage(
            @RequestParam int page,
            @RequestParam int size,
            @RequestParam String sortBy) {
        return mobileService.getMobilesPage(page, size, sortBy);
    }

    // UPDATE
    @PutMapping("/update/{id}")
    public Mobile updateMobile(@PathVariable Long id, @RequestBody Mobile mobile) {
        return mobileService.updateMobile(id, mobile);
    }

    // DELETE
    @DeleteMapping("/delete/{id}")
    public String deleteMobile(@PathVariable Long id) {
        mobileService.deleteMobile(id);
        return "Mobile deleted successfully";
    }

    // -------------------------
    // IMAGE UPLOAD TO S3
    // -------------------------
    @PostMapping("/upload-image")
    public ResponseEntity<String> uploadImage(@RequestParam("file") MultipartFile file) throws IOException {
        String url = s3Service.uploadFile(file);
        return ResponseEntity.ok(url);
    }

}
