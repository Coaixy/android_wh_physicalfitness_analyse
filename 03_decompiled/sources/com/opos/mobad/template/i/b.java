package com.opos.mobad.template.i;

import android.view.View;
import com.opos.mobad.template.e;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class b implements com.opos.mobad.template.e {

    /* renamed from: a, reason: collision with root package name */
    private e.a f9491a;

    public b(List<View> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (View view : list) {
            com.opos.mobad.template.cmn.p pVar = new com.opos.mobad.template.cmn.p() { // from class: com.opos.mobad.template.i.b.1
                @Override // com.opos.mobad.template.cmn.p
                public void b(View view2, int[] iArr) {
                    if (b.this.f9491a != null) {
                        b.this.f9491a.a(view2, iArr);
                    }
                }
            };
            view.setOnClickListener(pVar);
            view.setOnTouchListener(pVar);
        }
    }

    @Override // com.opos.mobad.template.e
    public void a(e.a aVar) {
        this.f9491a = aVar;
    }
}
