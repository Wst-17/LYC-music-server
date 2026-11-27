package com.yjq.programmer.dao;

import com.yjq.programmer.domain.MusicMenu;
import com.yjq.programmer.domain.MusicMenuExample;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface MusicMenuMapper {
    int countByExample(MusicMenuExample example);

    int deleteByExample(MusicMenuExample example);

    int deleteByPrimaryKey(String id);

    int insert(MusicMenu record);

    int insertSelective(MusicMenu record);

    List<MusicMenu> selectByExample(MusicMenuExample example);

    MusicMenu selectByPrimaryKey(String id);

    int updateByExampleSelective(@Param("record") MusicMenu record, @Param("example") MusicMenuExample example);

    int updateByExample(@Param("record") MusicMenu record, @Param("example") MusicMenuExample example);

    int updateByPrimaryKeySelective(MusicMenu record);

    int updateByPrimaryKey(MusicMenu record);
}
