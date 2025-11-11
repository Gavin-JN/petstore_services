package com.csu.photo_service.service;


import com.csu.photo_service.common.CommonResponse;

public interface PhotoService {

    public CommonResponse<Object> getPhotoById(String id);

}
