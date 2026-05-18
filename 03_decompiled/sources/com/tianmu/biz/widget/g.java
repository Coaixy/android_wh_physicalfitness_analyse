package com.tianmu.biz.widget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.tianmu.biz.bean.InterstitialStyleBean;
import com.tianmu.biz.utils.f0;
import com.tianmu.biz.utils.h1;
import com.tianmu.biz.utils.z;
import com.tianmu.biz.widget.t.a;
import com.tianmu.c.g.i1;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    protected ViewGroup f10426a;
    protected com.tianmu.biz.widget.t.a b;
    protected RelativeLayout.LayoutParams c;
    protected String d;
    protected int e;
    protected int f;
    protected int g;
    protected int h;
    protected boolean i;
    protected double j;
    protected boolean k;
    protected com.tianmu.biz.widget.interaction.slideanimalview.b.a l;
    protected int n;
    protected String o;
    protected View p;
    protected int q;
    protected String r;
    protected InterstitialStyleBean s;
    protected com.tianmu.biz.listener.d x;
    protected int m = 0;
    protected boolean t = true;
    protected boolean u = true;
    protected boolean v = false;
    protected boolean w = false;

    public class a implements a.InterfaceC1059a {

        /* renamed from: a, reason: collision with root package name */
        final g f10427a;

        public a(g gVar) {
            this.f10427a = gVar;
        }

        @Override // com.tianmu.biz.widget.t.a.InterfaceC1059a
        public void a(ViewGroup viewGroup, int i, com.tianmu.c.q.e.a aVar) {
            com.tianmu.biz.listener.d dVar = this.f10427a.x;
            if (dVar != null) {
                dVar.onClick(viewGroup, i, aVar);
            }
        }
    }

    public class b implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        final g f10428a;

        public b(g gVar) {
            this.f10428a = gVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            com.tianmu.biz.listener.d dVar = this.f10428a.x;
            if (dVar != null) {
                dVar.onClick(view, 0, null);
            }
        }
    }

    public static class c<T extends g> {

        /* renamed from: a, reason: collision with root package name */
        private Class<T> f10429a;
        private T b;

        public c(Class<T> cls) {
            this.f10429a = cls;
            try {
                this.b = cls.newInstance();
            } catch (Exception unused) {
                throw new IllegalStateException("InteractionView is not initialized.");
            }
        }

        public c a(double d) {
            this.b.j = d;
            return this;
        }

        public c b(int i) {
            this.b.e = i;
            return this;
        }

        public c c(int i) {
            this.b.f = i;
            return this;
        }

        public c d(int i) {
            T t = this.b;
            t.g = i;
            t.n = i / 3;
            return this;
        }

        public c e(int i) {
            if (i > 0) {
                this.b.m = i;
            }
            return this;
        }

        public c f(int i) {
            this.b.q = i;
            return this;
        }

        public c g(int i) {
            if (i > 0) {
                this.b.n = i;
            }
            return this;
        }

        public c a(int i) {
            this.b.h = i;
            return this;
        }

        public c b(String str) {
            this.b.o = str;
            return this;
        }

        public c c(String str) {
            this.b.r = str;
            return this;
        }

        public c d(boolean z) {
            this.b.t = z;
            return this;
        }

        public c e(boolean z) {
            this.b.v = z;
            return this;
        }

        public c f(boolean z) {
            this.b.u = z;
            return this;
        }

        public c a(View view) {
            this.b.p = view;
            return this;
        }

        public c b(boolean z) {
            this.b.k = z;
            return this;
        }

        public c c(boolean z) {
            this.b.i = z;
            return this;
        }

        public c a(ViewGroup viewGroup) {
            this.b.f10426a = viewGroup;
            return this;
        }

        public c a(InterstitialStyleBean interstitialStyleBean) {
            this.b.s = interstitialStyleBean;
            return this;
        }

        public c a(com.tianmu.biz.listener.d dVar) {
            this.b.x = dVar;
            return this;
        }

        public c a(com.tianmu.biz.widget.interaction.slideanimalview.b.a aVar) {
            this.b.l = aVar;
            return this;
        }

        public c a(String str) {
            this.b.d = str;
            return this;
        }

        public c a(boolean z) {
            this.b.w = z;
            return this;
        }

        public T a() {
            return this.b;
        }
    }

    public void a() {
        int i = this.e;
        if (i == 1) {
            d();
        } else if (i == 2) {
            e();
            if (this.b != null && !TextUtils.isEmpty(this.o)) {
                com.tianmu.biz.widget.t.a aVar = this.b;
                if (aVar instanceof com.tianmu.biz.widget.interaction.slideanimalview.a) {
                    ((com.tianmu.biz.widget.interaction.slideanimalview.a) aVar).setTipsColor(this.o);
                }
            }
        } else if (i == 3) {
            c();
        } else if (i == 5) {
            f();
        } else if (i == 6) {
            b();
        }
        com.tianmu.biz.widget.t.a aVar2 = this.b;
        if (aVar2 != null) {
            aVar2.setShowActionBarUi(this.i);
            this.b.setConfigRaft(this.j);
            this.b.a(j(), Color.parseColor(h()), o(), i(), k());
            this.b.setBottomMargin(this.m);
            if (this.v) {
                this.b.b();
            }
            this.b.setInteractionListener(new a(this));
            RelativeLayout.LayoutParams a2 = h1.a(-2, -2, z.a(this.b.getBottomMargin()));
            this.c = a2;
            this.f10426a.addView(this.b, a2);
        }
    }

    public void b() {
        com.tianmu.biz.widget.t.e.b bVar = new com.tianmu.biz.widget.t.e.b(this.f10426a.getContext(), n(), this.d);
        this.b = bVar;
        bVar.a((View) this.f10426a, true);
        com.tianmu.biz.widget.t.e.b bVar2 = (com.tianmu.biz.widget.t.e.b) this.b;
        int i = this.n;
        bVar2.a(i, i);
        if (this.k) {
            ((com.tianmu.biz.widget.t.e.b) this.b).setTips("滑动或" + this.r);
            return;
        }
        ((com.tianmu.biz.widget.t.e.b) this.b).setSensitivity(this.j);
        ((com.tianmu.biz.widget.t.e.b) this.b).setTips("摇一摇或" + this.r);
        ((com.tianmu.biz.widget.t.e.b) this.b).setTipsLogo(com.tianmu.c.g.b.w);
    }

    public void c() {
        a(this.f10426a);
    }

    public void d() {
        if (this.k) {
            return;
        }
        Context context = this.f10426a.getContext();
        boolean n = n();
        String str = this.d;
        InterstitialStyleBean interstitialStyleBean = this.s;
        com.tianmu.biz.widget.t.b bVar = new com.tianmu.biz.widget.t.b(context, n, str, interstitialStyleBean != null ? interstitialStyleBean.getInteractionViewStyle() : InterstitialStyleBean.INTERACTION_VIEW_STYLE_NORMAL);
        this.b = bVar;
        if (this.w) {
            a(bVar);
        }
    }

    public void e() {
        int i;
        if ("splash".equals(this.d) && ((i = this.f) == 22 || i == 23)) {
            this.f = 21;
        }
        int i2 = this.f;
        if (i2 == 22 || i2 == 23) {
            if (this.l == null) {
                this.l = new com.tianmu.biz.widget.interaction.slideanimalview.b.a();
            }
            this.b = new com.tianmu.biz.widget.interaction.slideanimalview.a(this.f10426a.getContext(), this.n, this.f, i1.h, 0, this.p, n(), this.l, this.d);
        } else {
            this.b = this.q == com.tianmu.biz.widget.t.e.a.u ? new com.tianmu.biz.widget.t.e.a(this.f10426a.getContext(), this.d) : new com.tianmu.biz.widget.t.e.c(this.f10426a.getContext(), false, n(), this.d);
            View view = this.p;
            if (view == null) {
                ((com.tianmu.biz.widget.t.e.c) this.b).a(this.f10426a, true);
            } else {
                ((com.tianmu.biz.widget.t.e.c) this.b).a(view, true);
            }
        }
    }

    public void f() {
        if (this.k) {
            return;
        }
        if (this.f == 51) {
            Context context = this.f10426a.getContext();
            boolean n = n();
            String str = this.d;
            InterstitialStyleBean interstitialStyleBean = this.s;
            this.b = new com.tianmu.biz.widget.t.c(context, n, str, interstitialStyleBean != null ? interstitialStyleBean.getInteractionViewStyle() : InterstitialStyleBean.INTERACTION_VIEW_STYLE_NORMAL);
        } else {
            this.b = new com.tianmu.biz.widget.t.d(this.f10426a.getContext(), this.u, n(), this.d);
        }
        if (this.w) {
            a(this.b);
        }
    }

    public RelativeLayout.LayoutParams g() {
        return this.c;
    }

    public String h() {
        InterstitialStyleBean interstitialStyleBean = this.s;
        return interstitialStyleBean != null ? interstitialStyleBean.getTipsColor() : "#ffffff";
    }

    public int i() {
        InterstitialStyleBean interstitialStyleBean = this.s;
        return z.a(interstitialStyleBean != null ? interstitialStyleBean.getTipsMargin() : 8);
    }

    public int j() {
        InterstitialStyleBean interstitialStyleBean = this.s;
        if (interstitialStyleBean != null) {
            return interstitialStyleBean.getTipsSize();
        }
        return 16;
    }

    public Typeface k() {
        InterstitialStyleBean interstitialStyleBean = this.s;
        return interstitialStyleBean != null ? interstitialStyleBean.getTipsStyle() : Typeface.DEFAULT;
    }

    public com.tianmu.biz.widget.t.a l() {
        return this.b;
    }

    public void m() {
    }

    public boolean n() {
        return this.t;
    }

    public boolean o() {
        InterstitialStyleBean interstitialStyleBean = this.s;
        if (interstitialStyleBean != null) {
            return interstitialStyleBean.isShade();
        }
        return true;
    }

    public void p() {
        f0.d("InteractionView release");
        com.tianmu.biz.widget.t.a aVar = this.b;
        if (aVar != null) {
            aVar.a();
            this.b = null;
        }
        ViewGroup viewGroup = this.f10426a;
        if (viewGroup != null) {
            viewGroup.setOnTouchListener(null);
            this.f10426a.removeAllViews();
            h1.a(this.f10426a);
            this.f10426a = null;
        }
    }

    public void q() {
        a();
    }

    public void r() {
        com.tianmu.biz.widget.t.a aVar = this.b;
        if (aVar != null) {
            aVar.c();
        }
    }

    private void a(View view) {
        if (view != null) {
            view.setOnClickListener(new b(this));
        }
    }
}
