package com.opos.mobad.r.a;

import com.heytap.nearx.a.a.b;
import java.io.IOException;
import okio.ByteString;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class x extends com.heytap.nearx.a.a.b<x, a> {
    public static final com.heytap.nearx.a.a.e<x> c = new b();
    private static final long serialVersionUID = 0;
    public final String d;
    public final w e;
    public final j f;
    public final String g;

    public static final class a extends b.a<x, a> {
        public String c;
        public w d;
        public j e;
        public String f;

        public a a(j jVar) {
            this.e = jVar;
            return this;
        }

        public a b(String str) {
            this.f = str;
            return this;
        }

        public a a(w wVar) {
            this.d = wVar;
            return this;
        }

        public x b() {
            String str = this.c;
            if (str == null || this.d == null || this.e == null || this.f == null) {
                throw com.heytap.nearx.a.a.a.b.a(str, "posId", this.d, "userAccountInfo", this.e, "devInfo", this.f, "platformPkgName");
            }
            return new x(this.c, this.d, this.e, this.f, super.a());
        }

        public a a(String str) {
            this.c = str;
            return this;
        }
    }

    public x(String str, w wVar, j jVar, String str2, ByteString byteString) {
        super(c, byteString);
        this.d = str;
        this.e = wVar;
        this.f = jVar;
        this.g = str2;
    }

    @Override // com.heytap.nearx.a.a.b
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", posId=");
        sb.append(this.d);
        sb.append(", userAccountInfo=");
        sb.append(this.e);
        sb.append(", devInfo=");
        sb.append(this.f);
        sb.append(", platformPkgName=");
        sb.append(this.g);
        StringBuilder replace = sb.replace(0, 2, "VipInfoReq{");
        replace.append('}');
        return replace.toString();
    }

    public static final class b extends com.heytap.nearx.a.a.e<x> {
        public b() {
            super(com.heytap.nearx.a.a.a.LENGTH_DELIMITED, x.class);
        }

        @Override // com.heytap.nearx.a.a.e
        public int a(x xVar) {
            com.heytap.nearx.a.a.e<String> eVar = com.heytap.nearx.a.a.e.p;
            return eVar.a(1, (int) xVar.d) + w.c.a(2, (int) xVar.e) + j.c.a(3, (int) xVar.f) + eVar.a(4, (int) xVar.g) + xVar.a().size();
        }

        @Override // com.heytap.nearx.a.a.e
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public x a(com.heytap.nearx.a.a.f fVar) throws IOException {
            a aVar = new a();
            long a2 = fVar.a();
            while (true) {
                int b = fVar.b();
                if (b == -1) {
                    fVar.a(a2);
                    return aVar.b();
                }
                if (b == 1) {
                    aVar.a(com.heytap.nearx.a.a.e.p.a(fVar));
                } else if (b == 2) {
                    aVar.a(w.c.a(fVar));
                } else if (b == 3) {
                    aVar.a(j.c.a(fVar));
                } else if (b != 4) {
                    com.heytap.nearx.a.a.a c = fVar.c();
                    aVar.a(b, c, c.a().a(fVar));
                } else {
                    aVar.b(com.heytap.nearx.a.a.e.p.a(fVar));
                }
            }
        }

        @Override // com.heytap.nearx.a.a.e
        public void a(com.heytap.nearx.a.a.g gVar, x xVar) throws IOException {
            com.heytap.nearx.a.a.e<String> eVar = com.heytap.nearx.a.a.e.p;
            eVar.a(gVar, 1, xVar.d);
            w.c.a(gVar, 2, xVar.e);
            j.c.a(gVar, 3, xVar.f);
            eVar.a(gVar, 4, xVar.g);
            gVar.a(xVar.a());
        }
    }
}
