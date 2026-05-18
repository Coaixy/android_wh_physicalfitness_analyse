package com.opos.mobad.oversea;

import android.app.Activity;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a extends com.opos.mobad.q.c {
    public a(com.opos.mobad.ad.c.b bVar) {
        super(bVar);
    }

    @Override // com.opos.mobad.q.k
    public boolean b(Activity activity) {
        return false;
    }

    @Override // com.opos.mobad.q.j
    public boolean c(String str) {
        com.opos.mobad.service.c.a(new Runnable() { // from class: com.opos.mobad.oversea.a.1
            @Override // java.lang.Runnable
            public void run() {
                a.this.d(10004, "adItemList is null.");
            }
        });
        return true;
    }
}
