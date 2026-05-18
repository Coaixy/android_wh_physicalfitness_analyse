package com.opos.mobad.r.a;

import com.heytap.nearx.a.a.b;
import java.io.IOException;
import okio.ByteString;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class d extends com.heytap.nearx.a.a.b<d, a> {
    public static final com.heytap.nearx.a.a.e<d> c = new b();
    public static final Boolean d = Boolean.FALSE;
    private static final long serialVersionUID = 0;
    public final Boolean e;
    public final String f;

    public static final class a extends b.a<d, a> {
        public Boolean c;
        public String d;

        public a a(Boolean bool) {
            this.c = bool;
            return this;
        }

        public d b() {
            Boolean bool = this.c;
            if (bool != null) {
                return new d(this.c, this.d, super.a());
            }
            throw com.heytap.nearx.a.a.a.b.a(bool, "isRefreshBottomAd");
        }

        public a a(String str) {
            this.d = str;
            return this;
        }
    }

    public d(Boolean bool, String str, ByteString byteString) {
        super(c, byteString);
        this.e = bool;
        this.f = str;
    }

    @Override // com.heytap.nearx.a.a.b
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", isRefreshBottomAd=");
        sb.append(this.e);
        if (this.f != null) {
            sb.append(", bottomReqAdPosId=");
            sb.append(this.f);
        }
        StringBuilder replace = sb.replace(0, 2, "BottomAdConfig{");
        replace.append('}');
        return replace.toString();
    }

    public static final class b extends com.heytap.nearx.a.a.e<d> {
        public b() {
            super(com.heytap.nearx.a.a.a.LENGTH_DELIMITED, d.class);
        }

        @Override // com.heytap.nearx.a.a.e
        public int a(d dVar) {
            int a2 = com.heytap.nearx.a.a.e.c.a(1, (int) dVar.e);
            String str = dVar.f;
            return a2 + (str != null ? com.heytap.nearx.a.a.e.p.a(2, (int) str) : 0) + dVar.a().size();
        }

        @Override // com.heytap.nearx.a.a.e
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public d a(com.heytap.nearx.a.a.f fVar) throws IOException {
            a aVar = new a();
            long a2 = fVar.a();
            while (true) {
                int b = fVar.b();
                if (b == -1) {
                    fVar.a(a2);
                    return aVar.b();
                }
                if (b == 1) {
                    aVar.a(com.heytap.nearx.a.a.e.c.a(fVar));
                } else if (b != 2) {
                    com.heytap.nearx.a.a.a c = fVar.c();
                    aVar.a(b, c, c.a().a(fVar));
                } else {
                    aVar.a(com.heytap.nearx.a.a.e.p.a(fVar));
                }
            }
        }

        @Override // com.heytap.nearx.a.a.e
        public void a(com.heytap.nearx.a.a.g gVar, d dVar) throws IOException {
            com.heytap.nearx.a.a.e.c.a(gVar, 1, dVar.e);
            String str = dVar.f;
            if (str != null) {
                com.heytap.nearx.a.a.e.p.a(gVar, 2, str);
            }
            gVar.a(dVar.a());
        }
    }
}
