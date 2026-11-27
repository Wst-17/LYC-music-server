package com.yjq.programmer.domain;

import java.util.Date;

public class Album {
    private String id;

    private String name;

    private String singerName;

    private String singerId;

    private Date createTime;

    private String coverPhoto;

    private String albumCategoryId;

    private Integer viewNum;

    private String singerPhoto;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSingerName() {
        return singerName;
    }

    public void setSingerName(String singerName) {
        this.singerName = singerName;
    }

    public String getSingerId() {
        return singerId;
    }

    public void setSingerId(String singerId) {
        this.singerId = singerId;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public String getCoverPhoto() {
        return coverPhoto;
    }

    public void setCoverPhoto(String coverPhoto) {
        this.coverPhoto = coverPhoto;
    }

    public String getAlbumCategoryId() {
        return albumCategoryId;
    }

    public void setAlbumCategoryId(String albumCategoryId) {
        this.albumCategoryId = albumCategoryId;
    }

    public Integer getViewNum() {
        return viewNum;
    }

    public void setViewNum(Integer viewNum) {
        this.viewNum = viewNum;
    }

    public String getSingerPhoto() {
        return singerPhoto;
    }

    public void setSingerPhoto(String singerPhoto) {
        this.singerPhoto = singerPhoto;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", name=").append(name);
        sb.append(", singerName=").append(singerName);
        sb.append(", singerId=").append(singerId);
        sb.append(", createTime=").append(createTime);
        sb.append(", coverPhoto=").append(coverPhoto);
        sb.append(", albumCategoryId=").append(albumCategoryId);
        sb.append(", viewNum=").append(viewNum);
        sb.append(", singerPhoto=").append(singerPhoto);
        sb.append("]");
        return sb.toString();
    }
}