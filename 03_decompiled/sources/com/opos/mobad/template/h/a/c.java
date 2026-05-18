package com.opos.mobad.template.h.a;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.opos.mobad.template.a;
import com.opos.mobad.template.cmn.baseview.f;
import com.opos.mobad.template.cmn.p;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    protected int f9350a;
    protected b b;
    protected com.opos.mobad.template.cmn.a c;
    private Context d;
    private a.InterfaceC0977a e;
    private FrameLayout f;

    public void a(a.InterfaceC0977a interfaceC0977a) {
        this.e = interfaceC0977a;
        this.b.a(interfaceC0977a);
    }

    public void a(com.opos.mobad.template.d.b bVar) {
        FrameLayout.LayoutParams layoutParams;
        View view;
        if (bVar == null) {
            return;
        }
        try {
            if (a.a(bVar)) {
                layoutParams = new FrameLayout.LayoutParams(-2, com.opos.cmn.an.h.f.a.a(this.d, 85.0f));
                this.f9350a = 0;
                this.b.b(bVar);
                view = this.b.a();
            } else {
                layoutParams = new FrameLayout.LayoutParams(-2, -2);
                this.f9350a = 1;
                this.c.setText(bVar.j);
                p pVar = new p() { // from class: com.opos.mobad.template.h.a.c.1
                    @Override // com.opos.mobad.template.cmn.p
                    public void b(View view2, int[] iArr) {
                        if (c.this.e != null) {
                            c.this.e.g(view2, iArr);
                        }
                    }
                };
                this.c.setOnTouchListener(pVar);
                this.c.setOnClickListener(pVar);
                this.c.a(new f() { // from class: com.opos.mobad.template.h.a.c.2
                    @Override // com.opos.mobad.template.cmn.baseview.f
                    public void a(View view2, int i, boolean z) {
                        com.opos.cmn.an.f.a.a("TipBarTemplate", "onMockEventIntercepted->clickMockEvent:" + i + ";disAllowClick:" + z + ";view:" + view2.getClass().getName());
                        if (c.this.e != null) {
                            c.this.e.a(view2, i, z);
                        }
                    }
                });
                view = this.c;
            }
            if (view == null || this.f.indexOfChild(view) >= 0) {
                return;
            }
            this.f.removeAllViews();
            view.setVisibility(0);
            this.f.addView(view, layoutParams);
        } catch (Exception e) {
            com.opos.cmn.an.f.a.a("TipBarTemplate", "", (Throwable) e);
        }
    }
}
