package com.zjwh.android_wh_physicalfitness.entity.database;

import org.xutils.db.annotation.Column;
import org.xutils.db.annotation.Table;

@Table(name = "topic_choose")
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class TopicChooseBean {

    @Column(autoGen = true, isId = true, name = "id")
    private int id;

    @Column(name = "participateNum")
    private int participateNum;

    @Column(name = "topicId")
    private int topicId;

    @Column(name = "topicImg")
    private String topicImg;

    @Column(name = "topicTitle")
    private String topicTitle;

    @Column(name = "useTime")
    private long useTime;

    public int getParticipateNum() {
        return this.participateNum;
    }

    public int getTopicId() {
        return this.topicId;
    }

    public String getTopicImg() {
        return this.topicImg;
    }

    public String getTopicTitle() {
        return this.topicTitle;
    }

    public long getUseTime() {
        return this.useTime;
    }

    public void setParticipateNum(int participateNum) {
        this.participateNum = participateNum;
    }

    public void setTopicId(int topicId) {
        this.topicId = topicId;
    }

    public void setTopicImg(String topicImg) {
        this.topicImg = topicImg;
    }

    public void setTopicTitle(String topicTitle) {
        this.topicTitle = topicTitle;
    }

    public void setUseTime(long useTime) {
        this.useTime = useTime;
    }
}
