package com.tianmu.c.b.d.g;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.google.android.exoplayer2.ui.DefaultTimeBar;
import com.tianmu.TianmuSDK;
import com.tianmu.ad.SplashAd;
import com.tianmu.ad.bean.SplashAdInfo;
import com.tianmu.biz.activity.TargetViewFeedbackActivity;
import com.tianmu.biz.bean.InterstitialStyleBean;
import com.tianmu.biz.utils.b1;
import com.tianmu.biz.utils.h1;
import com.tianmu.biz.utils.z;
import com.tianmu.biz.widget.AdVideoView;
import com.tianmu.biz.widget.f;
import com.tianmu.biz.widget.g;
import com.tianmu.biz.widget.gravityrotation.GravityRotationView;
import com.tianmu.biz.widget.o;
import com.tianmu.biz.widget.p;
import com.tianmu.biz.widget.t.a;
import com.tianmu.c.g.f0;
import com.tianmu.c.g.x0;
import com.tianmu.c.j.i;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a extends com.tianmu.c.b.d.g.b.b {
    private int A;
    private com.tianmu.biz.widget.gravityrotation.a B;
    private GravityRotationView C;
    private GravityRotationView D;
    private AdVideoView E;
    private ImageView F;
    private com.tianmu.biz.widget.u.a G;
    private com.tianmu.biz.listener.d H;
    private final com.tianmu.c.j.c q;
    private final o r;
    private boolean s;
    private boolean t;
    private int[] u;
    protected com.tianmu.biz.widget.t.a v;
    protected com.tianmu.biz.widget.g w;
    private View x;
    private p y;
    private com.tianmu.biz.widget.e z;

    /* renamed from: com.tianmu.c.b.d.g.a$a, reason: collision with other inner class name */
    public class C1077a implements a.InterfaceC1059a {

        /* renamed from: a, reason: collision with root package name */
        final a f10544a;

        public C1077a(a aVar) {
            this.f10544a = aVar;
        }

        @Override // com.tianmu.biz.widget.t.a.InterfaceC1059a
        public void a(ViewGroup viewGroup, int i, com.tianmu.c.q.e.a aVar) {
            this.f10544a.a(i);
        }
    }

    public class b implements f.b {

        /* renamed from: a, reason: collision with root package name */
        final a f10545a;

        public b(a aVar) {
            this.f10545a = aVar;
        }

        @Override // com.tianmu.biz.widget.f.b
        public void a() {
            this.f10545a.o();
        }

        @Override // com.tianmu.biz.widget.f.b
        public void a(boolean z) {
            this.f10545a.setSplashArcViewSlideAction(z);
        }
    }

    public class c implements AdVideoView.a {

        /* renamed from: a, reason: collision with root package name */
        final a f10546a;

        public c(a aVar) {
            this.f10546a = aVar;
        }

        @Override // com.tianmu.biz.widget.AdVideoView.a
        public void onVideoCompletion(int i) {
            if (this.f10546a.q == null || !(this.f10546a.q instanceof i)) {
                return;
            }
            a aVar = this.f10546a;
            a.super.onVideoFinish((i) aVar.q);
        }

        @Override // com.tianmu.biz.widget.AdVideoView.a
        public void onVideoError() {
            if (this.f10546a.q == null || !(this.f10546a.q instanceof i)) {
                return;
            }
            a aVar = this.f10546a;
            a.super.onVideoError((i) aVar.q);
        }

        @Override // com.tianmu.biz.widget.AdVideoView.a
        public void onVideoPause(int i) {
            if (this.f10546a.q == null || !(this.f10546a.q instanceof i)) {
                return;
            }
            a aVar = this.f10546a;
            a.super.onVideoPause((i) aVar.q);
        }

        @Override // com.tianmu.biz.widget.AdVideoView.a
        public void onVideoPosition(int i, int i2) {
        }

        @Override // com.tianmu.biz.widget.AdVideoView.a
        public void onVideoPrepared(long j) {
        }

        @Override // com.tianmu.biz.widget.AdVideoView.a
        public void onVideoReplay() {
        }

        @Override // com.tianmu.biz.widget.AdVideoView.a
        public void onVideoStart() {
            if (this.f10546a.q == null || !(this.f10546a.q instanceof i)) {
                return;
            }
            a aVar = this.f10546a;
            a.super.onVideoStart((i) aVar.q);
        }
    }

    public class d implements View.OnLongClickListener {

        /* renamed from: a, reason: collision with root package name */
        final a f10547a;

        public d(a aVar) {
            this.f10547a = aVar;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            if (this.f10547a.q == null || TextUtils.isEmpty(this.f10547a.q.Q())) {
                return false;
            }
            TargetViewFeedbackActivity.startActivity(this.f10547a.getContext(), this.f10547a.q.Q());
            if (this.f10547a.r != null) {
                this.f10547a.r.l();
            }
            return true;
        }
    }

    public class e implements com.tianmu.biz.listener.d {

        /* renamed from: a, reason: collision with root package name */
        final a f10548a;

        public e(a aVar) {
            this.f10548a = aVar;
        }

        @Override // com.tianmu.biz.listener.d
        public void onClick(View view, int i, com.tianmu.c.q.e.a aVar) {
            this.f10548a.a(999);
        }
    }

    public class f implements b1.e {

        /* renamed from: a, reason: collision with root package name */
        final a f10549a;

        public f(a aVar) {
            this.f10549a = aVar;
        }

        @Override // com.tianmu.biz.utils.b1.e
        public void a() {
            if (this.f10549a.r != null) {
                this.f10549a.r.l();
            }
        }
    }

    public class g extends com.tianmu.biz.listener.a {
        final a d;

        public g(a aVar) {
            this.d = aVar;
        }

        @Override // com.tianmu.biz.listener.a
        public void onSingleClick(View view) {
            this.d.a(0);
        }
    }

    public class h implements com.tianmu.biz.listener.d {

        /* renamed from: a, reason: collision with root package name */
        final a f10550a;

        public h(a aVar) {
            this.f10550a = aVar;
        }

        @Override // com.tianmu.biz.listener.d
        public void onClick(View view, int i, com.tianmu.c.q.e.a aVar) {
            if (this.f10550a.q != null) {
                com.tianmu.c.q.a.a().a(this.f10550a.q.E(), aVar);
            }
            this.f10550a.a(i);
        }
    }

    public a(@NonNull SplashAd splashAd, @NonNull SplashAdInfo splashAdInfo, @NonNull com.tianmu.c.j.c cVar, @NonNull o oVar) {
        super(splashAd, splashAdInfo);
        this.s = false;
        this.u = new int[]{com.tianmu.c.g.b.k, com.tianmu.c.g.b.l, com.tianmu.c.g.b.m};
        this.H = new h(this);
        this.q = cVar;
        this.r = oVar;
        l();
    }

    private void A() {
        z();
        B();
        m();
        u();
    }

    private void B() {
        F();
        String styleId = getStyleId();
        styleId.hashCode();
        switch (styleId) {
            case "0001":
                s();
                break;
            case "0002":
                v();
                n();
                break;
            case "0003":
                s();
                r();
                break;
        }
    }

    private boolean C() {
        com.tianmu.c.j.c cVar = this.q;
        return cVar != null && 4 == cVar.G();
    }

    private void D() {
    }

    private boolean E() {
        if (getAd() == null) {
            return false;
        }
        return getAd().sensorDisable();
    }

    private void F() {
        setOnClickListener(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i) {
        if (this.t) {
            return;
        }
        this.t = true;
        if (getAdInfo() != null && this.q != null && getAdInfo().getAdInfoStatus(this.q.E()) != null) {
            getAdInfo().getAdInfoStatus(this.q.E()).a(true);
        }
        e();
        if (getAd() != null) {
            getAd().onAdClick(this, getAdInfo(), i);
        }
        o oVar = this.r;
        if (oVar != null) {
            oVar.c();
            this.r.h();
            this.r.n();
        }
    }

    private String getActionButtonContent() {
        com.tianmu.c.j.c cVar = this.q;
        if (cVar != null) {
            return cVar.P();
        }
        return null;
    }

    private View getGravityRotationBackView() {
        if (this.D == null) {
            this.D = new GravityRotationView(getContext());
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.setMargins(-z.a(15), -z.a(6), -z.a(15), -z.a(6));
            this.D.setLayoutParams(layoutParams);
            this.D.addView(this.x);
        }
        return this.D;
    }

    private String getStyleId() {
        try {
            return this.q.g().a();
        } catch (Exception unused) {
            return "0001";
        }
    }

    private void m() {
        com.tianmu.c.j.a j;
        try {
            String styleId = getStyleId();
            com.tianmu.c.j.c cVar = this.q;
            if (cVar == null || !cVar.a0() || (j = this.q.j()) == null || j.o()) {
                return;
            }
            SpannableStringBuilder a2 = b1.a(getContext(), j, false, (b1.e) new f(this), false);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams.addRule(12);
            TextView textView = new TextView(getContext());
            textView.setTextSize(12.0f);
            textView.setTextColor(DefaultTimeBar.DEFAULT_BUFFERED_COLOR);
            textView.setPadding(z.a(15), z.a(5), z.a(67), z.a(15));
            textView.setLayoutParams(layoutParams);
            if (!"0002".equals(styleId)) {
                textView.setBackgroundResource(com.tianmu.c.g.a.f10567a);
            }
            textView.setMovementMethod(LinkMovementMethod.getInstance());
            textView.setText(a2);
            addView(textView);
        } catch (Exception unused) {
        }
    }

    private void n() {
        com.tianmu.c.j.c cVar;
        if (getAd() == null || (cVar = this.q) == null) {
            setSplashArcViewSlideAction(false);
            return;
        }
        int C = cVar.C();
        int D = this.q.D();
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        addView(relativeLayout, new RelativeLayout.LayoutParams(-1, -1));
        com.tianmu.biz.widget.g a2 = new g.c(com.tianmu.biz.widget.f.class).a((ViewGroup) relativeLayout).a("splash").b(C).c(D).d(-2).a(-2).g(z.d() / 3).a(this.H).c(this.q.P()).a(this.q.O()).b(((SplashAd) getAd()).sensorDisable()).e(100).e(true).a(new InterstitialStyleBean()).d(true).a(true).a();
        this.w = a2;
        ((com.tianmu.biz.widget.f) a2).a(new b(this));
        this.w.m();
        this.w.q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
        TextView textView = new TextView(getContext());
        textView.setText("点击前往三方应用或查看详情页");
        textView.setTextSize(18.0f);
        textView.setTextColor(-1);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(12);
        layoutParams.addRule(14);
        layoutParams.bottomMargin = z.a(75);
        textView.setLayoutParams(layoutParams);
        addView(textView);
    }

    private void p() {
        a(getActionButtonContent(), -1);
    }

    private void q() {
        com.tianmu.c.j.c cVar = this.q;
        if (cVar == null || cVar.w() == null || this.q.w().size() == 0) {
            return;
        }
        com.tianmu.biz.widget.u.a aVar = new com.tianmu.biz.widget.u.a(getContext());
        this.G = aVar;
        aVar.setRainImages(this.q.w());
        this.G.setInteractClickListener(new e(this));
        addView(this.G, new RelativeLayout.LayoutParams(-1, -1));
    }

    private void r() {
        if (E()) {
            return;
        }
        com.tianmu.biz.widget.e eVar = this.z;
        if (eVar != null && this.C == null) {
            this.C = eVar.getGravityFront();
        }
        if (this.B == null) {
            this.B = new com.tianmu.biz.widget.gravityrotation.a(getContext());
        }
        GravityRotationView gravityRotationView = this.C;
        if (gravityRotationView == null || this.D == null) {
            return;
        }
        gravityRotationView.a(Boolean.FALSE);
        this.D.a(Boolean.TRUE);
        this.B.a();
        this.B.a(this.C, this.D);
    }

    private void s() {
        com.tianmu.c.j.c cVar;
        boolean z;
        if (getAd() == null || (cVar = this.q) == null) {
            p();
            return;
        }
        int C = cVar.C();
        int D = this.q.D();
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        addView(relativeLayout, new RelativeLayout.LayoutParams(-1, -1));
        if (C == 6) {
            if (((SplashAd) getAd()).sensorDisable()) {
                p();
            } else {
                a("摇一摇或" + getActionButtonContent(), com.tianmu.c.g.b.w);
            }
            z = false;
        } else {
            p();
            z = true;
        }
        com.tianmu.biz.widget.g a2 = new g.c(com.tianmu.biz.widget.g.class).a((ViewGroup) relativeLayout).a("splash").b(C).c(D).d(-2).a(-2).g(z.d() / 3).a(this.H).c(this.q.P()).a(this.q.O()).b(((SplashAd) getAd()).sensorDisable()).e(150).a(new InterstitialStyleBean()).d(z).a(true).a();
        this.w = a2;
        a2.m();
        this.w.q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSplashArcViewSlideAction(boolean z) {
        p pVar = this.y;
        if (pVar != null) {
            pVar.setSlideActionVisibility(0);
            this.y.a(this, z);
            p pVar2 = this.y;
            pVar2.a(pVar2, true);
            this.y.setInteractionListener(new C1077a(this));
        }
    }

    private void t() {
        if (this.q == null) {
            return;
        }
        this.x = ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(f0.f10583a, (ViewGroup) this, false);
        int a2 = getContext().getResources().getDisplayMetrics().widthPixels - z.a(76);
        RelativeLayout relativeLayout = (RelativeLayout) this.x.findViewById(f0.e);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) relativeLayout.getLayoutParams();
        layoutParams.width = a2;
        layoutParams.height = (a2 * 9) / 16;
        relativeLayout.setLayoutParams(layoutParams);
        this.F = (ImageView) this.x.findViewById(f0.b);
        ((TextView) this.x.findViewById(f0.c)).setText(TextUtils.isEmpty(this.q.getDesc()) ? this.q.getTitle() : this.q.getDesc());
        setBackgroundResource(this.u[(int) ((Math.random() * 3) + 0)]);
        addView(this.x);
    }

    private void u() {
        com.tianmu.c.j.c cVar = this.q;
        if (cVar != null && !TextUtils.isEmpty(cVar.h())) {
            h1.a(this.q.h(), this, 20, new d(this));
        }
        com.tianmu.c.j.c cVar2 = this.q;
        if (cVar2 == null || TextUtils.isEmpty(cVar2.f())) {
            return;
        }
        h1.a(this.q.f(), this, (getAd() == null || !getAd().isImmersive()) ? 25 : 50, 20, this.A);
    }

    private void v() {
        if (this.y == null) {
            this.y = new p(getContext());
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams.addRule(12);
            this.y.setLayoutParams(layoutParams);
            addView(this.y);
            this.y.setAnimTransDistancePx(z.a(36));
            this.y.c();
            a((View) this.y, true);
        }
    }

    private void w() {
        View inflate = ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(x0.f10628a, (ViewGroup) this, false);
        this.x = inflate;
        this.F = (ImageView) inflate.findViewById(x0.b);
        addView("0003".equals(getStyleId()) ? getGravityRotationBackView() : this.x);
    }

    private void x() {
        com.tianmu.c.j.c cVar = this.q;
        if (cVar != null && cVar.isVideo() && (this.q instanceof i)) {
            AdVideoView adVideoView = (AdVideoView) this.x.findViewById(f0.d);
            this.E = adVideoView;
            adVideoView.a((i) this.q);
            this.E.setVideoListener(new c(this));
            this.E.setMute(getAd().isMute());
            this.E.start();
            this.E.setVisibility(0);
            if (C()) {
                return;
            }
            this.E.setWeightGreaterThan(1.7d);
        }
    }

    private void y() {
        try {
            if (this.q.isVideo()) {
                TianmuSDK.getInstance().getImageLoader().loadImage(getContext(), this.q.getImageUrl(), this.F);
            } else {
                TianmuSDK.getInstance().getImageLoader().loadImage(getContext(), this.q.getImageUrl(), this.F, this.o);
            }
        } catch (Exception unused) {
        }
    }

    private void z() {
        if (C()) {
            t();
        } else {
            w();
        }
    }

    @Override // com.tianmu.c.b.d.g.b.b, com.tianmu.c.b.b.e
    public void f() {
        super.f();
        this.H = null;
        com.tianmu.biz.widget.gravityrotation.a aVar = this.B;
        if (aVar != null) {
            aVar.b();
            this.B = null;
        }
        com.tianmu.biz.widget.u.a aVar2 = this.G;
        if (aVar2 != null) {
            aVar2.b();
            this.G = null;
        }
        p pVar = this.y;
        if (pVar != null) {
            pVar.b();
            this.y = null;
        }
        com.tianmu.biz.widget.t.a aVar3 = this.v;
        if (aVar3 != null) {
            aVar3.a();
            this.v = null;
        }
        com.tianmu.biz.widget.g gVar = this.w;
        if (gVar != null) {
            gVar.p();
            this.w = null;
        }
        com.tianmu.biz.widget.e eVar = this.z;
        if (eVar != null) {
            eVar.b();
            this.z = null;
        }
        AdVideoView adVideoView = this.E;
        if (adVideoView != null) {
            adVideoView.r();
        }
        h1.a(this);
        removeAllViews();
    }

    public View getHotView() {
        String styleId = getStyleId();
        styleId.hashCode();
        return !styleId.equals("0002") ? this.z : this.y;
    }

    @Override // com.tianmu.c.b.d.g.b.b
    public void i() {
        super.i();
        j();
        y();
        x();
    }

    public void j() {
        q();
    }

    public void k() {
        A();
    }

    public void l() {
        D();
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        AdVideoView adVideoView;
        super.onWindowVisibilityChanged(i);
        if (i == 0 && (adVideoView = this.E) != null) {
            adVideoView.D();
        }
        o oVar = this.r;
        if (oVar != null) {
            oVar.a(i);
        }
    }

    public void setClosePosition(int i) {
        this.A = i;
    }

    @Override // com.tianmu.c.b.d.g.b.b
    public void a(int i, String str) {
        o oVar = this.r;
        if (oVar != null) {
            oVar.a(i, str);
        }
    }

    private void a(View view, boolean z) {
        if (z) {
            view.setOnClickListener(new g(this));
        }
    }

    private void a(String str, int i) {
        com.tianmu.biz.widget.e eVar = new com.tianmu.biz.widget.e(getContext(), str);
        this.z = eVar;
        eVar.setLeftLogo(i);
        if (this.s) {
            this.z.c();
        }
        this.z.setGravityRotationViewHeight(200);
        addView(this.z, h1.a());
        a(this.z.getClickArea(), true);
    }
}
