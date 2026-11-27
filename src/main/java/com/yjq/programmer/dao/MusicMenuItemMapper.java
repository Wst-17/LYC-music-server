package com.yjq.programmer.dao;

import com.yjq.programmer.domain.MusicMenuItem;
import com.yjq.programmer.domain.MusicMenuItemExample;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface MusicMenuItemMapper {
    int countByExample(MusicMenuItemExample example);

    int deleteByExample(MusicMenuItemExample example);

    int deleteByPrimaryKey(String id);

    int insert(MusicMenuItem record);

    int insertSelective(MusicMenuItem record);

    List<MusicMenuItem> selectByExample(MusicMenuItemExample example);

    MusicMenuItem selectByPrimaryKey(String id);

    int updateByExampleSelective(@Param("record") MusicMenuItem record, @Param("example") MusicMenuItemExample example);

    int updateByExample(@Param("record") MusicMenuItem record, @Param("example") MusicMenuItemExample example);

    int updateByPrimaryKeySelective(MusicMenuItem record);

    int updateByPrimaryKey(MusicMenuItem record);
}
