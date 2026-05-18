package com.opos.mobad.a.a;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.widget.RelativeLayout;
import com.opos.mobad.d.e.a;
import com.opos.mobad.template.a;
import com.opos.mobad.template.d.f;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class a implements com.opos.mobad.template.a {

    /* renamed from: a, reason: collision with root package name */
    private com.opos.mobad.a.b f7904a;
    private Context b;
    private com.opos.mobad.template.a c;
    private com.opos.mobad.d.e.a d;

    public a(Context context, com.opos.mobad.template.a aVar) {
        this.b = context.getApplicationContext();
        com.opos.mobad.d.e.a aVar2 = new com.opos.mobad.d.e.a(context);
        this.d = aVar2;
        aVar2.a(new a.InterfaceC0932a() { // from class: com.opos.mobad.a.a.a.1
            @Override // com.opos.mobad.d.e.a.InterfaceC0932a
            public void a(boolean z) {
                if (a.this.f7904a != null) {
                    a.this.f7904a.a(z);
                }
            }
        });
        this.c = aVar;
        this.d.addView(aVar.c(), new RelativeLayout.LayoutParams(-1, -2));
        if (Build.VERSION.SDK_INT >= 29) {
            this.d.setForceDarkAllowed(false);
        }
    }

    @Override // com.opos.mobad.template.a
    public void b() {
    }

    @Override // com.opos.mobad.template.a
    public View c() {
        return this.d;
    }

    @Override // com.opos.mobad.template.a
    public void d() {
        com.opos.mobad.template.a aVar = this.c;
        if (aVar != null) {
            aVar.d();
        }
        this.d.removeAllViews();
    }

    @Override // com.opos.mobad.template.a
    public int e() {
        com.opos.mobad.template.a aVar = this.c;
        if (aVar != null) {
            return aVar.e();
        }
        return 0;
    }

    @Override // com.opos.mobad.template.a
    public void a() {
    }

    @Override // com.opos.mobad.template.a
    public void a(a.InterfaceC0977a interfaceC0977a) {
        this.f7904a = (com.opos.mobad.a.b) interfaceC0977a;
        this.c.a(interfaceC0977a);
    }

    @Override // com.opos.mobad.template.a
    public void a(f fVar) {
        com.opos.mobad.template.a aVar;
        if (fVar != null && (aVar = this.c) != null) {
            aVar.a(fVar);
            return;
        }
        com.opos.cmn.an.f.a.b("BannerNewTemplate", "render fail for null =" + this.c);
        com.opos.mobad.a.b bVar = this.f7904a;
        if (bVar != null) {
            bVar.a(1);
        }
    }
}
