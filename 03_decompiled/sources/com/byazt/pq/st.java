package com.byazt.pq;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.gx.m;
import com.byazt.hd.ab;
import com.byazt.hd.e;
import com.byazt.hd.i;
import com.byazt.hd.z;
import com.byazt.hv.ax;
import com.byazt.hv.iy;
import com.byazt.hv.jf;
import com.byazt.hv.ut;
import com.byazt.id.lg;
import com.byazt.iv.uh;
import com.byazt.nc.eb;
import com.byazt.nc.l;
import com.byazt.tmb.g;
import com.byazt.tmb.zw;
import com.byazt.tn.l;
import com.byazt.wmm.AdBaseConstants;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.umeng.commonsdk.framework.UMModuleRegister;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 975, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class st extends l implements ab.st {
    public ax e;
    public volatile Runnable f;
    public Function<SparseArray<Object>, Object> g;
    public volatile com.byazt.ewo.l gi;
    public boolean i;
    public final com.byazt.tmb.eb ix;
    public volatile boolean jf;
    public String k;
    public zw l;
    public HashSet<Integer> lg;
    public com.byazt.sv.eb m;
    public boolean p;
    public WeakReference<Context> st;
    public final String t;
    public final AtomicInteger eb = new AtomicInteger(1);
    public final AtomicBoolean re = new AtomicBoolean(false);
    public boolean mi = false;
    public final AtomicBoolean dm = new AtomicBoolean(false);
    public final ab v = new ab(Looper.getMainLooper(), this);
    public boolean sl = true;
    public boolean ax = false;
    public volatile boolean ek = false;
    public C0250st iy = new C0250st();
    public int q = 0;
    public List<iy> qj = new CopyOnWriteArrayList();
    public final com.byazt.vy.l x = new com.byazt.vy.l() { // from class: com.byazt.pq.st.1
        @Override // com.byazt.vy.l
        public void onDownloadActive(long j, long j2, String str) {
            st.this.eb.set(3);
            st.this.re.set(false);
            if (com.byazt.zq.ix.l()) {
                st stVar = st.this;
                stVar.st("onDownloadActive", j, j2, str, stVar.ix.l());
                return;
            }
            st stVar2 = st.this;
            com.byazt.sv.eb ebVar = stVar2.m;
            if (ebVar != null) {
                ebVar.st(j, j2, str, stVar2.ix.l());
            }
        }

        @Override // com.byazt.vy.l
        public void onDownloadFailed(long j, long j2, String str) {
            st.this.eb.set(5);
            if (com.byazt.zq.ix.l()) {
                st stVar = st.this;
                stVar.st("onDownloadFailed", j, j2, str, stVar.ix.l());
                return;
            }
            st stVar2 = st.this;
            com.byazt.sv.eb ebVar = stVar2.m;
            if (ebVar != null) {
                ebVar.l(j, j2, str, stVar2.ix.l());
            }
        }

        @Override // com.byazt.vy.l
        public void onDownloadFinished(long j, long j2, String str) {
            st.this.eb.set(6);
            if (com.byazt.zq.ix.l()) {
                st stVar = st.this;
                stVar.st("onDownloadFinished", j, j2, str, stVar.ix.l());
                return;
            }
            st stVar2 = st.this;
            com.byazt.sv.eb ebVar = stVar2.m;
            if (ebVar != null) {
                ebVar.st(j, str, stVar2.ix.l());
            }
        }

        @Override // com.byazt.vy.l
        public void onDownloadPaused(long j, long j2, String str) {
            st.this.eb.set(4);
            st.this.re.set(false);
            if (com.byazt.zq.ix.l()) {
                st stVar = st.this;
                stVar.st("onDownloadPaused", j, j2, str, stVar.ix.l());
                return;
            }
            st stVar2 = st.this;
            com.byazt.sv.eb ebVar = stVar2.m;
            if (ebVar != null) {
                ebVar.ix(j, j2, str, stVar2.ix.l());
            }
        }

        @Override // com.byazt.vy.l
        public void onDownloadStart() {
            st.this.eb.set(2);
            if (com.byazt.zq.ix.l()) {
                st.this.st("onIdle", 0L, 0L, (String) null, (String) null);
                return;
            }
            com.byazt.sv.eb ebVar = st.this.m;
            if (ebVar != null) {
                ebVar.st();
            }
        }

        @Override // com.byazt.qjk.DownloadStatusChangeListener
        public void onIdle() {
            st.this.eb.set(1);
            if (com.byazt.zq.ix.l()) {
                st.this.st("onIdle", 0L, 0L, (String) null, (String) null);
                return;
            }
            com.byazt.sv.eb ebVar = st.this.m;
            if (ebVar != null) {
                ebVar.st();
            }
        }

        @Override // com.byazt.vy.l
        public void onInstalled(long j, long j2, String str) {
            st.this.eb.set(7);
            st.this.re.set(true);
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            String str2 = str;
            if (com.byazt.zq.ix.l()) {
                st stVar = st.this;
                stVar.st("onInstalled", j, j2, str2, stVar.ix.l());
                return;
            }
            st stVar2 = st.this;
            com.byazt.sv.eb ebVar = stVar2.m;
            if (ebVar != null) {
                ebVar.st(str2, stVar2.ix.l());
            }
        }
    };

    @com.byazt.od.st(st = {0, 1, 975, 230})
    /* renamed from: com.byazt.pq.st$st, reason: collision with other inner class name */
    public class C0250st extends lg {
        public String eb;
        public long ix;
        public String k;
        public long l;
        public String st;

        public C0250st() {
            super("DownloadCallbackRunnable");
        }

        public void ix(long j) {
            this.l = j;
        }

        public void l(String str) {
            this.eb = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                st.this.lg().st(st.this.t, this.st, this.ix, this.l, this.k, this.eb);
            } catch (Throwable unused) {
            }
        }

        public void st(String str) {
            this.st = str;
        }

        public void ix(String str) {
            this.k = str;
        }

        public void st(long j) {
            this.ix = j;
        }

        public C0250st(String str, long j, long j2, String str2, String str3) {
            super("DownloadCallbackRunnable");
            this.st = str;
            this.ix = j;
            this.l = j2;
            this.k = str2;
            this.eb = str3;
        }
    }

    public st(Context context, zw zwVar, String str) {
        this.st = new WeakReference<>(context);
        this.l = zwVar;
        com.byazt.tmb.eb iv = zwVar.iv();
        this.ix = iv;
        str = TextUtils.isEmpty(str) ? uh.ix(zwVar) : str;
        this.k = TextUtils.isEmpty(str) ? "embeded_ad" : str;
        this.t = zwVar.hashCode() + zwVar.kr();
        this.g = com.byazt.hv.dm.iy().j();
        if (iv == null) {
            return;
        }
        if (jf.getContext() == null) {
            jf.st(context);
        }
        this.m = new com.byazt.sv.eb();
        st();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        if (com.byazt.zq.ix.l()) {
            com.byazt.id.mi.l().execute(new Runnable() { // from class: com.byazt.pq.st.4
                @Override // java.lang.Runnable
                public void run() {
                    ax st = ax.st.st(com.byazt.ch.st.st(jf.getContext()).st(3));
                    try {
                        synchronized (st.this.qj) {
                            if (st != null) {
                                try {
                                    if (st.this.qj.size() > 0) {
                                        Iterator it = st.this.qj.iterator();
                                        while (it.hasNext()) {
                                            st.ix(st.this.t, (iy) it.next());
                                        }
                                        st.this.qj.clear();
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                    } catch (RemoteException e) {
                        com.byazt.hd.ax.st(e);
                    }
                }
            });
        }
    }

    private void jf() {
        if (this.ax) {
            return;
        }
        this.ax = true;
        st(4, new l.st() { // from class: com.byazt.pq.st.9
            @Override // com.byazt.tn.l.st
            public boolean st(int i, String str, String str2, String str3, Object obj) {
                if (i != 4) {
                    return true;
                }
                if ("market_click_open".equals(str3) || "applink_click".equals(str3)) {
                    com.byazt.hv.ix.st().put("save_jump_success_time", System.currentTimeMillis());
                    com.byazt.hv.ix.st().put("save_jump_success_ad_tag", str2);
                    com.byazt.hv.ix.st().put("save_dpl_success_materialmeta", str);
                }
                return true;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mi(final JSONObject jSONObject, final boolean z) {
        int st = com.byazt.qd.ix.st().st(this.l, new com.byazt.zr.l() { // from class: com.byazt.pq.st.10
            @Override // com.byazt.zr.l
            public void st(int i) {
                st.this.dm(jSONObject, z);
            }
        }, this.k);
        if (st == 1 || st == 2) {
            return;
        }
        dm(jSONObject, z);
    }

    public boolean ax() {
        if (this.g == null || g.g(this.l) == 1) {
            return true;
        }
        if (jf.ix().lk()) {
            String str = "已下载%d%%，可在通知栏暂停或取消";
            try {
                str = String.format("已下载%d%%，可在通知栏暂停或取消", Integer.valueOf(this.x.getCurrentPercent()));
            } catch (Exception unused) {
            }
            return st(str, true);
        }
        if (g.v(this.l)) {
            return true;
        }
        return st("应用正在下载...", false);
    }

    public com.byazt.ewo.l dm() {
        if (this.gi == null) {
            synchronized (this) {
                try {
                    if (this.gi == null) {
                        this.gi = new com.byazt.ewo.l(getContext(), this.l);
                    }
                } finally {
                }
            }
        }
        return this.gi;
    }

    public boolean e() {
        zw zwVar = this.l;
        return (zwVar == null || this.ix == null || g.mi(zwVar) != 3 || this.ix.st() == null) ? false : true;
    }

    public void eb(boolean z) {
        if (z) {
            com.byazt.zc.k.ix(this.l, this.k, "quickapp_success");
        } else {
            com.byazt.zc.k.ix(this.l, this.k, "quickapp_fail");
        }
    }

    public com.byazt.ewo.st ek() {
        return k() ? new com.byazt.ewo.eb() : this.ek ? new com.byazt.ewo.k() : new com.byazt.ewo.ix();
    }

    public abstract void f();

    public Context getContext() {
        Context context;
        try {
            WeakReference<Context> weakReference = this.st;
            return (weakReference == null || (context = weakReference.get()) == null) ? jf.getContext() : context;
        } catch (Throwable unused) {
            return jf.getContext();
        }
    }

    public abstract void iy();

    public void k(JSONObject jSONObject, boolean z) {
        re(jSONObject, z);
        this.re.set(true);
    }

    @Override // com.byazt.sv.l
    public abstract boolean k();

    public boolean l(JSONObject jSONObject, boolean z) {
        if (this.eb.get() == 1) {
            if (e.l(getContext()) == 0) {
                try {
                    z.st(getContext(), i.st(getContext(), "tt_no_network"), 0);
                } catch (Exception unused) {
                }
            } else {
                if (uh.gi()) {
                    uh.st(this.ek, this.l, this.k, mi());
                }
                k(jSONObject, z);
            }
            return true;
        }
        if (uh.gi()) {
            uh.st(this.ek, this.l, this.k, mi());
        }
        st(jSONObject, z);
        if (this.eb.get() == 3 || this.eb.get() == 4) {
            this.re.set(false);
            return false;
        }
        if (this.eb.get() != 6) {
            return false;
        }
        this.re.set(true);
        return false;
    }

    public ax lg() {
        if (this.e == null) {
            this.e = ax.st.st(com.byazt.ch.st.st(jf.getContext()).st(3));
        }
        return this.e;
    }

    public void m() {
        if (this.st == null) {
            return;
        }
        Context context = getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null || !com.byazt.hv.dm.iy().st(activity)) {
            g();
        } else {
            ix(activity);
        }
    }

    public void re(boolean z) {
        this.ek = z;
    }

    public abstract void sl();

    public int t() {
        return this.eb.get();
    }

    public boolean v() {
        if (this.l.ps() != null) {
            String ix = this.l.ps().ix();
            if (!TextUtils.isEmpty(ix)) {
                com.byazt.tmb.iy.st((String) null);
                Uri parse = Uri.parse(ix);
                Intent intent = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL);
                intent.setData(parse);
                uh.l(intent);
                if (this.ek) {
                    com.byazt.zc.k.ix(this.l, this.k, "lp_open_dpl", st(ix));
                }
                if (uh.st(intent)) {
                    try {
                        uh.st(this.ek, this.l, this.k, mi());
                        if (!st(this.k, "open_url_app", this.l)) {
                            HashMap hashMap = new HashMap();
                            hashMap.put("source", "DMLibManager");
                            com.byazt.zc.k.dm(this.l, this.k, "open_url_app", hashMap);
                        }
                        com.byazt.hd.ix.startActivity(getContext(), intent, TextUtils.equals("main", UMModuleRegister.INNER));
                        com.byazt.zc.dm.st().st(this.l, this.k, this.ek, mi());
                        if (this.ek) {
                            com.byazt.zc.k.st(this.l, this.k, "lp_openurl", (Throwable) null);
                            com.byazt.zc.k.st(this.l, this.k, "lp_deeplink_success_realtime", (Throwable) null);
                        } else {
                            com.byazt.zc.k.st(this.l, this.k, "deeplink_success_realtime", (Throwable) null);
                        }
                        return true;
                    } catch (Throwable th) {
                        if (!TextUtils.isEmpty(this.l.oc())) {
                            ut.st(getContext(), this.l.oc(), this.l, this.k, mi());
                        }
                        if (this.ek) {
                            com.byazt.zc.k.l(this.l, this.k, "lp_openurl_failed");
                            st(this.l, this.k, "lp_deeplink_fail_realtime", th);
                        } else {
                            st(this.l, this.k, "deeplink_fail_realtime", th);
                        }
                        return false;
                    }
                }
                if (this.ek) {
                    com.byazt.zc.k.l(this.l, this.k, "lp_openurl_failed");
                    st(this.l, this.k, "lp_deeplink_fail_realtime", null);
                } else {
                    st(this.l, this.k, "deeplink_fail_realtime", null);
                }
            }
            if (this.eb.get() != 4 && this.eb.get() != 3 && (!this.mi || this.re.get())) {
                this.mi = true;
                if (!st(this.k, "open_fallback_url", this.l)) {
                    com.byazt.zc.k.dm(this.l, this.k, "open_fallback_url", null);
                }
            }
        }
        return false;
    }

    private void re(JSONObject jSONObject, boolean z) {
        st(jSONObject, z);
    }

    private void ix(Activity activity) {
        com.byazt.iv.st k = com.byazt.hv.dm.iy().k();
        if (k != null && this.f == null) {
            this.f = new Runnable() { // from class: com.byazt.pq.st.3
                @Override // java.lang.Runnable
                public void run() {
                    st.this.g();
                    st.this.f = null;
                }
            };
            k.st(activity, this.f);
        }
    }

    public void eb(JSONObject jSONObject, boolean z) {
        if (v()) {
            this.re.set(true);
            return;
        }
        if (!this.ek && this.l.iv() == null && this.l.oc() != null && !this.l.qi()) {
            ut.st(getContext(), this.l.oc(), this.l, this.k, mi());
        } else if (mi(z)) {
            this.re.set(true);
        } else {
            if (this.l.qi()) {
                return;
            }
            ix(jSONObject, z);
        }
    }

    @Override // com.byazt.sv.l
    public Map<String, Object> re() {
        return new HashMap();
    }

    @Override // com.byazt.sv.l
    public void st() {
        f();
        iy();
    }

    public boolean mi(boolean z) {
        if (this.ix == null || !e()) {
            return false;
        }
        boolean st = st(getContext(), this.ix.st(), this.l, this.k, this.ek);
        if (st) {
            Message obtain = Message.obtain();
            obtain.what = 9;
            obtain.obj = Boolean.valueOf(z);
            this.v.sendMessageDelayed(obtain, 3000L);
            com.byazt.hv.ix.st().put("save_jump_success_time", System.currentTimeMillis());
            com.byazt.hv.ix.st().put("save_jump_success_ad_tag", this.k);
            com.byazt.hv.ix.st().put("save_dpl_success_materialmeta", this.l.cb().toString());
        } else {
            eb(false);
        }
        return st;
    }

    @Override // com.byazt.sv.l
    public void st(com.byazt.sv.st stVar) {
        st(stVar, true);
    }

    @Override // com.byazt.sv.l
    public void st(com.byazt.sv.st stVar, boolean z) {
        if (stVar == null) {
            return;
        }
        com.byazt.sv.eb ebVar = this.m;
        if (ebVar != null) {
            ebVar.st(stVar);
        }
        if (z) {
            ix(stVar);
        }
        iy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dm(final JSONObject jSONObject, final boolean z) {
        com.byazt.qd.ix st = com.byazt.qd.ix.st();
        HashMap hashMap = new HashMap(1);
        hashMap.put("event_tag", this.k);
        if ((st.st(getContext(), this.l, hashMap) & 255) == 0) {
            com.byazt.hv.ix.st().put("save_jump_success_time", System.currentTimeMillis());
            com.byazt.hv.ix.st().put("save_jump_success_ad_tag", this.k);
            com.byazt.hv.ix.st().put("save_dpl_success_materialmeta", this.l.cb().toString());
            return;
        }
        dm().st(ek(), this.l);
        boolean st2 = com.byazt.nc.eb.st();
        if (st2) {
            com.byazt.nc.eb.st(false);
        }
        if (!st2) {
            if (new com.byazt.nc.eb(this.l, getContext()).st(this.k).st(uh.l(this.k)).ix(this.ek).st(new eb.st() { // from class: com.byazt.pq.st.2
                @Override // com.byazt.nc.eb.st
                public void ix() {
                    st.this.eb(jSONObject, z);
                }

                @Override // com.byazt.nc.eb.st
                public void st() {
                    com.byazt.hv.ix.st().put("save_jump_success_time", System.currentTimeMillis());
                    com.byazt.hv.ix.st().put("save_jump_success_ad_tag", st.this.k);
                    com.byazt.hv.ix.st().put("save_dpl_success_materialmeta", st.this.l.cb().toString());
                }
            })) {
                return;
            }
            eb(jSONObject, z);
            return;
        }
        eb(jSONObject, z);
    }

    public void ix(final com.byazt.sv.st stVar) {
        if (!com.byazt.zq.ix.l() || stVar == null) {
            return;
        }
        com.byazt.id.mi.l().execute(new Runnable() { // from class: com.byazt.pq.st.5
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.ch.st st = com.byazt.ch.st.st(jf.getContext());
                com.byazt.wv.re reVar = new com.byazt.wv.re(stVar);
                ax st2 = ax.st.st(st.st(3));
                if (st2 != null) {
                    try {
                        st2.st(st.this.t, reVar);
                        synchronized (st.this.qj) {
                            st.this.qj.add(reVar);
                        }
                    } catch (RemoteException e) {
                        com.byazt.hd.ax.st(e);
                    }
                }
            }
        });
    }

    public void ix(JSONObject jSONObject, boolean z) {
        com.byazt.tmb.eb ebVar = this.ix;
        if (ebVar == null || ebVar.ix() == null) {
            return;
        }
        l(jSONObject, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [com.byazt.vy.st] */
    @Override // com.byazt.sv.l
    public void st(int i, l.st stVar) {
        if (this.lg == null) {
            this.lg = new HashSet<>();
        }
        this.lg.add(Integer.valueOf(i));
        if (this.g != null) {
            if (!com.byazt.th.k.ix(com.byazt.hv.z.k)) {
                stVar = new com.byazt.vy.st(stVar);
            }
            this.g.apply(com.byazt.kz.k.st().st(9).st(Void.class).st(0, new com.byazt.iv.ut().st("hid", Integer.valueOf(i)).st("id", Integer.valueOf(i)).st("onEventLogHandler", stVar).st("hashCode", Integer.valueOf(q()))).ix());
        }
    }

    @Override // com.byazt.sv.l
    public void ix() {
        if (jf.getContext() == null) {
            jf.st(getContext());
        }
        iy();
    }

    @Override // com.byazt.sv.l
    public void l() {
        com.byazt.sv.eb ebVar = this.m;
        if (ebVar != null) {
            ebVar.ix();
        }
        sl();
        HashSet<Integer> hashSet = this.lg;
        if (hashSet != null && hashSet.size() > 0) {
            HashSet hashSet2 = new HashSet();
            hashSet2.addAll(this.lg);
            this.lg.clear();
            final Iterator it = hashSet2.iterator();
            com.byazt.nf.mi.st(new lg("remove_log_hanlder") { // from class: com.byazt.pq.st.6
                @Override // java.lang.Runnable
                public void run() {
                    while (it.hasNext()) {
                        Integer num = (Integer) it.next();
                        num.intValue();
                        Function<SparseArray<Object>, Object> function = st.this.g;
                        if (function != null) {
                            function.apply(com.byazt.kz.k.st().st(3).st(Void.class).st(0, new com.byazt.iv.ut().st("hid", num).st("hashCode", Integer.valueOf(st.this.q()))).ix());
                        }
                        it.remove();
                    }
                }
            });
        }
        WeakReference<Context> weakReference = this.st;
        if (weakReference != null) {
            weakReference.clear();
            this.st = null;
        }
        this.gi = null;
    }

    public String st(String str) {
        Uri parse;
        return (TextUtils.isEmpty(str) || (parse = Uri.parse(str)) == null || TextUtils.isEmpty(parse.getScheme())) ? "" : parse.getScheme().toLowerCase(Locale.US);
    }

    @Override // com.byazt.sv.l
    public void l(boolean z) {
        this.i = z;
    }

    public void st(zw zwVar, String str, String str2, Throwable th) {
        if (k()) {
            return;
        }
        com.byazt.zc.k.st(zwVar, str, str2, th);
    }

    public boolean st(String str, String str2, zw zwVar) {
        if (this.g != null) {
            Object apply = this.g.apply(com.byazt.kz.k.st().st(2).st(Boolean.class).st(0, new com.byazt.iv.ut().st("tagIntercept", str).st("label", str2).st("hashCode", Integer.valueOf(q())).st("meta", zwVar.cb().toString())).ix());
            if (apply != null && ((Boolean) apply).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public void st(Map<String, Object> map) {
        Function<SparseArray<Object>, Object> function = this.g;
        if (function != null) {
            function.apply(com.byazt.kz.k.st().st(16).st(Void.class).st(0, map).ix());
        }
    }

    @Override // com.byazt.sv.l
    public void st(Activity activity) {
        if (activity == null) {
            return;
        }
        this.st = new WeakReference<>(activity);
        iy();
    }

    public void st(Message message) {
        if (message.what != 9) {
            return;
        }
        if (com.byazt.hv.dm.iy() != null && !com.byazt.hv.dm.iy().st()) {
            eb(false);
            if (this.sl) {
                Object obj = message.obj;
                ix(uh.i(this.l), obj instanceof Boolean ? ((Boolean) obj).booleanValue() : false);
                return;
            }
            return;
        }
        eb(true);
    }

    @Override // com.byazt.sv.l
    public void st(int i) {
        this.q = i;
    }

    public void st(String str, long j, long j2, String str2, String str3) {
        C0250st c0250st = this.iy;
        if (c0250st == null) {
            this.iy = new C0250st(str, j, j2, str2, str3);
        } else {
            c0250st.st(str);
            this.iy.st(j);
            this.iy.ix(j2);
            this.iy.ix(str2);
            this.iy.l(str3);
        }
        com.byazt.id.mi.l().execute(this.iy);
    }

    private boolean st(final String str, final boolean z) {
        Object apply = this.g.apply(com.byazt.kz.k.st().st(6).st(Boolean.class).st(0, new com.byazt.iv.ut().st("downloadUrl", this.ix.ix()).st("hashCode", Integer.valueOf(q()))).ix());
        if (apply == null || !((Boolean) apply).booleanValue()) {
            return true;
        }
        com.byazt.nf.mi.st(new Runnable() { // from class: com.byazt.pq.st.7
            @Override // java.lang.Runnable
            public void run() {
                if (z) {
                    z.ix(st.this.getContext(), str, 0, 17, 0, 0);
                } else {
                    z.st(st.this.getContext(), str, 0);
                }
            }
        });
        return false;
    }

    @Override // com.byazt.sv.l
    public void st(final zw zwVar, final boolean z) {
        if (getContext() == null) {
            return;
        }
        this.l = zwVar;
        jf();
        if (com.byazt.nc.l.st(this.l, false) && !m.eb(this.l) && !m.k(this.l)) {
            new com.byazt.nc.l(this.l, getContext()).st(this.k).st(new l.st() { // from class: com.byazt.pq.st.8
                @Override // com.byazt.nc.l.st
                public void st() {
                    st.this.mi(uh.i(zwVar), z);
                }
            });
        } else {
            mi(uh.i(zwVar), z);
        }
    }

    public boolean st(Context context, String str, zw zwVar, String str2, boolean z) {
        if (context == null) {
            return false;
        }
        try {
            uh.st(z, zwVar, str2, mi());
            Uri parse = Uri.parse(str);
            Intent intent = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL);
            intent.setData(parse);
            intent.addFlags(268435456);
            intent.putExtra(AdBaseConstants.MARKET_OPEN_INTENT_OPEN_URL, str);
            context.startActivity(intent);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
