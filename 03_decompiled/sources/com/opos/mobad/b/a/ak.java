package com.opos.mobad.b.a;

import com.heytap.nearx.a.a.b;
import java.io.IOException;
import okio.ByteString;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class ak extends com.heytap.nearx.a.a.b<ak, a> {
    public static final com.heytap.nearx.a.a.e<ak> c = new b();
    public static final Integer d = 0;
    public static final Integer e = 0;
    private static final long serialVersionUID = 0;
    public final Integer f;
    public final Integer g;

    public static final class a extends b.a<ak, a> {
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

        public ak b() {
            return new ak(this.c, this.d, super.a());
        }
    }

    public ak(Integer num, Integer num2) {
        this(num, num2, ByteString.EMPTY);
    }

    @Override // com.heytap.nearx.a.a.b
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.f != null) {
            sb.append(", wxOpenSdkVer=");
            sb.append(this.f);
        }
        if (this.g != null) {
            sb.append(", wxApiVer=");
            sb.append(this.g);
        }
        StringBuilder replace = sb.replace(0, 2, "WXInfo{");
        replace.append('}');
        return replace.toString();
    }

    public ak(Integer num, Integer num2, ByteString byteString) {
        super(c, byteString);
        this.f = num;
        this.g = num2;
    }

    public static final class b extends com.heytap.nearx.a.a.e<ak> {
        public b() {
            super(com.heytap.nearx.a.a.a.LENGTH_DELIMITED, ak.class);
        }

        @Override // com.heytap.nearx.a.a.e
        public int a(ak akVar) {
            Integer num = akVar.f;
            int a2 = num != null ? com.heytap.nearx.a.a.e.d.a(1, (int) num) : 0;
            Integer num2 = akVar.g;
            return a2 + (num2 != null ? com.heytap.nearx.a.a.e.d.a(2, (int) num2) : 0) + akVar.a().size();
        }

        @Override // com.heytap.nearx.a.a.e
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ak a(com.heytap.nearx.a.a.f fVar) throws IOException {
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
        public void a(com.heytap.nearx.a.a.g gVar, ak akVar) throws IOException {
            Integer num = akVar.f;
            if (num != null) {
                com.heytap.nearx.a.a.e.d.a(gVar, 1, num);
            }
            Integer num2 = akVar.g;
            if (num2 != null) {
                com.heytap.nearx.a.a.e.d.a(gVar, 2, num2);
            }
            gVar.a(akVar.a());
        }
    }
}
