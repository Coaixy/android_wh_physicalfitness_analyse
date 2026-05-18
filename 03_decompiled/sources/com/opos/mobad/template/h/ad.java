package com.opos.mobad.template.h;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.opos.mobad.template.a;
import com.opos.mobad.template.h.ac;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ad extends com.opos.mobad.template.j.a {

    /* renamed from: a, reason: collision with root package name */
    private com.opos.mobad.template.cmn.baseview.c f9371a;
    private ac b;
    private com.opos.mobad.template.h.a.c f;
    private Context g;
    private View h;
    private View i;
    private LinearLayout j;
    private TextView k;
    private ImageView l;
    private boolean m;
    private boolean n;
    private int o;
    private com.opos.mobad.d.d.a p;
    private com.opos.mobad.template.d.c q;
    private boolean r;
    private a s;
    private com.opos.mobad.d.a t;

    public class a implements ac.a {
    }

    private void p() {
        Context context;
        float f;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.i.getLayoutParams();
        if (com.opos.cmn.an.h.f.a.d(this.g)) {
            layoutParams.topMargin = com.opos.cmn.an.h.f.a.a(this.g, 50.0f);
            context = this.g;
            f = 16.0f;
        } else {
            layoutParams.topMargin = com.opos.cmn.an.h.f.a.a(this.g, 20.0f);
            context = this.g;
            f = 34.0f;
        }
        layoutParams.leftMargin = com.opos.cmn.an.h.f.a.a(context, f);
        layoutParams.rightMargin = com.opos.cmn.an.h.f.a.a(this.g, f);
    }

    private void q() {
        ImageView imageView;
        int i;
        if (this.m) {
            imageView = this.l;
            i = 0;
        } else {
            imageView = this.l;
            i = 8;
        }
        imageView.setVisibility(i);
    }

    @Override // com.opos.mobad.template.a
    public View c() {
        return this.f9371a;
    }

    @Override // com.opos.mobad.template.j.a
    public boolean f() {
        com.opos.mobad.d.d.a aVar = this.p;
        if (aVar == null) {
            return false;
        }
        aVar.g();
        return true;
    }

    @Override // com.opos.mobad.template.j.a
    public boolean g() {
        com.opos.mobad.d.d.a aVar = this.p;
        if (aVar == null) {
            return false;
        }
        aVar.f();
        return true;
    }

    @Override // com.opos.mobad.template.j.a
    public void h() {
        this.f9371a.removeAllViews();
        final com.opos.mobad.d.d.a aVar = this.p;
        if (aVar != null) {
            com.opos.cmn.an.j.b.c(new Runnable() { // from class: com.opos.mobad.template.h.ad.2
                @Override // java.lang.Runnable
                public void run() {
                    com.opos.mobad.d.d.a aVar2 = aVar;
                    if (aVar2 != null) {
                        aVar2.f();
                        aVar.h();
                    }
                }
            });
        }
    }

    public void i() {
        p();
        c(this.j);
    }

    private RelativeLayout.LayoutParams a(com.opos.mobad.template.d.b bVar) {
        boolean d = com.opos.cmn.an.h.f.a.d(this.g);
        boolean a2 = com.opos.mobad.template.h.a.a.a(bVar);
        if (d) {
            if (a2) {
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, com.opos.cmn.an.h.f.a.a(this.g, 85.0f));
                layoutParams.addRule(12);
                layoutParams.addRule(14);
                return layoutParams;
            }
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(com.opos.cmn.an.h.f.a.a(this.g, 92.0f), com.opos.cmn.an.h.f.a.a(this.g, 30.0f));
            layoutParams2.addRule(11);
            layoutParams2.addRule(12);
            layoutParams2.rightMargin = com.opos.cmn.an.h.f.a.a(this.g, 13.0f);
            layoutParams2.bottomMargin = com.opos.cmn.an.h.f.a.a(this.g, 13.0f);
            return layoutParams2;
        }
        if (a2) {
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, com.opos.cmn.an.h.f.a.a(this.g, 85.0f));
            layoutParams3.addRule(12);
            layoutParams3.addRule(14);
            return layoutParams3;
        }
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(com.opos.cmn.an.h.f.a.a(this.g, 92.0f), com.opos.cmn.an.h.f.a.a(this.g, 30.0f));
        layoutParams4.addRule(12);
        layoutParams4.addRule(11);
        layoutParams4.rightMargin = com.opos.cmn.an.h.f.a.a(this.g, 17.0f);
        layoutParams4.bottomMargin = com.opos.cmn.an.h.f.a.a(this.g, 15.0f);
        return layoutParams4;
    }

    private void b(com.opos.mobad.template.d.b bVar) {
        this.f.a(bVar);
        View view = this.h;
        if (view == null || this.f9371a.indexOfChild(view) >= 0) {
            return;
        }
        this.f9371a.addView(this.h, a(bVar));
    }

    private void c(View view) {
        Context context;
        float f;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
        if (com.opos.cmn.an.h.f.a.d(this.g)) {
            layoutParams.topMargin = com.opos.cmn.an.h.f.a.a(this.g, 110.0f);
            context = this.g;
            f = 15.0f;
        } else {
            layoutParams.topMargin = com.opos.cmn.an.h.f.a.a(this.g, 61.0f);
            context = this.g;
            f = 31.0f;
        }
        layoutParams.rightMargin = com.opos.cmn.an.h.f.a.a(context, f);
    }

    private void a(int i, String str) {
        this.o = i;
        this.b.a(i, this.n, str);
    }

    private void b(boolean z) {
        this.r = z;
        this.p.a(z ? 1.0f : 0.0f);
        this.b.a(z);
    }

    @Override // com.opos.mobad.template.j.a, com.opos.mobad.template.a
    public void a(a.InterfaceC0977a interfaceC0977a) {
        super.a(interfaceC0977a);
        this.b.a(this.s);
        this.f.a(interfaceC0977a);
    }

    public void a(final com.opos.mobad.template.d.b bVar, com.opos.mobad.d.a aVar, a.InterfaceC0977a interfaceC0977a) {
        String str;
        if (bVar == null) {
            return;
        }
        com.opos.mobad.template.d.e eVar = bVar.f;
        if (eVar == null || TextUtils.isEmpty(eVar.f8865a)) {
            if (TextUtils.isEmpty(bVar.i)) {
                return;
            }
            this.k.setText(bVar.i);
            return;
        }
        com.opos.mobad.template.d.c cVar = this.q;
        if (cVar != null && (str = cVar.f.f8865a) != null && !TextUtils.isEmpty(str) && this.q.f.f8865a.equals(bVar.f.f8865a)) {
            com.opos.cmn.an.f.a.b("VideoTemplate", "logo not change, not need to reload");
        } else {
            com.opos.mobad.template.d.e eVar2 = bVar.f;
            com.opos.mobad.template.h.a(interfaceC0977a, eVar2.f8865a, aVar, eVar2.b, new com.opos.mobad.template.b() { // from class: com.opos.mobad.template.h.ad.1
                @Override // com.opos.mobad.template.b
                public void a(Bitmap bitmap) {
                    BitmapDrawable a2 = bitmap != null ? com.opos.mobad.template.h.a(ad.this.g, bitmap) : null;
                    StringBuilder sb = new StringBuilder();
                    sb.append("getLogoDrawable=");
                    sb.append(a2 != null ? a2 : com.igexin.push.core.b.m);
                    com.opos.cmn.an.f.a.b("VideoTemplate", sb.toString());
                    if (a2 != null) {
                        com.opos.mobad.template.h.a(ad.this.k, a2);
                    } else {
                        if (TextUtils.isEmpty(bVar.i)) {
                            return;
                        }
                        ad.this.k.setText(bVar.i);
                    }
                }
            });
        }
    }

    @Override // com.opos.mobad.template.a
    public void a(com.opos.mobad.template.d.f fVar) {
        if (fVar == null) {
            com.opos.cmn.an.f.a.a("VideoTemplate", "data is null");
            a(1);
            return;
        }
        com.opos.mobad.template.d.c b = fVar.b();
        if (b == null) {
            com.opos.cmn.an.f.a.d("VideoTemplate", "render with data null");
            a(1);
            return;
        }
        if (!TextUtils.isEmpty(b.M.f8865a) && this.q == null) {
            this.p.a(b.M.f8865a, false);
        }
        a(b, this.t, this.d);
        this.q = b;
        b(b.A == 1);
        a(b.B, b.q);
        a(b.p);
        b(b);
    }

    public void a(boolean z) {
        this.m = z;
        q();
    }
}
