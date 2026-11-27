package com.yjq.programmer.service;

import com.yjq.programmer.dto.MusicDTO;
import com.yjq.programmer.dto.RecentListenDTO;
import com.yjq.programmer.dto.ResponseDTO;

import java.util.List;

public interface IRecentListenService {

    // 增加最近播放音乐数据
    ResponseDTO<Boolean> addRecentListenMusic(RecentListenDTO recentListenDTO);

    // 获取最近10条音乐播放数据
    ResponseDTO<List<MusicDTO>> getRecentListenTenMusic(RecentListenDTO recentListenDTO);
}
