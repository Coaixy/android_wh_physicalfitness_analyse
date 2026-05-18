package com.tianmu.c.b.d.e.c;

import android.content.Context;
import android.graphics.Color;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tianmu.TianmuSDK;
import com.tianmu.ad.bean.InterstitialAdInfo;
import com.tianmu.biz.bean.InterstitialStyleBean;
import com.tianmu.biz.utils.e1;
import com.tianmu.biz.utils.h1;
import com.tianmu.biz.utils.z;
import com.tianmu.biz.widget.AdTargetView;
import com.tianmu.biz.widget.b;
import com.tianmu.biz.widget.g;
import com.tianmu.biz.widget.n;
import com.tianmu.c.g.i1;
import com.tianmu.c.p.r;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class a {
    protected RelativeLayout A;
    protected int B;
    protected int C;
    protected int F;
    private int G;
    private TextView I;
    private boolean K;
    private View.OnLongClickListener L;
    protected String M;
    protected String N;
    protected String O;
    protected String P;
    protected String Q;
    private com.tianmu.biz.widget.u.a R;

    /* renamed from: a, reason: collision with root package name */
    protected int f10511a;
    protected int b;
    protected int c;
    protected int d;
    protected RelativeLayout e;
    protected ViewGroup f;
    protected RelativeLayout g;
    protected ImageView h;
    protected AdTargetView i;
    protected TextView j;
    protected TextView k;
    protected TextView l;
    protected n m;
    protected ViewGroup n;
    protected com.tianmu.biz.widget.b o;
    protected InterstitialAdInfo p;
    protected com.tianmu.c.b.d.e.a q;
    protected ViewGroup r;
    protected Context s;
    protected com.tianmu.listener.b t;
    protected int u;
    protected boolean v;
    protected com.tianmu.biz.listener.a w;
    protected com.tianmu.biz.listener.a x;
    protected com.tianmu.biz.listener.d y;
    protected com.tianmu.biz.widget.g z;
    protected int D = 4000;
    protected boolean E = true;
    protected Handler H = new Handler(Looper.getMainLooper());
    List<View> J = new ArrayList();

    /* renamed from: com.tianmu.c.b.d.e.c.a$a, reason: collision with other inner class name */
    public class RunnableC1072a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final a f10512a;

        public RunnableC1072a(a aVar) {
            this.f10512a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewGroup viewGroup = this.f10512a.n;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
                this.f10512a.n.setAnimation(com.tianmu.biz.utils.e.a());
            }
        }
    }

    public class b implements n.d {

        /* renamed from: a, reason: collision with root package name */
        final a f10513a;

        public b(a aVar) {
            this.f10513a = aVar;
        }

        @Override // com.tianmu.biz.widget.n.d
        public void close() {
            n nVar;
            a aVar = this.f10513a;
            com.tianmu.biz.listener.a aVar2 = aVar.x;
            if (aVar2 == null || (nVar = aVar.m) == null) {
                return;
            }
            aVar2.onClick(nVar);
        }
    }

    public class c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final boolean f10514a;
        final int b;
        final a c;

        public c(a aVar, boolean z, int i) {
            this.c = aVar;
            this.f10514a = z;
            this.b = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            RelativeLayout relativeLayout;
            if (this.f10514a && (relativeLayout = this.c.A) != null && this.b == 2) {
                relativeLayout.setBackgroundColor(Color.parseColor("#00000000"));
            }
            this.c.u();
            this.c.v();
        }
    }

    public class d implements b.d {

        /* renamed from: a, reason: collision with root package name */
        final a f10515a;

        public d(a aVar) {
            this.f10515a = aVar;
        }

        @Override // com.tianmu.biz.widget.b.d
        public void onAutoClick(View view, int i, int i2) {
            InterstitialAdInfo interstitialAdInfo = this.f10515a.p;
            if (interstitialAdInfo != null && interstitialAdInfo.getAdData() != null && this.f10515a.p.getAdData().M() != null) {
                this.f10515a.p.getAdData().M().a(i, i2);
            }
            com.tianmu.biz.listener.a aVar = this.f10515a.w;
            if (aVar != null) {
                aVar.onSingleClick(view);
            }
        }
    }

    public class e implements b.e {

        /* renamed from: a, reason: collision with root package name */
        final a f10516a;

        public e(a aVar) {
            this.f10516a = aVar;
        }

        @Override // com.tianmu.biz.widget.b.e
        public void close() {
            this.f10516a.b();
        }
    }

    public class f implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final a f10517a;

        public f(a aVar) {
            this.f10517a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.tianmu.biz.widget.b bVar = this.f10517a.o;
            if (bVar != null) {
                bVar.setVisibility(0);
                this.f10517a.o.c();
            }
        }
    }

    public a(com.tianmu.c.b.d.e.a aVar, InterstitialAdInfo interstitialAdInfo) {
        this.q = aVar;
        this.p = interstitialAdInfo;
        this.s = aVar.getContext();
        InterstitialAdInfo interstitialAdInfo2 = this.p;
        if (interstitialAdInfo2 != null) {
            com.tianmu.c.j.f a2 = r.L().a(interstitialAdInfo2.getPosId());
            if (a2 != null) {
                this.K = a2.l();
            }
            if (this.p.getAdData() != null) {
                com.tianmu.c.j.c adData = this.p.getAdData();
                this.M = adData.getTitle();
                this.N = adData.getDesc();
                if (TextUtils.isEmpty(this.M) && !TextUtils.isEmpty(this.N)) {
                    this.M = this.N;
                } else if (!TextUtils.isEmpty(this.M) && TextUtils.isEmpty(this.N)) {
                    this.N = this.M;
                }
                this.O = adData.getImageUrl();
                this.P = adData.b();
                this.Q = adData.onlyGetAppIconUrl();
            }
        }
    }

    private void C() {
        if (this.v) {
            return;
        }
        InterstitialAdInfo interstitialAdInfo = this.p;
        if ((interstitialAdInfo == null && interstitialAdInfo.getAdData() == null) || this.p.getAdData().w() == null || this.p.getAdData().w().size() == 0) {
            return;
        }
        com.tianmu.biz.widget.u.a aVar = new com.tianmu.biz.widget.u.a(this.s);
        this.R = aVar;
        aVar.setRainImages(this.p.getAdData().w());
        this.R.setInteractClickListener(this.y);
        if (i() != null) {
            i().addView(this.R, new RelativeLayout.LayoutParams(-1, -1));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.tianmu.c.b.d.e.c.a a(com.tianmu.c.b.d.e.a r1, int r2, com.tianmu.ad.bean.InterstitialAdInfo r3, com.tianmu.listener.b r4, boolean r5, int r6) {
        /*
            r0 = 1
            if (r2 == r0) goto L42
            r0 = 2
            if (r2 == r0) goto L34
            switch(r2) {
                case 6: goto L2e;
                case 7: goto L28;
                case 8: goto L1a;
                case 9: goto Lb;
                default: goto L9;
            }
        L9:
            r1 = 0
            goto L50
        Lb:
            if (r5 == 0) goto L14
            com.tianmu.c.b.d.e.c.h r2 = new com.tianmu.c.b.d.e.c.h
            r2.<init>(r1, r3)
        L12:
            r1 = r2
            goto L50
        L14:
            com.tianmu.c.b.d.e.c.e r2 = new com.tianmu.c.b.d.e.c.e
            r2.<init>(r1, r3)
            goto L12
        L1a:
            if (r5 == 0) goto L22
            com.tianmu.c.b.d.e.c.h r2 = new com.tianmu.c.b.d.e.c.h
            r2.<init>(r1, r3)
            goto L12
        L22:
            com.tianmu.c.b.d.e.c.f r2 = new com.tianmu.c.b.d.e.c.f
            r2.<init>(r1, r3)
            goto L12
        L28:
            com.tianmu.c.b.d.e.c.b r2 = new com.tianmu.c.b.d.e.c.b
            r2.<init>(r1, r3)
            goto L12
        L2e:
            com.tianmu.c.b.d.e.c.c r2 = new com.tianmu.c.b.d.e.c.c
            r2.<init>(r1, r3)
            goto L12
        L34:
            if (r5 == 0) goto L3c
            com.tianmu.c.b.d.e.c.i r2 = new com.tianmu.c.b.d.e.c.i
            r2.<init>(r1, r3)
            goto L12
        L3c:
            com.tianmu.c.b.d.e.c.g r2 = new com.tianmu.c.b.d.e.c.g
            r2.<init>(r1, r3)
            goto L12
        L42:
            if (r5 == 0) goto L4a
            com.tianmu.c.b.d.e.c.h r2 = new com.tianmu.c.b.d.e.c.h
            r2.<init>(r1, r3)
            goto L12
        L4a:
            com.tianmu.c.b.d.e.c.d r2 = new com.tianmu.c.b.d.e.c.d
            r2.<init>(r1, r3)
            goto L12
        L50:
            if (r1 == 0) goto L5b
            r1.a(r5)
            r1.a(r4)
            r1.d(r6)
        L5b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tianmu.c.b.d.e.c.a.a(com.tianmu.c.b.d.e.a, int, com.tianmu.ad.bean.InterstitialAdInfo, com.tianmu.listener.b, boolean, int):com.tianmu.c.b.d.e.c.a");
    }

    public void A() {
        if (this.h == null) {
            return;
        }
        TianmuSDK.getInstance().getImageLoader().loadImage(this.h.getContext(), this.O, this.h, this.t);
    }

    public void B() {
        Handler handler = this.H;
        if (handler != null) {
            handler.postDelayed(new f(this), 1000L);
        }
    }

    public void b() {
    }

    public void c() {
        com.tianmu.biz.widget.b bVar = this.o;
        if (bVar != null) {
            bVar.a();
        }
    }

    public ViewGroup d() {
        ViewGroup viewGroup = (ViewGroup) ((LayoutInflater) this.s.getSystemService("layout_inflater")).inflate(com.tianmu.c.g.c.f10573a, (ViewGroup) this.q, false);
        TextView textView = (TextView) viewGroup.findViewById(com.tianmu.c.g.c.b);
        TextView textView2 = (TextView) viewGroup.findViewById(com.tianmu.c.g.c.c);
        this.I = (TextView) viewGroup.findViewById(com.tianmu.c.g.c.d);
        ImageView imageView = (ImageView) viewGroup.findViewById(com.tianmu.c.g.c.e);
        InterstitialAdInfo interstitialAdInfo = this.p;
        if (interstitialAdInfo != null && interstitialAdInfo.getAdData() != null) {
            a(textView, textView2);
            if (TextUtils.isEmpty(this.p.getAdData().onlyGetAppIconUrl())) {
                imageView.setVisibility(8);
            } else {
                TianmuSDK.getInstance().getImageLoader().loadRoundImage(this.s, 4, this.p.getAdData().onlyGetAppIconUrl(), imageView, new com.tianmu.e.r.s.d.i());
                imageView.setVisibility(0);
            }
            this.I.setText(this.p.getAdData().b());
        }
        this.I.setOnClickListener(this.w);
        a(this.I);
        return viewGroup;
    }

    public com.tianmu.biz.widget.b e() {
        return this.o;
    }

    public final List<View> f() {
        return this.J;
    }

    public int g() {
        return this.G;
    }

    public abstract ViewGroup h();

    public abstract ViewGroup i();

    public View j() {
        if (this.K) {
            List<View> f2 = f();
            if (f2 == null || f2.isEmpty()) {
                TextView textView = this.I;
                if (textView != null) {
                    return textView;
                }
            } else {
                View view = f2.get(0);
                if (view != null) {
                    return view;
                }
            }
        }
        return this.f;
    }

    public n k() {
        return this.m;
    }

    public int l() {
        try {
            return (int) e1.d(this.s);
        } catch (Exception unused) {
            return z.a(24);
        }
    }

    public abstract View m();

    public void n() {
        o();
        x();
    }

    public abstract void o();

    public boolean p() {
        return this.u == 1;
    }

    public boolean q() {
        InterstitialAdInfo interstitialAdInfo = this.p;
        return interstitialAdInfo != null && interstitialAdInfo.isShowActionBar();
    }

    public boolean r() {
        InterstitialAdInfo interstitialAdInfo;
        if (this.K || (interstitialAdInfo = this.p) == null || interstitialAdInfo.getAdData() == null) {
            return false;
        }
        return this.p.getAdData().c0();
    }

    public void s() {
    }

    public void t() {
        u();
        com.tianmu.biz.widget.u.a aVar = this.R;
        if (aVar != null) {
            aVar.b();
            this.R = null;
        }
        this.n = null;
        com.tianmu.biz.widget.b bVar = this.o;
        if (bVar != null) {
            bVar.b();
            this.o = null;
        }
        this.w = null;
        this.t = null;
        n nVar = this.m;
        if (nVar != null) {
            nVar.b();
            this.m = null;
        }
        Handler handler = this.H;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.H = null;
        }
    }

    public void u() {
        com.tianmu.biz.widget.g gVar = this.z;
        if (gVar != null) {
            if (gVar.l() != null) {
                h1.a(this.z.l());
            }
            this.z.p();
            this.z = null;
        }
    }

    public void v() {
    }

    public void w() {
    }

    public abstract void x();

    public void y() {
        TextView textView = this.l;
        if (textView != null) {
            textView.setText(this.M);
        }
        TextView textView2 = this.k;
        if (textView2 != null) {
            textView2.setText(this.N);
        }
    }

    public void z() {
        A();
        y();
        InterstitialAdInfo interstitialAdInfo = this.p;
        if (interstitialAdInfo == null || this.i == null || interstitialAdInfo.getAdData() == null) {
            return;
        }
        this.i.setText(this.p.getAdData().h());
        View.OnLongClickListener onLongClickListener = this.L;
        if (onLongClickListener != null) {
            this.i.setOnLongClickListener(onLongClickListener);
        }
    }

    public void a() {
        C();
    }

    public void b(int i) {
        this.G = i;
    }

    public void c(int i) {
        n nVar = this.m;
        if (nVar != null) {
            nVar.setCountDownText(i);
        }
    }

    public void d(int i) {
        this.F = i;
    }

    public void e(int i) {
        this.u = i;
    }

    public void a(int i) {
        a(i, true, l(), z.a(10), 0, 0, 0);
    }

    public void b(int i, int i2) {
    }

    public void a(int i, int i2) {
        AdTargetView adTargetView = this.i;
        if (adTargetView != null) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) adTargetView.getLayoutParams();
            layoutParams.rightMargin = z.a(i2);
            layoutParams.bottomMargin = z.a(i);
            this.i.setLayoutParams(layoutParams);
        }
    }

    public void b(com.tianmu.biz.listener.a aVar) {
        this.w = aVar;
    }

    public void a(int i, int i2, int i3, int i4) {
        a(i, true, i2, i3, 0, i4, 0);
    }

    public void a(int i, String str, InterstitialStyleBean interstitialStyleBean, int i2, boolean z, boolean z2) {
        InterstitialAdInfo interstitialAdInfo;
        Handler handler;
        if (this.A == null || (interstitialAdInfo = this.p) == null || interstitialAdInfo.getAdData() == null) {
            return;
        }
        int C = this.p.getAdData().C();
        com.tianmu.biz.widget.g a2 = new g.c(com.tianmu.biz.widget.g.class).a((ViewGroup) this.A).a("interstitial").b(C).c(this.p.getAdData().D()).d(this.B).a(this.C).a(this.y).c(this.p.getAdData().P()).f(z).c(q()).a(this.p.getAdData().O()).b(this.q.getAd().sensorDisable()).a(new com.tianmu.biz.widget.interaction.slideanimalview.b.a()).g(i).b(str).e(i2).a(interstitialStyleBean).a();
        this.z = a2;
        a2.m();
        this.z.q();
        if (z2 && C == 2) {
            this.A.setBackgroundColor(Color.parseColor("#32000000"));
        }
        if (!this.E || (handler = this.H) == null) {
            return;
        }
        handler.postDelayed(new c(this, z2, C), this.D);
    }

    public void a(int i, boolean z, int i2, int i3, int i4, int i5, int i6) {
        InterstitialAdInfo interstitialAdInfo = this.p;
        if (interstitialAdInfo == null || interstitialAdInfo.getAdData() == null || !this.p.getAdData().a0() || this.p.getAdData().j() == null || this.p.getAdData().j().o()) {
            return;
        }
        com.tianmu.biz.widget.a aVar = new com.tianmu.biz.widget.a(this.s);
        aVar.a(this.p.getAdData().j(), i <= 0, this.v);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i, -2);
        if (z) {
            layoutParams.setMargins(i3, i2, i3, i4);
        }
        if (i5 == 1) {
            layoutParams.addRule(11);
        }
        if (i6 == 3) {
            layoutParams.addRule(12);
        }
        this.e.addView(aVar, layoutParams);
    }

    public void a(View.OnLongClickListener onLongClickListener) {
        this.L = onLongClickListener;
    }

    public void a(View view) {
        List<View> list = this.J;
        if (list != null) {
            list.add(view);
        }
    }

    public void a(ViewGroup viewGroup) {
        a(viewGroup, 48, 23);
    }

    public void a(ViewGroup viewGroup, int i, int i2) {
        if (viewGroup == null) {
            return;
        }
        TextView textView = new TextView(this.s);
        this.j = textView;
        textView.setPadding(z.a(6), z.a(1), z.a(6), z.a(1));
        this.j.setTextSize(10.0f);
        this.j.setTextColor(Color.parseColor("#c4c4c4"));
        this.j.setBackgroundResource(com.tianmu.c.g.b.r);
        this.j.setVisibility(8);
        this.j.setText(i1.j);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(12);
        layoutParams.bottomMargin = z.a(i);
        layoutParams.leftMargin = z.a(i2);
        if (i() != null) {
            i().addView(this.j, layoutParams);
        }
        if (TextUtils.isEmpty(this.p.getAdData().f())) {
            return;
        }
        this.j.setText(this.p.getAdData().f());
        this.j.setVisibility(0);
    }

    public void a(ViewGroup viewGroup, int i, int i2, int i3, long j) {
        if (viewGroup == null) {
            return;
        }
        this.n = d();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i3, -2);
        layoutParams.addRule(12, viewGroup.getId());
        layoutParams.addRule(14, viewGroup.getId());
        layoutParams.bottomMargin = i;
        layoutParams.leftMargin = i2;
        layoutParams.rightMargin = i2;
        this.n.setVisibility(8);
        viewGroup.addView(this.n, layoutParams);
        if (j <= 0) {
            this.n.setVisibility(0);
            return;
        }
        Handler handler = this.H;
        if (handler != null) {
            handler.postDelayed(new RunnableC1072a(this), j);
        }
    }

    public void a(ViewGroup viewGroup, ViewGroup.LayoutParams layoutParams) {
        Context context = this.s;
        if (context == null || viewGroup == null || layoutParams == null) {
            return;
        }
        this.o = new com.tianmu.biz.widget.b(context);
        InterstitialAdInfo interstitialAdInfo = this.p;
        if (interstitialAdInfo != null && interstitialAdInfo.getAdData() != null) {
            this.o.setImage(this.p.getAdData().getAppIconUrl());
            this.o.setCountdownTime(this.p.getAdData().I());
        }
        this.o.setAutoClickListener(new d(this));
        this.o.setCloseListener(new e(this));
        this.o.setVisibility(8);
        viewGroup.addView(this.o, layoutParams);
    }

    public void a(ViewGroup viewGroup, ViewGroup viewGroup2, int i, int i2, int i3) {
        a(i(), viewGroup, viewGroup2, i, i2, i3);
    }

    public void a(ViewGroup viewGroup, ViewGroup viewGroup2, ViewGroup viewGroup3, int i, int i2, int i3) {
        int i4;
        int i5;
        if (viewGroup2 == null || viewGroup3 == null) {
            return;
        }
        int id = viewGroup2.getId();
        int id2 = viewGroup3.getId();
        n nVar = new n(this.s);
        this.m = nVar;
        int i6 = this.F;
        if (i6 > 0) {
            nVar.setCountDownText(i6);
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(6, id);
        if (i3 == 1) {
            i5 = z.a(i2);
            layoutParams.addRule(5, id2);
            i4 = 0;
        } else {
            int a2 = z.a(i2);
            layoutParams.addRule(7, id2);
            i4 = a2;
            i5 = 0;
        }
        layoutParams.setMargins(i5, z.a(i), i4, 0);
        if (viewGroup != null) {
            viewGroup.addView(this.m, layoutParams);
        }
        this.m.setListener(new b(this));
    }

    public void a(ImageView imageView) {
        a(imageView, this.O);
    }

    public void a(ImageView imageView, String str) {
        if (imageView == null || TextUtils.isEmpty(str)) {
            return;
        }
        TianmuSDK.getInstance().getImageLoader().loadImage(TianmuSDK.getInstance().getContext(), str, imageView, this.t);
    }

    public void a(TextView textView, TextView textView2) {
        if (TextUtils.isEmpty(this.M) || TextUtils.isEmpty(this.N)) {
            return;
        }
        if (!this.M.equals(this.N)) {
            if (textView != null) {
                textView.setText(this.M);
            }
            if (textView2 != null) {
                textView2.setText(this.N);
                return;
            }
            return;
        }
        if (textView != null) {
            textView.setMaxLines(2);
            textView.setText(this.M);
        }
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
    }

    public void a(com.tianmu.biz.listener.a aVar) {
        this.x = aVar;
    }

    public void a(com.tianmu.biz.listener.d dVar) {
        this.y = dVar;
    }

    public void a(com.tianmu.listener.b bVar) {
        this.t = bVar;
    }

    public void a(boolean z) {
        int i;
        this.f10511a = this.s.getResources().getDisplayMetrics().widthPixels;
        int i2 = this.s.getResources().getDisplayMetrics().heightPixels;
        this.b = i2;
        this.v = z;
        if (!z || i2 <= (i = this.f10511a)) {
            return;
        }
        this.f10511a = i2;
        this.b = i;
    }
}
