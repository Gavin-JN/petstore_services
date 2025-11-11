package com.csu.photo_service.controller;

import com.csu.photo_service.common.CommonResponse;
import com.csu.photo_service.service.PhotoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "http://192.168.182.128:5173")
@RestController
@Validated
@RequestMapping("/api")
public class PhotoController {

    @Autowired
    PhotoService photoService;

    @GetMapping("/photo")
    public CommonResponse<Object> photo(@RequestParam("id") String id) {
        return photoService.getPhotoById(id);
    }
}
