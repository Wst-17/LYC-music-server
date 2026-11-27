package com.yjq.programmer.domain;

public class Lyrics {
    private String id;

    private String musicId;

    private Integer minuteTime;

    private Integer secondTime;

    private String content;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getMusicId() {
        return musicId;
    }

    public void setMusicId(String musicId) {
        this.musicId = musicId;
    }

    public Integer getMinuteTime() {
        return minuteTime;
    }

    public void setMinuteTime(Integer minuteTime) {
        this.minuteTime = minuteTime;
    }

    public Integer getSecondTime() {
        return secondTime;
    }

    public void setSecondTime(Integer secondTime) {
        this.secondTime = secondTime;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", musicId=").append(musicId);
        sb.append(", minuteTime=").append(minuteTime);
        sb.append(", secondTime=").append(secondTime);
        sb.append(", content=").append(content);
        sb.append("]");
        return sb.toString();
    }
}