package com.byazt.o;

import android.text.TextUtils;
import com.byazt.us.mi;
import com.cdo.oaps.ad.OapsKey;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 179, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k implements mi {
    public String dm;
    public String eb;
    public int ix;
    public double k;
    public long l;
    public String lg;
    public String m;
    public String mi;
    public String re;
    public int sl;
    public int st;
    public int t;
    public double v;
    public float ax = -1.0f;
    public int ek = 0;
    public int e = 0;
    public int iy = 0;
    public int f = 0;
    public int q = 307200;
    public int g = 1;

    @Override // com.byazt.us.mi
    public int getCover_height() {
        return this.st;
    }

    @Override // com.byazt.us.mi
    public String getCover_url() {
        return this.re;
    }

    @Override // com.byazt.us.mi
    public int getCover_width() {
        return this.ix;
    }

    @Override // com.byazt.us.mi
    public String getEndcard() {
        return this.dm;
    }

    @Override // com.byazt.us.mi
    public int getEndcardRender() {
        return this.t;
    }

    @Override // com.byazt.us.mi
    public int getExecuteCachedType() {
        return this.f;
    }

    @Override // com.byazt.us.mi
    public int getFallbackEndCardJudge() {
        return this.sl;
    }

    @Override // com.byazt.us.mi
    public String getFileHash() {
        if (TextUtils.isEmpty(this.m)) {
            this.m = com.byazt.k.ix.st(this.mi);
        }
        return this.m;
    }

    @Override // com.byazt.us.mi
    public float getPlay_speed_ratio() {
        return this.ax;
    }

    @Override // com.byazt.us.mi
    public int getPlayableLoadingHide() {
        return this.e;
    }

    @Override // com.byazt.us.mi
    public int getPlayableLoadingShow() {
        return this.ek;
    }

    @Override // com.byazt.us.mi
    public String getPlayableZipUrl() {
        return this.lg;
    }

    @Override // com.byazt.us.mi
    public int getReplayTime() {
        return this.g;
    }

    @Override // com.byazt.us.mi
    public String getResolution() {
        return this.eb;
    }

    @Override // com.byazt.us.mi
    public int getRewardVideoCachedType() {
        return this.iy;
    }

    @Override // com.byazt.us.mi
    public long getSize() {
        return this.l;
    }

    @Override // com.byazt.us.mi
    public double getStart() {
        return this.v;
    }

    @Override // com.byazt.us.mi
    public int getVideoPreloadSize() {
        if (this.q < 0) {
            this.q = 307200;
        }
        long j = this.q;
        long j2 = this.l;
        if (j > j2) {
            this.q = (int) j2;
        }
        return this.q;
    }

    @Override // com.byazt.us.mi
    public double getVideo_duration() {
        return this.k;
    }

    @Override // com.byazt.us.mi
    public String getVideo_url() {
        return this.mi;
    }

    @Override // com.byazt.us.mi
    public int[] getWidthAndHeight() {
        try {
            int indexOf = this.eb.indexOf("x");
            return new int[]{Integer.parseInt(this.eb.substring(0, indexOf).trim()), Integer.parseInt(this.eb.substring(indexOf + 1).trim())};
        } catch (Throwable th) {
            com.byazt.k.l.l("VideoInfo", "getWidthAndHeight error", th);
            return null;
        }
    }

    @Override // com.byazt.us.mi
    public boolean isCacheAllVideo() {
        return this.iy == 0;
    }

    @Override // com.byazt.us.mi
    public boolean isExecCallbackWhenFail() {
        return this.f == 1;
    }

    @Override // com.byazt.us.mi
    public void setCover_height(int i) {
        this.st = i;
    }

    @Override // com.byazt.us.mi
    public void setCover_url(String str) {
        this.re = str;
    }

    @Override // com.byazt.us.mi
    public void setCover_width(int i) {
        this.ix = i;
    }

    @Override // com.byazt.us.mi
    public void setEndcard(String str) {
        this.dm = str;
    }

    @Override // com.byazt.us.mi
    public void setEndcardRender(int i) {
        this.t = i;
    }

    @Override // com.byazt.us.mi
    public void setExecuteCachedType(int i) {
        this.f = i;
    }

    @Override // com.byazt.us.mi
    public void setFallbackEndCardJudge(int i) {
        this.sl = i;
    }

    @Override // com.byazt.us.mi
    public void setFileHash(String str) {
        this.m = str;
    }

    @Override // com.byazt.us.mi
    public void setPlay_speed_ratio(float f) {
        this.ax = f;
    }

    @Override // com.byazt.us.mi
    public void setPlayableLoadingHide(int i) {
        this.e = i;
    }

    @Override // com.byazt.us.mi
    public void setPlayableLoadingShow(int i) {
        this.ek = i;
    }

    @Override // com.byazt.us.mi
    public void setPlayableZipUrl(String str) {
        this.lg = str;
    }

    @Override // com.byazt.us.mi
    public void setReplayTime(int i) {
        this.g = Math.min(4, Math.max(1, i));
    }

    @Override // com.byazt.us.mi
    public void setResolution(String str) {
        this.eb = str;
    }

    @Override // com.byazt.us.mi
    public void setRewardVideoCachedType(int i) {
        this.iy = i;
    }

    @Override // com.byazt.us.mi
    public void setSize(long j) {
        this.l = j;
    }

    @Override // com.byazt.us.mi
    public void setStart(double d) {
        this.v = d;
    }

    @Override // com.byazt.us.mi
    public void setVideoPreloadSize(int i) {
        this.q = i;
    }

    @Override // com.byazt.us.mi
    public void setVideo_duration(double d) {
        this.k = d;
    }

    @Override // com.byazt.us.mi
    public void setVideo_url(String str) {
        this.mi = str;
    }

    @Override // com.byazt.us.mi
    public JSONObject toJsonObj() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cover_height", getCover_height());
            jSONObject.put("cover_url", getCover_url());
            jSONObject.put("cover_width", getCover_width());
            jSONObject.put("endcard", getEndcard());
            jSONObject.put("file_hash", getFileHash());
            jSONObject.put("resolution", getResolution());
            jSONObject.put(OapsKey.KEY_SIZE, getSize());
            jSONObject.put("video_duration", getVideo_duration());
            jSONObject.put("video_url", getVideo_url());
            jSONObject.put("playable_download_url", getPlayableZipUrl());
            jSONObject.put("if_playable_loading_show", getPlayableLoadingShow());
            jSONObject.put("remove_loading_page_type", getPlayableLoadingHide());
            jSONObject.put("fallback_endcard_judge", getFallbackEndCardJudge());
            jSONObject.put("video_preload_size", getVideoPreloadSize());
            jSONObject.put("reward_video_cached_type", getRewardVideoCachedType());
            jSONObject.put("execute_cached_type", getExecuteCachedType());
            jSONObject.put("endcard_render", getEndcardRender());
            jSONObject.put("replay_time", getReplayTime());
            jSONObject.put("play_speed_ratio", getPlay_speed_ratio());
            if (getStart() > 0.0d) {
                jSONObject.put("start", getStart());
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
