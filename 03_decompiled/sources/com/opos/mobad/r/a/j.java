package com.opos.mobad.r.a;

import com.heytap.nearx.a.a.b;
import java.io.IOException;
import okio.ByteString;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class j extends com.heytap.nearx.a.a.b<j, a> {
    public static final com.heytap.nearx.a.a.e<j> c = new b();
    private static final long serialVersionUID = 0;
    public final i d;
    public final k e;
    public final String f;
    public final String g;

    public static final class a extends b.a<j, a> {
        public i c;
        public k d;
        public String e;
        public String f;

        public a a(i iVar) {
            this.c = iVar;
            return this;
        }

        public a b(String str) {
            this.f = str;
            return this;
        }

        public a a(k kVar) {
            this.d = kVar;
            return this;
        }

        public j b() {
            i iVar = this.c;
            if (iVar == null || this.d == null) {
                throw com.heytap.nearx.a.a.a.b.a(iVar, "devId", this.d, "devOs");
            }
            return new j(this.c, this.d, this.e, this.f, super.a());
        }

        public a a(String str) {
            this.e = str;
            return this;
        }
    }

    public j(i iVar, k kVar, String str, String str2, ByteString byteString) {
        super(c, byteString);
        this.d = iVar;
        this.e = kVar;
        this.f = str;
        this.g = str2;
    }

    @Override // com.heytap.nearx.a.a.b
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", devId=");
        sb.append(this.d);
        sb.append(", devOs=");
        sb.append(this.e);
        if (this.f != null) {
            sb.append(", model=");
            sb.append(this.f);
        }
        if (this.g != null) {
            sb.append(", brand=");
            sb.append(this.g);
        }
        StringBuilder replace = sb.replace(0, 2, "DevInfo{");
        replace.append('}');
        return replace.toString();
    }

    public static final class b extends com.heytap.nearx.a.a.e<j> {
        public b() {
            super(com.heytap.nearx.a.a.a.LENGTH_DELIMITED, j.class);
        }

        @Override // com.heytap.nearx.a.a.e
        public int a(j jVar) {
            int a2 = i.c.a(1, (int) jVar.d) + k.c.a(2, (int) jVar.e);
            String str = jVar.f;
            int a3 = a2 + (str != null ? com.heytap.nearx.a.a.e.p.a(3, (int) str) : 0);
            String str2 = jVar.g;
            return a3 + (str2 != null ? com.heytap.nearx.a.a.e.p.a(4, (int) str2) : 0) + jVar.a().size();
        }

        @Override // com.heytap.nearx.a.a.e
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public j a(com.heytap.nearx.a.a.f fVar) throws IOException {
            a aVar = new a();
            long a2 = fVar.a();
            while (true) {
                int b = fVar.b();
                if (b == -1) {
                    fVar.a(a2);
                    return aVar.b();
                }
                if (b == 1) {
                    aVar.a(i.c.a(fVar));
                } else if (b == 2) {
                    aVar.a(k.c.a(fVar));
                } else if (b == 3) {
                    aVar.a(com.heytap.nearx.a.a.e.p.a(fVar));
                } else if (b != 4) {
                    com.heytap.nearx.a.a.a c = fVar.c();
                    aVar.a(b, c, c.a().a(fVar));
                } else {
                    aVar.b(com.heytap.nearx.a.a.e.p.a(fVar));
                }
            }
        }

        @Override // com.heytap.nearx.a.a.e
        public void a(com.heytap.nearx.a.a.g gVar, j jVar) throws IOException {
            i.c.a(gVar, 1, jVar.d);
            k.c.a(gVar, 2, jVar.e);
            String str = jVar.f;
            if (str != null) {
                com.heytap.nearx.a.a.e.p.a(gVar, 3, str);
            }
            String str2 = jVar.g;
            if (str2 != null) {
                com.heytap.nearx.a.a.e.p.a(gVar, 4, str2);
            }
            gVar.a(jVar.a());
        }
    }
}
