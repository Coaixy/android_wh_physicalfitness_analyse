package com.byazt.ht;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.byazt.cvx.t;
import com.byazt.hd.ax;
import com.byazt.yah.st;
import com.tencent.smtt.sdk.TbsListener;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.TPATCH_INSTALL_SUCCESS, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class re {
    public static Handler st = new Handler(Looper.getMainLooper());

    /* JADX INFO: Access modifiers changed from: private */
    public static long dm(com.byazt.js.ix ixVar) {
        return com.byazt.cvx.eb.st((com.byazt.js.st) ixVar).st("app_link_check_timeout", 300000L);
    }

    public static long eb(com.byazt.js.ix ixVar) {
        if (ixVar == null) {
            return 3000L;
        }
        return com.byazt.cvx.eb.st((com.byazt.js.st) ixVar).st("app_link_opt_back_time_limit", 3) * 1000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ix(@NonNull final com.byazt.js.ix ixVar, final int i) {
        if (i <= 0) {
            return;
        }
        com.byazt.mk.eb.st().st(new Runnable() { // from class: com.byazt.ht.re.2
            @Override // java.lang.Runnable
            public void run() {
                int i2 = 1;
                if (!t.l(com.byazt.js.ix.this.eb())) {
                    re.ix(com.byazt.js.ix.this, i - 1);
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    if (!com.byazt.js.ix.this.px()) {
                        i2 = 2;
                    }
                    jSONObject.putOpt("deeplink_source", Integer.valueOf(i2));
                } catch (JSONException e) {
                    ax.st(e);
                }
                com.byazt.lt.st.st().st("deeplink_success_2", jSONObject, com.byazt.js.ix.this);
            }
        }, lg(ixVar) * 1000);
    }

    public static boolean k(com.byazt.js.ix ixVar) {
        return com.byazt.cvx.eb.st((com.byazt.js.st) ixVar).ix("app_link_opt_dialog_switch") == 1;
    }

    public static boolean l(com.byazt.js.ix ixVar) {
        return com.byazt.cvx.eb.st((com.byazt.js.st) ixVar).ix("app_link_opt_invoke_switch") == 1;
    }

    private static int lg(com.byazt.js.ix ixVar) {
        return com.byazt.cvx.eb.st((com.byazt.js.st) ixVar).st("app_link_check_delay", 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int m(com.byazt.js.ix ixVar) {
        return com.byazt.cvx.eb.st((com.byazt.js.st) ixVar).st("app_link_check_count", 10);
    }

    public static void st(final com.byazt.js.ix ixVar, @NonNull final dm dmVar) {
        boolean ix = com.byazt.yah.st.st().ix();
        if (!ix && Build.VERSION.SDK_INT >= 29) {
            t.l();
        }
        boolean ix2 = com.byazt.yah.st.st().ix();
        boolean z = !ix && ix2;
        if (ixVar != null) {
            ixVar.sl(z);
        }
        dmVar.st(z);
        if (ixVar == null) {
            return;
        }
        ix(ixVar, m(ixVar));
        if (ix2) {
            return;
        }
        final long currentTimeMillis = System.currentTimeMillis();
        com.byazt.yah.st.st().st(new st.InterfaceC0315st() { // from class: com.byazt.ht.re.1
            @Override // com.byazt.yah.st.InterfaceC0315st
            public void ix() {
                com.byazt.yah.st.st().ix(this);
                com.byazt.mk.eb.st().st(new Runnable() { // from class: com.byazt.ht.re.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        boolean l = t.l(com.byazt.js.ix.this.eb());
                        long eb = re.eb(com.byazt.js.ix.this);
                        if (!l || eb >= System.currentTimeMillis() - currentTimeMillis) {
                            long dm = re.dm(com.byazt.js.ix.this);
                            long currentTimeMillis2 = System.currentTimeMillis();
                            AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                            if (currentTimeMillis2 - currentTimeMillis > dm) {
                                com.byazt.lt.st.st().st("deeplink_delay_timeout", com.byazt.js.ix.this);
                                return;
                            }
                            com.byazt.js.ix.this.sl(true);
                            com.byazt.lt.st.st().st("deeplink_delay_invoke", com.byazt.js.ix.this);
                            dmVar.st(true);
                            com.byazt.js.ix ixVar2 = com.byazt.js.ix.this;
                            re.ix(ixVar2, re.m(ixVar2));
                        }
                    }
                });
            }

            @Override // com.byazt.yah.st.InterfaceC0315st
            public void l() {
            }
        });
    }

    public static boolean ix(com.byazt.js.ix ixVar) {
        return com.byazt.cvx.eb.st((com.byazt.js.st) ixVar).ix("app_link_opt_install_switch") == 1;
    }

    public static boolean st(com.byazt.js.ix ixVar) {
        return com.byazt.cvx.eb.st((com.byazt.js.st) ixVar).ix("app_link_opt_switch") == 1;
    }
}
