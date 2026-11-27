package com.yjq.programmer.dao;

import com.yjq.programmer.domain.Poster;
import com.yjq.programmer.domain.PosterExample;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface PosterMapper {
    int countByExample(PosterExample example);

    int deleteByExample(PosterExample example);

    int deleteByPrimaryKey(String id);

    int insert(Poster record);

    int insertSelective(Poster record);

    List<Poster> selectByExample(PosterExample example);

    Poster selectByPrimaryKey(String id);

    int updateByExampleSelective(@Param("record") Poster record, @Param("example") PosterExample example);

    int updateByExample(@Param("record") Poster record, @Param("example") PosterExample example);

    int updateByPrimaryKeySelective(Poster record);

    int updateByPrimaryKey(Poster record);
}
