package com.byazt.yg;

import android.app.Activity;
import android.content.Context;
import android.media.AudioManager;
import android.text.TextUtils;
import android.view.Window;
import com.byazt.hv.dm;
import com.byazt.hv.jf;
import com.byazt.iv.sl;
import com.byazt.iv.st;
import com.byazt.iv.uh;
import com.byazt.tmb.ez;
import com.byazt.tmb.zw;
import com.bytedance.pangle.annotations.ForbidWrapParam;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1293, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l {
    public static final l st = new l();
    public com.byazt.fs.ix dm;
    public volatile boolean eb;
    public zw mi;
    public volatile boolean re;
    public volatile boolean v;
    public float ix = -2.0f;
    public float l = -2.0f;
    public double k = -2.0d;
    public AtomicInteger lg = new AtomicInteger();
    public AtomicInteger m = new AtomicInteger();
    public ConcurrentHashMap<Window, com.byazt.qj.ix> sl = new ConcurrentHashMap<>();
    public ConcurrentHashMap<Window, com.byazt.fs.ix> t = new ConcurrentHashMap<>();

    private l() {
        com.byazt.iv.st k = dm.iy().k();
        if (k == null) {
            return;
        }
        k.ix(new st.l() { // from class: com.byazt.yg.l.1
            @Override // com.byazt.iv.st.l, com.byazt.iv.st.InterfaceC0195st
            public void ix(String str, Window window) {
                super.ix(str, window);
                if (!TextUtils.isEmpty(str) && str.contains("com.byted.live.lite")) {
                    l lVar = l.this;
                    lVar.ix(window, lVar.mi, false);
                }
            }

            @Override // com.byazt.iv.st.l, com.byazt.iv.st.InterfaceC0195st
            public void st(String str, Window window) {
                super.st(str, window);
                if (!TextUtils.isEmpty(str) && str.contains("com.byted.live.lite")) {
                    l lVar = l.this;
                    lVar.st(window, lVar.mi, l.this.v);
                }
            }
        });
    }

    private void dm() {
        if (this.m.get() > 0 && uh.l(this.mi)) {
            this.m.decrementAndGet();
        }
    }

    private void lg() {
        if (uh.l(this.mi)) {
            this.lg.incrementAndGet();
        }
    }

    private void m() {
        if (this.lg.get() > 0 && uh.l(this.mi)) {
            this.lg.decrementAndGet();
        }
    }

    private void mi() {
        if (uh.l(this.mi)) {
            this.m.incrementAndGet();
        }
    }

    public float eb() {
        return this.ix;
    }

    public boolean k() {
        return this.re;
    }

    public boolean l() {
        return this.eb;
    }

    public float re() {
        if (this.l == -2.0f) {
            if (((AudioManager) jf.getContext().getSystemService("audio")) == null) {
                return 0.0f;
            }
            this.l = r0.getStreamVolume(3);
        }
        return this.l;
    }

    private void l(Window window, zw zwVar) {
        com.byazt.fs.ix ixVar;
        if (window == null || (ixVar = this.t.get(window)) == null) {
            return;
        }
        int v = uh.v(zwVar);
        if (uh.l(zwVar)) {
            dm();
            if (this.m.get() != 0) {
                return;
            }
        }
        ixVar.eb(v);
    }

    public static l st() {
        return st;
    }

    public double ix() {
        return this.k;
    }

    public void ix(float f) {
        this.l = f;
    }

    public void st(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        double optDouble = jSONObject.optDouble("day_factor", 0.0d);
        this.k = st.st((((ix.st() ? 1 : -1) * jSONObject.optDouble("week_factor", 0.0d)) + ((ix.l() ? 1 : -1) * optDouble) + ((sl.st.ix(jf.getContext()) >= 50.0f ? 1 : -1) * jSONObject.optDouble("battery_factor", 0.0d))) * jSONObject.optDouble("factor", 0.0d), jSONObject);
    }

    public void ix(@ForbidWrapParam Context context, zw zwVar, boolean z) {
        ix(st(context), zwVar, z);
    }

    public void ix(Window window, zw zwVar, boolean z) {
        if (uh.re(zwVar) && z) {
            ix(window, zwVar);
        }
        if (uh.eb(zwVar)) {
            l(window, zwVar);
        }
    }

    private void ix(Window window, zw zwVar) {
        com.byazt.qj.ix ixVar;
        if (window == null || (ixVar = this.sl.get(window)) == null) {
            return;
        }
        boolean l = uh.l(zwVar);
        int v = uh.v(zwVar);
        if (l) {
            m();
            if (this.lg.get() != 0) {
                return;
            }
        }
        ixVar.eb(v);
    }

    public void st(boolean z) {
        this.eb = z;
    }

    public void st(float f) {
        this.ix = f;
    }

    public void st(Context context, zw zwVar, boolean z) {
        Window window = context instanceof Activity ? ((Activity) context).getWindow() : null;
        this.v = z;
        st(window, zwVar, z);
    }

    private void st(Window window, zw zwVar) {
        if (uh.re(zwVar)) {
            this.mi = zwVar;
            com.byazt.qj.ix ixVar = new com.byazt.qj.ix(window);
            boolean l = ixVar.l(uh.v(zwVar));
            if (window == null || !l) {
                return;
            }
            lg();
            this.sl.put(window, ixVar);
        }
    }

    private void st(boolean z, zw zwVar, Window window) {
        if (!z && uh.eb(zwVar)) {
            this.mi = zwVar;
            com.byazt.fs.ix ixVar = new com.byazt.fs.ix();
            this.dm = ixVar;
            ixVar.st(ez.mi(zwVar));
            this.dm.st(uh.gi(zwVar));
            boolean l = this.dm.l(uh.v(zwVar));
            if (window == null || !l) {
                return;
            }
            mi();
            this.t.put(window, this.dm);
        }
    }

    public void st(Window window, zw zwVar, boolean z) {
        if (window == null) {
            return;
        }
        st(window, zwVar);
        st(z, zwVar, window);
    }

    private Window st(Context context) {
        if (context instanceof Activity) {
            return ((Activity) context).getWindow();
        }
        return null;
    }

    public int st(int i, zw zwVar) {
        JSONObject yi;
        JSONArray optJSONArray;
        int i2;
        int v = uh.v(zwVar);
        if ((v == 9 || v == 5) && (yi = jf.ix().yi()) != null) {
            int optInt = yi.optInt("enable");
            double optDouble = yi.optDouble("value");
            if (optInt == 1 && (optJSONArray = yi.optJSONArray("valid_type")) != null && optJSONArray.length() != 0) {
                boolean z = false;
                for (int i3 = 0; i3 < optJSONArray.length(); i3++) {
                    if (v == optJSONArray.optInt(i3)) {
                        z = true;
                    }
                }
                if (z && (i2 = (int) (optDouble * 100.0d)) >= 0 && i2 <= 100) {
                    return i2;
                }
            }
        }
        return i;
    }

    public void st(int i) {
        com.byazt.fs.ix ixVar = this.dm;
        if (ixVar != null) {
            int eb = ixVar.eb();
            if (this.re) {
                return;
            }
            this.re = eb != i;
            return;
        }
        this.re = true;
    }
}
