package com.opos.mobad.oversea;

import com.opos.mobad.ad.d.f;
import com.opos.mobad.ad.d.q;
import com.opos.mobad.ad.d.r;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class c implements com.opos.mobad.ad.d.c {

    /* renamed from: a, reason: collision with root package name */
    private f f8569a;
    private boolean b = false;

    public c(f fVar) {
        this.f8569a = fVar;
    }

    @Override // com.opos.mobad.ad.d.c
    public void a() {
        this.b = true;
    }

    @Override // com.opos.mobad.ad.d.c
    public void a(r rVar) {
        com.opos.mobad.service.c.a(new Runnable() { // from class: com.opos.mobad.oversea.c.1
            @Override // java.lang.Runnable
            public void run() {
                if (c.this.b || c.this.f8569a == null) {
                    return;
                }
                c.this.f8569a.a(new q(10004, "adItemList is null."));
            }
        });
    }
}
