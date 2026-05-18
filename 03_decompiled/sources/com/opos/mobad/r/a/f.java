package com.opos.mobad.r.a;

import com.heytap.nearx.a.a.b;
import java.io.IOException;
import okio.ByteString;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class f extends com.heytap.nearx.a.a.b<f, a> {
    public static final com.heytap.nearx.a.a.e<f> c = new b();
    public static final Integer d = 0;
    private static final long serialVersionUID = 0;
    public final Integer e;

    public static final class a extends b.a<f, a> {
        public Integer c;

        public a a(Integer num) {
            this.c = num;
            return this;
        }

        public f b() {
            Integer num = this.c;
            if (num != null) {
                return new f(this.c, super.a());
            }
            throw com.heytap.nearx.a.a.a.b.a(num, "cacheInternal");
        }
    }

    public f(Integer num, ByteString byteString) {
        super(c, byteString);
        this.e = num;
    }

    @Override // com.heytap.nearx.a.a.b
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", cacheInternal=");
        sb.append(this.e);
        StringBuilder replace = sb.replace(0, 2, "ChannelAdConfig{");
        replace.append('}');
        return replace.toString();
    }

    public static final class b extends com.heytap.nearx.a.a.e<f> {
        public b() {
            super(com.heytap.nearx.a.a.a.LENGTH_DELIMITED, f.class);
        }

        @Override // com.heytap.nearx.a.a.e
        public int a(f fVar) {
            return com.heytap.nearx.a.a.e.d.a(1, (int) fVar.e) + fVar.a().size();
        }

        @Override // com.heytap.nearx.a.a.e
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public f a(com.heytap.nearx.a.a.f fVar) throws IOException {
            a aVar = new a();
            long a2 = fVar.a();
            while (true) {
                int b = fVar.b();
                if (b == -1) {
                    fVar.a(a2);
                    return aVar.b();
                }
                if (b != 1) {
                    com.heytap.nearx.a.a.a c = fVar.c();
                    aVar.a(b, c, c.a().a(fVar));
                } else {
                    aVar.a(com.heytap.nearx.a.a.e.d.a(fVar));
                }
            }
        }

        @Override // com.heytap.nearx.a.a.e
        public void a(com.heytap.nearx.a.a.g gVar, f fVar) throws IOException {
            com.heytap.nearx.a.a.e.d.a(gVar, 1, fVar.e);
            gVar.a(fVar.a());
        }
    }
}
