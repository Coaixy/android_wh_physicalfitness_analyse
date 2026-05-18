package com.tianmu.c.b.d.e.c;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.tianmu.TianmuSDK;
import com.tianmu.ad.bean.InterstitialAdInfo;
import com.tianmu.biz.bean.InterstitialStyleBean;
import com.tianmu.biz.utils.h1;
import com.tianmu.biz.utils.z;
import com.tianmu.biz.widget.AdTargetView;
import com.tianmu.biz.widget.m;
import com.tianmu.biz.widget.n;
import com.tianmu.c.g.c0;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class f extends com.tianmu.c.b.d.e.c.a {
    protected FrameLayout S;
    protected ImageView T;
    protected TextView U;
    protected TextView V;
    protected LinearLayout W;
    protected TextView X;
    protected int Y;

    public class a implements ViewTreeObserver.OnPreDrawListener {

        /* renamed from: a, reason: collision with root package name */
        final f f10522a;

        public a(f fVar) {
            this.f10522a = fVar;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            FrameLayout frameLayout = this.f10522a.S;
            if (frameLayout == null) {
                return true;
            }
            ViewTreeObserver viewTreeObserver = frameLayout.getViewTreeObserver();
            if (!viewTreeObserver.isAlive()) {
                return true;
            }
            f fVar = this.f10522a;
            fVar.Y = fVar.g.getWidth();
            viewTreeObserver.removeOnPreDrawListener(this);
            int a2 = ((this.f10522a.Y - z.a(12)) * 9) / 16;
            ViewGroup.LayoutParams layoutParams = this.f10522a.S.getLayoutParams();
            layoutParams.height = a2;
            this.f10522a.S.setLayoutParams(layoutParams);
            if (this.f10522a.r()) {
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
                int i = c0.c;
                layoutParams2.addRule(8, i);
                layoutParams2.addRule(7, i);
                layoutParams2.bottomMargin = z.a(60);
                layoutParams2.rightMargin = z.a(12);
                f fVar2 = this.f10522a;
                fVar2.a(fVar2.r, layoutParams2);
            }
            this.f10522a.C();
            f fVar3 = this.f10522a;
            if (fVar3.e != null && !fVar3.p()) {
                this.f10522a.e.setBackgroundColor(-1);
            }
            this.f10522a.a();
            f fVar4 = this.f10522a;
            ViewGroup viewGroup = fVar4.f;
            fVar4.b(viewGroup, viewGroup, 12, 12, fVar4.g());
            this.f10522a.a(-1);
            return true;
        }
    }

    public class b implements n.d {

        /* renamed from: a, reason: collision with root package name */
        final f f10523a;

        public b(f fVar) {
            this.f10523a = fVar;
        }

        @Override // com.tianmu.biz.widget.n.d
        public void close() {
            n nVar;
            f fVar = this.f10523a;
            com.tianmu.biz.listener.a aVar = fVar.x;
            if (aVar == null || (nVar = fVar.m) == null) {
                return;
            }
            aVar.onClick(nVar);
        }
    }

    public class c implements n.c {

        /* renamed from: a, reason: collision with root package name */
        final f f10524a;

        public c(f fVar) {
            this.f10524a = fVar;
        }

        @Override // com.tianmu.biz.widget.n.c
        public void a() {
            RelativeLayout relativeLayout = this.f10524a.g;
            if (relativeLayout != null) {
                relativeLayout.removeAllViews();
                m mVar = new m(this.f10524a.s);
                if (this.f10524a.Y > z.a(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_VSYNC_HELPER)) {
                    this.f10524a.Y = z.a(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_VSYNC_HELPER);
                }
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f10524a.g.getLayoutParams();
                int d = z.d();
                int i = this.f10524a.Y;
                layoutParams.leftMargin = (d - i) / 2;
                layoutParams.width = i;
                int i2 = (i * 11) / 7;
                layoutParams.topMargin = (z.c() - i2) / 2;
                this.f10524a.g.setLayoutParams(layoutParams);
                f fVar = this.f10524a;
                fVar.g.addView(mVar, new FrameLayout.LayoutParams(fVar.Y, i2));
                InterstitialAdInfo interstitialAdInfo = this.f10524a.p;
                if (interstitialAdInfo != null && interstitialAdInfo.getAdData() != null) {
                    mVar.a(this.f10524a.p.getAdData().getAppIconUrl(), this.f10524a.p.getAdData().getAppName(), this.f10524a.p.getAdData().h());
                    mVar.setFeedbackListener(this.f10524a.p.getAdData());
                }
                com.tianmu.biz.widget.b bVar = this.f10524a.o;
                if (bVar != null) {
                    RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) bVar.getLayoutParams();
                    layoutParams2.addRule(14);
                    layoutParams2.addRule(8, c0.c);
                    layoutParams2.bottomMargin = z.a(50);
                    this.f10524a.o.setLayoutParams(layoutParams2);
                }
                mVar.getTvActionBtn().setOnClickListener(this.f10524a.w);
            }
        }
    }

    public f(com.tianmu.c.b.d.e.a aVar, InterstitialAdInfo interstitialAdInfo) {
        super(aVar, interstitialAdInfo);
    }

    @Override // com.tianmu.c.b.d.e.c.a
    public void A() {
        InterstitialAdInfo interstitialAdInfo = this.p;
        if (interstitialAdInfo == null || interstitialAdInfo.getAdData() == null) {
            return;
        }
        TianmuSDK.getInstance().getImageLoader().loadRoundImage(this.s, 5, this.p.getAdData().getAppIconUrl(), this.T, new com.tianmu.e.r.s.d.i());
        this.U.setText(this.p.getAdData().f());
        this.V.setText(this.p.getAdData().getAppName());
        if (this.p.isVideo()) {
            h1.a(this.S, this.p.getMediaView(this.S));
            return;
        }
        ImageView imageView = new ImageView(this.S.getContext());
        imageView.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        TianmuSDK.getInstance().getImageLoader().loadImage(this.s, this.p.getAdData().getImageUrl(), imageView, this.t);
        this.S.addView(imageView);
    }

    public void C() {
        if (D()) {
            InterstitialStyleBean interstitialStyleBean = new InterstitialStyleBean();
            interstitialStyleBean.setTipsMargin(-20);
            interstitialStyleBean.setTipsSize(16);
            interstitialStyleBean.setInteractionViewStyle(InterstitialStyleBean.INTERACTION_VIEW_STYLE_SECOND_JUMP);
            a(this.B / 2, "", interstitialStyleBean, 0, true, true);
        }
    }

    public boolean D() {
        InterstitialAdInfo interstitialAdInfo = this.p;
        if (interstitialAdInfo != null && interstitialAdInfo.getAdData() != null) {
            int C = this.p.getAdData().C();
            int D = this.p.getAdData().D();
            if ((C == 1 || C == 5) && (C != 5 || D == 51)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.tianmu.c.b.d.e.c.a
    public void b() {
        super.b();
        n nVar = this.m;
        if (nVar != null) {
            nVar.a();
        }
    }

    @Override // com.tianmu.c.b.d.e.c.a
    public ViewGroup h() {
        return this.f;
    }

    @Override // com.tianmu.c.b.d.e.c.a
    public ViewGroup i() {
        return this.e;
    }

    @Override // com.tianmu.c.b.d.e.c.a
    public View m() {
        return this.r;
    }

    @Override // com.tianmu.c.b.d.e.c.a
    public void o() {
        ViewGroup viewGroup = (ViewGroup) ((LayoutInflater) this.s.getSystemService("layout_inflater")).inflate(c0.f10574a, (ViewGroup) this.q, false);
        this.r = viewGroup;
        this.e = (RelativeLayout) viewGroup.findViewById(c0.b);
        this.f = (ViewGroup) this.r.findViewById(c0.d);
        this.g = (RelativeLayout) this.r.findViewById(c0.c);
        this.S = (FrameLayout) this.r.findViewById(c0.e);
        this.i = (AdTargetView) this.r.findViewById(c0.l);
        this.T = (ImageView) this.r.findViewById(c0.f);
        this.U = (TextView) this.r.findViewById(c0.g);
        this.V = (TextView) this.r.findViewById(c0.h);
        this.A = (RelativeLayout) this.r.findViewById(c0.i);
        this.W = (LinearLayout) this.r.findViewById(c0.j);
        TextView textView = (TextView) this.r.findViewById(c0.k);
        this.X = textView;
        a(textView);
    }

    @Override // com.tianmu.c.b.d.e.c.a
    public void x() {
        this.S.getViewTreeObserver().addOnPreDrawListener(new a(this));
    }

    @Override // com.tianmu.c.b.d.e.c.a
    public void z() {
        super.z();
    }

    public void b(ViewGroup viewGroup, ViewGroup viewGroup2, int i, int i2, int i3) {
        int i4;
        if (viewGroup == null || viewGroup2 == null) {
            return;
        }
        int id = viewGroup.getId();
        int id2 = viewGroup2.getId();
        n nVar = new n(this.s, true);
        this.m = nVar;
        int i5 = this.F;
        if (i5 > 0) {
            nVar.setCountDownText(i5);
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(6, id);
        int a2 = z.a(i2);
        if (i3 == 1) {
            layoutParams.addRule(5, id2);
            i4 = 0;
        } else {
            layoutParams.addRule(7, id2);
            i4 = a2;
            a2 = 0;
        }
        layoutParams.setMargins(a2, z.a(i), i4, 0);
        if (i() != null) {
            i().addView(this.m, layoutParams);
        }
        this.m.setListener(new b(this));
        this.m.setListener(new c(this));
    }
}
