package com.byazt.hb;

import android.text.TextUtils;
import android.view.View;
import android.webkit.DownloadListener;
import com.byazt.aji.NativeExpressView;
import com.byazt.hd.ax;
import com.byazt.hv.ax;
import com.byazt.hv.jf;
import com.byazt.id.lg;
import com.byazt.id.mi;
import com.byazt.ipt.TTBaseVideoActivity;
import com.byazt.iv.uh;
import com.byazt.ln.dm;
import com.byazt.tmb.m;
import com.byazt.tmb.zw;
import com.byazt.tn.l;
import com.byazt.wy.st;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1490, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class st {
    public String dm;
    public TTBaseVideoActivity eb;
    public com.byazt.sv.l ix;
    public String mi;
    public zw re;
    public final Map<String, com.byazt.sv.l> st = Collections.synchronizedMap(new HashMap());
    public final l k = new l();
    public View l = null;
    public long lg = 0;
    public long m = 0;
    public long v = 0;
    public long sl = 0;
    public long t = 0;
    public long ax = 0;
    public boolean e = true;
    public boolean ek = false;

    public interface ix {
        void ix(boolean z, long j, long j2, String str, String str2);

        void l(boolean z, long j, long j2, String str, String str2);

        void st(boolean z);

        void st(boolean z, long j, long j2, String str, String str2);

        void st(boolean z, long j, String str, String str2);

        void st(boolean z, String str, String str2);
    }

    @com.byazt.od.st(st = {0, 1, 1490, 69})
    public class l implements DownloadListener {
        public boolean ix = true;

        public l() {
        }

        @Override // android.webkit.DownloadListener
        public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
            st(this.ix);
            st.this.st(str, true);
            st.this.eb.st(1);
        }

        public void st(boolean z) {
            this.ix = z;
        }
    }

    /* renamed from: com.byazt.hb.st$st, reason: collision with other inner class name */
    public interface InterfaceC0171st {
        void st(View view, m mVar);

        void st(String str, JSONObject jSONObject);
    }

    public st(TTBaseVideoActivity tTBaseVideoActivity) {
        this.eb = tTBaseVideoActivity;
    }

    private void dm() {
        zw zwVar = this.re;
        if (zwVar == null || zwVar.hb() != 4) {
            return;
        }
        this.ix = dm.st(this.eb, this.re, this.mi);
    }

    public l mi() {
        return this.k;
    }

    public void eb() {
        for (Map.Entry<String, com.byazt.sv.l> entry : this.st.entrySet()) {
            if (entry.getValue() != null) {
                entry.getValue();
            }
        }
    }

    public com.byazt.sv.l ix() {
        return this.ix;
    }

    public void k() {
        com.byazt.sv.l lVar = this.ix;
        if (lVar != null) {
            lVar.st(this.eb);
            this.ix.ix();
        }
        for (Map.Entry<String, com.byazt.sv.l> entry : this.st.entrySet()) {
            if (entry.getValue() != null) {
                entry.getValue().ix();
            }
        }
    }

    public boolean l() {
        return this.ix != null;
    }

    public void re() {
        com.byazt.sv.l lVar = this.ix;
        if (lVar != null) {
            lVar.l();
        }
        for (Map.Entry<String, com.byazt.sv.l> entry : this.st.entrySet()) {
            if (entry.getValue() != null) {
                entry.getValue().l();
            }
        }
        try {
            st(this.dm);
        } catch (Throwable th) {
            ax.l("RewardFullDownloadManager", "remove from ITTAppDownloadListener throw Exception : ", th);
        }
    }

    public void st(zw zwVar, String str, String str2) {
        if (this.ek) {
            return;
        }
        this.ek = true;
        this.re = zwVar;
        this.mi = str;
        dm();
        this.dm = str2;
    }

    public void st() {
        zw zwVar;
        if (this.ix == null && (zwVar = this.re) != null && zwVar.hb() == 4) {
            this.ix = dm.st(this.eb, this.re, this.mi);
        }
    }

    private void st(final String str) {
        mi.ix(new lg("executeMultiProcessAppDownloadCallBack") { // from class: com.byazt.hb.st.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    st.this.st(3).st(str, "recycleRes", 0L, 0L, "", "");
                } catch (Throwable th) {
                    ax.l("RewardFullDownloadManager", "executeAppDownloadCallback execute throw Exception : ", th);
                }
            }
        }, 5);
    }

    public com.byazt.hv.ax st(int i) {
        return ax.st.st(com.byazt.ch.st.st(jf.getContext()).st(i));
    }

    public void st(final ix ixVar) {
        com.byazt.sv.l lVar = this.ix;
        if (lVar == null) {
            return;
        }
        lVar.st(new com.byazt.sv.st() { // from class: com.byazt.hb.st.2
            @Override // com.byazt.sv.st
            public void ix(long j, long j2, String str, String str2) {
                boolean z;
                if (System.currentTimeMillis() - st.this.m > NativeExpressView.q) {
                    st.this.m = System.currentTimeMillis();
                    z = true;
                } else {
                    z = false;
                }
                boolean z2 = z;
                ix ixVar2 = ixVar;
                if (ixVar2 != null) {
                    ixVar2.ix(z2, j, j2, str, str2);
                }
            }

            @Override // com.byazt.sv.st
            public void l(long j, long j2, String str, String str2) {
                boolean z;
                if (System.currentTimeMillis() - st.this.sl > NativeExpressView.q) {
                    st.this.sl = System.currentTimeMillis();
                    z = true;
                } else {
                    z = false;
                }
                boolean z2 = z;
                ix ixVar2 = ixVar;
                if (ixVar2 != null) {
                    ixVar2.l(z2, j, j2, str, str2);
                }
            }

            @Override // com.byazt.sv.st
            public void st() {
                boolean z;
                if (System.currentTimeMillis() - st.this.lg > NativeExpressView.q) {
                    st.this.lg = System.currentTimeMillis();
                    z = true;
                } else {
                    z = false;
                }
                ix ixVar2 = ixVar;
                if (ixVar2 != null) {
                    ixVar2.st(z);
                }
            }

            @Override // com.byazt.sv.st
            public void st(long j, long j2, String str, String str2) {
                boolean z;
                if (System.currentTimeMillis() - st.this.v > NativeExpressView.q) {
                    st.this.v = System.currentTimeMillis();
                    z = true;
                } else {
                    z = false;
                }
                boolean z2 = z;
                ix ixVar2 = ixVar;
                if (ixVar2 != null) {
                    ixVar2.st(z2, j, j2, str, str2);
                }
            }

            @Override // com.byazt.sv.st
            public void st(long j, String str, String str2) {
                boolean z;
                if (System.currentTimeMillis() - st.this.t > NativeExpressView.q) {
                    st.this.t = System.currentTimeMillis();
                    z = true;
                } else {
                    z = false;
                }
                boolean z2 = z;
                ix ixVar2 = ixVar;
                if (ixVar2 != null) {
                    ixVar2.st(z2, j, str, str2);
                }
            }

            @Override // com.byazt.sv.st
            public void st(String str, String str2) {
                boolean z;
                if (System.currentTimeMillis() - st.this.ax > NativeExpressView.q) {
                    st.this.ax = System.currentTimeMillis();
                    z = true;
                } else {
                    z = false;
                }
                ix ixVar2 = ixVar;
                if (ixVar2 != null) {
                    ixVar2.st(z, str, str2);
                }
            }
        });
    }

    public void st(String str, boolean z) {
        if (this.st.containsKey(str)) {
            com.byazt.sv.l lVar = this.st.get(str);
            if (lVar != null) {
                if (z) {
                    lVar.st(com.byazt.pq.dm.st(this.re));
                }
                if (lVar instanceof com.byazt.pq.st) {
                    ((com.byazt.pq.st) lVar).dm().st(this.e);
                } else if (lVar instanceof com.byazt.pq.mi) {
                    ((com.byazt.pq.mi) lVar).dm().st(this.e);
                }
                lVar.st(uh.i(this.re), false);
                return;
            }
            return;
        }
        com.byazt.sv.l st = dm.st(this.eb, str, this.re, this.mi);
        if (z) {
            st.st(com.byazt.pq.dm.st(this.re));
        }
        if (st instanceof com.byazt.pq.st) {
            ((com.byazt.pq.st) st).dm().st(this.e);
        } else if (st instanceof com.byazt.pq.mi) {
            ((com.byazt.pq.mi) st).dm().st(this.e);
        }
        this.st.put(str, st);
        st.st(uh.i(this.re), false);
    }

    public void st(final InterfaceC0171st interfaceC0171st) {
        this.ix.st(1, new l.st() { // from class: com.byazt.hb.st.3
            @Override // com.byazt.tn.l.st
            public boolean st(int i, String str, String str2, String str3, Object obj) {
                if (i == 1 && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                    if ((str2.equals("rewarded_video") || str2.equals("fullscreen_interstitial_ad")) && str3.equals("click_start")) {
                        interfaceC0171st.st(st.this.l, new m());
                        st.this.l = null;
                        return true;
                    }
                    if (str2.equals("fullscreen_interstitial_ad") || str2.equals("rewarded_video")) {
                        str3.hashCode();
                        if (str3.equals("click_continue")) {
                            com.byazt.zc.k.ix(st.this.re, str2, "click_play_continue", (Map<String, Object>) null);
                        } else if (str3.equals("click_pause")) {
                            com.byazt.zc.k.ix(st.this.re, str2, "click_play_pause", (Map<String, Object>) null);
                            return true;
                        }
                    }
                    return true;
                }
                return true;
            }
        });
    }

    public void st(View view, InterfaceC0171st interfaceC0171st, m mVar) {
        if (this.ix != null && view != null) {
            if (view.getId() == 2114387609) {
                interfaceC0171st.st("click_play_star_level", (JSONObject) null);
                return;
            }
            if (view.getId() == 2114387630) {
                interfaceC0171st.st("click_play_star_nums", (JSONObject) null);
                return;
            } else if (view.getId() == 2114387875) {
                interfaceC0171st.st("click_play_source", (JSONObject) null);
                return;
            } else {
                if (view.getId() == 2114387793) {
                    interfaceC0171st.st("click_play_logo", (JSONObject) null);
                    return;
                }
                return;
            }
        }
        interfaceC0171st.st(view, mVar);
    }

    public void st(st.InterfaceC0307st interfaceC0307st) {
        com.byazt.sv.l lVar = this.ix;
        if (lVar != null) {
            lVar.st(interfaceC0307st);
        }
    }
}
