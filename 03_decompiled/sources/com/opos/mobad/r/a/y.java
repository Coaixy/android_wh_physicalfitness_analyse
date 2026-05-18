package com.opos.mobad.r.a;

import com.heytap.nearx.a.a.b;
import com.heytap.nearx.a.a.e;
import java.io.IOException;
import okio.ByteString;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class y extends com.heytap.nearx.a.a.b<y, a> {
    public static final com.heytap.nearx.a.a.e<y> c = new b();
    public static final Integer d = 0;
    public static final z e = z.UNKNOWN_STATUS;
    public static final Boolean f = Boolean.FALSE;
    private static final long serialVersionUID = 0;
    public final Integer g;
    public final z h;
    public final Boolean i;

    public static final class a extends b.a<y, a> {
        public Integer c;
        public z d;
        public Boolean e;

        public a a(z zVar) {
            this.d = zVar;
            return this;
        }

        public y b() {
            Integer num = this.c;
            if (num == null || this.d == null || this.e == null) {
                throw com.heytap.nearx.a.a.a.b.a(num, "code", this.d, "vipStatus", this.e, "rightValid");
            }
            return new y(this.c, this.d, this.e, super.a());
        }

        public a a(Boolean bool) {
            this.e = bool;
            return this;
        }

        public a a(Integer num) {
            this.c = num;
            return this;
        }
    }

    public y(Integer num, z zVar, Boolean bool, ByteString byteString) {
        super(c, byteString);
        this.g = num;
        this.h = zVar;
        this.i = bool;
    }

    @Override // com.heytap.nearx.a.a.b
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", code=");
        sb.append(this.g);
        sb.append(", vipStatus=");
        sb.append(this.h);
        sb.append(", rightValid=");
        sb.append(this.i);
        StringBuilder replace = sb.replace(0, 2, "VipInfoResponse{");
        replace.append('}');
        return replace.toString();
    }

    public static final class b extends com.heytap.nearx.a.a.e<y> {
        public b() {
            super(com.heytap.nearx.a.a.a.LENGTH_DELIMITED, y.class);
        }

        @Override // com.heytap.nearx.a.a.e
        public int a(y yVar) {
            return com.heytap.nearx.a.a.e.d.a(1, (int) yVar.g) + z.d.a(2, (int) yVar.h) + com.heytap.nearx.a.a.e.c.a(3, (int) yVar.i) + yVar.a().size();
        }

        @Override // com.heytap.nearx.a.a.e
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public y a(com.heytap.nearx.a.a.f fVar) throws IOException {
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
                    try {
                        aVar.a(z.d.a(fVar));
                    } catch (e.a e) {
                        aVar.a(b, com.heytap.nearx.a.a.a.VARINT, Long.valueOf(e.f4925a));
                    }
                } else if (b != 3) {
                    com.heytap.nearx.a.a.a c = fVar.c();
                    aVar.a(b, c, c.a().a(fVar));
                } else {
                    aVar.a(com.heytap.nearx.a.a.e.c.a(fVar));
                }
            }
        }

        @Override // com.heytap.nearx.a.a.e
        public void a(com.heytap.nearx.a.a.g gVar, y yVar) throws IOException {
            com.heytap.nearx.a.a.e.d.a(gVar, 1, yVar.g);
            z.d.a(gVar, 2, yVar.h);
            com.heytap.nearx.a.a.e.c.a(gVar, 3, yVar.i);
            gVar.a(yVar.a());
        }
    }
}
