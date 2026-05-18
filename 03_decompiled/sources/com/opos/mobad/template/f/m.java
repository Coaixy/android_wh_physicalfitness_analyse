package com.opos.mobad.template.f;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.heytap.msp.mobad.api.R;
import com.opos.mobad.template.cmn.af;
import com.opos.mobad.template.cmn.j;
import com.opos.mobad.template.cmn.y;
import com.opos.mobad.template.cmn.z;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class m extends com.opos.mobad.template.j.a {
    private boolean A;
    private int B;
    private Bitmap C;
    private com.opos.mobad.d.d.a D;
    private ViewTreeObserver.OnPreDrawListener E;
    private boolean F;
    private boolean G;
    private boolean H;
    private com.opos.mobad.template.cmn.p I;
    private com.opos.mobad.template.cmn.p J;
    private com.opos.mobad.template.cmn.baseview.f K;
    private j.b L;

    /* renamed from: a, reason: collision with root package name */
    private RelativeLayout f9002a;
    private z b;
    private RelativeLayout f;
    private RelativeLayout g;
    private LinearLayout h;
    private View i;
    private View j;
    private y k;
    private TextView l;
    private TextView m;
    private LinearLayout n;
    private TextView o;
    private TextView p;
    private TextView q;
    private TextView r;
    private TextView s;
    private TextView t;
    private y u;
    private TextView v;
    private com.opos.mobad.template.cmn.baseview.b w;
    private TextView x;
    private Context y;
    private com.opos.mobad.d.a z;

    public m(Context context, int i, boolean z, com.opos.mobad.d.d.a aVar, com.opos.mobad.d.a aVar2) {
        super(i);
        this.C = null;
        this.F = false;
        this.G = false;
        this.H = false;
        this.I = new com.opos.mobad.template.cmn.p() { // from class: com.opos.mobad.template.f.m.5
            @Override // com.opos.mobad.template.cmn.p
            public void b(View view, int[] iArr) {
                m.this.a(2, iArr);
            }
        };
        this.J = new com.opos.mobad.template.cmn.p() { // from class: com.opos.mobad.template.f.m.6
            @Override // com.opos.mobad.template.cmn.p
            public void b(View view, int[] iArr) {
                m.this.a(3, iArr);
            }
        };
        this.K = new com.opos.mobad.template.cmn.baseview.f() { // from class: com.opos.mobad.template.f.m.7
            @Override // com.opos.mobad.template.cmn.baseview.f
            public void a(View view, int i2, boolean z2) {
                com.opos.cmn.an.f.a.a("InterRetainEndPage", "onMockEventIntercepted->clickMockEvent:" + i2 + ";disAllowClick:" + z2 + ";view:" + view.getClass().getName());
                m.this.a(view, i2, z2);
            }
        };
        this.L = new j.b() { // from class: com.opos.mobad.template.f.m.3
            @Override // com.opos.mobad.template.cmn.j.b
            public boolean a() {
                return m.this.n() == 8;
            }
        };
        this.y = context.getApplicationContext();
        this.z = aVar2;
        this.A = z;
        this.D = aVar;
        i();
    }

    private void p() {
        RelativeLayout relativeLayout = new RelativeLayout(this.y);
        this.f = relativeLayout;
        relativeLayout.setId(View.generateViewId());
        this.f.setPadding(0, com.opos.cmn.an.h.f.a.a(this.y, 24.0f), 0, com.opos.cmn.an.h.f.a.a(this.y, 6.0f));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(10);
        this.f.setGravity(1);
        this.b.addView(this.f, layoutParams);
        TextView textView = new TextView(this.y);
        textView.setTextSize(1, 18.0f);
        textView.setText("是否要关闭这条广告？");
        com.opos.mobad.template.h.a(textView);
        textView.setTextColor(this.y.getResources().getColor(R.color.opos_mobad_retain_title_color));
        this.f.addView(textView);
    }

    private void q() {
        RelativeLayout relativeLayout = new RelativeLayout(this.y);
        this.g = relativeLayout;
        relativeLayout.setId(View.generateViewId());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(3, this.f.getId());
        this.b.addView(this.g, layoutParams);
        ScrollView scrollView = new ScrollView(this.y);
        scrollView.setVerticalScrollBarEnabled(false);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        scrollView.setFillViewport(true);
        this.g.addView(scrollView, layoutParams2);
        LinearLayout linearLayout = new LinearLayout(this.y);
        this.h = linearLayout;
        linearLayout.setOrientation(1);
        ViewGroup.LayoutParams layoutParams3 = new ViewGroup.LayoutParams(-1, -2);
        this.h.setPadding(0, com.opos.cmn.an.h.f.a.a(this.y, 8.0f), 0, com.opos.cmn.an.h.f.a.a(this.y, 8.0f));
        scrollView.addView(this.h, layoutParams3);
        com.opos.mobad.template.cmn.n nVar = new com.opos.mobad.template.cmn.n(this.y, com.opos.cmn.an.h.f.a.a(r4, 12.0f));
        this.k = nVar;
        nVar.setVisibility(8);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(com.opos.cmn.an.h.f.a.a(this.y, 60.0f), com.opos.cmn.an.h.f.a.a(this.y, 60.0f));
        layoutParams4.gravity = 1;
        layoutParams4.bottomMargin = com.opos.cmn.an.h.f.a.a(this.y, 8.0f);
        this.h.addView(this.k, layoutParams4);
        TextView textView = new TextView(this.y);
        this.l = textView;
        textView.setVisibility(8);
        this.l.setTextSize(1, 16.0f);
        this.l.setLines(1);
        TextView textView2 = this.l;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        this.l.setTextColor(this.y.getResources().getColor(R.color.opos_mobad_retain_title_color));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams5.bottomMargin = com.opos.cmn.an.h.f.a.a(this.y, 8.0f);
        layoutParams5.gravity = 1;
        com.opos.mobad.template.h.a(this.l);
        this.h.addView(this.l, layoutParams5);
        TextView textView3 = new TextView(this.y);
        this.m = textView3;
        textView3.setVisibility(8);
        this.m.setTextSize(1, 12.0f);
        this.m.setEllipsize(truncateAt);
        this.m.setTextColor(this.y.getResources().getColor(R.color.opos_mobad_retain_des_color));
        this.m.setPadding(com.opos.cmn.an.h.f.a.a(this.y, 24.0f), 0, com.opos.cmn.an.h.f.a.a(this.y, 24.0f), 0);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams6.gravity = 1;
        layoutParams6.bottomMargin = com.opos.cmn.an.h.f.a.a(this.y, 8.0f);
        this.h.addView(this.m, layoutParams6);
        LinearLayout linearLayout2 = new LinearLayout(this.y);
        this.n = linearLayout2;
        linearLayout2.setVisibility(8);
        this.n.setOrientation(0);
        this.n.setWeightSum(3.0f);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-1, com.opos.cmn.an.h.f.a.a(this.y, 48.0f));
        this.n.setPadding(com.opos.cmn.an.h.f.a.a(this.y, 20.0f), com.opos.cmn.an.h.f.a.a(this.y, 8.0f), com.opos.cmn.an.h.f.a.a(this.y, 20.0f), 0);
        this.h.addView(this.n, layoutParams7);
        LinearLayout linearLayout3 = new LinearLayout(this.y);
        linearLayout3.setOrientation(1);
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(-2, -1);
        layoutParams8.weight = 1.0f;
        this.n.addView(linearLayout3, layoutParams8);
        TextView textView4 = new TextView(this.y);
        this.o = textView4;
        textView4.setTextSize(1, 16.0f);
        this.o.setEllipsize(truncateAt);
        com.opos.mobad.template.h.a(this.o);
        this.o.setTextColor(this.y.getResources().getColor(R.color.opos_mobad_retain_title_color));
        LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams9.bottomMargin = com.opos.cmn.an.h.f.a.a(this.y, 2.0f);
        layoutParams9.gravity = 1;
        linearLayout3.addView(this.o, layoutParams9);
        TextView textView5 = new TextView(this.y);
        this.p = textView5;
        textView5.setTextSize(1, 12.0f);
        this.p.setEllipsize(truncateAt);
        this.p.setTextColor(this.y.getResources().getColor(R.color.opos_mobad_retain_des_color));
        LinearLayout.LayoutParams layoutParams10 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams10.gravity = 1;
        linearLayout3.addView(this.p, layoutParams10);
        LinearLayout linearLayout4 = new LinearLayout(this.y);
        linearLayout4.setOrientation(1);
        LinearLayout.LayoutParams layoutParams11 = new LinearLayout.LayoutParams(-2, -1);
        layoutParams11.weight = 1.0f;
        this.n.addView(linearLayout4, layoutParams11);
        TextView textView6 = new TextView(this.y);
        this.q = textView6;
        textView6.setTextSize(1, 16.0f);
        this.q.setEllipsize(truncateAt);
        com.opos.mobad.template.h.a(this.q);
        this.q.setTextColor(this.y.getResources().getColor(R.color.opos_mobad_retain_title_color));
        LinearLayout.LayoutParams layoutParams12 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams12.bottomMargin = com.opos.cmn.an.h.f.a.a(this.y, 2.0f);
        layoutParams12.gravity = 1;
        linearLayout4.addView(this.q, layoutParams12);
        TextView textView7 = new TextView(this.y);
        this.r = textView7;
        textView7.setTextSize(1, 12.0f);
        this.r.setEllipsize(truncateAt);
        this.r.setTextColor(this.y.getResources().getColor(R.color.opos_mobad_retain_des_color));
        LinearLayout.LayoutParams layoutParams13 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams13.gravity = 1;
        linearLayout4.addView(this.r, layoutParams13);
        LinearLayout linearLayout5 = new LinearLayout(this.y);
        linearLayout5.setOrientation(1);
        LinearLayout.LayoutParams layoutParams14 = new LinearLayout.LayoutParams(-2, -1);
        layoutParams14.weight = 1.0f;
        this.n.addView(linearLayout5, layoutParams14);
        TextView textView8 = new TextView(this.y);
        this.s = textView8;
        textView8.setTextSize(1, 16.0f);
        this.s.setEllipsize(truncateAt);
        com.opos.mobad.template.h.a(this.s);
        this.s.setTextColor(this.y.getResources().getColor(R.color.opos_mobad_retain_title_color));
        LinearLayout.LayoutParams layoutParams15 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams15.bottomMargin = com.opos.cmn.an.h.f.a.a(this.y, 2.0f);
        layoutParams15.gravity = 1;
        linearLayout5.addView(this.s, layoutParams15);
        TextView textView9 = new TextView(this.y);
        this.t = textView9;
        textView9.setTextSize(1, 12.0f);
        this.t.setEllipsize(truncateAt);
        this.t.setTextColor(this.y.getResources().getColor(R.color.opos_mobad_retain_des_color));
        LinearLayout.LayoutParams layoutParams16 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams16.gravity = 1;
        linearLayout5.addView(this.t, layoutParams16);
        com.opos.mobad.template.cmn.n nVar2 = new com.opos.mobad.template.cmn.n(this.y, com.opos.cmn.an.h.f.a.a(r6, 16.0f));
        this.u = nVar2;
        nVar2.setScaleType(ImageView.ScaleType.FIT_XY);
        this.u.setVisibility(8);
        this.h.addView(this.u);
        TextView textView10 = new TextView(this.y);
        this.v = textView10;
        textView10.setVisibility(8);
        this.v.setTextSize(1, 14.0f);
        this.v.setEllipsize(truncateAt);
        this.v.setTextColor(this.y.getResources().getColor(R.color.opos_mobad_retain_title_color));
        this.v.setPadding(com.opos.cmn.an.h.f.a.a(this.y, 24.0f), 0, com.opos.cmn.an.h.f.a.a(this.y, 24.0f), 0);
        LinearLayout.LayoutParams layoutParams17 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams17.gravity = 1;
        this.h.addView(this.v, layoutParams17);
        View view = new View(this.y);
        this.j = view;
        view.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams18 = new RelativeLayout.LayoutParams(-1, com.opos.cmn.an.h.f.a.a(this.y, 36.0f));
        layoutParams18.addRule(10);
        int[] iArr = {this.y.getResources().getColor(R.color.opos_mobad_retain_text_mark_startcolor), this.y.getResources().getColor(R.color.opos_mobad_retain_text_mark_endcolor)};
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, iArr);
        gradientDrawable.setShape(0);
        this.j.setBackground(gradientDrawable);
        this.g.addView(this.j, layoutParams18);
        View view2 = new View(this.y);
        this.i = view2;
        view2.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams19 = new RelativeLayout.LayoutParams(-1, com.opos.cmn.an.h.f.a.a(this.y, 36.0f));
        layoutParams19.addRule(12);
        GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, iArr);
        gradientDrawable2.setShape(0);
        this.i.setBackground(gradientDrawable2);
        this.g.addView(this.i, layoutParams19);
    }

    private void r() {
        com.opos.mobad.template.cmn.baseview.b bVar = new com.opos.mobad.template.cmn.baseview.b(this.y);
        this.w = bVar;
        bVar.setId(View.generateViewId());
        this.w.setOrientation(0);
        this.w.setWeightSum(2.0f);
        this.w.setGravity(17);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(3, this.g.getId());
        this.b.addView(this.w, layoutParams);
        this.w.a(this.K);
        LinearLayout linearLayout = new LinearLayout(this.y);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.weight = 1.0f;
        layoutParams2.gravity = 17;
        linearLayout.setPadding(com.opos.cmn.an.h.f.a.a(this.y, 24.0f), com.opos.cmn.an.h.f.a.a(this.y, 12.0f), com.opos.cmn.an.h.f.a.a(this.y, 24.0f), com.opos.cmn.an.h.f.a.a(this.y, 22.0f));
        this.w.addView(linearLayout, layoutParams2);
        com.opos.mobad.template.cmn.p.a(linearLayout, this.J);
        TextView textView = new TextView(this.y);
        this.x = textView;
        textView.setText("确认关闭");
        this.x.setTextSize(1, 16.0f);
        this.x.setTextColor(this.y.getResources().getColor(R.color.opos_mobad_retain_btn_color));
        this.x.setMaxLines(2);
        this.x.setGravity(17);
        this.x.setEllipsize(TextUtils.TruncateAt.END);
        this.x.setMinHeight(com.opos.cmn.an.h.f.a.a(this.y, 24.0f));
        com.opos.mobad.template.h.a(this.x);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.gravity = 1;
        linearLayout.addView(this.x, layoutParams3);
        LinearLayout linearLayout2 = new LinearLayout(this.y);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.gravity = 17;
        linearLayout2.setPadding(0, com.opos.cmn.an.h.f.a.a(this.y, 14.0f), 0, com.opos.cmn.an.h.f.a.a(this.y, 24.0f));
        this.w.addView(linearLayout2, layoutParams4);
        LinearLayout linearLayout3 = new LinearLayout(this.y);
        linearLayout3.setBackgroundColor(this.y.getResources().getColor(R.color.opos_mobad_retain_split_color));
        linearLayout3.setGravity(17);
        linearLayout2.addView(linearLayout3, new LinearLayout.LayoutParams(com.opos.cmn.an.h.f.a.a(this.y, 1.0f), com.opos.cmn.an.h.f.a.a(this.y, 20.0f)));
        LinearLayout linearLayout4 = new LinearLayout(this.y);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams5.weight = 1.0f;
        layoutParams5.gravity = 17;
        linearLayout4.setPadding(com.opos.cmn.an.h.f.a.a(this.y, 24.0f), com.opos.cmn.an.h.f.a.a(this.y, 12.0f), com.opos.cmn.an.h.f.a.a(this.y, 24.0f), com.opos.cmn.an.h.f.a.a(this.y, 22.0f));
        this.w.addView(linearLayout4, layoutParams5);
        TextView textView2 = new TextView(this.y);
        textView2.setText("确认关闭");
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity(17);
        textView2.setTextColor(this.y.getResources().getColor(R.color.opos_mobad_retain_btn_color));
        textView2.setMinHeight(com.opos.cmn.an.h.f.a.a(this.y, 24.0f));
        com.opos.mobad.template.h.a(textView2);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams6.gravity = 1;
        linearLayout4.addView(textView2, layoutParams6);
        com.opos.mobad.template.cmn.p.a(linearLayout4, this.I);
    }

    @Override // com.opos.mobad.template.a
    public View c() {
        return this.f9002a;
    }

    @Override // com.opos.mobad.template.j.a
    public void h() {
        RelativeLayout relativeLayout = this.f9002a;
        if (relativeLayout != null) {
            relativeLayout.clearAnimation();
            this.f9002a.removeAllViews();
        }
    }

    public static m b(Context context, com.opos.mobad.d.d.a aVar, com.opos.mobad.d.a aVar2, int i) {
        if (context == null) {
            return null;
        }
        return new m(context, i, true, aVar, aVar2);
    }

    private void i() {
        RelativeLayout.LayoutParams layoutParams;
        RelativeLayout relativeLayout = new RelativeLayout(this.y);
        this.f9002a = relativeLayout;
        relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        this.f9002a.setPadding(0, 0, 0, com.opos.cmn.an.h.f.a.a(this.y, 24.0f));
        this.f9002a.setBackgroundColor(this.y.getResources().getColor(R.color.opos_mobad_retain_mark_color));
        View view = new View(this.y);
        view.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        this.f9002a.addView(view);
        com.opos.mobad.template.cmn.p.a(this.f9002a, new com.opos.mobad.template.cmn.p() { // from class: com.opos.mobad.template.f.m.1
            @Override // com.opos.mobad.template.cmn.p
            public void b(View view2, int[] iArr) {
            }
        });
        z zVar = new z(this.y);
        this.b = zVar;
        zVar.a(com.opos.cmn.an.h.f.a.a(this.y, 20.0f));
        this.b.setBackgroundColor(this.y.getResources().getColor(R.color.opos_mobad_retain_bg_color));
        if (this.A) {
            this.B = com.opos.cmn.an.h.f.a.a(this.y, 600.0f);
            layoutParams = new RelativeLayout.LayoutParams(com.opos.cmn.an.h.f.a.a(this.y, 328.0f), -2);
        } else {
            int b = com.opos.cmn.an.h.f.a.b(this.y);
            this.B = b > 0 ? b - com.opos.cmn.an.h.f.a.a(this.y, 64.0f) : com.opos.cmn.an.h.f.a.a(this.y, 280.0f);
            layoutParams = new RelativeLayout.LayoutParams(com.opos.cmn.an.h.f.a.a(this.y, 360.0f), -2);
            layoutParams.topMargin = com.opos.cmn.an.h.f.a.a(this.y, 40.0f);
        }
        this.b.a(this.B);
        layoutParams.addRule(14);
        layoutParams.addRule(12);
        this.f9002a.addView(this.b, layoutParams);
        if (this.E == null) {
            this.E = new ViewTreeObserver.OnPreDrawListener() { // from class: com.opos.mobad.template.f.m.4
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public boolean onPreDraw() {
                    if (m.this.n() != 8 && m.this.b != null && m.this.w != null && m.this.g != null) {
                        try {
                            if (m.this.b.getHeight() == m.this.B) {
                                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) m.this.w.getLayoutParams();
                                layoutParams2.removeRule(3);
                                layoutParams2.addRule(12);
                                m.this.b.updateViewLayout(m.this.w, layoutParams2);
                                RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) m.this.g.getLayoutParams();
                                layoutParams3.addRule(2, m.this.w.getId());
                                m.this.b.updateViewLayout(m.this.g, layoutParams3);
                                if (m.this.i != null && m.this.i.getVisibility() != 0) {
                                    m.this.i.setVisibility(0);
                                }
                                if (m.this.j != null && m.this.j.getVisibility() != 0) {
                                    m.this.j.setVisibility(0);
                                }
                            }
                        } catch (Exception e) {
                            com.opos.cmn.an.f.a.d("InterRetainEndPage", "preDrawListener->Exception:" + e);
                        }
                    }
                    return true;
                }
            };
            z zVar2 = this.b;
            if (zVar2 != null && zVar2.getViewTreeObserver().isAlive()) {
                this.b.getViewTreeObserver().addOnPreDrawListener(this.E);
            }
        }
        p();
        q();
        r();
    }

    @Override // com.opos.mobad.template.j.a
    public boolean f() {
        return false;
    }

    @Override // com.opos.mobad.template.j.a
    public boolean g() {
        return false;
    }

    private void b(com.opos.mobad.template.d.e eVar) {
        if (eVar == null || TextUtils.isEmpty(eVar.f8865a)) {
            return;
        }
        com.opos.mobad.template.cmn.j.a(eVar.f8865a, eVar.b, this.z, new j.c() { // from class: com.opos.mobad.template.f.m.2
            @Override // com.opos.mobad.template.cmn.j.c
            public void a(int i) {
                if (m.this.n() == 8) {
                    return;
                }
                m.this.b(i);
                m mVar = m.this;
                mVar.a(mVar.A, (Bitmap) null, (BitmapDrawable) null, m.this.A);
            }

            @Override // com.opos.mobad.template.cmn.j.c
            public void a(Bitmap bitmap) {
                m mVar;
                boolean z;
                if (m.this.n() == 8) {
                    return;
                }
                if (bitmap == null) {
                    m mVar2 = m.this;
                    mVar2.a(mVar2.A, (Bitmap) null, (BitmapDrawable) null, m.this.A);
                    return;
                }
                if (bitmap.getHeight() > bitmap.getWidth()) {
                    mVar = m.this;
                    z = true;
                } else {
                    mVar = m.this;
                    z = false;
                }
                mVar.a(z, bitmap, (BitmapDrawable) null, mVar.A);
            }
        }, this.L);
    }

    public static m a(Context context, com.opos.mobad.d.d.a aVar, com.opos.mobad.d.a aVar2, int i) {
        if (context == null) {
            return null;
        }
        return new m(context, i, false, aVar, aVar2);
    }

    private void a(final TextView textView) {
        if (textView == null) {
            return;
        }
        try {
            textView.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: com.opos.mobad.template.f.m.10
                /* JADX WARN: Code restructure failed: missing block: B:10:0x002e, code lost:
                
                    return true;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:12:0x002b, code lost:
                
                    if (r2.getGravity() != 17) goto L9;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:8:0x001b, code lost:
                
                    if (r2.getGravity() != 3) goto L9;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:9:0x001d, code lost:
                
                    r2.setGravity(r1);
                 */
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public boolean onPreDraw() {
                    /*
                        r3 = this;
                        com.opos.mobad.template.f.m r0 = com.opos.mobad.template.f.m.this
                        int r0 = r0.n()
                        r1 = 8
                        r2 = 1
                        if (r0 != r1) goto Lc
                        return r2
                    Lc:
                        android.widget.TextView r0 = r2
                        int r0 = r0.getLineCount()
                        if (r0 <= r2) goto L23
                        android.widget.TextView r0 = r2
                        int r0 = r0.getGravity()
                        r1 = 3
                        if (r0 == r1) goto L2e
                    L1d:
                        android.widget.TextView r0 = r2
                        r0.setGravity(r1)
                        goto L2e
                    L23:
                        android.widget.TextView r0 = r2
                        int r0 = r0.getGravity()
                        r1 = 17
                        if (r0 == r1) goto L2e
                        goto L1d
                    L2e:
                        return r2
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.opos.mobad.template.f.m.AnonymousClass10.onPreDraw():boolean");
                }
            });
        } catch (Exception e) {
            com.opos.cmn.an.f.a.d("InterRetainEndPage", "preDrawListener->setLineStyle->Exception:" + e);
        }
    }

    private void a(com.opos.mobad.template.d.e eVar) {
        if (eVar == null || TextUtils.isEmpty(eVar.f8865a)) {
            return;
        }
        com.opos.mobad.template.cmn.j.a(eVar.f8865a, eVar.b, this.z, new j.c() { // from class: com.opos.mobad.template.f.m.11
            @Override // com.opos.mobad.template.cmn.j.c
            public void a(int i) {
                if (m.this.n() == 8) {
                    return;
                }
                m.this.b(i);
                com.opos.mobad.template.h.a(com.opos.cmn.an.h.f.a.a(m.this.y, 60.0f), com.opos.cmn.an.h.f.a.a(m.this.y, 60.0f), m.this.k);
                m.this.k.setVisibility(0);
            }

            @Override // com.opos.mobad.template.cmn.j.c
            public void a(Bitmap bitmap) {
                if (m.this.n() == 8) {
                    return;
                }
                if (bitmap != null) {
                    m.this.k.setImageBitmap(bitmap);
                } else {
                    com.opos.mobad.template.h.a(com.opos.cmn.an.h.f.a.a(m.this.y, 60.0f), com.opos.cmn.an.h.f.a.a(m.this.y, 60.0f), m.this.k);
                }
                m.this.k.setVisibility(0);
            }
        }, this.L);
    }

    private void a(com.opos.mobad.template.d.e eVar, String str, String str2) {
        if (this.C != null) {
            this.u.setBackground(new BitmapDrawable(this.C));
            return;
        }
        if (eVar != null && !TextUtils.isEmpty(eVar.f8865a)) {
            af.a(this.D, eVar.f8865a, new af.a() { // from class: com.opos.mobad.template.f.m.9
                @Override // com.opos.mobad.template.cmn.af.a
                public void a() {
                    m.this.b(2);
                    m mVar = m.this;
                    mVar.a(mVar.A, (Bitmap) null, (BitmapDrawable) null, m.this.A);
                }

                @Override // com.opos.mobad.template.cmn.af.a
                public void a(final Bitmap bitmap) {
                    if (m.this.n() == 8) {
                        return;
                    }
                    m.this.C = bitmap;
                    com.opos.mobad.d.c.c.c(new Runnable() { // from class: com.opos.mobad.template.f.m.9.1
                        @Override // java.lang.Runnable
                        public void run() {
                            m mVar;
                            BitmapDrawable bitmapDrawable;
                            boolean z;
                            boolean z2;
                            if (m.this.n() == 8) {
                                return;
                            }
                            Bitmap bitmap2 = bitmap;
                            if (bitmap2 == null) {
                                m mVar2 = m.this;
                                mVar2.a(mVar2.A, (Bitmap) null, (BitmapDrawable) null, m.this.A);
                                return;
                            }
                            if (bitmap.getHeight() > bitmap2.getWidth()) {
                                mVar = m.this;
                                bitmapDrawable = new BitmapDrawable(bitmap);
                                z = m.this.A;
                                z2 = true;
                            } else {
                                mVar = m.this;
                                bitmapDrawable = new BitmapDrawable(bitmap);
                                z = m.this.A;
                                z2 = false;
                            }
                            mVar.a(z2, (Bitmap) null, bitmapDrawable, z);
                        }
                    });
                }
            });
        }
        if (!TextUtils.isEmpty(str)) {
            this.v.setText(str);
            this.v.setVisibility(0);
            a(this.v);
            this.v.setVisibility(0);
        }
        a(str2);
    }

    private void a(com.opos.mobad.template.d.e eVar, String str, String str2, List<Pair<String, String>> list, String str3) {
        boolean z;
        boolean z2;
        a(eVar);
        if (!TextUtils.isEmpty(str)) {
            this.l.setText(str);
            this.l.setVisibility(0);
        }
        if (list != null && list.size() == 3) {
            Pair<String, String> pair = list.get(0);
            boolean z3 = true;
            if (pair == null || TextUtils.isEmpty(pair.first.toString()) || TextUtils.isEmpty(pair.second.toString())) {
                z = false;
            } else {
                this.o.setText(pair.first.toString());
                this.p.setText(pair.second.toString());
                z = true;
            }
            Pair<String, String> pair2 = list.get(1);
            if (pair2 == null || TextUtils.isEmpty(pair2.first.toString()) || TextUtils.isEmpty(pair2.second.toString())) {
                z2 = false;
            } else {
                this.q.setText(pair2.first.toString());
                this.r.setText(pair2.second.toString());
                z2 = true;
            }
            Pair<String, String> pair3 = list.get(2);
            if (pair3 == null || TextUtils.isEmpty(pair3.first.toString()) || TextUtils.isEmpty(pair3.second.toString())) {
                z3 = false;
            } else {
                this.s.setText(pair3.first.toString());
                this.t.setText(pair3.second.toString());
            }
            if (z && z2 && z3) {
                this.n.setVisibility(0);
                if (!TextUtils.isEmpty(str2)) {
                    this.m.setText(str2);
                    this.m.setVisibility(0);
                    a(this.m);
                }
            }
        }
        a(str3);
    }

    @Override // com.opos.mobad.template.a
    public void a(com.opos.mobad.template.d.f fVar) {
        if (fVar == null) {
            com.opos.cmn.an.f.a.b("InterRetainEndPage", "data is null");
        } else {
            com.opos.mobad.template.d.d c = fVar.c();
            if (c != null) {
                if (com.opos.mobad.template.h.d(this.y) && !this.A && !this.H) {
                    this.G = true;
                    int e = this.B - com.opos.mobad.template.h.e(this.y);
                    this.B = e;
                    this.b.a(e);
                    this.H = true;
                    com.opos.cmn.an.f.a.b("InterRetainEndPage", "  isGestureNavMode " + this.G + "  mMaxHeight " + this.B + "  getNavBarHeightRes " + com.opos.mobad.template.h.e(this.y));
                    this.f9002a.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.opos.mobad.template.f.m.8
                        @Override // android.view.View.OnApplyWindowInsetsListener
                        public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                            int navigationBars;
                            boolean isVisible;
                            if (Build.VERSION.SDK_INT >= 30) {
                                navigationBars = WindowInsets.Type.navigationBars();
                                isVisible = windowInsets.isVisible(navigationBars);
                                com.opos.cmn.an.f.a.b("InterRetainEndPage", isVisible + "  isNavBarVisible  ");
                                if (!isVisible) {
                                    m.this.B += com.opos.mobad.template.h.e(m.this.y);
                                    m.this.b.a(m.this.B);
                                    com.opos.cmn.an.f.a.b("InterRetainEndPage", "onApplyWindowInsets  mMaxHeight" + m.this.B);
                                }
                            }
                            return windowInsets;
                        }
                    });
                }
                if (c.J.containsKey("EXT_PARAM_KEY_TYPE_INTER_STATUSBAR") && "1".equals(c.J.get("EXT_PARAM_KEY_TYPE_INTER_STATUSBAR")) && !this.A && !this.F) {
                    int c2 = this.B - com.opos.mobad.template.h.c(this.y);
                    this.B = c2;
                    this.b.a(c2);
                    this.F = true;
                }
                if ("0".equals(c.J.containsKey("EXT_PARAM_KEY_TYPE_LINK") ? c.J.get("EXT_PARAM_KEY_TYPE_LINK") : null)) {
                    a(c.N, c.P, c.Q, c.K, c.R);
                    return;
                }
                List<com.opos.mobad.template.d.e> list = c.d;
                if (list == null || list.size() <= 0) {
                    a(c.M, c.Q, c.R);
                    return;
                } else {
                    a(c.d, c.Q, c.R);
                    return;
                }
            }
            com.opos.cmn.an.f.a.d("InterRetainEndPage", "render with data null");
        }
        a(1);
    }

    private void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.x.setText(str);
    }

    private void a(List<com.opos.mobad.template.d.e> list, String str, String str2) {
        if (list != null && list.size() > 0) {
            b(list.get(0));
        }
        if (!TextUtils.isEmpty(str)) {
            this.v.setText(str);
            this.v.setVisibility(0);
            a(this.v);
            this.v.setVisibility(0);
        }
        a(str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z, Bitmap bitmap, BitmapDrawable bitmapDrawable, boolean z2) {
        int a2;
        Context context;
        float f;
        Context context2 = this.y;
        if (z) {
            a2 = com.opos.cmn.an.h.f.a.a(context2, 200.0f);
            context = this.y;
            f = 112.0f;
        } else {
            a2 = com.opos.cmn.an.h.f.a.a(context2, 90.0f);
            context = this.y;
            f = 160.0f;
        }
        int a3 = com.opos.cmn.an.h.f.a.a(context, f);
        y yVar = this.u;
        if (yVar != null) {
            if (bitmap != null) {
                if (!z2 && z) {
                    a2 = com.opos.cmn.an.h.f.a.a(this.y, 90.0f);
                    a3 = com.opos.cmn.an.h.f.a.a(this.y, 50.0f);
                }
                this.u.setImageBitmap(bitmap);
            } else if (bitmapDrawable != null) {
                if (!z2 && z) {
                    a2 = com.opos.cmn.an.h.f.a.a(this.y, 90.0f);
                    a3 = com.opos.cmn.an.h.f.a.a(this.y, 50.0f);
                }
                this.u.setBackground(bitmapDrawable);
            } else {
                com.opos.mobad.template.h.a(a2, a3, yVar);
            }
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(a3, a2);
            layoutParams.gravity = 1;
            layoutParams.bottomMargin = com.opos.cmn.an.h.f.a.a(this.y, 8.0f);
            this.u.setLayoutParams(layoutParams);
            this.u.setVisibility(0);
        }
    }
}
