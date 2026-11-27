package com.yjq.programmer.controller.app;

import com.yjq.programmer.dto.AlbumCategoryDTO;
import com.yjq.programmer.dto.ResponseDTO;
import com.yjq.programmer.service.IAlbumCategoryService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;


@RestController("AppAlbumCategoryController")
@RequestMapping("/app/album/category")
public class AlbumCategoryController {

    @Resource
    private IAlbumCategoryService albumCategoryService;

    /**
     * 小程序获取全部专辑分类数据
     * @return
     */
    @PostMapping("/all")
    public ResponseDTO<List<AlbumCategoryDTO>> appGetAllAlbumCategory(){
        return albumCategoryService.getAllAlbumCategory();
    }
}
