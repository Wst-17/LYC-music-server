package com.yjq.programmer.controller.app;

import com.yjq.programmer.dto.MusicDTO;
import com.yjq.programmer.dto.RecentListenDTO;
import com.yjq.programmer.dto.ResponseDTO;
import com.yjq.programmer.service.IRecentListenService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

@RestController("AppRecentListenController")
@RequestMapping("/app/recent/listen")
public class RecentListenController {

    @Resource
    private IRecentListenService recentListenService;


    /**
     * 小程序增加最近播放音乐数据
     * @param recentListenDTO
     * @return
     */
    @PostMapping("/add")
    public ResponseDTO<Boolean> appAddRecentListenMusic(@RequestBody RecentListenDTO recentListenDTO){
        return recentListenService.addRecentListenMusic(recentListenDTO);
    }

    /**
     * 小程序获取10条最近播放音乐数据
     * @param recentListenDTO
     * @return
     */
    @PostMapping("/getTenMusic")
    public ResponseDTO<List<MusicDTO>> appGetRecentListenTenMusic(@RequestBody RecentListenDTO recentListenDTO){
        return recentListenService.getRecentListenTenMusic(recentListenDTO);
    }
}
