package com.opos.mobad.b.a;

import com.heytap.nearx.a.a.b;
import java.io.IOException;
import java.util.List;
import okio.ByteString;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class t extends com.heytap.nearx.a.a.b<t, a> {
    public static final com.heytap.nearx.a.a.e<t> c = new b();
    private static final long serialVersionUID = 0;
    public final aa d;
    public final String e;
    public final String f;
    public final List<aa> g;
    public final List<aa> h;

    public static final class a extends b.a<t, a> {
        public aa c;
        public String d;
        public String e;
        public List<aa> f = com.heytap.nearx.a.a.a.b.a();
        public List<aa> g = com.heytap.nearx.a.a.a.b.a();

        public a a(aa aaVar) {
            this.c = aaVar;
            return this;
        }

        public a b(String str) {
            this.e = str;
            return this;
        }

        public a a(String str) {
            this.d = str;
            return this;
        }

        public t b() {
            return new t(this.c, this.d, this.e, this.f, this.g, super.a());
        }
    }

    public t(aa aaVar, String str, String str2, List<aa> list, List<aa> list2, ByteString byteString) {
        super(c, byteString);
        this.d = aaVar;
        this.e = str;
        this.f = str2;
        this.g = com.heytap.nearx.a.a.a.b.b("imgFileList", list);
        this.h = com.heytap.nearx.a.a.a.b.b("interactiveFileList", list2);
    }

    @Override // com.heytap.nearx.a.a.b
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.d != null) {
            sb.append(", iconFileList=");
            sb.append(this.d);
        }
        if (this.e != null) {
            sb.append(", title=");
            sb.append(this.e);
        }
        if (this.f != null) {
            sb.append(", desc=");
            sb.append(this.f);
        }
        if (!this.g.isEmpty()) {
            sb.append(", imgFileList=");
            sb.append(this.g);
        }
        if (!this.h.isEmpty()) {
            sb.append(", interactiveFileList=");
            sb.append(this.h);
        }
        StringBuilder replace = sb.replace(0, 2, "FloatLayerInfo{");
        replace.append('}');
        return replace.toString();
    }

    public static final class b extends com.heytap.nearx.a.a.e<t> {
        public b() {
            super(com.heytap.nearx.a.a.a.LENGTH_DELIMITED, t.class);
        }

        @Override // com.heytap.nearx.a.a.e
        public int a(t tVar) {
            aa aaVar = tVar.d;
            int a2 = aaVar != null ? aa.c.a(1, (int) aaVar) : 0;
            String str = tVar.e;
            int a3 = a2 + (str != null ? com.heytap.nearx.a.a.e.p.a(2, (int) str) : 0);
            String str2 = tVar.f;
            int a4 = a3 + (str2 != null ? com.heytap.nearx.a.a.e.p.a(3, (int) str2) : 0);
            com.heytap.nearx.a.a.e<aa> eVar = aa.c;
            return a4 + eVar.a().a(4, (int) tVar.g) + eVar.a().a(5, (int) tVar.h) + tVar.a().size();
        }

        @Override // com.heytap.nearx.a.a.e
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public t a(com.heytap.nearx.a.a.f fVar) throws IOException {
            List<aa> list;
            a aVar = new a();
            long a2 = fVar.a();
            while (true) {
                int b = fVar.b();
                if (b == -1) {
                    fVar.a(a2);
                    return aVar.b();
                }
                if (b == 1) {
                    aVar.a(aa.c.a(fVar));
                } else if (b == 2) {
                    aVar.a(com.heytap.nearx.a.a.e.p.a(fVar));
                } else if (b != 3) {
                    if (b == 4) {
                        list = aVar.f;
                    } else if (b != 5) {
                        com.heytap.nearx.a.a.a c = fVar.c();
                        aVar.a(b, c, c.a().a(fVar));
                    } else {
                        list = aVar.g;
                    }
                    list.add(aa.c.a(fVar));
                } else {
                    aVar.b(com.heytap.nearx.a.a.e.p.a(fVar));
                }
            }
        }

        @Override // com.heytap.nearx.a.a.e
        public void a(com.heytap.nearx.a.a.g gVar, t tVar) throws IOException {
            aa aaVar = tVar.d;
            if (aaVar != null) {
                aa.c.a(gVar, 1, aaVar);
            }
            String str = tVar.e;
            if (str != null) {
                com.heytap.nearx.a.a.e.p.a(gVar, 2, str);
            }
            String str2 = tVar.f;
            if (str2 != null) {
                com.heytap.nearx.a.a.e.p.a(gVar, 3, str2);
            }
            com.heytap.nearx.a.a.e<aa> eVar = aa.c;
            eVar.a().a(gVar, 4, tVar.g);
            eVar.a().a(gVar, 5, tVar.h);
            gVar.a(tVar.a());
        }
    }
}
