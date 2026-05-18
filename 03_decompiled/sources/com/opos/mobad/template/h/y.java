package com.opos.mobad.template.h;

import android.content.Context;
import android.graphics.Color;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class y extends z implements a {
    public y(Context context, com.opos.mobad.d.a aVar, com.opos.mobad.d.d.a aVar2, boolean z) {
        super(context, aVar, aVar2, z);
    }

    @Override // com.opos.mobad.template.h.z, com.opos.mobad.template.h.a
    public a a(com.opos.mobad.template.cmn.p pVar) {
        this.y = pVar;
        return this;
    }

    @Override // com.opos.mobad.template.h.z
    public void b() {
        super.b();
        this.f.setBackgroundColor(Color.parseColor("#00000000"));
        this.f.setLayoutParams(new RelativeLayout.LayoutParams(-1, com.opos.cmn.an.h.f.a.a(((z) this).f9483a, 44.0f)));
        int a2 = com.opos.cmn.an.h.f.a.a(((z) this).f9483a, 24.0f);
        LinearLayout.LayoutParams layoutParams = this.l;
        layoutParams.leftMargin = a2;
        LinearLayout.LayoutParams layoutParams2 = this.o;
        layoutParams2.rightMargin = a2;
        layoutParams.bottomMargin = 0;
        layoutParams2.bottomMargin = 0;
        this.m.setLayoutParams(layoutParams);
        this.n.setLayoutParams(this.o);
        if (this.v != null) {
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(com.opos.cmn.an.h.f.a.a(((z) this).f9483a, 82.0f), com.opos.cmn.an.h.f.a.a(((z) this).f9483a, 60.0f));
            layoutParams3.addRule(11);
            this.v.setLayoutParams(layoutParams3);
        }
    }

    @Override // com.opos.mobad.template.h.z
    public void c() {
        if (this.x) {
            return;
        }
        this.p = this.s ? new i(((z) this).f9483a, this.b) : new h(((z) this).f9483a, this.b);
        this.q.addView(this.p);
        this.x = true;
    }

    @Override // com.opos.mobad.template.h.z
    public void d() {
        u b = u.b(((z) this).f9483a);
        this.t = b;
        addView(b);
    }

    @Override // com.opos.mobad.template.h.z
    public void e() {
        com.opos.mobad.template.cmn.m.a(((z) this).f9483a, this, false);
    }

    public y(Context context, com.opos.mobad.d.a aVar, com.opos.mobad.d.d.a aVar2, boolean z, int i) {
        super(context, aVar, aVar2, z, i);
    }
}
