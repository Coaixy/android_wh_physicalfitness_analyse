package com.opos.mobad.template.g;

import android.view.View;
import android.widget.RelativeLayout;
import com.opos.mobad.template.a;
import com.opos.mobad.template.cmn.CarouselViewPager;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class w extends RelativeLayout {

    /* renamed from: a, reason: collision with root package name */
    private CarouselViewPager f9320a;
    private a.InterfaceC0977a b;

    public void a(final a.InterfaceC0977a interfaceC0977a) {
        com.opos.cmn.an.f.a.b("BlockListImgHorizontalView", "setListener " + interfaceC0977a);
        this.b = interfaceC0977a;
        this.f9320a.a(new com.opos.mobad.template.cmn.p() { // from class: com.opos.mobad.template.g.w.1
            @Override // com.opos.mobad.template.cmn.p
            public void b(View view, int[] iArr) {
                if (w.this.b != null) {
                    w.this.b.h(view, iArr);
                }
            }
        });
        this.f9320a.a(new com.opos.mobad.template.cmn.baseview.f() { // from class: com.opos.mobad.template.g.w.2
            @Override // com.opos.mobad.template.cmn.baseview.f
            public void a(View view, int i, boolean z) {
                com.opos.cmn.an.f.a.a("BlockListImgHorizontalView", "onMockEventIntercepted->clickMockEvent:" + i + ";disAllowClick:" + z + ";view:" + view.getClass().getName());
                a.InterfaceC0977a interfaceC0977a2 = interfaceC0977a;
                if (interfaceC0977a2 != null) {
                    interfaceC0977a2.a(view, i, z);
                }
            }
        });
    }
}
