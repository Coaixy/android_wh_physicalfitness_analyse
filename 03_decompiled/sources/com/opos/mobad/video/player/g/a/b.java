package com.opos.mobad.video.player.g.a;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.opos.mobad.cmn.func.b.h;
import com.opos.mobad.template.a;
import com.opos.mobad.template.d.f;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class b extends a {
    public b(Context context, int i, a.InterfaceC0977a interfaceC0977a, com.opos.mobad.d.a aVar) {
        super(context, i, interfaceC0977a, aVar);
    }

    private void a(LinearLayout linearLayout) {
        com.opos.cmn.module.ui.a.c cVar = new com.opos.cmn.module.ui.a.c(this.f9734a, 33.0f);
        this.e = cVar;
        cVar.setScaleType(ImageView.ScaleType.FIT_XY);
        this.e.setVisibility(8);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(com.opos.cmn.an.h.f.a.a(this.f9734a, 50.0f), com.opos.cmn.an.h.f.a.a(this.f9734a, 50.0f));
        layoutParams.gravity = 1;
        layoutParams.bottomMargin = com.opos.cmn.an.h.f.a.a(this.f9734a, 13.0f);
        linearLayout.addView(this.e, layoutParams);
    }

    private void b(LinearLayout linearLayout) {
        TextView textView = new TextView(this.f9734a);
        this.f = textView;
        textView.setGravity(17);
        this.f.setTextColor(Color.parseColor("#000000"));
        this.f.setTextSize(1, 15.0f);
        this.f.setTypeface(Typeface.defaultFromStyle(1));
        this.f.setMaxEms(9);
        this.f.setEllipsize(TextUtils.TruncateAt.END);
        this.f.setSingleLine();
        this.f.setVisibility(8);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 1;
        layoutParams.bottomMargin = com.opos.cmn.an.h.f.a.a(this.f9734a, 5.0f);
        linearLayout.addView(this.f, layoutParams);
    }

    @Override // com.opos.mobad.video.player.g.a.a, com.opos.mobad.template.a
    public void d() {
        try {
            super.d();
            a(this.f, "");
            a(this.g, "");
            a((View) this.c);
            a((View) this.d);
        } catch (Exception unused) {
            com.opos.cmn.an.f.a.b("GraphicMixFloatLayer", "");
        }
    }

    @Override // com.opos.mobad.video.player.g.a.a
    public void g() {
        h.a(this.h, new ColorDrawable(Color.parseColor("#cfffffff")));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(com.opos.cmn.an.h.f.a.b(this.f9734a), com.opos.cmn.an.h.f.a.c(this.f9734a) / 3);
        layoutParams.addRule(13);
        LinearLayout linearLayout = new LinearLayout(this.f9734a);
        linearLayout.setOrientation(1);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(com.opos.cmn.an.h.f.a.a(this.f9734a, 144.0f), -2);
        layoutParams2.addRule(13);
        a(linearLayout);
        b(linearLayout);
        c(linearLayout);
        d(linearLayout);
        this.h.addView(linearLayout, layoutParams2);
        this.i.addView(this.h, layoutParams);
    }

    @Override // com.opos.mobad.video.player.g.a.a
    public RelativeLayout.LayoutParams i() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(com.opos.cmn.an.h.f.a.a(this.f9734a, 30.0f), com.opos.cmn.an.h.f.a.a(this.f9734a, 30.0f));
        layoutParams.addRule(10);
        layoutParams.addRule(11);
        boolean d = com.opos.cmn.an.h.f.a.d(this.f9734a);
        layoutParams.topMargin = com.opos.cmn.an.h.f.a.a(this.f9734a, d ? 54 : 11);
        layoutParams.rightMargin = com.opos.cmn.an.h.f.a.a(this.f9734a, d ? 24 : 11);
        return layoutParams;
    }

    @Override // com.opos.mobad.template.a
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public RelativeLayout c() {
        return this.i;
    }

    private void c(LinearLayout linearLayout) {
        TextView textView = new TextView(this.f9734a);
        this.g = textView;
        textView.setGravity(17);
        this.g.setTextColor(Color.parseColor("#000000"));
        this.g.setTextSize(1, 13.0f);
        this.g.setMaxEms(13);
        this.g.setEllipsize(TextUtils.TruncateAt.END);
        this.g.setSingleLine();
        this.g.setVisibility(8);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 1;
        layoutParams.bottomMargin = com.opos.cmn.an.h.f.a.a(this.f9734a, 52.0f);
        linearLayout.addView(this.g, layoutParams);
    }

    private void d(LinearLayout linearLayout) {
        TextView textView = new TextView(this.f9734a);
        this.c = textView;
        textView.setGravity(17);
        this.c.setTextColor(Color.parseColor("#ffffff"));
        this.c.setTextSize(1, 15.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#EB4B4F"));
        gradientDrawable.setCornerRadius(com.opos.cmn.an.h.f.a.a(this.f9734a, 22.0f));
        h.a(this.c, gradientDrawable);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(com.opos.cmn.an.h.f.a.a(this.f9734a, 120.0f), com.opos.cmn.an.h.f.a.a(this.f9734a, 30.0f));
        layoutParams.gravity = 1;
        layoutParams.bottomMargin = com.opos.cmn.an.h.f.a.a(this.f9734a, 3.0f);
        linearLayout.addView(this.c, layoutParams);
        this.n = new e(this.c, 1.0f, 1.2f, 1500L);
    }

    @Override // com.opos.mobad.template.a
    public void a(f fVar) {
        com.opos.mobad.template.d.e eVar;
        com.opos.mobad.template.d.d c = fVar.c();
        if (c == null) {
            return;
        }
        h();
        j();
        if (this.s == null && (eVar = c.N) != null && !TextUtils.isEmpty(eVar.f8865a)) {
            com.opos.mobad.template.d.e eVar2 = c.N;
            com.opos.mobad.ui.c.e.a(eVar2.f8865a, eVar2.b, com.opos.cmn.an.h.f.a.a(this.f9734a, 50.0f), com.opos.cmn.an.h.f.a.a(this.f9734a, 50.0f), this.t, this.e, this.l, this.w);
        }
        if (this.f != null && !TextUtils.isEmpty(c.P)) {
            a(this.f, c.P);
            this.f.setVisibility(0);
        }
        if (this.g != null && !TextUtils.isEmpty(c.Q)) {
            a(this.g, c.Q);
            this.g.setVisibility(0);
        }
        a(c.R);
        a(this.c, com.opos.mobad.cmn.func.b.a.FLOAT_LAYER_CLICK_BT);
        a(this.i, com.opos.mobad.cmn.func.b.a.FLOAT_LAYER_NON_CLICK_BT);
        this.s = c;
    }
}
