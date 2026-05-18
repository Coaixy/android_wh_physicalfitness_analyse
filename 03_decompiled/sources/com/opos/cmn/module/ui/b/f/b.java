package com.opos.cmn.module.ui.b.f;

import android.app.Activity;
import android.view.View;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b extends a {
    private com.opos.cmn.module.ui.b.g.a c;

    public b(Activity activity, com.opos.cmn.module.ui.b.e.a aVar) {
        super(activity, aVar);
        this.f7541a = activity;
        this.b = aVar;
        this.c = (aVar == null || aVar.f7539a == 0) ? new com.opos.cmn.module.ui.b.g.a(activity, aVar) : new com.opos.cmn.module.ui.b.g.a(activity, aVar.f7539a, aVar);
        com.opos.cmn.module.ui.d.a.a(activity, this.c);
    }

    @Override // com.opos.cmn.module.ui.b.f.c
    public void a(View view) {
        if (view != null) {
            this.c.setContentView(view);
        }
    }

    @Override // com.opos.cmn.module.ui.b.f.c
    public void b() {
        this.c.show();
    }

    @Override // com.opos.cmn.module.ui.b.f.c
    public void c() {
        this.c.dismiss();
    }

    @Override // com.opos.cmn.module.ui.b.f.c
    public boolean a() {
        return this.c.isShowing();
    }
}
