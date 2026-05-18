package com.byazt.pq;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.hd.ax;
import com.byazt.hv.jf;
import com.byazt.hv.q;
import com.byazt.hv.x;
import com.byazt.hv.z;
import com.byazt.iv.ut;
import com.byazt.ln.lg;
import com.byazt.tmb.zw;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 975, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb extends st {
    public eb(Context context, zw zwVar, String str) {
        super(context, zwVar, str);
    }

    private void g() {
        if (z.k >= 5400 && k() && !this.jf) {
            com.byazt.uo.l.st(false, (com.byazt.vy.k) null, q());
        }
    }

    private void ix(com.byazt.vy.ix ixVar, Map<String, Object> map) {
        if (this.g == null) {
            return;
        }
        final ut<String, Object> st = new ut().st("itemClickListener", null).st("downloadButtonClickListener", com.byazt.th.k.st(ixVar)).st("hashCode", Integer.valueOf(q())).st(map);
        st.put("itemClickListener", com.byazt.th.k.st(new com.byazt.vy.eb() { // from class: com.byazt.pq.eb.3
            @Override // com.byazt.vy.eb
            public void onItemClick() {
                if (eb.this.ek || eb.this.l.sx()) {
                    com.byazt.uo.l.ix(1, eb.this.q());
                    st.remove("itemClickListener");
                    eb.this.g.apply(com.byazt.kz.k.st().st(17).st(Void.class).st(0, st).ix());
                } else {
                    Context context = eb.this.getContext();
                    String oc = eb.this.l.oc();
                    eb ebVar = eb.this;
                    com.byazt.hv.ut.st(context, oc, ebVar.l, ebVar.k, ebVar.mi());
                }
            }
        }));
        this.g.apply(com.byazt.kz.k.st().st(17).st(Void.class).st(0, st).ix());
    }

    private void re(JSONObject jSONObject, final boolean z) {
        g();
        if (getContext() == null || this.ix == null || !ax()) {
            return;
        }
        String str = this.k;
        com.byazt.uo.l.st(str, str, jSONObject, q());
        final ut<String, Object> st = new ut().st("downloadUrl", this.ix.ix()).st("hashCode", Integer.valueOf(q())).st("action_type_button", 2);
        zw zwVar = this.l;
        if (zwVar != null && !TextUtils.isEmpty(zwVar.yj())) {
            st.st("id", Long.valueOf(Double.valueOf(this.l.yj()).longValue()));
        }
        if (!k()) {
            st(st, z);
            return;
        }
        com.byazt.vy.ix ixVar = new com.byazt.vy.ix() { // from class: com.byazt.pq.eb.1
            @Override // com.byazt.suh.IDownloadButtonClickListener
            public void handleComplianceDialog(boolean z2) {
            }

            @Override // com.byazt.suh.IDownloadButtonClickListener
            public void handleMarketFailedComplianceDialog() {
                if (st == null) {
                    return;
                }
                com.byazt.uo.l.st(0, eb.this.q());
                eb.this.dm().st(eb.this.ek());
                st.remove("downloadButtonClickListener");
                if (eb.this.st((com.byazt.tmb.k) null, (com.byazt.vy.ix) null, st, z)) {
                    return;
                }
                eb.this.ix(st);
            }
        };
        com.byazt.uo.l.st(st, ixVar);
        if (st((com.byazt.tmb.k) null, ixVar, st, z)) {
            return;
        }
        st(st, ixVar);
    }

    @Override // com.byazt.sv.l
    public void eb() {
        if (this.ix == null) {
            return;
        }
        this.dm.set(false);
        Function<SparseArray<Object>, Object> function = this.g;
        if (function != null) {
            function.apply(com.byazt.kz.k.st().st(8).st(Void.class).st(0, new ut().st("force", Boolean.TRUE).st("hashCode", Integer.valueOf(q()))).ix());
        }
        iy();
    }

    @Override // com.byazt.pq.st
    public void f() {
        com.byazt.uo.l.st(this.k, this.l, (JSONObject) null, q());
        com.byazt.uo.l.st(this.l, q(), false);
        com.byazt.uo.l.st(this.k, q());
    }

    @Override // com.byazt.pq.st
    public synchronized void iy() {
        if (this.ix == null) {
            return;
        }
        this.dm.set(true);
        if (this.g != null) {
            this.g.apply(com.byazt.kz.k.st().st(5).st(Void.class).st(0, new ut().st("hashCode", Integer.valueOf(q())).st("downloadStatusChangeListener", com.byazt.th.k.st(this.x))).ix());
        }
    }

    @Override // com.byazt.pq.st, com.byazt.sv.l
    public boolean k() {
        Function<SparseArray<Object>, Object> function = this.g;
        return function != null && com.byazt.uo.l.st(function, q()) == 2;
    }

    @Override // com.byazt.sv.l
    public boolean mi() {
        return this.p;
    }

    @Override // com.byazt.pq.st
    public synchronized void sl() {
        try {
            if (this.ix == null) {
                return;
            }
            if (this.g != null && z.k >= 6400 && !z.dm()) {
                com.byazt.uo.l.st((com.byazt.vy.k) null, q());
            }
            AtomicBoolean atomicBoolean = this.dm;
            if (atomicBoolean != null && atomicBoolean.get()) {
                this.dm.set(false);
                if (this.g != null) {
                    this.g.apply(com.byazt.kz.k.st().st(4).st(Void.class).st(0, new ut().st("hashCode", Integer.valueOf(q()))).ix());
                }
            }
            m();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.byazt.sv.l
    public void k(boolean z) {
        this.p = z;
    }

    @Override // com.byazt.sv.l
    public void st(JSONObject jSONObject, boolean z) {
        re(jSONObject, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(final Map<String, Object> map, final com.byazt.vy.ix ixVar) {
        ix(true);
        lg.st(new Runnable() { // from class: com.byazt.pq.eb.2
            @Override // java.lang.Runnable
            public void run() {
                eb.this.st(ixVar, (Map<String, Object>) map);
            }
        }, this.l);
        this.jf = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix(final Map<String, Object> map) {
        int i = this.q;
        if (i == 1) {
            return;
        }
        if (i == 2) {
            com.byazt.id.mi.ix(new com.byazt.id.lg("tt_market_download_check") { // from class: com.byazt.pq.eb.5
                @Override // java.lang.Runnable
                public void run() {
                    x<com.byazt.zc.st> st = jf.st();
                    eb ebVar = eb.this;
                    com.byazt.tmb.k st2 = st.st(ebVar.l, ebVar.ix.ix());
                    if (st2 == null || !st2.mi()) {
                        return;
                    }
                    q.re().post(new Runnable() { // from class: com.byazt.pq.eb.5.1
                        @Override // java.lang.Runnable
                        public void run() {
                            AnonymousClass5 anonymousClass5 = AnonymousClass5.this;
                            eb.this.st((com.byazt.vy.ix) null, (Map<String, Object>) map);
                        }
                    });
                }
            });
        } else {
            st((com.byazt.vy.ix) null, map);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(com.byazt.vy.ix ixVar, Map<String, Object> map) {
        try {
            if (ixVar == null) {
                st(map);
                this.jf = false;
            } else {
                ix(ixVar, map);
                this.jf = false;
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.byazt.sv.l
    public void ix(boolean z) {
        if (z.k >= 5400 && z) {
            this.jf = true;
            if (k()) {
                try {
                    com.byazt.uo.l.st(true, com.byazt.uo.l.st(this.l, this.i), q());
                } catch (Throwable th) {
                    ax.l("xgcdl", "throwable", th);
                }
            }
        }
    }

    private void st(final Map<String, Object> map, final boolean z) {
        int i = this.q;
        if (i == 1) {
            dm.st(jf.getContext(), this.l, "jsb_1");
        } else if (i != 2) {
            st((com.byazt.tmb.k) null, map, z);
        } else {
            com.byazt.id.mi.ix(new com.byazt.id.lg("tt_download_check") { // from class: com.byazt.pq.eb.4
                @Override // java.lang.Runnable
                public void run() {
                    x<com.byazt.zc.st> st = jf.st();
                    eb ebVar = eb.this;
                    com.byazt.tmb.k st2 = st.st(ebVar.l, ebVar.ix.ix());
                    if (st2 == null || !st2.mi()) {
                        dm.st(jf.getContext(), eb.this.l, "jsb_2");
                    } else {
                        eb.this.st(st2, (Map<String, Object>) map, z);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(final com.byazt.tmb.k kVar, final Map<String, Object> map, final boolean z) {
        st(new com.byazt.vy.ix() { // from class: com.byazt.pq.eb.6
            @Override // com.byazt.suh.IDownloadButtonClickListener
            public void handleComplianceDialog(boolean z2) {
                if (z2 && eb.this.st(kVar, (com.byazt.vy.ix) null, (Map<String, Object>) map, z)) {
                    return;
                }
                eb.this.st((com.byazt.vy.ix) null, (Map<String, Object>) map);
            }

            @Override // com.byazt.suh.IDownloadButtonClickListener
            public void handleMarketFailedComplianceDialog() {
            }
        }, map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean st(com.byazt.tmb.k kVar, final com.byazt.vy.ix ixVar, final Map<String, Object> map, boolean z) {
        com.byazt.ewo.l dm = dm();
        if (!dm.k(z) || mi()) {
            return false;
        }
        if (st(getContext(), this.l, this.k)) {
            return true;
        }
        dm.st(kVar, this.k, this.ix.ix(), new com.byazt.qn.ix() { // from class: com.byazt.pq.eb.7
            @Override // com.byazt.qn.ix
            public void st() {
                if (eb.this.k()) {
                    eb.this.st((Map<String, Object>) map, ixVar);
                } else {
                    eb.this.st(ixVar, (Map<String, Object>) map);
                }
            }
        });
        return true;
    }
}
