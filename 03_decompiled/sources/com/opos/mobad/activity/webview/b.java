package com.opos.mobad.activity.webview;

import android.app.Activity;
import android.view.KeyEvent;
import android.view.View;
import com.opos.cmn.biz.web.c.b.c;
import com.opos.mobad.cmn.func.adhandler.UnlockHandler;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private e f7949a;
    private c b;
    private WebDataHepler c;
    private Activity d;
    private com.opos.mobad.b e;
    private C0909b f;
    private com.opos.mobad.activity.a g;
    private a h;

    public interface a {
        void a();
    }

    /* renamed from: com.opos.mobad.activity.webview.b$b, reason: collision with other inner class name */
    public static class C0909b {

        /* renamed from: a, reason: collision with root package name */
        public final com.opos.mobad.cmn.func.a f7950a;
        public final com.opos.mobad.activity.webview.a.a b;
        public final com.opos.mobad.activity.webview.a.b c;

        private C0909b(com.opos.mobad.activity.webview.a.b bVar, com.opos.mobad.activity.webview.a.a aVar, com.opos.mobad.cmn.func.a aVar2) {
            this.f7950a = aVar2;
            this.b = aVar;
            this.c = bVar;
        }

        public static C0909b a(Activity activity, com.opos.mobad.b bVar, String str) {
            com.opos.mobad.cmn.func.a b;
            com.opos.mobad.activity.webview.a.a aVar;
            com.opos.mobad.activity.webview.a.b a2;
            com.opos.mobad.activity.webview.a c = com.opos.mobad.cmn.service.a.a().c();
            if (c == null || (b = com.opos.mobad.cmn.service.a.a().b()) == null || (a2 = c.a(activity, new c.a().b("ad_mob").a(true).a(str).a(), (aVar = new com.opos.mobad.activity.webview.a.a(bVar, new UnlockHandler(activity))))) == null) {
                return null;
            }
            return new C0909b(a2, aVar, b);
        }

        public void a() {
            com.opos.mobad.activity.webview.a.b bVar = this.c;
            if (bVar != null) {
                bVar.a();
            }
            com.opos.mobad.activity.webview.a.a aVar = this.b;
            if (aVar != null) {
                aVar.f();
            }
        }
    }

    public b(Activity activity, com.opos.mobad.b bVar, WebDataHepler webDataHepler) {
        this.d = activity;
        this.e = bVar.c();
        this.c = webDataHepler;
        this.f = C0909b.a(activity, bVar, webDataHepler.c());
    }

    public void a() {
        com.opos.cmn.an.f.a.b("WebPresenter", "render");
        if (this.f7949a != null) {
            return;
        }
        a(this.f);
        this.f7949a.a(this.c);
    }

    public void b() {
        c cVar = this.b;
        if (cVar == null) {
            return;
        }
        cVar.e();
    }

    public View c() {
        c cVar = this.b;
        if (cVar == null) {
            return null;
        }
        return cVar.d();
    }

    public void d() {
        C0909b c0909b = this.f;
        if (c0909b != null) {
            c0909b.a();
        }
        e eVar = this.f7949a;
        if (eVar != null) {
            eVar.b();
        }
    }

    public void a(com.opos.mobad.activity.a aVar) {
        this.g = aVar;
        e eVar = this.f7949a;
        if (eVar != null) {
            eVar.a((com.opos.mobad.activity.webview.b.c) aVar);
            this.f7949a.a((com.opos.mobad.activity.webview.b.d) aVar);
        }
    }

    public void a(a aVar) {
        this.h = aVar;
        C0909b c0909b = this.f;
        if (c0909b != null) {
            c0909b.b.a(aVar);
        }
        e eVar = this.f7949a;
        if (eVar != null) {
            eVar.a(aVar);
        }
    }

    private void a(C0909b c0909b) {
        if (this.f7949a != null) {
            return;
        }
        HashMap hashMap = new HashMap();
        if (c0909b != null) {
            hashMap.put("mixad", c0909b.c);
        } else {
            com.opos.cmn.an.f.a.b("WebPresenter", "null jsEngine");
        }
        c cVar = new c(this.d, this.e, new d(hashMap, this.c.f(), this.c.h(), this.c.i()));
        this.b = cVar;
        e eVar = new e(this.d, this.e, cVar);
        this.f7949a = eVar;
        com.opos.mobad.activity.a aVar = this.g;
        if (aVar != null) {
            eVar.a((com.opos.mobad.activity.webview.b.c) aVar);
            this.f7949a.a((com.opos.mobad.activity.webview.b.d) this.g);
        }
        a aVar2 = this.h;
        if (aVar2 != null) {
            this.f7949a.a(aVar2);
        }
        if (c0909b != null) {
            c0909b.b.a(this.f7949a, this.c, c0909b.f7950a);
            c0909b.b.a(this.h);
        }
    }

    public void a(com.opos.mobad.t.a aVar) {
        C0909b c0909b = this.f;
        if (c0909b != null) {
            c0909b.b.a(aVar);
        }
    }

    public boolean a(int i, KeyEvent keyEvent) {
        e eVar = this.f7949a;
        return eVar != null && eVar.a(i, keyEvent);
    }
}
