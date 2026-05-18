package com.opos.mobad.service.b;

import android.content.Context;
import android.text.TextUtils;
import com.opos.mobad.service.b.d;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private static volatile b f8661a;
    private Context b;
    private d c;
    private a d;

    public static b a() {
        b bVar;
        b bVar2 = f8661a;
        if (bVar2 != null) {
            return bVar2;
        }
        synchronized (b.class) {
            try {
                bVar = f8661a;
                if (bVar == null) {
                    bVar = new b();
                    f8661a = bVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bVar;
    }

    private boolean c(int i) {
        a aVar = this.d;
        if (aVar == null) {
            return false;
        }
        return aVar.a(i);
    }

    public int b(int i) {
        com.opos.cmn.an.f.a.b("Dynamic-Controller", "checkDyTemplateState = " + i);
        if (this.d == null || !c(i)) {
            return 1;
        }
        String b = this.d.b(i);
        if (TextUtils.isEmpty(b)) {
            com.opos.cmn.an.f.a.b("Dynamic-Controller", "checkDyTemplateFileExist = " + i + ", but null url");
            return 2;
        }
        if (!this.c.a(b)) {
            return 3;
        }
        com.opos.cmn.an.f.a.b("Dynamic-Controller", "check select template = " + i);
        return 0;
    }

    private void b() {
        if (!com.opos.mobad.service.b.a.a.a()) {
            com.opos.cmn.an.f.a.a("Dynamic-Controller", "unsupport Dynamic Template no need to load");
            return;
        }
        com.opos.cmn.an.f.a.a("Dynamic-Controller", "start to pre load mat");
        if (this.d.a()) {
            this.c.a(this.d.b());
        } else {
            com.opos.cmn.an.f.a.a("Dynamic-Controller", "preload dynamic material but null map");
        }
    }

    public void a(int i) {
        if (com.opos.mobad.service.b.a.a.a() && this.d != null) {
            com.opos.cmn.an.f.a.b("Dynamic-Controller", "loadMaterial template id = " + i);
            if (!this.d.a() || !this.d.a(i)) {
                com.opos.cmn.an.f.a.b("Dynamic-Controller", "no need load template id = " + i);
                return;
            }
            String b = this.d.b(i);
            if (!TextUtils.isEmpty(b)) {
                this.c.a(i, b);
                return;
            }
            com.opos.cmn.an.f.a.b("Dynamic-Controller", "loadMaterial template id = " + i + ", but null url");
        }
    }

    public void a(int i, String str) {
        a aVar = this.d;
        if (aVar == null) {
            return;
        }
        aVar.a(i, str);
    }

    public void b(int i, String str) {
        a aVar = this.d;
        if (aVar == null) {
            return;
        }
        aVar.b(i, str);
    }

    public void a(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.b = applicationContext;
        this.c = new d(applicationContext);
        this.d = new a();
    }

    public void b(Context context) {
        if (com.opos.mobad.service.b.a.a.a()) {
            d.a(context);
        }
    }

    public void a(d.a aVar) {
        d dVar = this.c;
        if (dVar != null) {
            dVar.a(aVar);
        }
    }

    public void a(Map<Integer, String> map, boolean z) {
        a aVar = this.d;
        if (aVar == null) {
            return;
        }
        aVar.a(map, z);
        b();
    }
}
