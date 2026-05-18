package com.opos.cmn.module.ui.b;

import android.R;
import android.app.Activity;
import com.opos.cmn.module.ui.b.c.c;
import com.opos.cmn.module.ui.b.e.a;
import com.opos.cmn.module.ui.b.f.b;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private c f7524a;
    private com.opos.cmn.module.ui.b.f.c b;

    public a(Activity activity) {
        this.f7524a = new c(activity);
        b bVar = new b(activity, new a.C0872a().a(com.opos.cmn.an.h.f.a.a(activity) ? R.style.Theme.Translucent.NoTitleBar.Fullscreen : R.style.Theme.Translucent.NoTitleBar).a(false).b(false).a());
        this.b = bVar;
        bVar.a(this.f7524a.b());
    }

    public void a() {
        if (this.b.a()) {
            this.b.c();
        }
    }

    public void a(String str, String str2, String str3, com.opos.cmn.module.ui.b.d.a aVar) {
        this.f7524a.a((CharSequence) str);
        this.f7524a.b(str2);
        this.f7524a.a(str3);
        this.f7524a.a(aVar);
        this.b.b();
    }
}
