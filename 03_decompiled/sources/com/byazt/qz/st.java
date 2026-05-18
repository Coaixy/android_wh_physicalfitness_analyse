package com.byazt.qz;

import android.app.Activity;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.byazt.qc.SSWebView;
import com.byazt.sr.ThemeStatusBroadcastReceiver;
import com.byazt.ty.ax;
import com.byazt.ty.dm;
import com.byazt.ty.mi;
import com.byazt.ty.t;
import com.byazt.ty.v;
import com.bytedance.component.sdk.annotation.UiThread;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1546, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class st implements com.byazt.ty.k<SSWebView>, v, com.byazt.xf.st, com.byazt.sr.st {
    public int ax;
    public String dm;
    public boolean ix;
    public SSWebView l;
    public volatile mi lg;
    public boolean m;
    public String mi;
    public Context re;
    public t sl;
    public JSONObject st;
    public boolean t;
    public dm v;
    public int k = 8;
    public AtomicBoolean eb = new AtomicBoolean(false);
    public boolean ek = false;

    public st(Context context, t tVar, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver) {
        this.m = false;
        this.re = context;
        this.sl = tVar;
        this.mi = tVar.re();
        themeStatusBroadcastReceiver.st(this);
        if (com.byazt.xf.k.st()) {
            sl();
            return;
        }
        SSWebView t = t();
        this.l = t;
        if (t != null) {
            this.m = true;
        } else if (com.byazt.xf.k.getContext() != null) {
            this.l = new SSWebView(com.byazt.xf.k.getContext());
        }
    }

    private void ax() {
        if (this.sl.dw()) {
            eb.st().ix(this.l);
        } else {
            eb.st().l(this.l);
        }
    }

    private void sl() {
        if (this.re == null && com.byazt.xf.k.getContext() != null) {
            this.re = com.byazt.xf.k.getContext();
        }
        if (this.re != null) {
            SSWebView t = t();
            this.l = t;
            if (t == null) {
                this.l = new SSWebView(new MutableContextWrapper(this.re.getApplicationContext()));
            } else {
                this.m = true;
            }
        }
    }

    private SSWebView t() {
        return this.sl.dw() ? eb.st().st(this.re, this.mi) : eb.st().ix(this.re, this.mi);
    }

    public void dm() {
        lg();
        Activity st = com.byazt.hd.ix.st(this.l);
        if (st != null) {
            this.ax = ix(st);
        }
    }

    public void eb() {
        if (st() == null) {
            return;
        }
        try {
            st().getWebView().resumeTimers();
        } catch (Exception unused) {
        }
    }

    @Override // com.byazt.ty.k
    /* renamed from: ix, reason: merged with bridge method [inline-methods] */
    public SSWebView mi() {
        return st();
    }

    public abstract void ix(int i);

    public void k() {
        if (this.eb.get()) {
            return;
        }
        this.eb.set(true);
        re();
        if (this.l.getParent() != null) {
            ((ViewGroup) this.l.getParent()).removeView(this.l);
        }
        if (this.ix) {
            ax();
        } else {
            eb.st().eb(this.l);
        }
    }

    @Override // com.byazt.ty.k
    public int l() {
        return 0;
    }

    public void lg() {
    }

    public void m() {
    }

    public abstract void re();

    public void st(boolean z, int i) {
    }

    public t v() {
        return this.sl;
    }

    @Override // com.byazt.ty.v
    public void ix(View view, int i, com.byazt.xf.l lVar, int i2) {
        dm dmVar = this.v;
        if (dmVar != null) {
            dmVar.ix(view, i, lVar, i2);
        }
    }

    public void st(String str) {
        this.dm = str;
    }

    public SSWebView st() {
        return this.l;
    }

    private int ix(Activity activity) {
        return activity.hashCode();
    }

    public void st(dm dmVar) {
        this.v = dmVar;
    }

    @Override // com.byazt.ty.k
    public void st(mi miVar) {
        this.lg = miVar;
        if (st() != null && st().getWebView() != null) {
            if (TextUtils.isEmpty(this.dm)) {
                this.lg.st(102, "url is empty");
                return;
            }
            if (!this.sl.dw()) {
                if (!this.ek && !com.byazt.to.ix.st(this.st)) {
                    mi miVar2 = this.lg;
                    StringBuilder sb = new StringBuilder("data null is ");
                    sb.append(this.st == null);
                    miVar2.st(103, sb.toString());
                    return;
                }
                if (this.ek && !com.byazt.to.ix.l(this.st)) {
                    mi miVar3 = this.lg;
                    StringBuilder sb2 = new StringBuilder("choice ad data null is ");
                    sb2.append(this.st == null);
                    miVar3.st(103, sb2.toString());
                    return;
                }
            } else if (l() == 9 && !com.byazt.to.ix.ix(this.st)) {
                mi miVar4 = this.lg;
                StringBuilder sb3 = new StringBuilder("data null is ");
                sb3.append(this.st == null);
                miVar4.st(103, sb3.toString());
                return;
            }
            this.sl.mi().ix(this.m);
            if (this.m) {
                try {
                    this.l.clearView();
                    this.sl.mi().mi();
                    com.byazt.hd.t.st(this.l.getWebView(), "javascript:window.SDK_RESET_RENDER();window.SDK_TRIGGER_RENDER();");
                    return;
                } catch (Exception e) {
                    eb.st().eb(this.l);
                    this.lg.st(102, "load exception is " + e.getMessage());
                    return;
                }
            }
            SSWebView st = st();
            st.clearView();
            this.sl.mi().mi();
            st.loadUrl(this.dm);
            return;
        }
        mi miVar5 = this.lg;
        StringBuilder sb4 = new StringBuilder("SSWebview null is ");
        sb4.append(st() == null);
        sb4.append(" or Webview is null");
        miVar5.st(102, sb4.toString());
    }

    public void st(boolean z) {
        this.t = z;
    }

    @Override // com.byazt.ty.v
    public void st(final ax axVar) {
        if (axVar == null) {
            if (this.lg != null) {
                this.lg.st(105, "renderResult is null");
                return;
            }
            return;
        }
        boolean l = axVar.l();
        final float k = (float) axVar.k();
        final float eb = (float) axVar.eb();
        if (l() == 0 && (k <= 0.0f || eb <= 0.0f)) {
            if (this.lg != null) {
                this.lg.st(105, "width is " + k + "height is " + eb);
                return;
            }
            return;
        }
        this.ix = l;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            st(axVar, k, eb);
        } else {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.byazt.qz.st.1
                @Override // java.lang.Runnable
                public void run() {
                    st.this.st(axVar, k, eb);
                }
            });
        }
    }

    public void st(ax axVar, float f, float f2) {
        st(this.ix, axVar.v());
        boolean z = this.ix;
        if (z && !this.t) {
            st(f, f2);
            ix(this.k);
            if (this.lg != null) {
                this.lg.st(st(), axVar);
                return;
            }
            return;
        }
        if (!z) {
            eb.st().eb(this.l);
        }
        st(axVar.v(), axVar.m());
    }

    @Override // com.byazt.ty.v
    public void st(View view, int i, com.byazt.xf.l lVar, int i2) {
        dm dmVar = this.v;
        if (dmVar != null) {
            dmVar.st(view, i, lVar, i2);
        }
    }

    @UiThread
    public void st(float f, float f2) {
        this.sl.mi().dm();
        if (com.byazt.xf.k.st() && l() == 9) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) st().getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new FrameLayout.LayoutParams(-1, -1);
            }
            layoutParams.width = -1;
            layoutParams.height = -1;
            st().setLayoutParams(layoutParams);
            return;
        }
        int st = (int) com.byazt.qh.dm.st(this.re, f);
        int st2 = (int) com.byazt.qh.dm.st(this.re, f2);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) st().getLayoutParams();
        if (layoutParams2 == null) {
            layoutParams2 = new FrameLayout.LayoutParams(st, st2);
        }
        layoutParams2.width = st;
        layoutParams2.height = st2;
        st().setLayoutParams(layoutParams2);
    }

    private void st(int i, String str) {
        if (this.lg != null) {
            this.lg.st(i, str);
        }
    }

    @Override // com.byazt.xf.st
    public void st(Activity activity) {
        if (this.ax == 0 || activity == null || activity.hashCode() != this.ax) {
            return;
        }
        k();
        m();
    }
}
