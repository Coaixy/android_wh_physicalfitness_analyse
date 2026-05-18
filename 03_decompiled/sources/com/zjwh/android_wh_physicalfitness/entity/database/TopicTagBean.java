package com.zjwh.android_wh_physicalfitness.entity.database;

import org.xutils.db.annotation.Column;
import org.xutils.db.annotation.Table;

@Table(name = "topic_tag")
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class TopicTagBean {

    @Column(autoGen = true, isId = true, name = "id")
    private int id;

    @Column(name = "topicId")
    private int topicId;

    @Column(name = "topicTitle")
    private String topicTitle;

    @Column(name = "useTime")
    private long useTime;
    private int viewType = 2;

    public TopicTagBean() {
    }

    public int getId() {
        return this.id;
    }

    public int getTopicId() {
        return this.topicId;
    }

    public String getTopicTitle() {
        return this.topicTitle;
    }

    public long getUseTime() {
        return this.useTime;
    }

    public int getViewType() {
        return this.viewType;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setTopicId(int topicId) {
        this.topicId = topicId;
    }

    public void setTopicTitle(String topicTitle) {
        this.topicTitle = topicTitle;
    }

    public void setUseTime(long useTime) {
        this.useTime = useTime;
    }

    public void setViewType(int viewType) {
        this.viewType = viewType;
    }

    public TopicTagBean(int topicId, String topicTitle, long time) {
        this.topicId = topicId;
        this.topicTitle = topicTitle;
        this.useTime = time;
    }
}
