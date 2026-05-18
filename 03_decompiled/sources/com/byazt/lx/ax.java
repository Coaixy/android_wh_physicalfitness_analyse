package com.byazt.lx;

import com.byazt.lx.re;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEIDA_PLAYER_OPTION_NATIVE_RENDER_ROTATION_ADAPT, TbsListener.ErrorCode.DEXOAT_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class ax {
    public sl st;

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEIDA_PLAYER_OPTION_NATIVE_RENDER_ROTATION_ADAPT, MediaPlayer.MEIDA_PLAYER_OPTION_IGNORE_DIRECTLY_BUFFERING})
    public static class st {
        public Object eb;
        public Map<String, List<String>> ix;
        public String k;
        public mi l;
        public re.st mi;
        public ek re;
        public com.byazt.lx.st st;

        public st() {
            this.ix = new HashMap();
            this.mi = new re.st();
        }

        public st ix(String str, String str2) {
            if (!this.ix.containsKey(str)) {
                this.ix.put(str, new ArrayList());
            }
            this.ix.get(str).add(str2);
            return this;
        }

        public st st(com.byazt.lx.st stVar) {
            this.st = stVar;
            return this;
        }

        public st st(Object obj) {
            this.eb = obj;
            return this;
        }

        public st st(String str) {
            if (str != null) {
                if (str.regionMatches(true, 0, "ws:", 0, 3)) {
                    str = "http:" + str.substring(3);
                } else if (str.regionMatches(true, 0, "wss:", 0, 4)) {
                    str = "https:" + str.substring(4);
                }
                mi l = mi.l(str);
                if (l != null) {
                    return st(l);
                }
                throw new IllegalArgumentException("unexpected url: ".concat(String.valueOf(str)));
            }
            throw new NullPointerException("url == null");
        }

        public st(ax axVar) {
            this.l = axVar.ix();
            this.k = axVar.l();
            this.ix = axVar.k();
            this.eb = axVar.st();
            this.re = axVar.re();
            this.st = axVar.eb();
        }

        public ax ix() {
            return new ax() { // from class: com.byazt.lx.ax.st.1
                @Override // com.byazt.lx.ax
                public com.byazt.lx.st eb() {
                    return st.this.st;
                }

                @Override // com.byazt.lx.ax
                public mi ix() {
                    return st.this.l;
                }

                @Override // com.byazt.lx.ax
                public Map k() {
                    return st.this.ix;
                }

                @Override // com.byazt.lx.ax
                public String l() {
                    return st.this.k;
                }

                @Override // com.byazt.lx.ax
                public ek re() {
                    return st.this.re;
                }

                @Override // com.byazt.lx.ax
                public Object st() {
                    return st.this.eb;
                }

                public String toString() {
                    return "";
                }
            };
        }

        public st st(mi miVar) {
            this.l = miVar;
            return this;
        }

        public st st(String str, String str2) {
            return ix(str, str2);
        }

        public st st(re reVar) {
            if (reVar != null) {
                this.ix = reVar.ix();
            }
            return this;
        }

        public st st() {
            return st("GET", (ek) null);
        }

        public st st(String str, ek ekVar) {
            this.k = str;
            this.re = ekVar;
            return this;
        }

        public st st(ek ekVar) {
            return st("POST", ekVar);
        }
    }

    public abstract com.byazt.lx.st eb();

    public abstract mi ix();

    public abstract Map<String, List<String>> k();

    public abstract String l();

    public st mi() {
        return new st(this);
    }

    public ek re() {
        return null;
    }

    public abstract Object st();

    public void st(sl slVar) {
        this.st = slVar;
    }
}
