package com.opos.mobad.b.a;

import com.heytap.nearx.a.a.b;
import java.io.IOException;
import java.util.Map;
import okio.ByteString;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class h extends com.heytap.nearx.a.a.b<h, a> {
    public static final com.heytap.nearx.a.a.e<h> c = new b();
    private static final long serialVersionUID = 0;
    public final String d;
    public final String e;
    public final String f;
    public final Map<String, Integer> g;

    public static final class a extends b.a<h, a> {
        public String c;
        public String d;
        public String e;
        public Map<String, Integer> f = com.heytap.nearx.a.a.a.b.b();

        public a a(String str) {
            this.c = str;
            return this;
        }

        public a b(String str) {
            this.d = str;
            return this;
        }

        public a c(String str) {
            this.e = str;
            return this;
        }

        public a a(Map<String, Integer> map) {
            com.heytap.nearx.a.a.a.b.a(map);
            this.f = map;
            return this;
        }

        public h b() {
            return new h(this.c, this.d, this.e, this.f, super.a());
        }
    }

    public h(String str, String str2, String str3, Map<String, Integer> map, ByteString byteString) {
        super(c, byteString);
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = com.heytap.nearx.a.a.a.b.a("permissionMap", map);
    }

    @Override // com.heytap.nearx.a.a.b
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.d != null) {
            sb.append(", appId=");
            sb.append(this.d);
        }
        if (this.e != null) {
            sb.append(", pkgName=");
            sb.append(this.e);
        }
        if (this.f != null) {
            sb.append(", verName=");
            sb.append(this.f);
        }
        if (!this.g.isEmpty()) {
            sb.append(", permissionMap=");
            sb.append(this.g);
        }
        StringBuilder replace = sb.replace(0, 2, "AppInfo{");
        replace.append('}');
        return replace.toString();
    }

    public static final class b extends com.heytap.nearx.a.a.e<h> {
        private final com.heytap.nearx.a.a.e<Map<String, Integer>> r;

        public b() {
            super(com.heytap.nearx.a.a.a.LENGTH_DELIMITED, h.class);
            this.r = com.heytap.nearx.a.a.e.a(com.heytap.nearx.a.a.e.p, com.heytap.nearx.a.a.e.d);
        }

        @Override // com.heytap.nearx.a.a.e
        public int a(h hVar) {
            String str = hVar.d;
            int a2 = str != null ? com.heytap.nearx.a.a.e.p.a(1, (int) str) : 0;
            String str2 = hVar.e;
            int a3 = a2 + (str2 != null ? com.heytap.nearx.a.a.e.p.a(2, (int) str2) : 0);
            String str3 = hVar.f;
            return a3 + (str3 != null ? com.heytap.nearx.a.a.e.p.a(3, (int) str3) : 0) + this.r.a(4, (int) hVar.g) + hVar.a().size();
        }

        @Override // com.heytap.nearx.a.a.e
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public h a(com.heytap.nearx.a.a.f fVar) throws IOException {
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
                    aVar.b(com.heytap.nearx.a.a.e.p.a(fVar));
                } else if (b == 3) {
                    aVar.c(com.heytap.nearx.a.a.e.p.a(fVar));
                } else if (b != 4) {
                    com.heytap.nearx.a.a.a c = fVar.c();
                    aVar.a(b, c, c.a().a(fVar));
                } else {
                    aVar.f.putAll(this.r.a(fVar));
                }
            }
        }

        @Override // com.heytap.nearx.a.a.e
        public void a(com.heytap.nearx.a.a.g gVar, h hVar) throws IOException {
            String str = hVar.d;
            if (str != null) {
                com.heytap.nearx.a.a.e.p.a(gVar, 1, str);
            }
            String str2 = hVar.e;
            if (str2 != null) {
                com.heytap.nearx.a.a.e.p.a(gVar, 2, str2);
            }
            String str3 = hVar.f;
            if (str3 != null) {
                com.heytap.nearx.a.a.e.p.a(gVar, 3, str3);
            }
            this.r.a(gVar, 4, hVar.g);
            gVar.a(hVar.a());
        }
    }
}
