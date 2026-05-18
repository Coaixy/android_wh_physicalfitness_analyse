package com.opos.mobad.activity;

import com.opos.mobad.activity.webview.b.d;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class a implements com.opos.mobad.activity.webview.b.c, d {

    /* renamed from: a, reason: collision with root package name */
    private com.opos.mobad.t.a f7922a;
    private com.opos.mobad.t.c b;
    private com.opos.mobad.t.b c;

    public a(com.opos.mobad.t.a aVar, com.opos.mobad.t.b bVar, com.opos.mobad.t.c cVar) {
        this.f7922a = aVar;
        this.c = bVar;
        this.b = cVar;
    }

    @Override // com.opos.mobad.activity.webview.b.c
    public void a() {
        com.opos.mobad.t.a aVar = this.f7922a;
        if (aVar != null) {
            try {
                aVar.a(this.c);
            } catch (Exception e) {
                com.opos.cmn.an.f.a.b("web_tag", "on show fail", e);
            }
        }
    }

    @Override // com.opos.mobad.activity.webview.b.c
    public void b() {
        com.opos.mobad.t.a aVar = this.f7922a;
        if (aVar != null) {
            try {
                aVar.a();
            } catch (Exception e) {
                com.opos.cmn.an.f.a.b("web_tag", "on close fail", e);
            }
        }
    }

    @Override // com.opos.mobad.activity.webview.b.d
    public void c() {
        com.opos.mobad.t.c cVar = this.b;
        if (cVar != null) {
            try {
                cVar.a();
            } catch (Exception e) {
                com.opos.cmn.an.f.a.b("web_tag", "on video close fail", e);
            }
        }
    }

    @Override // com.opos.mobad.activity.webview.b.d
    public void d() {
        com.opos.mobad.t.c cVar = this.b;
        if (cVar != null) {
            try {
                cVar.b();
            } catch (Exception e) {
                com.opos.cmn.an.f.a.b("web_tag", "on video start fail", e);
            }
        }
    }

    @Override // com.opos.mobad.activity.webview.b.d
    public void e() {
        com.opos.mobad.t.c cVar = this.b;
        if (cVar != null) {
            try {
                cVar.c();
            } catch (Exception e) {
                com.opos.cmn.an.f.a.b("web_tag", "on video complete fail", e);
            }
        }
    }

    @Override // com.opos.mobad.activity.webview.b.d
    public void a(long j) {
        com.opos.mobad.t.c cVar = this.b;
        if (cVar != null) {
            try {
                cVar.a(j);
            } catch (Exception e) {
                com.opos.cmn.an.f.a.b("web_tag", "on video progress fail", e);
            }
        }
    }

    @Override // com.opos.mobad.activity.webview.b.d
    public void b(long j) {
        com.opos.mobad.t.c cVar = this.b;
        if (cVar != null) {
            try {
                cVar.b(j);
            } catch (Exception e) {
                com.opos.cmn.an.f.a.b("web_tag", "on video pause fail", e);
            }
        }
    }

    @Override // com.opos.mobad.activity.webview.b.d
    public void c(long j) {
        com.opos.mobad.t.c cVar = this.b;
        if (cVar != null) {
            try {
                cVar.c(j);
            } catch (Exception e) {
                com.opos.cmn.an.f.a.b("web_tag", "on pause fail", e);
            }
        }
    }

    @Override // com.opos.mobad.activity.webview.b.d
    public void a(Map<String, String> map) {
        if (this.b != null) {
            try {
                this.b.a(com.opos.mobad.model.utils.c.a(map));
            } catch (Exception e) {
                com.opos.cmn.an.f.a.b("web_tag", "on video fail", e);
            }
        }
    }
}
