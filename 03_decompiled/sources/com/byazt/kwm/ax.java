package com.byazt.kwm;

import androidx.annotation.NonNull;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.upstream.cache.CacheDataSink;
import com.tencent.smtt.sdk.TbsListener;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1858, TbsListener.ErrorCode.DEXOAT_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ax {
    public int ix;
    public final JSONObject st;

    private ax(JSONObject jSONObject) {
        this.st = jSONObject;
    }

    private int e() {
        return this.st.optInt("url_balance", 2);
    }

    public int ax() {
        return this.st.optInt("ratio_segment", 0);
    }

    public long dm() {
        long optInt = this.st.optInt("segment_min_init_mb", 10) * 1048576;
        return optInt < CacheDataSink.DEFAULT_FRAGMENT_SIZE ? CacheDataSink.DEFAULT_FRAGMENT_SIZE : optInt;
    }

    public int eb() {
        return this.st.optInt("buffer_size", 8192);
    }

    public float ek() {
        return Math.min(Math.max(0.0f, (float) this.st.optDouble("poor_speed_ratio", 0.0d)), 1.0f);
    }

    public boolean ix() {
        return e() > 0;
    }

    public int k() {
        return this.st.optInt("buffer_count", 512);
    }

    public boolean l() {
        return e() == 1;
    }

    public long lg() {
        long optInt = this.st.optInt("segment_max_kb", 0) * 1048576;
        if (optInt < mi()) {
            return -1L;
        }
        return optInt;
    }

    public long m() {
        long optInt = this.st.optInt("connect_timeout", -1);
        if (optInt >= ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS) {
            return optInt;
        }
        return -1L;
    }

    public long mi() {
        long optInt = this.st.optInt("segment_min_kb", 512) * 1024;
        if (optInt < 65536) {
            return 65536L;
        }
        return optInt;
    }

    public boolean re() {
        return this.st.optInt("segment_mode", 1) == 0;
    }

    public int sl() {
        return this.st.optInt("ip_strategy", 0);
    }

    public void st(int i) {
        this.ix = ix(i);
    }

    public float t() {
        return (float) this.st.optDouble("main_ratio", 0.0d);
    }

    public long v() {
        long optInt = this.st.optInt("read_timeout", -1);
        if (optInt >= 4000) {
            return optInt;
        }
        return -1L;
    }

    private int ix(int i) {
        int optInt = this.st.optInt("thread_count", 4);
        if (optInt > 16) {
            optInt = 16;
        }
        if (optInt > 0) {
            return e() == 1 ? Math.min(optInt, i) : optInt;
        }
        if (e() > 0) {
            return i;
        }
        return 1;
    }

    public int st() {
        return this.ix;
    }

    @NonNull
    public static ax st(@NonNull JSONObject jSONObject) {
        return new ax(jSONObject);
    }
}
