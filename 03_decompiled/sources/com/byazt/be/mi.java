package com.byazt.be;

import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.hv.jf;
import com.byazt.tmb.dm;
import com.byazt.tmb.zw;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.kwad.components.offline.api.explore.model.ExploreConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1429, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class mi {
    public static final Map<String, AtomicBoolean> l = new ConcurrentHashMap();
    public final com.byazt.be.ix ix;
    public st st;

    @com.byazt.od.st(st = {0, 1, 1429, 875})
    public static class ix {
        public String eb;
        public long ix;
        public int k = 7421;
        public String l;
        public long st;

        public ix(String str, long j, long j2, String str2) {
            this.st = j;
            this.ix = j2;
            this.l = str;
            this.eb = str2;
        }

        public boolean st() {
            return (TextUtils.isEmpty(this.l) || this.st == 0) ? false : true;
        }
    }

    @com.byazt.od.st(st = {0, 1, 1429, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_ENABLE_UNRELIABLE})
    public static class st {
        public final int eb;
        public final int ix;
        public final boolean k;
        public final int l;
        public final int mi;
        public final int re;
        public final String st;

        @com.byazt.od.st(st = {0, 1, 1429, 1681})
        /* renamed from: com.byazt.be.mi$st$st, reason: collision with other inner class name */
        public static class C0110st {
            public int ix;
            public int l;
            public String st = "Default";
            public boolean k = true;
            public int eb = 1;
            public int re = 0;
            public int mi = 1;

            public C0110st ix(int i) {
                this.re = i;
                return this;
            }

            public C0110st k(int i) {
                this.eb = i;
                return this;
            }

            public C0110st l(int i) {
                this.mi = i;
                return this;
            }

            public C0110st st(String str) {
                this.st = str;
                return this;
            }

            public C0110st st(int i) {
                this.ix = i;
                return this;
            }

            public C0110st st(boolean z) {
                this.k = z;
                return this;
            }

            public st st() {
                return new st(this);
            }
        }

        public int eb() {
            return this.mi;
        }

        public int k() {
            return this.eb;
        }

        public boolean l() {
            return this.k;
        }

        private st(C0110st c0110st) {
            this.st = c0110st.st;
            this.ix = c0110st.ix;
            this.l = c0110st.l;
            this.k = c0110st.k;
            this.re = c0110st.re;
            this.mi = c0110st.mi;
            this.eb = c0110st.eb;
        }

        public int ix() {
            return this.ix;
        }

        public String st() {
            return this.st;
        }
    }

    public mi(int i) {
        st ix2 = ix(i);
        this.st = ix2;
        if (ix2.re != 1) {
            this.ix = new l();
        } else {
            this.ix = new k();
        }
    }

    private AtomicBoolean k(String str) {
        Map<String, AtomicBoolean> map = l;
        if (!map.containsKey(str)) {
            map.put(str, new AtomicBoolean(false));
        }
        return map.get(str);
    }

    public void ix(String str) {
        com.byazt.be.st stVar = jf.ix().zc() ? new com.byazt.be.st() { // from class: com.byazt.be.mi.2
            @Override // com.byazt.be.st
            public void st(ix ixVar) {
                try {
                    zw st2 = com.byazt.hv.st.st(new JSONObject(com.byazt.hd.st.l(ixVar.l)));
                    st2.bg().k(2);
                    com.byazt.zc.k.l(st2, "embeded_ad");
                } catch (Exception unused) {
                }
            }
        } : null;
        try {
            ax.k("cache_tag", "广告类型 " + this.st.ix + " ---缓存清理中--- rit: " + str);
            this.ix.st(str, this.st, stVar);
        } catch (Throwable unused) {
        }
    }

    public void l(String str) {
        try {
            if (k(str).compareAndSet(false, true)) {
                System.currentTimeMillis();
                this.ix.ix(str);
                System.currentTimeMillis();
            }
        } catch (Throwable unused) {
        }
    }

    public void st(String str, ix ixVar, boolean z, long j, int i) {
        try {
            com.byazt.be.st stVar = jf.ix().hf() ? new com.byazt.be.st() { // from class: com.byazt.be.mi.1
                @Override // com.byazt.be.st
                public void st(ix ixVar2) {
                    try {
                        zw st2 = com.byazt.hv.st.st(new JSONObject(com.byazt.hd.st.l(ixVar2.l)));
                        st2.bg().k(3);
                        com.byazt.zc.k.l(st2, "embeded_ad");
                    } catch (Exception unused) {
                    }
                }
            } : null;
            synchronized (k(str)) {
                re reVar = new re();
                reVar.st = z;
                reVar.ix = (int) j;
                reVar.l = i;
                this.ix.st(str, ixVar, reVar, this.st, stVar);
            }
        } catch (Throwable unused) {
        }
    }

    private st ix(int i) {
        String str;
        dm.l st2 = dm.st(i);
        switch (i) {
            case 1:
                str = "Banner";
                break;
            case 2:
            default:
                str = "Default";
                break;
            case 3:
            case 4:
                str = ExploreConstants.SCENE_SPLASH;
                break;
            case 5:
                str = ExploreConstants.SCENE_FEED;
                break;
            case 6:
                str = "Stream";
                break;
            case 7:
                str = ExploreConstants.SCENE_REWARD;
                break;
            case 8:
                str = ExploreConstants.SCENE_FULL;
                break;
            case 9:
                str = "Draw";
                break;
        }
        if (st2 == null) {
            return new st.C0110st().st();
        }
        return new st.C0110st().st(str).st(i).st(st2.dm()).ix(st2.eb()).l(st2.ix()).k(st2.l()).st();
    }

    public ix st(String str, boolean z, long j) {
        ix st2;
        try {
            synchronized (k(str)) {
                try {
                    st2 = this.ix.st(str, this.st, j, null);
                    if (st2 != null && st2.st() && z) {
                        this.ix.st(str, st2.eb, true);
                    }
                } finally {
                }
            }
            return st2;
        } catch (Throwable unused) {
            return null;
        }
    }

    public List<ix> st(String str, boolean z, long j, int i, double d) {
        ArrayList<ix> arrayList = new ArrayList();
        try {
            synchronized (k(str)) {
                try {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i2 = 0; i2 < i; i2++) {
                        ix st2 = this.ix.st(str, this.st, j, arrayList2);
                        if (st2 == null || !st2.st()) {
                            break;
                        }
                        arrayList2.add(st2.eb);
                        arrayList.add(st2);
                    }
                    if (d > 0.0d) {
                        int floor = (int) Math.floor(i * d);
                        arrayList.size();
                        if (arrayList.size() < floor) {
                            return Collections.emptyList();
                        }
                    }
                    for (ix ixVar : arrayList) {
                        if (z) {
                            this.ix.st(str, ixVar.eb, true);
                        }
                    }
                    return arrayList;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable unused) {
            return arrayList;
        }
    }

    public ix st(String str, long j, List<String> list) {
        ix st2;
        try {
            synchronized (k(str)) {
                try {
                    System.currentTimeMillis();
                    st2 = this.ix.st(str, this.st, j, list);
                    if (st2 != null && st2.st()) {
                        System.currentTimeMillis();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return st2;
        } catch (Throwable unused) {
            return null;
        }
    }

    public void st() {
        try {
            this.ix.st(this.st);
        } catch (Throwable unused) {
        }
    }

    public void st(String str) {
        try {
            this.ix.st(str);
        } catch (Throwable unused) {
        }
    }

    public void st(String str, String str2, boolean z) {
        try {
            synchronized (k(str)) {
                this.ix.st(str, str2, z);
            }
        } catch (Throwable unused) {
        }
    }

    public void st(String str, String str2) {
        try {
            synchronized (k(str)) {
                this.ix.st(str, str2);
            }
        } catch (Throwable unused) {
        }
    }

    public void st(int i) {
        this.st = ix(i);
    }
}
