package com.byazt.iwb;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SKIP_NULL_TAG, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l {
    public String dm;
    public long eb;
    public long ix;
    public String k;
    public int l;
    public int lg = 1;
    public JSONObject m;
    public String mi;
    public st re;
    public Map<String, TreeMap<Float, String>> st;

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SKIP_NULL_TAG, TbsListener.ErrorCode.INCR_UPDATE_FAIL})
    public static class st {
        public String ix;
        public String st;
    }

    public String dm() {
        return this.mi;
    }

    public String eb() {
        return this.k;
    }

    public Map<String, TreeMap<Float, String>> ix() {
        return this.st;
    }

    public int k() {
        return this.l;
    }

    public long l() {
        return this.ix;
    }

    public String lg() {
        return this.dm;
    }

    public int m() {
        return this.lg;
    }

    public st mi() {
        return this.re;
    }

    public long re() {
        return this.eb;
    }

    public JSONObject st() {
        return this.m;
    }

    public String toString() {
        return "AnimationModel{mKeyFramesMap=" + this.st + ", mDuration=" + this.ix + ", mPlayCount=" + this.l + ", mPlayDirection=" + this.k + ", mDelay=" + this.eb + ", mName=" + this.dm + ", mPlayState=" + this.lg + ", mTransformOrigin='" + this.re + "', mTimingFunction='" + this.mi + "'}";
    }

    public void ix(long j) {
        this.eb = j;
    }

    public void l(String str) {
        this.dm = str;
    }

    public void st(JSONObject jSONObject) {
        this.m = jSONObject;
    }

    public void ix(String str) {
        this.mi = str;
    }

    public void st(Map<String, TreeMap<Float, String>> map) {
        this.st = map;
    }

    public void ix(int i) {
        this.lg = i;
    }

    public void st(long j) {
        this.ix = j;
    }

    public void st(int i) {
        this.l = i;
    }

    public void st(String str) {
        this.k = str;
    }

    public void st(st stVar) {
        this.re = stVar;
    }
}
