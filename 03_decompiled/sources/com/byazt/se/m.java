package com.byazt.se;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.byazt.se.v;
import java.util.LinkedHashSet;
import java.util.Set;

@com.byazt.od.st(st = {0, 1, 512, 104})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class m {
    public boolean ax;
    public boolean dm;
    public v.ix e;
    public Context eb;
    public boolean ek;
    public st ix;
    public Looper iy;
    public dm k;
    public t lg;
    public ax m;
    public boolean mi;
    public boolean re;
    public com.byazt.pn.l st;
    public String l = "IESJSBridge";
    public String v = "host";
    public final Set<String> sl = new LinkedHashSet();
    public final Set<String> t = new LinkedHashSet();

    public m(com.byazt.pn.l lVar) {
        this.st = lVar;
    }

    private void k() {
        if ((this.st == null && !this.ax && this.ix == null) || ((TextUtils.isEmpty(this.l) && this.st != null) || this.k == null)) {
            throw new IllegalArgumentException("Requested arguments aren't set properly when building JsBridge.");
        }
    }

    public Context getContext() {
        return this.eb;
    }

    public m ix(boolean z) {
        this.mi = z;
        return this;
    }

    public Looper l() {
        return this.iy;
    }

    public m st(st stVar) {
        this.ix = stVar;
        return this;
    }

    public iy ix() {
        k();
        return new iy(this);
    }

    public m st(String str) {
        this.l = str;
        return this;
    }

    public m st(sl slVar) {
        this.k = dm.st(slVar);
        return this;
    }

    public m st(boolean z) {
        this.re = z;
        return this;
    }

    public m st() {
        this.ek = true;
        return this;
    }

    public m() {
    }
}
