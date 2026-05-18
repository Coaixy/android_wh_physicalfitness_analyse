package com.opos.mobad.oversea;

import android.app.Activity;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class b extends com.opos.mobad.q.d {
    public b(com.opos.mobad.ad.c.d dVar) {
        super(dVar);
    }

    @Override // com.opos.mobad.q.k
    public boolean b(Activity activity) {
        return false;
    }

    @Override // com.opos.mobad.q.j
    public boolean c(String str) {
        com.opos.mobad.service.c.a(new Runnable() { // from class: com.opos.mobad.oversea.b.1
            @Override // java.lang.Runnable
            public void run() {
                b.this.d(10004, "adItemList is null.");
            }
        });
        return true;
    }
}
