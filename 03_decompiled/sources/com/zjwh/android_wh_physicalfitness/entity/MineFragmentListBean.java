package com.zjwh.android_wh_physicalfitness.entity;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class MineFragmentListBean {
    public static final int MINE_COURSE = 30006;
    public static final int MINE_FILM = 30020;
    public static final int MINE_JOB = 30011;
    public static final int MINE_NOTICE = 30008;
    public static final int MINE_RANK_HISTORY = 30003;
    public static final int MINE_ROLL_CALL = 30009;
    public static final int MINE_RUN_HISTORY = 30002;
    public static final int MINE_RUN_PRIZE = 30001;
    public static final int MINE_SCORE = 30005;
    public static final int MINE_SMART_ATTENDANCE = 30004;
    public static final int MINE_SPORT_CAMPUS = 30010;
    public static final int MINE_STUDENT = 30007;
    public static final int MINE_TEACH_PLAN = 30012;
    private String iconCourse;
    private String iconUrl;
    private String jumpUrl;
    private int moduleId;
    private String moduleName;
    private boolean newMessage;

    public MineFragmentListBean(String iconUrl, int moduleId, String jumpUrl, String moduleName, boolean newMessage) {
        this.iconUrl = iconUrl;
        this.moduleId = moduleId;
        this.jumpUrl = jumpUrl;
        this.moduleName = moduleName;
        this.newMessage = newMessage;
    }

    public String getIconCourse() {
        return this.iconCourse;
    }

    public String getIconUrl() {
        return this.iconUrl;
    }

    public String getJumpUrl() {
        return this.jumpUrl;
    }

    public int getModuleId() {
        return this.moduleId;
    }

    public String getModuleName() {
        return this.moduleName;
    }

    public boolean isNewMessage() {
        return this.newMessage;
    }

    public void setIconCourse(String iconCourse) {
        this.iconCourse = iconCourse;
    }

    public void setIconUrl(String iconUrl) {
        this.iconUrl = iconUrl;
    }

    public void setJumpUrl(String jumpUrl) {
        this.jumpUrl = jumpUrl;
    }

    public void setModuleId(int moduleId) {
        this.moduleId = moduleId;
    }

    public void setModuleName(String moduleName) {
        this.moduleName = moduleName;
    }

    public void setNewMessage(boolean newMessage) {
        this.newMessage = newMessage;
    }

    public String toString() {
        return "MineFragmentListBean{iconUrl='" + this.iconUrl + "', moduleId=" + this.moduleId + ", jumpUrl='" + this.jumpUrl + "', moduleName='" + this.moduleName + "', newMessage=" + this.newMessage + '}';
    }

    public MineFragmentListBean() {
    }
}
