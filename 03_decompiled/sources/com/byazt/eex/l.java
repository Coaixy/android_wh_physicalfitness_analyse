package com.byazt.eex;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import com.byazt.cm.ix;
import com.byazt.hd.ax;
import com.byazt.hv.dm;
import com.byazt.iv.st;
import com.byazt.orw.eb;
import com.byazt.vmi.re;
import com.byazt.ys.dw;
import com.byazt.ys.q;
import com.byazt.ys.y;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.google.android.exoplayer2.ExoPlayer;
import com.tencent.smtt.sdk.TbsListener;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 831, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l {
    public static long dm = 0;
    public static long ix = 0;
    public static volatile boolean k = false;
    public static boolean l = false;
    public static long mi;
    public static AtomicBoolean eb = new AtomicBoolean(false);
    public static Runnable st = new Runnable() { // from class: com.byazt.eex.l.2
        @Override // java.lang.Runnable
        public void run() {
            com.byazt.orw.ix.st("TMe", "--==-- queueSize: " + ((ThreadPoolExecutor) eb.re()).getQueue().size());
            eb.st(l.st, 5000L);
        }
    };
    public static final ComponentCallbacks re = new ComponentCallbacks() { // from class: com.byazt.eex.l.3
        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(@NonNull Configuration configuration) {
        }

        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
            com.byazt.jkx.st.st().ix();
        }
    };

    public interface ix {
        public static final String st = y.st() + ".openadsdk.permission.TT_PANGOLIN";
    }

    @com.byazt.od.st(st = {0, 1, 831, TbsListener.ErrorCode.INCR_UPDATE_FAIL})
    public static class st extends BroadcastReceiver {
        private st() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || dm.iy().wy()) {
                return;
            }
            com.byazt.orw.ix.st("TTMediationSDK", "--==-- event multi receiver");
            if (intent.getIntExtra("b_msg_id", -1) == 1) {
                try {
                    if (dw.st(context)) {
                        com.byazt.vmi.l.l();
                    } else {
                        com.byazt.orw.ix.st("TTMediationSDK", "--==-- event multi receiver not in main proc");
                    }
                } catch (Throwable th) {
                    ax.st(th);
                }
            }
        }
    }

    private static void ax() {
        com.byazt.eqa.st vr;
        if (!l || (vr = com.byazt.cm.st.v().vr()) == null) {
            return;
        }
        vr.st();
        com.byazt.cm.st.v().st((com.byazt.eqa.st) null);
    }

    private static void e() {
        com.byazt.orw.ix.st("TTMediationSDK", "AppStateListener开始注册");
        com.byazt.iv.st k2 = dm.iy().k();
        if (k2 != null) {
            com.byazt.orw.ix.st("TTMediationSDK", "AppStateListener注册成功");
            k2.st(new st.ix() { // from class: com.byazt.eex.l.4
                @Override // com.byazt.iv.st.ix
                public void ix() {
                    if (dm.iy().wy()) {
                        return;
                    }
                    com.byazt.orw.ix.st("TTMediationSDK", "--==-- AppStateListener on background");
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    long j = elapsedRealtime - l.mi;
                    re.ix(j);
                    com.byazt.cm.st.v().ix(j);
                    com.byazt.gfm.ix.st = true;
                    if (elapsedRealtime - l.dm < 3000) {
                        com.byazt.orw.ix.ix("TTMediationSDK", "badkground too frequently ms: " + (elapsedRealtime - l.dm));
                    } else if (com.byazt.vmi.l.ix()) {
                        long unused = l.dm = elapsedRealtime;
                        if (dw.st(com.byazt.cm.ix.getContext())) {
                            com.byazt.vmi.l.l();
                        } else {
                            l.iy();
                        }
                    }
                }

                @Override // com.byazt.iv.st.ix
                public void st() {
                    if (dm.iy().wy()) {
                        return;
                    }
                    com.byazt.orw.ix.st("TTMediationSDK", "--==-- AppStateListener on foreground");
                    long unused = l.mi = SystemClock.elapsedRealtime();
                    com.byazt.wq.st.l();
                }
            });
        }
        if (com.byazt.cm.st.v().t()) {
            try {
                com.byazt.cm.ix.getContext().registerReceiver(new st(), new IntentFilter("com.bytedance.msdk.sdkinit.EventMultiFlushReceiver"), ix.st, null);
            } catch (Throwable th) {
                ax.st(th);
            }
        }
    }

    public static void eb() {
        Context context;
        if (eb.get()) {
            return;
        }
        com.byazt.orw.ix.ix("TNCManager_GroMore", "初始化TNC initTTAdNetTNC：supportTNC：" + com.byazt.cm.ix.ix().vr());
        if (com.byazt.cm.ix.ix().vr() && (context = com.byazt.cm.ix.getContext()) != null) {
            try {
                com.byazt.fvo.ix.st().ix().st(context, true, (com.byazt.jt.ix) new com.byazt.fvo.st(context));
            } catch (Exception unused) {
            }
            eb.set(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ek() {
        Application st2 = ix.st.st();
        if (st2 == null) {
            com.byazt.orw.ix.st("TTMediationSDK", "lowMemoryListener注册失败, app = null");
            return;
        }
        com.byazt.orw.ix.st("TTMediationSDK", "lowMemoryListener注册成功");
        ComponentCallbacks componentCallbacks = re;
        st2.unregisterComponentCallbacks(componentCallbacks);
        st2.registerComponentCallbacks(componentCallbacks);
    }

    private static void f() {
        try {
            com.byazt.cm.ix.ix().st(true);
        } catch (Throwable th) {
            com.byazt.orw.ix.k("TTMediationSDK", "InitHelper-->initSetting->loadData Exception=" + th.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void g() {
        if (com.byazt.cm.ix.ix().mp()) {
            jf();
        } else {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.byazt.eex.l.5
                @Override // java.lang.Runnable
                public void run() {
                    l.jf();
                }
            }, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void iy() {
        if (com.byazt.cm.ix.getContext() != null) {
            try {
                Intent intent = new Intent();
                intent.setPackage(y.st());
                intent.setAction("com.bytedance.msdk.sdkinit.EventMultiFlushReceiver");
                intent.putExtra("b_msg_id", 1);
                com.byazt.cm.ix.getContext().sendBroadcast(intent, ix.st);
            } catch (Throwable th) {
                ax.st(th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void jf() {
        if (com.byazt.cm.ix.ix().ut()) {
            Map<String, String> by = com.byazt.cm.ix.ix().by();
            re.st((com.byazt.esl.l) null, (com.byazt.wf.ix) null, q.st(), 1);
            re.st(q.st(by));
        }
    }

    public static String k() {
        try {
            com.byazt.sa.k st2 = com.byazt.de.ix.st().st(MediationConstant.ADN_PANGLE);
            return st2 != null ? st2.l() : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    public static boolean l() {
        return k;
    }

    private static void q() {
        com.byazt.og.ix.st(com.byazt.cm.ix.ix()).st(0);
    }

    public static void re() {
        com.byazt.cm.ix.ix().l(1);
        if (!eb.get()) {
            eb();
        }
        Context context = com.byazt.cm.ix.getContext();
        if (context == null) {
            return;
        }
        try {
            com.byazt.orw.ix.ix("TNCManager_GroMore", "尝试刷新TNC tryRefreshTNCConfig");
            com.byazt.fvo.ix.st().ix().st(context, false);
        } catch (Exception unused) {
        }
    }

    public static boolean ix() {
        return l;
    }

    private static void l(Context context) {
        com.byazt.vmi.l.st(context);
        com.byazt.vmi.l.st();
    }

    private static void ix(final Context context) {
        com.byazt.orw.ix.k("TTMediationSDK_SDK_Init", "msdk_init v1.............");
        st(true);
        ix = SystemClock.elapsedRealtime();
        e();
        k.st(context.getApplicationContext());
        com.byazt.ys.dm.st().l();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("pre_time", elapsedRealtime - ix);
        } catch (Throwable unused) {
        }
        f();
        try {
            jSONObject.put("cfg_time", SystemClock.elapsedRealtime() - elapsedRealtime);
        } catch (Throwable unused2) {
        }
        l(context);
        k = true;
        com.byazt.cm.ix.ix().st(true, jSONObject, new com.byazt.epo.ix() { // from class: com.byazt.eex.l.1
            @Override // com.byazt.epo.ix
            public void st() {
                com.byazt.cm.ix.ix().st((com.byazt.epo.ix) null);
                eb.k(new Runnable() { // from class: com.byazt.eex.l.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        com.byazt.vmi.l.ix(com.byazt.cm.ix.getContext());
                        l.ix(context, l.ix);
                        l.ek();
                    }
                });
                l.g();
            }
        });
        q();
    }

    public static long st() {
        return ix;
    }

    private static void st(boolean z) {
        l = z;
        ax();
    }

    public static void st(@NonNull com.byazt.mjm.st stVar, Context context) {
        st(context);
        st(stVar);
        ix(context);
    }

    @SuppressLint({"WrongConstant"})
    private static void st(com.byazt.mjm.st stVar) {
        com.byazt.cm.st.v().st(stVar.ax());
        com.byazt.cm.st.v().st(System.currentTimeMillis());
        com.byazt.cm.st.v().l(stVar.st());
        com.byazt.cm.st.v().re(stVar.ix());
        com.byazt.cm.st.v().l(stVar.ek());
        com.byazt.cm.st.v().eb(stVar.re().l());
        com.byazt.cm.st.v().re(stVar.re().k());
        com.byazt.cm.st.v().st(stVar.re().ix());
        com.byazt.cm.st.v().st(stVar.re().eb());
        com.byazt.cm.st.v().st(stVar.re().re());
        com.byazt.cm.st.v().k(stVar.re().st());
        com.byazt.cm.st.v().k(stVar.k());
        com.byazt.cm.st.v().ix(stVar.eb());
        com.byazt.cm.st.v().eb(stVar.re().mi());
        com.byazt.cm.st.v().st(stVar.re().dm());
        com.byazt.cm.st.v().st(stVar.lg(), true);
        com.byazt.cm.st.v().mi(stVar.re().lg());
        com.byazt.cm.st.v().ix(stVar.m());
        com.byazt.cm.st.v().l(stVar.t());
        com.byazt.cm.st.v().mi(stVar.v());
        com.byazt.cm.st.v().st(stVar.sl());
        com.byazt.cm.st.v().dm(stVar.mi().ix());
        com.byazt.cm.st.v().dm(stVar.mi().st());
        com.byazt.cm.st.v().lg(stVar.mi().l());
        com.byazt.cm.st.v().m(stVar.mi().k());
        if (stVar.t() != null) {
            try {
                com.byazt.cm.st.v().st((List<String>) stVar.t().get(MediationConstant.GM_EXTRA_KEY_PRIME_RIT_LIST));
            } catch (Throwable unused) {
            }
        }
        if (stVar.dm() != null) {
            com.byazt.cm.st.v().ix(stVar.dm().st());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ix(Context context, long j) {
        if (!k.st()) {
            com.byazt.orw.ix.st("TMe", "-----==---- 延时上报sdk_init");
            k.st(j);
        } else {
            com.byazt.orw.ix.st("TMe", "-----==---- 正常上报sdk_init");
            k.ix(j);
        }
    }

    public static void st(SparseArray<Object> sparseArray) {
        for (com.byazt.sa.k kVar : com.byazt.de.ix.st().l()) {
            if (kVar != null) {
                try {
                    kVar.st(com.byazt.cm.st.v().jf(), sparseArray);
                } catch (Throwable th) {
                    ax.st(th);
                }
            }
        }
    }

    public static void st(Context context) {
        if (context != null) {
            com.byazt.cm.ix.st(context);
        }
    }
}
