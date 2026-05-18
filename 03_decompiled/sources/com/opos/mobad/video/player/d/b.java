package com.opos.mobad.video.player.d;

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import com.opos.mobad.model.data.AdItemData;
import com.opos.mobad.model.data.MaterialData;
import com.opos.mobad.template.a;
import com.opos.mobad.template.d.f;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class b implements com.opos.mobad.template.a {

    /* renamed from: a, reason: collision with root package name */
    private Activity f9698a;
    private a.InterfaceC0977a b;
    private AdItemData c;
    private MaterialData d;
    private com.opos.mobad.template.a e;
    private FrameLayout f;

    public b(Activity activity, AdItemData adItemData, com.opos.mobad.template.a aVar) {
        this.f9698a = activity;
        this.f = new FrameLayout(activity);
        this.c = adItemData;
        this.d = adItemData.i().get(0);
        this.e = aVar;
    }

    @Override // com.opos.mobad.template.a
    public void a() {
        com.opos.mobad.template.a aVar = this.e;
        if (aVar != null) {
            aVar.a();
        }
    }

    @Override // com.opos.mobad.template.a
    public void b() {
        com.opos.mobad.template.a aVar = this.e;
        if (aVar != null) {
            aVar.b();
        }
    }

    @Override // com.opos.mobad.template.a
    public View c() {
        return this.f;
    }

    @Override // com.opos.mobad.template.a
    public void d() {
        try {
            com.opos.mobad.template.a aVar = this.e;
            if (aVar != null) {
                aVar.d();
            }
            this.f.removeAllViews();
        } catch (Exception e) {
            com.opos.cmn.an.f.a.a("InterstitialWidgetImpl", "", (Throwable) e);
        }
    }

    @Override // com.opos.mobad.template.a
    public int e() {
        com.opos.mobad.template.a aVar = this.e;
        if (aVar == null) {
            return 0;
        }
        return aVar.e();
    }

    @Override // com.opos.mobad.template.a
    public void a(a.InterfaceC0977a interfaceC0977a) {
        this.b = interfaceC0977a;
        this.e.a(interfaceC0977a);
    }

    @Override // com.opos.mobad.template.a
    public void a(f fVar) {
        com.opos.cmn.an.f.a.b("InterstitialWidgetImpl", "getRenderView ");
        if (this.c == null || this.d == null) {
            return;
        }
        com.opos.mobad.template.a aVar = this.e;
        if (aVar == null) {
            com.opos.cmn.an.f.a.d("InterstitialWidgetImpl", "unknow creativeType, please check if your creativeType is video or template");
            a.InterfaceC0977a interfaceC0977a = this.b;
            if (interfaceC0977a != null) {
                interfaceC0977a.a(1);
                return;
            }
            return;
        }
        aVar.a(fVar);
        View c = this.e.c();
        if (this.f.indexOfChild(c) < 0) {
            this.f.removeAllViews();
            this.f.addView(c, new FrameLayout.LayoutParams(-1, -1));
        }
    }
}
