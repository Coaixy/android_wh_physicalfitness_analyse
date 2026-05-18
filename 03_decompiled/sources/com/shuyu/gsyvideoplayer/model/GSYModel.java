package com.shuyu.gsyvideoplayer.model;

import java.io.BufferedInputStream;
import java.io.File;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class GSYModel {
    boolean isCache;
    boolean looping;
    File mCachePath;
    Map<String, String> mapHeadData;
    String overrideExtension;
    float speed;
    String url;
    BufferedInputStream videoBufferedInputStream;

    public GSYModel(String str, Map<String, String> map, boolean z, float f, boolean z2, File file, String str2) {
        this.url = str;
        this.mapHeadData = map;
        this.looping = z;
        this.speed = f;
        this.isCache = z2;
        this.mCachePath = file;
        this.overrideExtension = str2;
    }

    public File getCachePath() {
        return this.mCachePath;
    }

    public Map<String, String> getMapHeadData() {
        return this.mapHeadData;
    }

    public String getOverrideExtension() {
        return this.overrideExtension;
    }

    public float getSpeed() {
        return this.speed;
    }

    public String getUrl() {
        return this.url;
    }

    public BufferedInputStream getVideoBufferedInputStream() {
        return this.videoBufferedInputStream;
    }

    public boolean isCache() {
        return this.isCache;
    }

    public boolean isLooping() {
        return this.looping;
    }

    public void setCache(boolean z) {
        this.isCache = z;
    }

    public void setCachePath(File file) {
        this.mCachePath = file;
    }

    public void setLooping(boolean z) {
        this.looping = z;
    }

    public void setMapHeadData(Map<String, String> map) {
        this.mapHeadData = map;
    }

    public void setOverrideExtension(String str) {
        this.overrideExtension = str;
    }

    public void setSpeed(float f) {
        this.speed = f;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public void setVideoBufferedInputStream(BufferedInputStream bufferedInputStream) {
        this.videoBufferedInputStream = bufferedInputStream;
    }

    public GSYModel(BufferedInputStream bufferedInputStream, Map<String, String> map, boolean z, float f, boolean z2, File file, String str) {
        this.mapHeadData = map;
        this.looping = z;
        this.speed = f;
        this.isCache = z2;
        this.mCachePath = file;
        this.overrideExtension = str;
        this.videoBufferedInputStream = bufferedInputStream;
    }
}
