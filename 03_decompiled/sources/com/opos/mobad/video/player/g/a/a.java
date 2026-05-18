package com.opos.mobad.video.player.g.a;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.text.TextPaint;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.opos.mobad.cmn.func.b.h;
import com.opos.mobad.template.a;
import com.opos.mobad.ui.c.e;
import com.opos.mobad.video.player.g.a;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class a implements com.opos.mobad.template.a {

    /* renamed from: a, reason: collision with root package name */
    protected Context f9734a;
    protected TextView c;
    protected TextView d;
    protected com.opos.cmn.module.ui.a.c e;
    protected TextView f;
    protected TextView g;
    protected RelativeLayout h;
    protected RelativeLayout i;
    protected com.opos.mobad.template.a.c j;
    protected View k;
    protected a.InterfaceC0977a l;
    protected com.opos.mobad.video.player.g.a m;
    protected e n;
    protected int o;
    protected int p;
    protected int q;
    protected int r;
    protected com.opos.mobad.template.d.d s;
    protected com.opos.mobad.d.a t;
    private int x;
    protected int[] b = new int[4];
    protected volatile boolean u = false;
    protected a.InterfaceC1015a v = new a.InterfaceC1015a() { // from class: com.opos.mobad.video.player.g.a.a.3
        @Override // com.opos.mobad.video.player.g.a.InterfaceC1015a
        public void a() {
            com.opos.cmn.an.f.a.b("BaseFloatLayerView", "end to scale");
            e eVar = a.this.n;
            if (eVar != null) {
                eVar.b();
            }
            com.opos.mobad.video.player.g.a aVar = a.this.m;
            if (aVar != null) {
                aVar.a();
            }
        }

        @Override // com.opos.mobad.video.player.g.a.InterfaceC1015a
        public void b() {
            com.opos.cmn.an.f.a.b("BaseFloatLayerView", "start to scale");
            e eVar = a.this.n;
            if (eVar != null) {
                eVar.a();
            }
        }

        @Override // com.opos.mobad.video.player.g.a.InterfaceC1015a
        public void a(boolean z) {
        }
    };
    protected e.a w = new e.a() { // from class: com.opos.mobad.video.player.g.a.a.4
        @Override // com.opos.mobad.ui.c.e.a
        public boolean a() {
            return a.this.u;
        }
    };

    public a(Context context, int i, a.InterfaceC0977a interfaceC0977a, com.opos.mobad.d.a aVar) {
        this.f9734a = context.getApplicationContext();
        this.l = interfaceC0977a;
        this.x = i;
        this.t = aVar;
        f();
        g();
        k();
    }

    private void k() {
        com.opos.mobad.video.player.g.a aVar = new com.opos.mobad.video.player.g.a(this.f9734a);
        this.m = aVar;
        aVar.a(this.v);
        this.i.addView(this.m);
    }

    @Override // com.opos.mobad.template.a
    public void a() {
    }

    @Override // com.opos.mobad.template.a
    public void b() {
    }

    @Override // com.opos.mobad.template.a
    public void d() {
        this.u = true;
        this.i.removeAllViews();
    }

    @Override // com.opos.mobad.template.a
    public int e() {
        return this.x;
    }

    public void f() {
        RelativeLayout relativeLayout = new RelativeLayout(this.f9734a);
        this.i = relativeLayout;
        relativeLayout.setBackgroundColor(Color.parseColor("#c0000000"));
        this.i.setClickable(true);
        this.i.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        this.h = new RelativeLayout(this.f9734a);
        this.o = h.a();
        this.p = h.a();
        this.q = h.a();
        this.r = h.a();
    }

    public abstract void g();

    public void h() {
        if (this.s != null) {
            return;
        }
        TextView textView = new TextView(this.f9734a);
        this.d = textView;
        textView.setGravity(17);
        h.a(this.d, com.opos.cmn.an.e.a.a.c(this.f9734a, "opos_module_biz_ui_reward_video_float_layer_close_bn.png"));
        this.i.addView(this.d, i());
    }

    public abstract RelativeLayout.LayoutParams i();

    public void j() {
        this.d.setOnTouchListener(new com.opos.cmn.module.ui.a.b(this.b));
        this.d.setOnClickListener(new View.OnClickListener() { // from class: com.opos.mobad.video.player.g.a.a.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                a aVar = a.this;
                a.InterfaceC0977a interfaceC0977a = aVar.l;
                if (interfaceC0977a != null) {
                    interfaceC0977a.e(view, aVar.b);
                }
            }
        });
    }

    public void a(View view) {
        if (view != null) {
            try {
                view.setOnTouchListener(null);
                view.setOnClickListener(null);
            } catch (Exception e) {
                com.opos.cmn.an.f.a.a("BaseFloatLayerView", "", (Throwable) e);
            }
        }
    }

    public void a(View view, final com.opos.mobad.cmn.func.b.a aVar) {
        if (view != null) {
            view.setOnTouchListener(new com.opos.cmn.module.ui.a.b(this.b));
            view.setOnClickListener(new View.OnClickListener() { // from class: com.opos.mobad.video.player.g.a.a.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    a aVar2 = a.this;
                    a.InterfaceC0977a interfaceC0977a = aVar2.l;
                    if (interfaceC0977a != null) {
                        com.opos.mobad.cmn.func.b.a aVar3 = aVar;
                        com.opos.mobad.cmn.func.b.a aVar4 = com.opos.mobad.cmn.func.b.a.FLOAT_LAYER_CLICK_BT;
                        int[] iArr = aVar2.b;
                        if (aVar3 == aVar4) {
                            interfaceC0977a.j(view2, iArr);
                        } else {
                            interfaceC0977a.i(view2, iArr);
                        }
                    }
                }
            });
        }
    }

    public void a(TextView textView) {
        if (textView != null) {
            TextPaint paint = textView.getPaint();
            paint.setStrokeWidth(0.8f);
            paint.setStyle(Paint.Style.FILL_AND_STROKE);
        }
    }

    public void a(TextView textView, String str) {
        if (textView != null) {
            if (com.opos.cmn.an.d.a.a(str)) {
                str = "";
            }
            textView.setText(str);
        }
    }

    @Override // com.opos.mobad.template.a
    public void a(a.InterfaceC0977a interfaceC0977a) {
        this.l = interfaceC0977a;
    }

    public void a(String str) {
        a(this.c, str);
    }
}
