package com.byazt.vd;

import android.text.TextUtils;
import com.alipay.sdk.packet.e;
import com.byazt.hd.ax;
import com.byazt.hd.re;
import com.byazt.hv.jf;
import com.byazt.id.lg;
import com.byazt.id.mi;
import com.byazt.iv.vr;
import com.byazt.kf.ix;
import com.byazt.rf.k;
import com.byazt.rf.l;
import com.byazt.tmb.by;
import com.byazt.xn.eb;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.HashMap;

@com.byazt.od.st(st = {0, 1, 854, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public static String ix = "";
    public static String st = "";

    @com.byazt.od.st(st = {0, 1, 854, 230})
    /* renamed from: com.byazt.vd.st$st, reason: collision with other inner class name */
    public static class RunnableC0294st implements Runnable {
        public WeakReference<Runnable> st;

        public RunnableC0294st(Runnable runnable) {
            if (runnable != null) {
                this.st = new WeakReference<>(runnable);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            WeakReference<Runnable> weakReference = this.st;
            Runnable runnable = weakReference != null ? weakReference.get() : null;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public static void st(final RunnableC0294st runnableC0294st) {
        by tf = jf.ix().tf();
        final String st2 = tf == null ? null : tf.st();
        if (TextUtils.isEmpty(st2)) {
            return;
        }
        if (TextUtils.isEmpty(ix)) {
            ix = st2;
        }
        mi.ix(new lg("loadPfJs") { // from class: com.byazt.vd.st.1
            @Override // java.lang.Runnable
            public void run() {
                RunnableC0294st runnableC0294st2;
                String str = st2;
                if (str != null && str.equalsIgnoreCase(st.ix)) {
                    if (TextUtils.isEmpty(st.st)) {
                        st.st = vr.st("js_pform").get(re.ix(st2), "");
                    }
                    if (!TextUtils.isEmpty(st.st) && (runnableC0294st2 = runnableC0294st) != null) {
                        runnableC0294st2.run();
                        return;
                    }
                }
                l l = eb.st().ix().l();
                l.st(st2);
                HashMap hashMap = new HashMap();
                hashMap.put(e.d, "application/json; charset=utf-8");
                l.k(hashMap);
                l.st(new com.byazt.ng.st() { // from class: com.byazt.vd.st.1.1
                    @Override // com.byazt.ng.st
                    public void st(k kVar, IOException iOException) {
                    }

                    @Override // com.byazt.ng.st
                    public void st(k kVar, ix ixVar) {
                        try {
                            st.st = ixVar.eb();
                            AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                            st.ix = st2;
                            RunnableC0294st runnableC0294st3 = runnableC0294st;
                            if (runnableC0294st3 != null) {
                                runnableC0294st3.run();
                            }
                            vr.st("js_pform").clear();
                            vr.st("js_pform").put(re.ix(st2), st.st);
                        } catch (Throwable th) {
                            ax.l("performanceH5", "TTWebViewClient : onPageFinished", th);
                        }
                    }
                });
            }
        });
    }

    public static void st(StringBuilder sb, String str, String str2) {
        int indexOf;
        if (sb == null || TextUtils.isEmpty(str) || (indexOf = sb.indexOf(str)) <= 0) {
            return;
        }
        sb.replace(indexOf, str.length() + indexOf, str2);
    }
}
