package com.opos.mobad.r.a;

import com.heytap.nearx.a.a.b;
import java.io.IOException;
import okio.ByteString;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class m extends com.heytap.nearx.a.a.b<m, a> {
    public static final com.heytap.nearx.a.a.e<m> c = new b();
    public static final Integer d = 0;
    public static final Integer e = 0;
    private static final long serialVersionUID = 0;
    public final Integer f;
    public final Integer g;

    public static final class a extends b.a<m, a> {
        public Integer c;
        public Integer d;

        public a a(Integer num) {
            this.c = num;
            return this;
        }

        public a b(Integer num) {
            this.d = num;
            return this;
        }

        public m b() {
            return new m(this.c, this.d, super.a());
        }
    }

    public m(Integer num, Integer num2, ByteString byteString) {
        super(c, byteString);
        this.f = num;
        this.g = num2;
    }

    @Override // com.heytap.nearx.a.a.b
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.f != null) {
            sb.append(", landingPageLinkInterval=");
            sb.append(this.f);
        }
        if (this.g != null) {
            sb.append(", landingPageLinkCount=");
            sb.append(this.g);
        }
        StringBuilder replace = sb.replace(0, 2, "FrequencyControlConf{");
        replace.append('}');
        return replace.toString();
    }

    public static final class b extends com.heytap.nearx.a.a.e<m> {
        public b() {
            super(com.heytap.nearx.a.a.a.LENGTH_DELIMITED, m.class);
        }

        @Override // com.heytap.nearx.a.a.e
        public int a(m mVar) {
            Integer num = mVar.f;
            int a2 = num != null ? com.heytap.nearx.a.a.e.d.a(1, (int) num) : 0;
            Integer num2 = mVar.g;
            return a2 + (num2 != null ? com.heytap.nearx.a.a.e.d.a(2, (int) num2) : 0) + mVar.a().size();
        }

        @Override // com.heytap.nearx.a.a.e
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public m a(com.heytap.nearx.a.a.f fVar) throws IOException {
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
                } else if (b != 2) {
                    com.heytap.nearx.a.a.a c = fVar.c();
                    aVar.a(b, c, c.a().a(fVar));
                } else {
                    aVar.b(com.heytap.nearx.a.a.e.d.a(fVar));
                }
            }
        }

        @Override // com.heytap.nearx.a.a.e
        public void a(com.heytap.nearx.a.a.g gVar, m mVar) throws IOException {
            Integer num = mVar.f;
            if (num != null) {
                com.heytap.nearx.a.a.e.d.a(gVar, 1, num);
            }
            Integer num2 = mVar.g;
            if (num2 != null) {
                com.heytap.nearx.a.a.e.d.a(gVar, 2, num2);
            }
            gVar.a(mVar.a());
        }
    }
}
