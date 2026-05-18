package com.zjwh.android_wh_physicalfitness.entity.dynamic;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class DynamicFileBean {
    private int fid;
    private long fileSize;
    private int fileType;
    private boolean isImage;
    private String url;

    public int getFid() {
        return this.fid;
    }

    public long getFileSize() {
        return this.fileSize;
    }

    public int getFileType() {
        return this.fileType;
    }

    public String getUrl() {
        return this.url;
    }

    public boolean isImage() {
        int i = this.fileType;
        return i == 0 || i == 1;
    }

    public void setFid(int fid) {
        this.fid = fid;
    }

    public void setFileSize(long fileSize) {
        this.fileSize = fileSize;
    }

    public void setFileType(int fileType) {
        this.fileType = fileType;
    }

    public void setUrl(String url) {
        this.url = url;
    }
}
