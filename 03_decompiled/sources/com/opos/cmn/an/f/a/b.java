package com.opos.cmn.an.f.a;

import android.content.Context;
import com.opos.cmn.an.f.c.f;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f7216a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final String f;
    public final Context g;
    public final InterfaceC0840b h;
    public final c i;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private Context f7217a;
        private InterfaceC0840b g;
        private c h;
        private int b = 2;
        private int c = 2;
        private int d = 7;
        private String e = "";
        private String f = "cmn_log";
        private int i = 2;

        public a a(int i) {
            this.b = i;
            return this;
        }

        public a a(String str) {
            this.f = str;
            return this;
        }

        public a b(int i) {
            this.c = i;
            return this;
        }

        public a c(int i) {
            if (i > 0) {
                this.d = i;
            }
            return this;
        }

        public b a(Context context) {
            if (context == null) {
                throw new NullPointerException("context is null.");
            }
            this.f7217a = context.getApplicationContext();
            a();
            return new b(this);
        }

        public a b(String str) {
            if (!com.opos.cmn.an.d.a.a(str)) {
                this.e = str;
            }
            return this;
        }

        private void a() {
            if (com.opos.cmn.an.d.a.a(this.e)) {
                this.e = this.f7217a.getPackageName();
            }
            if (this.g == null) {
                this.g = new InterfaceC0840b() { // from class: com.opos.cmn.an.f.a.b.a.1
                    @Override // com.opos.cmn.an.f.a.b.InterfaceC0840b
                    public String a() {
                        return f.b(a.this.f7217a);
                    }
                };
            }
            if (this.h == null) {
                this.h = new c() { // from class: com.opos.cmn.an.f.a.b.a.2
                    @Override // com.opos.cmn.an.f.a.b.c
                    public String a() {
                        return com.opos.cmn.an.f.c.b.a(a.this.f7217a);
                    }
                };
            }
        }
    }

    /* renamed from: com.opos.cmn.an.f.a.b$b, reason: collision with other inner class name */
    public interface InterfaceC0840b {
        String a();
    }

    public interface c {
        String a();
    }

    private b(a aVar) {
        this.f7216a = aVar.f;
        this.b = aVar.b;
        this.c = aVar.c;
        this.d = aVar.d;
        this.f = aVar.e;
        this.g = aVar.f7217a;
        this.h = aVar.g;
        this.i = aVar.h;
        this.e = aVar.i;
    }

    public String toString() {
        return "LogInitParams{, context=" + this.g + ", baseTag=" + this.f7216a + ", fileLogLevel=" + this.b + ", consoleLogLevel=" + this.c + ", fileExpireDays=" + this.d + ", pkgName=" + this.f + ", imeiProvider=" + this.h + ", openIdProvider=" + this.i + ", logImplType=" + this.e + '}';
    }
}
