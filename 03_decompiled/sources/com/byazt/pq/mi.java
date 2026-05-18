package com.byazt.pq;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.hv.jf;
import com.byazt.hv.z;
import com.byazt.id.lg;
import com.byazt.iv.uh;
import com.byazt.iv.ut;
import com.byazt.tmb.g;
import com.byazt.tmb.iy;
import com.byazt.tmb.zw;
import com.byazt.tn.l;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 975, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class mi extends l {
    public volatile boolean dm;
    public String ix;
    public String k;
    public final zw l;
    public volatile com.byazt.ewo.l mi;
    public WeakReference<Context> st;
    public int re = 0;
    public boolean lg = false;
    public boolean m = false;
    public Function<SparseArray<Object>, Object> eb = com.byazt.hv.dm.iy().j();

    public mi(Context context, String str, zw zwVar, String str2) {
        this.st = new WeakReference<>(context);
        this.l = zwVar;
        this.k = str2;
        this.ix = str;
        st();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean ax() {
        return e() || ek();
    }

    private boolean e() {
        zw zwVar = this.l;
        if (zwVar == null || zwVar.ps() == null) {
            return false;
        }
        String ix = this.l.ps().ix();
        if (TextUtils.isEmpty(ix)) {
            return false;
        }
        iy.st((String) null);
        Uri parse = Uri.parse(ix);
        Intent intent = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL);
        intent.setData(parse);
        if (!uh.st(intent)) {
            return false;
        }
        if (!(getContext() instanceof Activity)) {
            intent.addFlags(268435456);
        }
        try {
            getContext().startActivity(intent);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    private boolean ek() {
        zw zwVar = this.l;
        com.byazt.tmb.re yx = zwVar != null ? zwVar.yx() : null;
        String t = yx != null ? yx.t() : "";
        Intent ix = TextUtils.isEmpty(t) ? null : uh.ix(getContext(), t);
        if (ix != null && uh.st(t)) {
            try {
                getContext().startActivity(ix);
                return true;
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    private boolean f() {
        if (this.eb == null) {
            return false;
        }
        Object apply = this.eb.apply(com.byazt.kz.k.st().st(6).st(Boolean.class).st(0, new ut().st("downloadUrl", this.ix).st("hashCode", Integer.valueOf(q()))).ix());
        return apply != null && ((Boolean) apply).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        final Map<String, Object> jf = jf();
        if (!k()) {
            st(16, jf);
        } else {
            com.byazt.uo.l.st(jf, new com.byazt.vy.ix() { // from class: com.byazt.pq.mi.4
                @Override // com.byazt.suh.IDownloadButtonClickListener
                public void handleComplianceDialog(boolean z) {
                }

                @Override // com.byazt.suh.IDownloadButtonClickListener
                public void handleMarketFailedComplianceDialog() {
                    if (jf == null) {
                        return;
                    }
                    com.byazt.uo.l.st(0, mi.this.q());
                    mi.this.dm().st(mi.this.lg());
                    jf.remove("downloadButtonClickListener");
                    if (mi.this.t()) {
                        return;
                    }
                    mi.this.st((com.byazt.tmb.k) null);
                }
            });
            st(jf);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Context getContext() {
        Context context;
        try {
            WeakReference<Context> weakReference = this.st;
            return (weakReference == null || (context = weakReference.get()) == null) ? jf.getContext() : context;
        } catch (Throwable unused) {
            return jf.getContext();
        }
    }

    private void i() {
        if (z.k >= 5400 && k() && !this.dm) {
            com.byazt.uo.l.st(false, (com.byazt.vy.k) null, q());
        }
    }

    private boolean iy() {
        if (this.eb == null || g.g(this.l) == 1) {
            return true;
        }
        if (jf.ix().lk()) {
            return st("正在下载，可在通知栏暂停或取消", true);
        }
        if (g.v(this.l)) {
            return true;
        }
        return st("应用正在下载...", false);
    }

    private Map<String, Object> jf() {
        long longValue = Double.valueOf(this.l.yj()).longValue();
        return sl() ? new ut().st("userAgent", null).st("isDisableDialog", Boolean.TRUE).st("downloadStatusChangeListener", null).st("action_type_button", 2).st("id", Long.valueOf(longValue)).st("hashCode", Integer.valueOf(q())) : new ut().st("downloadUrl", this.ix).st("hashCode", Integer.valueOf(q())).st("id", Long.valueOf(longValue)).st("action_type_button", 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.byazt.ewo.st lg() {
        return k() ? new com.byazt.ewo.eb() : new com.byazt.ewo.k();
    }

    private synchronized void m() {
        try {
            if (this.eb == null) {
                return;
            }
            if (z.k >= 6400 && !z.dm()) {
                com.byazt.uo.l.st((com.byazt.vy.k) null, q());
            }
            if (sl()) {
                this.eb.apply(com.byazt.kz.k.st().st(18).st(Boolean.class).st(0, new ut().st("hashCode", Integer.valueOf(q()))).ix());
            } else {
                this.eb.apply(com.byazt.kz.k.st().st(4).st(Void.class).st(0, new ut().st("hashCode", Integer.valueOf(q()))).ix());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private boolean sl() {
        zw zwVar = this.l;
        if (zwVar != null) {
            return g.st(zwVar);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean t() {
        int i = this.re;
        if (i != 1) {
            if (i != 2) {
                return false;
            }
            com.byazt.id.mi.ix(new lg("tt_download_check") { // from class: com.byazt.pq.mi.1
                @Override // java.lang.Runnable
                public void run() {
                    com.byazt.tmb.k st = jf.st().st(mi.this.l, mi.this.ix);
                    if (st == null || !st.mi()) {
                        dm.st(jf.getContext(), mi.this.l, "web_2");
                        return;
                    }
                    com.byazt.tmb.re st2 = dm.st(st.dm());
                    com.byazt.tmb.re yx = mi.this.l.yx();
                    if (yx == null) {
                        mi.this.l.st(st2);
                    } else {
                        yx.m(st2.ax());
                        yx.ix(st2.eb());
                        yx.k(st2.mi());
                        yx.ix(st2.sl());
                        yx.eb(st2.dm());
                        yx.lg(st2.t());
                        yx.l(st2.re());
                        yx.re(st2.lg());
                        yx.mi(st2.m());
                        yx.dm(st2.v());
                        st2 = yx;
                    }
                    if (mi.this.ax()) {
                        return;
                    }
                    mi.this.st(st2.re(), st2.ax(), st2.t());
                    mi.this.st(st);
                }
            });
            return true;
        }
        if (ax()) {
            return true;
        }
        dm.st(jf.getContext(), this.l, "web_1");
        return true;
    }

    private synchronized void v() {
        if (this.eb == null) {
            return;
        }
        if (!sl()) {
            this.eb.apply(com.byazt.kz.k.st().st(5).st(Void.class).st(0, new ut().st("hashCode", Integer.valueOf(q()))).ix());
            return;
        }
        ut utVar = new ut();
        utVar.st("hashCode", Integer.valueOf(q()));
        Object apply = this.eb.apply(com.byazt.kz.k.st().st(19).st(Boolean.class).st(0, utVar).ix());
        if (apply != null && ((Boolean) apply).booleanValue()) {
            this.eb.apply(com.byazt.kz.k.st().st(14).st(Boolean.class).st(0, new ut().st("hashCode", Integer.valueOf(q()))).ix());
        }
    }

    @Override // com.byazt.sv.l
    public void st(int i, l.st stVar) {
    }

    public com.byazt.ewo.l dm() {
        if (this.mi == null) {
            synchronized (this) {
                try {
                    if (this.mi == null) {
                        this.mi = new com.byazt.ewo.l(getContext(), this.l);
                    }
                } finally {
                }
            }
        }
        return this.mi;
    }

    @Override // com.byazt.sv.l
    public void eb() {
        Function<SparseArray<Object>, Object> function = this.eb;
        if (function != null) {
            function.apply(com.byazt.kz.k.st().st(8).st(Void.class).st(0, new ut().st("force", Boolean.TRUE).st("hashCode", Integer.valueOf(q()))).ix());
        }
    }

    @Override // com.byazt.sv.l
    public void ix() {
        v();
    }

    @Override // com.byazt.sv.l
    public boolean k() {
        Function<SparseArray<Object>, Object> function = this.eb;
        return function != null && com.byazt.uo.l.st(function, q()) == 2;
    }

    @Override // com.byazt.sv.l
    public void l() {
        m();
        WeakReference<Context> weakReference = this.st;
        if (weakReference != null) {
            weakReference.clear();
            this.st = null;
        }
        this.mi = null;
    }

    @Override // com.byazt.sv.l
    public boolean mi() {
        return this.m;
    }

    @Override // com.byazt.sv.l
    public Map<String, Object> re() {
        return new HashMap();
    }

    @Override // com.byazt.sv.l
    public void st(Activity activity) {
    }

    private boolean ix(com.byazt.tmb.k kVar) {
        com.byazt.ewo.l dm = dm();
        if (!dm.k(false) || mi() || f()) {
            return false;
        }
        if (st(getContext(), this.l, this.k)) {
            return true;
        }
        dm.st(kVar, this.k, this.ix, new com.byazt.qn.ix() { // from class: com.byazt.pq.mi.2
            @Override // com.byazt.qn.ix
            public void st() {
                mi.this.g();
                mi.this.ix(true);
            }
        });
        return true;
    }

    @Override // com.byazt.sv.l
    public void st(com.byazt.sv.st stVar) {
    }

    @Override // com.byazt.sv.l
    public void k(boolean z) {
        this.m = z;
    }

    @Override // com.byazt.sv.l
    public void st(com.byazt.sv.st stVar, boolean z) {
    }

    @Override // com.byazt.sv.l
    public void st(zw zwVar, boolean z) {
    }

    @Override // com.byazt.sv.l
    public void l(boolean z) {
        this.lg = z;
    }

    @Override // com.byazt.sv.l
    public void ix(boolean z) {
        if (z.k >= 5400 && z) {
            this.dm = true;
            if (k()) {
                com.byazt.uo.l.st(true, com.byazt.uo.l.st(this.l, this.lg), q());
            }
        }
    }

    @Override // com.byazt.sv.l
    public void st() {
        com.byazt.uo.l.st(this.ix, this.k, this.l, (JSONObject) null, q());
        com.byazt.uo.l.st(this.l, q(), uh.dw(this.l));
        com.byazt.uo.l.st(this.k, q());
        v();
    }

    @Override // com.byazt.sv.l
    public void st(JSONObject jSONObject, boolean z) {
        dm().st(lg());
        if (iy()) {
            if (k() || !t()) {
                st((com.byazt.tmb.k) null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(String str, String str2, String str3) {
        if (this.eb == null) {
            return;
        }
        this.eb.apply(com.byazt.kz.k.st().st(24).st(Boolean.class).st(0, new ut().st("appIcon", str).st("appName", str2).st("hashCode", Integer.valueOf(q())).st(CommonConstant.ReqAccessTokenParam.PACKAGE_NAME, str3)).ix());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(com.byazt.tmb.k kVar) {
        i();
        if (ix(kVar)) {
            return;
        }
        g();
    }

    private boolean st(final String str, final boolean z) {
        if (!f()) {
            return true;
        }
        com.byazt.nf.mi.st(new Runnable() { // from class: com.byazt.pq.mi.3
            @Override // java.lang.Runnable
            public void run() {
                if (z) {
                    com.byazt.hd.z.ix(mi.this.getContext(), str, 0, 17, 0, 0);
                } else {
                    com.byazt.hd.z.st(mi.this.getContext(), str, 0);
                }
            }
        });
        return false;
    }

    private void st(final Map<String, Object> map) {
        com.byazt.ln.lg.st(new Runnable() { // from class: com.byazt.pq.mi.5
            @Override // java.lang.Runnable
            public void run() {
                mi.this.st(17, (Map<String, Object>) map);
            }
        }, this.l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(final int i, final Map<String, Object> map) {
        try {
            if (this.eb == null) {
                return;
            }
            if (sl()) {
                this.eb.apply(com.byazt.kz.k.st().st(13).st(Void.class).st(0, map).ix());
                this.dm = false;
            } else {
                map.put("itemClickListener", com.byazt.th.k.st(new com.byazt.vy.eb() { // from class: com.byazt.pq.mi.6
                    @Override // com.byazt.vy.eb
                    public void onItemClick() {
                        com.byazt.uo.l.ix(1, mi.this.q());
                        map.remove("itemClickListener");
                        mi.this.eb.apply(com.byazt.kz.k.st().st(i).st(Void.class).st(0, map).ix());
                    }
                }));
                this.eb.apply(com.byazt.kz.k.st().st(i).st(Void.class).st(0, map).ix());
                this.dm = false;
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.byazt.sv.l
    public void st(int i) {
        this.re = i;
    }
}
