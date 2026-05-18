package com.opos.cmn.func.a.a.a;

import com.opos.cmn.func.a.a.a.a;
import com.opos.cmn.func.a.a.a.b;
import com.opos.cmn.func.a.a.a.c;
import com.opos.cmn.func.a.a.a.f;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    public final com.opos.cmn.func.a.a.a.b f7397a;
    public final c b;
    public final com.opos.cmn.func.a.a.a.a c;
    public final f d;
    public final e e;
    public final boolean f;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private com.opos.cmn.func.a.a.a.b f7398a;
        private c b;
        private f c;
        private com.opos.cmn.func.a.a.a.a d;
        private e e;
        private boolean f = true;

        public d a() {
            if (this.f7398a == null) {
                this.f7398a = new b.C0859b().a();
            }
            if (this.b == null) {
                this.b = new c.a().a();
            }
            if (this.c == null) {
                this.c = new f.a().a();
            }
            if (this.d == null) {
                this.d = new a.C0858a().a();
            }
            return new d(this);
        }
    }

    private d(a aVar) {
        this.f7397a = aVar.f7398a;
        this.b = aVar.b;
        this.d = aVar.c;
        this.c = aVar.d;
        this.e = aVar.e;
        this.f = aVar.f;
    }

    public String toString() {
        return "HttpExtConfig{cloudConfig=" + this.f7397a + ", httpDnsConfig=" + this.b + ", appTraceConfig=" + this.c + ", iPv6Config=" + this.d + ", httpStatConfig=" + this.e + ", closeNetLog=" + this.f + '}';
    }
}
