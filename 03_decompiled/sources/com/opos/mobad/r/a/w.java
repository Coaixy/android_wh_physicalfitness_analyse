package com.opos.mobad.r.a;

import com.heytap.nearx.a.a.b;
import com.heytap.nearx.a.a.e;
import java.io.IOException;
import okio.ByteString;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class w extends com.heytap.nearx.a.a.b<w, a> {
    public static final com.heytap.nearx.a.a.e<w> c = new b();
    public static final z d = z.UNKNOWN_STATUS;
    private static final long serialVersionUID = 0;
    public final String e;
    public final z f;

    public static final class a extends b.a<w, a> {
        public String c;
        public z d;

        public a a(z zVar) {
            this.d = zVar;
            return this;
        }

        public w b() {
            String str = this.c;
            if (str != null) {
                return new w(this.c, this.d, super.a());
            }
            throw com.heytap.nearx.a.a.a.b.a(str, "token");
        }

        public a a(String str) {
            this.c = str;
            return this;
        }
    }

    public w(String str, z zVar, ByteString byteString) {
        super(c, byteString);
        this.e = str;
        this.f = zVar;
    }

    @Override // com.heytap.nearx.a.a.b
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", token=");
        sb.append(this.e);
        if (this.f != null) {
            sb.append(", vipStatus=");
            sb.append(this.f);
        }
        StringBuilder replace = sb.replace(0, 2, "UserAccountInfo{");
        replace.append('}');
        return replace.toString();
    }

    public static final class b extends com.heytap.nearx.a.a.e<w> {
        public b() {
            super(com.heytap.nearx.a.a.a.LENGTH_DELIMITED, w.class);
        }

        @Override // com.heytap.nearx.a.a.e
        public int a(w wVar) {
            int a2 = com.heytap.nearx.a.a.e.p.a(1, (int) wVar.e);
            z zVar = wVar.f;
            return a2 + (zVar != null ? z.d.a(2, (int) zVar) : 0) + wVar.a().size();
        }

        @Override // com.heytap.nearx.a.a.e
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public w a(com.heytap.nearx.a.a.f fVar) throws IOException {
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
                } else if (b != 2) {
                    com.heytap.nearx.a.a.a c = fVar.c();
                    aVar.a(b, c, c.a().a(fVar));
                } else {
                    try {
                        aVar.a(z.d.a(fVar));
                    } catch (e.a e) {
                        aVar.a(b, com.heytap.nearx.a.a.a.VARINT, Long.valueOf(e.f4925a));
                    }
                }
            }
        }

        @Override // com.heytap.nearx.a.a.e
        public void a(com.heytap.nearx.a.a.g gVar, w wVar) throws IOException {
            com.heytap.nearx.a.a.e.p.a(gVar, 1, wVar.e);
            z zVar = wVar.f;
            if (zVar != null) {
                z.d.a(gVar, 2, zVar);
            }
            gVar.a(wVar.a());
        }
    }
}
