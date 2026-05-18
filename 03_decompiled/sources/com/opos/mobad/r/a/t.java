package com.opos.mobad.r.a;

import com.heytap.nearx.a.a.b;
import java.io.IOException;
import okio.ByteString;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class t extends com.heytap.nearx.a.a.b<t, a> {
    public static final com.heytap.nearx.a.a.e<t> c = new b();
    public static final Integer d = 0;
    public static final Long e = 0L;
    private static final long serialVersionUID = 0;
    public final Integer f;
    public final String g;
    public final u h;
    public final Long i;

    public static final class a extends b.a<t, a> {
        public Integer c;
        public String d;
        public u e;
        public Long f;

        public a a(u uVar) {
            this.e = uVar;
            return this;
        }

        public t b() {
            Integer num = this.c;
            if (num == null || this.f == null) {
                throw com.heytap.nearx.a.a.a.b.a(num, "code", this.f, "deadLineTime");
            }
            return new t(this.c, this.d, this.e, this.f, super.a());
        }

        public a a(Integer num) {
            this.c = num;
            return this;
        }

        public a a(Long l) {
            this.f = l;
            return this;
        }

        public a a(String str) {
            this.d = str;
            return this;
        }
    }

    public t(Integer num, String str, u uVar, Long l, ByteString byteString) {
        super(c, byteString);
        this.f = num;
        this.g = str;
        this.h = uVar;
        this.i = l;
    }

    @Override // com.heytap.nearx.a.a.b
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", code=");
        sb.append(this.f);
        if (this.g != null) {
            sb.append(", msg=");
            sb.append(this.g);
        }
        if (this.h != null) {
            sb.append(", responseInfo=");
            sb.append(this.h);
        }
        sb.append(", deadLineTime=");
        sb.append(this.i);
        StringBuilder replace = sb.replace(0, 2, "Response{");
        replace.append('}');
        return replace.toString();
    }

    public static final class b extends com.heytap.nearx.a.a.e<t> {
        public b() {
            super(com.heytap.nearx.a.a.a.LENGTH_DELIMITED, t.class);
        }

        @Override // com.heytap.nearx.a.a.e
        public int a(t tVar) {
            int a2 = com.heytap.nearx.a.a.e.d.a(1, (int) tVar.f);
            String str = tVar.g;
            int a3 = a2 + (str != null ? com.heytap.nearx.a.a.e.p.a(2, (int) str) : 0);
            u uVar = tVar.h;
            return a3 + (uVar != null ? u.c.a(3, (int) uVar) : 0) + com.heytap.nearx.a.a.e.i.a(4, (int) tVar.i) + tVar.a().size();
        }

        @Override // com.heytap.nearx.a.a.e
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public t a(com.heytap.nearx.a.a.f fVar) throws IOException {
            a aVar = new a();
            long a2 = fVar.a();
            while (true) {
                int b = fVar.b();
                if (b == -1) {
                    fVar.a(a2);
                    return aVar.b();
                }
                if (b == 1) {
                    aVar.a(com.heytap.nearx.a.a.e.d.a(fVar));
                } else if (b == 2) {
                    aVar.a(com.heytap.nearx.a.a.e.p.a(fVar));
                } else if (b == 3) {
                    aVar.a(u.c.a(fVar));
                } else if (b != 4) {
                    com.heytap.nearx.a.a.a c = fVar.c();
                    aVar.a(b, c, c.a().a(fVar));
                } else {
                    aVar.a(com.heytap.nearx.a.a.e.i.a(fVar));
                }
            }
        }

        @Override // com.heytap.nearx.a.a.e
        public void a(com.heytap.nearx.a.a.g gVar, t tVar) throws IOException {
            com.heytap.nearx.a.a.e.d.a(gVar, 1, tVar.f);
            String str = tVar.g;
            if (str != null) {
                com.heytap.nearx.a.a.e.p.a(gVar, 2, str);
            }
            u uVar = tVar.h;
            if (uVar != null) {
                u.c.a(gVar, 3, uVar);
            }
            com.heytap.nearx.a.a.e.i.a(gVar, 4, tVar.i);
            gVar.a(tVar.a());
        }
    }
}
