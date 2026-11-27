package com.yjq.programmer.dto;

import com.yjq.programmer.annotation.ValidateEntity;

public class PosterDTO {

    private String id;

    private String photo;

    @ValidateEntity(required=true,requiredMaxValue=true,requiredMinValue=true,maxValue=100,minValue=0,errorRequiredMsg="海报排序不能为空！",errorMaxValueMsg="海报排序数值不能大于100！",errorMinValueMsg="海报排序数值不能小于0！")
    private Integer sort;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public Integer getSort() {
        return sort;
    }

    public void setSort(Integer sort) {
        this.sort = sort;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", photo=").append(photo);
        sb.append(", sort=").append(sort);
        sb.append("]");
        return sb.toString();
    }
}
