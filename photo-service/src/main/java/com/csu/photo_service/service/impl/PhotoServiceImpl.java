package com.csu.photo_service.service.impl;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.csu.photo_service.common.CommonResponse;
import com.csu.photo_service.entity.Photo;
import com.csu.photo_service.persistence.PhotoMapper;
import com.csu.photo_service.service.PhotoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Base64;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@Service("photoService")
public class PhotoServiceImpl implements PhotoService {

    @Autowired
    private PhotoMapper photoMapper;

    @Override
    public CommonResponse<Object> getPhotoById(String id) {

        QueryWrapper<Photo> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("id", id);
        Photo photo = photoMapper.selectOne(queryWrapper);
        if (Objects.isNull(photo)) {
            return CommonResponse.createForError("no found");
        }
        // Base64 编码图片数据
        String base64Data = Base64.getEncoder().encodeToString(photo.getData());

        // 构造返回数据
        Map<String, Object> responseData = new HashMap<>();
        responseData.put("contentType", photo.getContentType());
        responseData.put("data", "data:" + photo.getContentType() + ";base64," + base64Data);


        // 前端这样处理 ： document.getElementById('image').src = data.data.data;
        return CommonResponse.createForSuccess(responseData);

    }
}
