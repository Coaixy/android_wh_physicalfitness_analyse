package com.byazt.mjm;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.mjm.dm;
import com.byazt.mjm.k;
import com.byazt.mjm.sl;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_CURRENT_DOWNLOAD_INDEX, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public PluginValueSet ax;
    public k dm;
    public boolean eb;
    public boolean ek;
    public String ix;
    public String k;
    public boolean l;
    public re lg;
    public Map<String, Object> m;
    public dm mi;
    public sl re;
    public JSONObject sl;
    public String st;
    public Map<String, Object> t;
    public boolean v;

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_CURRENT_DOWNLOAD_INDEX, 230})
    /* renamed from: com.byazt.mjm.st$st, reason: collision with other inner class name */
    public static class C0217st {
        public PluginValueSet ax;
        public k dm;
        public boolean ek;
        public String ix;
        public re lg;
        public Map<String, Object> m;
        public dm mi;
        public sl re;
        public JSONObject sl;
        public String st;
        public Map<String, Object> t;
        public boolean l = false;
        public String k = "";
        public boolean eb = false;
        public boolean v = false;

        public C0217st ix(String str) {
            this.ix = str;
            return this;
        }

        public C0217st k(boolean z) {
            this.ek = z;
            return this;
        }

        public C0217st l(@NonNull String str) {
            this.k = str;
            return this;
        }

        public C0217st st(String str) {
            this.st = str;
            return this;
        }

        public C0217st ix(boolean z) {
            this.eb = z;
            return this;
        }

        public C0217st l(boolean z) {
            this.v = z;
            return this;
        }

        public C0217st st(boolean z) {
            this.l = z;
            return this;
        }

        public C0217st st(@NonNull sl slVar) {
            this.re = slVar;
            return this;
        }

        public C0217st st(@NonNull dm dmVar) {
            this.mi = dmVar;
            return this;
        }

        public C0217st st(@NonNull re reVar) {
            this.lg = reVar;
            return this;
        }

        public C0217st st(Map<String, Object> map) {
            if (map != null && !map.isEmpty()) {
                if (this.m == null) {
                    this.m = new HashMap();
                }
                this.m.putAll(map);
            }
            return this;
        }

        public C0217st st(JSONObject jSONObject) {
            this.sl = jSONObject;
            return this;
        }

        public C0217st st(PluginValueSet pluginValueSet) {
            this.ax = pluginValueSet;
            return this;
        }

        public st st() {
            return new st(this);
        }
    }

    public PluginValueSet ax() {
        return this.ax;
    }

    @Nullable
    public k dm() {
        return this.dm;
    }

    public boolean eb() {
        return this.eb;
    }

    public boolean ek() {
        return this.ek;
    }

    @Nullable
    public String ix() {
        return this.ix;
    }

    @Nullable
    public String k() {
        return this.k;
    }

    public boolean l() {
        return this.l;
    }

    @NonNull
    public re lg() {
        return this.lg;
    }

    @Nullable
    public Map<String, Object> m() {
        return this.m;
    }

    @NonNull
    public dm mi() {
        return this.mi;
    }

    @NonNull
    public sl re() {
        return this.re;
    }

    @Nullable
    public JSONObject sl() {
        return this.sl;
    }

    @Nullable
    public String st() {
        return this.st;
    }

    @Nullable
    public Map<String, Object> t() {
        return this.t;
    }

    public boolean v() {
        return this.v;
    }

    private st(C0217st c0217st) {
        this.st = c0217st.st;
        this.ix = c0217st.ix;
        this.l = c0217st.l;
        this.k = c0217st.k;
        this.eb = c0217st.eb;
        if (c0217st.re != null) {
            this.re = c0217st.re;
        } else {
            this.re = new sl.st().st();
        }
        if (c0217st.mi != null) {
            this.mi = c0217st.mi;
        } else {
            this.mi = new dm.st().st();
        }
        if (c0217st.dm != null) {
            this.dm = c0217st.dm;
        } else {
            this.dm = new k.st().st();
        }
        if (c0217st.lg != null) {
            this.lg = c0217st.lg;
        } else {
            this.lg = new re();
        }
        this.m = c0217st.m;
        this.v = c0217st.v;
        this.sl = c0217st.sl;
        this.t = c0217st.t;
        this.ax = c0217st.ax;
        this.ek = c0217st.ek;
    }
}
