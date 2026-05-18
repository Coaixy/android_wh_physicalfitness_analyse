package com.byazt.qz;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.byazt.hd.lg;
import com.byazt.qc.SSWebView;
import com.byazt.se.c;
import com.bytedance.component.sdk.annotation.UiThread;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

@com.byazt.od.st(st = {0, 1, 1546, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb {
    public static final byte[] eb = new byte[0];
    public static volatile eb lg = null;
    public static int mi = 10;
    public static int re = 10;
    public final AtomicBoolean dm = new AtomicBoolean(false);
    public final List<SSWebView> st = new ArrayList();
    public final List<SSWebView> ix = new ArrayList();
    public final WeakHashMap<com.byazt.pn.l, l> l = new WeakHashMap<>();
    public final WeakHashMap<com.byazt.pn.l, k> k = new WeakHashMap<>();

    private eb() {
        com.byazt.cb.l l = com.byazt.cb.st.st().l();
        if (l != null) {
            re = l.dm();
            mi = l.lg();
        }
    }

    public static eb st() {
        if (lg == null) {
            synchronized (eb.class) {
                try {
                    if (lg == null) {
                        lg = new eb();
                    }
                } finally {
                }
            }
        }
        return lg;
    }

    public boolean eb(SSWebView sSWebView) {
        if (sSWebView == null) {
            return false;
        }
        sSWebView.destroy();
        return true;
    }

    @UiThread
    public void ix(SSWebView sSWebView) {
        if (sSWebView == null) {
            return;
        }
        sSWebView.G_();
        re(sSWebView);
        st(sSWebView);
    }

    public void k(SSWebView sSWebView) {
        if (sSWebView == null) {
            return;
        }
        if (this.st.size() >= re) {
            sSWebView.destroy();
        } else {
            if (this.st.contains(sSWebView)) {
                return;
            }
            this.st.add(sSWebView);
            l();
        }
    }

    @UiThread
    public void l(SSWebView sSWebView) {
        if (sSWebView == null) {
            return;
        }
        sSWebView.G_();
        re(sSWebView);
        k(sSWebView);
    }

    public void re(SSWebView sSWebView) {
        l lVar;
        if (sSWebView == null || (lVar = this.l.get(sSWebView)) == null) {
            return;
        }
        lVar.st(null);
    }

    public int eb() {
        return this.st.size() + k();
    }

    public SSWebView ix(Context context, String str) {
        SSWebView remove;
        if (l() <= 0 || (remove = this.st.remove(0)) == null) {
            return null;
        }
        l();
        return remove;
    }

    public int l() {
        return this.st.size();
    }

    public int k() {
        return this.ix.size();
    }

    public void ix() {
        for (SSWebView sSWebView : this.st) {
            if (sSWebView != null) {
                sSWebView.destroy();
            }
        }
        this.st.clear();
        for (SSWebView sSWebView2 : this.ix) {
            if (sSWebView2 != null) {
                sSWebView2.destroy();
            }
        }
        this.ix.clear();
        synchronized (this.k) {
            this.k.clear();
        }
    }

    public SSWebView st(Context context, String str) {
        SSWebView remove;
        if (k() <= 0 || (remove = this.ix.remove(0)) == null) {
            return null;
        }
        this.ix.size();
        return remove;
    }

    public void st(SSWebView sSWebView) {
        if (sSWebView == null) {
            return;
        }
        if (this.ix.size() >= mi) {
            sSWebView.destroy();
        } else {
            if (this.ix.contains(sSWebView)) {
                return;
            }
            this.ix.add(sSWebView);
            this.ix.size();
        }
    }

    @SuppressLint({"JavascriptInterface"})
    public void st(SSWebView sSWebView, ix ixVar) {
        if (sSWebView == null || ixVar == null) {
            return;
        }
        l lVar = this.l.get(sSWebView);
        if (lVar != null) {
            lVar.st(ixVar);
        } else {
            lVar = new l(ixVar);
            this.l.put(sSWebView, lVar);
        }
        sSWebView.addJavascriptInterface(lVar, "SDK_INJECT_GLOBAL");
    }

    private static void st(Runnable runnable) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            lg.ix().post(runnable);
        }
    }

    @SuppressLint({"JavascriptInterface"})
    public void st(final com.byazt.pn.l lVar, c cVar, final String str) {
        final k kVar;
        if (lVar == null || cVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (this.k) {
            try {
                kVar = this.k.get(lVar);
                if (kVar != null) {
                    kVar.st(cVar);
                } else {
                    kVar = new k(cVar);
                    this.k.put(lVar, kVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        st(new Runnable() { // from class: com.byazt.qz.eb.1
            @Override // java.lang.Runnable
            public void run() {
                lVar.addJavascriptInterface(kVar, str);
            }
        });
    }

    public void st(final com.byazt.pn.l lVar, final String str) {
        if (lVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (this.k) {
            try {
                k kVar = this.k.get(lVar);
                if (kVar != null) {
                    kVar.st(null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        st(new Runnable() { // from class: com.byazt.qz.eb.2
            @Override // java.lang.Runnable
            public void run() {
                lVar.removeJavascriptInterface(str);
            }
        });
    }
}
