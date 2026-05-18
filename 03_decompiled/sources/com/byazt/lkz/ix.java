package com.byazt.lkz;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.huawei.openalliance.ad.constant.ai;

@com.byazt.od.st(st = {0, 1, ai.w, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public InterfaceC0206ix dm;
    public String eb;
    public String ix;
    public String k;
    public String l;
    public View lg;
    public int m;
    public Drawable mi;
    public boolean re;
    public Context st;

    /* renamed from: com.byazt.lkz.ix$ix, reason: collision with other inner class name */
    public interface InterfaceC0206ix {
        void ix(DialogInterface dialogInterface);

        void l(DialogInterface dialogInterface);

        void st(DialogInterface dialogInterface);
    }

    @com.byazt.od.st(st = {0, 1, ai.w, 29})
    public static final class st {
        public boolean dm;
        public String eb;
        public int ix;
        public String k;
        public Context l;
        public Drawable lg;
        public InterfaceC0206ix m;
        public String mi;
        public String re;
        public View st;

        public st(Context context) {
            this.l = context;
        }

        public st ix(String str) {
            this.eb = str;
            return this;
        }

        public st k(String str) {
            this.mi = str;
            return this;
        }

        public st l(String str) {
            this.re = str;
            return this;
        }

        public st st(String str) {
            this.k = str;
            return this;
        }

        public st st(boolean z) {
            this.dm = z;
            return this;
        }

        public st st(Drawable drawable) {
            this.lg = drawable;
            return this;
        }

        public st st(InterfaceC0206ix interfaceC0206ix) {
            this.m = interfaceC0206ix;
            return this;
        }

        public st st(int i) {
            this.ix = i;
            return this;
        }

        public ix st() {
            return new ix(this);
        }
    }

    private ix(st stVar) {
        this.re = true;
        this.st = stVar.l;
        this.ix = stVar.k;
        this.l = stVar.eb;
        this.k = stVar.re;
        this.eb = stVar.mi;
        this.re = stVar.dm;
        this.mi = stVar.lg;
        this.dm = stVar.m;
        this.lg = stVar.st;
        this.m = stVar.ix;
    }
}
