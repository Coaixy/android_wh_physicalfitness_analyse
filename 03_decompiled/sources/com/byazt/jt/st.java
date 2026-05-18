package com.byazt.jt;

import android.content.Context;
import android.content.SharedPreferences;
import android.location.Address;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.byazt.hd.ab;
import com.byazt.hd.ax;
import com.byazt.hd.q;
import com.byazt.id.m;
import com.byazt.kf.st;
import com.heytap.mcssdk.constant.a;
import com.igexin.push.config.c;
import com.tianmu.http.constant.HttpConstant;
import java.io.IOException;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 664, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st implements ab.st {
    public static boolean dm;
    public static ThreadPoolExecutor lg;
    public int ax;
    public final boolean ix;
    public com.byazt.kf.st t;
    public final Context v;
    public volatile boolean l = false;
    public boolean k = true;
    public boolean eb = false;
    public long re = 0;
    public long mi = 0;
    public AtomicBoolean m = new AtomicBoolean(false);
    public volatile boolean sl = false;
    public final ab st = com.byazt.uf.st.st().st(this, "tt-net");

    public st(Context context, int i) {
        this.v = context;
        this.ix = q.st(context);
        this.ax = i;
    }

    private boolean dm() {
        String[] re = re();
        if (re != null && re.length != 0) {
            st(0);
        }
        return false;
    }

    private void k(boolean z) {
        if (this.eb) {
            return;
        }
        if (this.k) {
            this.k = false;
            this.re = 0L;
            this.mi = 0L;
        }
        long j = z ? 360000L : a.g;
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.re > j) {
            if (currentTimeMillis - this.mi > c.l || !this.sl) {
                l();
            }
        }
    }

    private com.byazt.kf.st lg() {
        if (this.t == null) {
            st.C0201st c0201st = new st.C0201st();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            this.t = c0201st.st(10L, timeUnit).ix(10L, timeUnit).l(10L, timeUnit).st();
        }
        return this.t;
    }

    public static ThreadPoolExecutor mi() {
        if (lg == null) {
            synchronized (st.class) {
                try {
                    if (lg == null) {
                        com.byazt.yo.k kVar = new com.byazt.yo.k(2, 2, 20L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new m("tnc/AppConfig"));
                        lg = kVar;
                        kVar.allowCoreThreadTimeOut(true);
                    }
                } finally {
                }
            }
        }
        return lg;
    }

    public void eb() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        try {
            if (this.ix) {
                k();
            } else {
                ix();
            }
        } catch (Throwable unused) {
        }
    }

    public Context getContext() {
        return this.v;
    }

    public boolean l() {
        com.byazt.fa.l.ix("TNCManager", "doRefresh: updating state " + this.m.get());
        mi().execute(new Runnable() { // from class: com.byazt.jt.st.2
            @Override // java.lang.Runnable
            public void run() {
                boolean st = com.byazt.fa.re.st(st.this.v);
                if (st) {
                    st.this.mi = System.currentTimeMillis();
                    if (st.this.m.compareAndSet(false, true)) {
                        st.this.l(st);
                    } else {
                        com.byazt.fa.l.ix("TNCManager", "doRefresh, already running");
                    }
                }
            }
        });
        return true;
    }

    public String[] re() {
        String[] re = mi.st().st(this.ax).k() != null ? mi.st().st(this.ax).k().re() : null;
        return (re == null || re.length <= 0) ? new String[0] : re;
    }

    public static void ix(boolean z) {
        dm = z;
    }

    public void l(boolean z) {
        com.byazt.fa.l.ix("TNCManager", "doRefresh, actual request");
        k();
        this.eb = true;
        if (!z) {
            this.st.sendEmptyMessage(102);
            return;
        }
        try {
            dm();
        } catch (Exception unused) {
            this.m.set(false);
        }
    }

    public synchronized void ix() {
        if (System.currentTimeMillis() - this.re > 3600000) {
            this.re = System.currentTimeMillis();
            try {
                if (mi.st().st(this.ax).dm() != null) {
                    mi.st().st(this.ax).dm().ix();
                }
            } catch (Exception unused) {
            }
        }
    }

    public void st() {
        st(false);
    }

    public synchronized void st(boolean z) {
        if (this.ix) {
            k(z);
            return;
        }
        if (this.re <= 0) {
            try {
                mi().execute(new Runnable() { // from class: com.byazt.jt.st.1
                    @Override // java.lang.Runnable
                    public void run() {
                        st.this.ix();
                    }
                });
            } catch (Throwable unused) {
            }
        }
    }

    public synchronized void k() {
        if (this.sl) {
            return;
        }
        this.sl = true;
        long j = com.byazt.nt.ix.ix(this.v, "ss_app_config", 0).getLong("last_refresh_time", 0L);
        long currentTimeMillis = System.currentTimeMillis();
        if (j > currentTimeMillis) {
            j = currentTimeMillis;
        }
        this.re = j;
        try {
            if (mi.st().st(this.ax).dm() != null) {
                mi.st().st(this.ax).dm().st();
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix(int i) {
        ab abVar = this.st;
        if (abVar != null) {
            abVar.sendEmptyMessage(i);
        }
    }

    public static void st(Context context, int i) {
        st st;
        if (dm && (st = mi.st().st(i, context)) != null) {
            if (q.st(context)) {
                st.st(true);
            } else {
                st.st();
            }
        }
    }

    @Override // com.byazt.hd.ab.st
    public void st(Message message) {
        int i = message.what;
        if (i == 101) {
            this.eb = false;
            this.re = System.currentTimeMillis();
            com.byazt.fa.l.ix("TNCManager", "doRefresh, succ");
            if (this.k) {
                st();
            }
            this.m.set(false);
            return;
        }
        if (i != 102) {
            return;
        }
        this.eb = false;
        if (this.k) {
            st();
        }
        com.byazt.fa.l.ix("TNCManager", "doRefresh, error");
        this.m.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean st(Object obj) throws Exception {
        JSONObject jSONObject;
        if (obj instanceof String) {
            String str = (String) obj;
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            jSONObject = new JSONObject(str);
            if (!"success".equals(jSONObject.getString("message"))) {
                return false;
            }
        } else {
            jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
        }
        if (jSONObject == null) {
            return false;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("data");
        synchronized (this) {
            SharedPreferences.Editor edit = com.byazt.nt.ix.ix(this.v, "ss_app_config", 0).edit();
            edit.putLong("last_refresh_time", System.currentTimeMillis());
            edit.apply();
        }
        if (mi.st().st(this.ax).dm() == null) {
            return true;
        }
        mi.st().st(this.ax).dm().st(jSONObject2);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(final int i) {
        String[] re = re();
        if (re != null && re.length > i) {
            String str = re[i];
            if (TextUtils.isEmpty(str)) {
                ix(102);
                return;
            }
            try {
                String st = st(str);
                if (TextUtils.isEmpty(st)) {
                    ix(102);
                    return;
                }
                com.byazt.rf.l l = lg().l();
                l.st(st);
                st(l);
                l.st(new com.byazt.ng.st() { // from class: com.byazt.jt.st.3
                    @Override // com.byazt.ng.st
                    public void st(com.byazt.rf.k kVar, com.byazt.kf.ix ixVar) {
                        JSONObject jSONObject;
                        if (ixVar == null || !ixVar.lg()) {
                            st.this.st(i + 1);
                            return;
                        }
                        String str2 = null;
                        try {
                            jSONObject = new JSONObject(ixVar.eb());
                        } catch (Exception unused) {
                            jSONObject = null;
                        }
                        if (jSONObject == null) {
                            st.this.st(i + 1);
                            return;
                        }
                        try {
                            str2 = jSONObject.getString("message");
                        } catch (Exception unused2) {
                        }
                        if (!"success".equals(str2)) {
                            st.this.st(i + 1);
                            return;
                        }
                        try {
                            if (st.this.st(jSONObject)) {
                                st.this.ix(101);
                            } else {
                                st.this.st(i + 1);
                            }
                        } catch (Exception unused3) {
                        }
                    }

                    @Override // com.byazt.ng.st
                    public void st(com.byazt.rf.k kVar, IOException iOException) {
                        st.this.st(i + 1);
                    }
                });
                return;
            } catch (Throwable th) {
                com.byazt.fa.l.ix("AppConfig", "try app config exception: ".concat(String.valueOf(th)));
                return;
            }
        }
        ix(102);
    }

    private String st(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return HttpConstant.HTTPS + str + "/get_domains/v4/";
    }

    private void st(com.byazt.rf.l lVar) {
        if (lVar == null) {
            return;
        }
        Address st = mi.st().st(this.ax).k() != null ? mi.st().st(this.ax).k().st(this.v) : null;
        if (st != null && st.hasLatitude() && st.hasLongitude()) {
            StringBuilder sb = new StringBuilder();
            sb.append(st.getLatitude());
            lVar.st("latitude", sb.toString());
            StringBuilder sb2 = new StringBuilder();
            sb2.append(st.getLongitude());
            lVar.st("longitude", sb2.toString());
            String locality = st.getLocality();
            if (!TextUtils.isEmpty(locality)) {
                lVar.st("city", Uri.encode(locality));
            }
        }
        if (this.l) {
            lVar.st("force", "1");
        }
        try {
            lVar.st("abi", Build.SUPPORTED_ABIS[0]);
        } catch (Throwable th) {
            ax.st(th);
        }
        if (mi.st().st(this.ax).k() != null) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(mi.st().st(this.ax).k().st());
            lVar.st("aid", sb3.toString());
            lVar.st("device_platform", mi.st().st(this.ax).k().l());
            lVar.st("channel", mi.st().st(this.ax).k().ix());
            StringBuilder sb4 = new StringBuilder();
            sb4.append(mi.st().st(this.ax).k().k());
            lVar.st("version_code", sb4.toString());
            lVar.st("custom_info_1", mi.st().st(this.ax).k().eb());
        }
    }

    public static void st(ThreadPoolExecutor threadPoolExecutor) {
        lg = threadPoolExecutor;
    }
}
