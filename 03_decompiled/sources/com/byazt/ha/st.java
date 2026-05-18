package com.byazt.ha;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.hd.e;
import com.byazt.hd.i;
import com.byazt.hd.z;
import com.byazt.hv.jf;
import com.byazt.hv.x;
import com.byazt.id.lg;
import com.byazt.iv.ut;
import com.byazt.qjk.DownloadStatusChangeListener;
import com.byazt.tmb.g;
import com.byazt.tmb.zw;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 736, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public abstract class st implements com.byazt.vma.st {
    public DownloadStatusChangeListener dm;
    public String eb;
    public Context ix;
    public com.byazt.ewo.l k;
    public String l;
    public g m;
    public boolean re;
    public volatile boolean sl;
    public zw st;
    public com.byazt.vma.st t;
    public volatile boolean mi = false;
    public int v = 0;
    public Function<SparseArray<Object>, Object> lg = com.byazt.hv.dm.iy().j();

    private void dm(Map<String, Object> map) {
        if (this.lg != null) {
            int k = k(map);
            if (map != null) {
                map.put("hashCode", Integer.valueOf(k));
            }
            this.lg.apply(com.byazt.kz.k.st().st(16).st(Void.class).st(0, map).ix());
        }
    }

    public static int k(Map<String, Object> map) {
        if (map == null) {
            return 0;
        }
        Object obj = map.get("download_manager_hash_code");
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        return 0;
    }

    private boolean mi(Map<String, Object> map) {
        if (this.lg == null) {
            return true;
        }
        g gVar = this.m;
        if (gVar != null && gVar.mi() == 1) {
            return true;
        }
        if (jf.ix().lk()) {
            String str = "已下载%d%%，可在通知栏暂停或取消";
            try {
                DownloadStatusChangeListener downloadStatusChangeListener = this.dm;
                if (downloadStatusChangeListener instanceof com.byazt.vy.l) {
                    str = String.format("已下载%d%%，可在通知栏暂停或取消", Integer.valueOf(((com.byazt.vy.l) downloadStatusChangeListener).getCurrentPercent()));
                }
            } catch (Exception unused) {
            }
            return st(map, str, true);
        }
        g gVar2 = this.m;
        if (gVar2 == null || !gVar2.k()) {
            return st(map, "应用正在下载...", false);
        }
        return true;
    }

    private void re(Map<String, Object> map) {
        int k = k(map);
        st(this.sl, k);
        if (this.ix == null || TextUtils.isEmpty(this.eb) || !mi(map)) {
            return;
        }
        this.k.st(ix(k), this.st);
        ut<String, Object> st = new ut().st("downloadUrl", this.eb);
        st.put("is_feed_register_direct_download", map.get("is_feed_register_direct_download"));
        st.put("download_manager_hash_code", map.get("download_manager_hash_code"));
        st.put("has_show_dl_factors", map.get("has_show_dl_factors"));
        com.byazt.vy.ix eb = eb(st);
        if (eb == null || st((com.byazt.tmb.k) null, eb, st)) {
            return;
        }
        st(true, k);
        st(st, eb);
    }

    public abstract com.byazt.vy.ix eb(Map<String, Object> map);

    public boolean ix(Map<String, Object> map) {
        if (this.st.qi() || TextUtils.isEmpty(this.eb)) {
            return false;
        }
        if (e.l(this.ix) != 0) {
            re(map);
            return true;
        }
        try {
            Context context = this.ix;
            z.st(context, i.st(context, "tt_no_network"), 0);
        } catch (Exception unused) {
        }
        return true;
    }

    public void l(final Map<String, Object> map) {
        int i = this.v;
        if (i == 1) {
            com.byazt.pq.dm.st(jf.getContext(), this.st, "uchain_1");
        } else if (i != 2) {
            st((com.byazt.tmb.k) null, map);
        } else {
            com.byazt.id.mi.ix(new lg("tt_download_check") { // from class: com.byazt.ha.st.4
                @Override // java.lang.Runnable
                public void run() {
                    x<com.byazt.zc.st> st = jf.st();
                    st stVar = st.this;
                    com.byazt.tmb.k st2 = st.st(stVar.st, stVar.eb);
                    if (st2 == null || !st2.mi()) {
                        com.byazt.pq.dm.st(jf.getContext(), st.this.st, "uchain_2");
                    } else {
                        st.this.st(st2, (Map<String, Object>) map);
                    }
                }
            });
        }
    }

    public abstract boolean l(int i);

    public abstract com.byazt.vy.eb st(Map<String, Object> map, ut<String, Object> utVar);

    @Override // com.byazt.vma.st
    public boolean st(Map<String, Object> map) {
        if (st()) {
            return ix(map);
        }
        return false;
    }

    public boolean st() {
        return (this.st == null || this.ix == null || this.lg == null || TextUtils.isEmpty(this.eb) || TextUtils.isEmpty(this.l) || this.k == null) ? false : true;
    }

    private void ix(com.byazt.vy.ix ixVar, Map<String, Object> map) {
        if (this.lg == null) {
            return;
        }
        ut<String, Object> st = new ut().st("itemClickListener", null).st("downloadButtonClickListener", com.byazt.th.k.st(ixVar)).st("hashCode", Integer.valueOf(k(map))).st(map);
        st.put("itemClickListener", com.byazt.th.k.st(st(map, st)));
        this.lg.apply(com.byazt.kz.k.st().st(17).st(Void.class).st(0, st).ix());
    }

    private boolean st(Map<String, Object> map, final String str, final boolean z) {
        Object apply = this.lg.apply(com.byazt.kz.k.st().st(6).st(Boolean.class).st(0, new ut().st("hashCode", Integer.valueOf(k(map))).st("downloadUrl", this.eb)).ix());
        if (apply == null || !((Boolean) apply).booleanValue()) {
            return true;
        }
        com.byazt.nf.mi.st(new Runnable() { // from class: com.byazt.ha.st.1
            @Override // java.lang.Runnable
            public void run() {
                if (z) {
                    z.ix(st.this.ix, str, 0, 17, 0, 0);
                } else {
                    z.st(st.this.ix, str, 0);
                }
            }
        });
        return false;
    }

    public com.byazt.ewo.st ix(int i) {
        if (l(i)) {
            return new com.byazt.ewo.eb();
        }
        if (this.mi) {
            return new com.byazt.ewo.k();
        }
        return new com.byazt.ewo.ix();
    }

    public void ix(boolean z) {
        this.re = z;
    }

    private com.byazt.vy.ix ix(final com.byazt.tmb.k kVar, final Map<String, Object> map) {
        return new com.byazt.vy.ix() { // from class: com.byazt.ha.st.5
            @Override // com.byazt.suh.IDownloadButtonClickListener
            public void handleComplianceDialog(boolean z) {
                if (z && st.this.st(kVar, (com.byazt.vy.ix) null, map)) {
                    return;
                }
                st.this.st((com.byazt.vy.ix) null, map);
            }

            @Override // com.byazt.suh.IDownloadButtonClickListener
            public void handleMarketFailedComplianceDialog() {
            }
        };
    }

    public boolean st(com.byazt.tmb.k kVar, final com.byazt.vy.ix ixVar, final Map<String, Object> map) {
        boolean st = com.byazt.cg.st.st(map);
        boolean ix = com.byazt.cg.st.ix(map);
        final int k = k(map);
        if (!this.k.k(st || ix)) {
            return false;
        }
        com.byazt.vma.st stVar = this.t;
        if (stVar != null && stVar.st(new HashMap())) {
            return true;
        }
        this.k.st(kVar, this.l, this.eb, new com.byazt.qn.ix() { // from class: com.byazt.ha.st.2
            @Override // com.byazt.qn.ix
            public void st() {
                if (!st.this.l(k)) {
                    st.this.st(ixVar, map);
                } else {
                    st.this.st(true, k);
                    st.this.st((Map<String, Object>) map, ixVar);
                }
            }
        });
        return true;
    }

    public void st(boolean z, int i) {
        if (com.byazt.hv.z.k >= 5400 && l(i)) {
            com.byazt.uo.l.st(z, com.byazt.uo.l.st(this.st, this.re), i);
        }
    }

    public void st(boolean z) {
        this.mi = z;
    }

    public void st(DownloadStatusChangeListener downloadStatusChangeListener) {
        this.dm = downloadStatusChangeListener;
    }

    public void st(g gVar) {
        this.m = gVar;
    }

    public void st(int i) {
        this.v = i;
    }

    public void st(com.byazt.vma.st stVar) {
        this.t = stVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(final Map<String, Object> map, final com.byazt.vy.ix ixVar) {
        com.byazt.ln.lg.st(new Runnable() { // from class: com.byazt.ha.st.3
            @Override // java.lang.Runnable
            public void run() {
                st.this.st(ixVar, map);
            }
        }, this.st);
        this.sl = false;
    }

    public void st(com.byazt.vy.ix ixVar, Map<String, Object> map) {
        try {
            if (ixVar == null) {
                dm(map);
                this.sl = false;
            } else {
                ix(ixVar, map);
                this.sl = false;
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(com.byazt.tmb.k kVar, Map<String, Object> map) {
        st(ix(kVar, map), map);
    }
}
