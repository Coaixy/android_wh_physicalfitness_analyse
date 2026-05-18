package com.opos.mobad.a.a;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.opos.mobad.template.a;
import com.opos.mobad.template.d.f;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class b implements com.opos.mobad.template.a {

    /* renamed from: a, reason: collision with root package name */
    private com.opos.mobad.d.e.a f7906a;
    private com.opos.mobad.template.a b;
    private a.InterfaceC0977a c;

    public b(Context context) {
        this.f7906a = new com.opos.mobad.d.e.a(context);
    }

    @Override // com.opos.mobad.template.a
    public void a() {
    }

    @Override // com.opos.mobad.template.a
    public void b() {
    }

    @Override // com.opos.mobad.template.a
    public View c() {
        return this.f7906a;
    }

    @Override // com.opos.mobad.template.a
    public void d() {
        com.opos.mobad.template.a aVar = this.b;
        if (aVar == null) {
            return;
        }
        this.c = null;
        aVar.d();
    }

    @Override // com.opos.mobad.template.a
    public int e() {
        com.opos.mobad.template.a aVar = this.b;
        if (aVar != null) {
            return aVar.e();
        }
        return 0;
    }

    public void a(int i) {
        a.InterfaceC0977a interfaceC0977a = this.c;
        if (interfaceC0977a != null) {
            interfaceC0977a.a(i);
        }
    }

    @Override // com.opos.mobad.template.a
    public void a(a.InterfaceC0977a interfaceC0977a) {
        com.opos.mobad.template.a aVar = this.b;
        if (aVar == null) {
            return;
        }
        aVar.a(interfaceC0977a);
        this.c = interfaceC0977a;
    }

    public void a(com.opos.mobad.template.a aVar) {
        this.b = aVar;
    }

    @Override // com.opos.mobad.template.a
    public void a(f fVar) {
        com.opos.cmn.an.f.a.b("banner_ad", "show :" + fVar + "," + this.b);
        com.opos.mobad.template.a aVar = this.b;
        if (aVar == null) {
            a(1);
            return;
        }
        aVar.a(fVar);
        View c = this.b.c();
        com.opos.cmn.an.f.a.b("banner_ad", "show view:" + c);
        if (c == null) {
            a(1);
        } else if (this.f7906a.indexOfChild(c) < 0) {
            this.f7906a.removeAllViews();
            this.f7906a.addView(c, new FrameLayout.LayoutParams(-1, -2));
        }
    }
}
