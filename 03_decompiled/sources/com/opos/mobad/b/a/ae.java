package com.opos.mobad.b.a;

import com.heytap.nearx.a.a.b;
import java.io.IOException;
import okio.ByteString;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class ae extends com.heytap.nearx.a.a.b<ae, a> {
    public static final com.heytap.nearx.a.a.e<ae> c = new b();
    public static final Integer d = 0;
    public static final Integer e = 0;
    public static final Integer f = 0;
    private static final long serialVersionUID = 0;
    public final Integer g;
    public final String h;
    public final Integer i;
    public final Integer j;

    public static final class a extends b.a<ae, a> {
        public Integer c;
        public String d;
        public Integer e;
        public Integer f;

        public a a(Integer num) {
            this.c = num;
            return this;
        }

        public a b(Integer num) {
            this.e = num;
            return this;
        }

        public a c(Integer num) {
            this.f = num;
            return this;
        }

        public a a(String str) {
            this.d = str;
            return this;
        }

        public ae b() {
            return new ae(this.c, this.d, this.e, this.f, super.a());
        }
    }

    public ae(Integer num, String str, Integer num2, Integer num3, ByteString byteString) {
        super(c, byteString);
        this.g = num;
        this.h = str;
        this.i = num2;
        this.j = num3;
    }

    @Override // com.heytap.nearx.a.a.b
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.g != null) {
            sb.append(", verCode=");
            sb.append(this.g);
        }
        if (this.h != null) {
            sb.append(", verName=");
            sb.append(this.h);
        }
        if (this.i != null) {
            sb.append(", cVerCode=");
            sb.append(this.i);
        }
        if (this.j != null) {
            sb.append(", statSdkVc=");
            sb.append(this.j);
        }
        StringBuilder replace = sb.replace(0, 2, "SdkInfo{");
        replace.append('}');
        return replace.toString();
    }

    public static final class b extends com.heytap.nearx.a.a.e<ae> {
        public b() {
            super(com.heytap.nearx.a.a.a.LENGTH_DELIMITED, ae.class);
        }

        @Override // com.heytap.nearx.a.a.e
        public int a(ae aeVar) {
            Integer num = aeVar.g;
            int a2 = num != null ? com.heytap.nearx.a.a.e.d.a(1, (int) num) : 0;
            String str = aeVar.h;
            int a3 = a2 + (str != null ? com.heytap.nearx.a.a.e.p.a(2, (int) str) : 0);
            Integer num2 = aeVar.i;
            int a4 = a3 + (num2 != null ? com.heytap.nearx.a.a.e.d.a(3, (int) num2) : 0);
            Integer num3 = aeVar.j;
            return a4 + (num3 != null ? com.heytap.nearx.a.a.e.d.a(4, (int) num3) : 0) + aeVar.a().size();
        }

        @Override // com.heytap.nearx.a.a.e
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ae a(com.heytap.nearx.a.a.f fVar) throws IOException {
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
                    aVar.b(com.heytap.nearx.a.a.e.d.a(fVar));
                } else if (b != 4) {
                    com.heytap.nearx.a.a.a c = fVar.c();
                    aVar.a(b, c, c.a().a(fVar));
                } else {
                    aVar.c(com.heytap.nearx.a.a.e.d.a(fVar));
                }
            }
        }

        @Override // com.heytap.nearx.a.a.e
        public void a(com.heytap.nearx.a.a.g gVar, ae aeVar) throws IOException {
            Integer num = aeVar.g;
            if (num != null) {
                com.heytap.nearx.a.a.e.d.a(gVar, 1, num);
            }
            String str = aeVar.h;
            if (str != null) {
                com.heytap.nearx.a.a.e.p.a(gVar, 2, str);
            }
            Integer num2 = aeVar.i;
            if (num2 != null) {
                com.heytap.nearx.a.a.e.d.a(gVar, 3, num2);
            }
            Integer num3 = aeVar.j;
            if (num3 != null) {
                com.heytap.nearx.a.a.e.d.a(gVar, 4, num3);
            }
            gVar.a(aeVar.a());
        }
    }
}
