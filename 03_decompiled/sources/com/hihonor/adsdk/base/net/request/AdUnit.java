package com.hihonor.adsdk.base.net.request;

import androidx.annotation.Keep;
import com.hihonor.adsdk.aptprocess.GsonTypeAdapter;
import java.util.List;

@Keep
@GsonTypeAdapter
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class AdUnit {

    @Keep
    private int adType;

    @Keep
    private String adUnitId;

    @Keep
    private List<String> excludeIds;

    @Keep
    private int height;

    @Keep
    private List<String> industryIds;
    private int renderMode;

    @Keep
    private int width;

    public int getAdType() {
        return this.adType;
    }

    public String getAdUnitId() {
        return this.adUnitId;
    }

    public List<String> getExcludeIds() {
        return this.excludeIds;
    }

    public int getHeight() {
        return this.height;
    }

    public List<String> getIndustryIds() {
        return this.industryIds;
    }

    public int getRenderMode() {
        return this.renderMode;
    }

    public int getWidth() {
        return this.width;
    }

    public void setAdType(int i) {
        this.adType = i;
    }

    public void setAdUnitId(String str) {
        this.adUnitId = str;
    }

    public void setExcludeIds(List<String> list) {
        this.excludeIds = list;
    }

    public void setHeight(int i) {
        this.height = i;
    }

    public void setIndustryIds(List<String> list) {
        this.industryIds = list;
    }

    public void setRenderMode(int i) {
        this.renderMode = i;
    }

    public void setWidth(int i) {
        this.width = i;
    }
}
