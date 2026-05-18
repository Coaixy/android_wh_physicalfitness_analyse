package com.opos.mobad.b.a;

import com.heytap.nearx.a.a.b;
import java.io.IOException;
import okio.ByteString;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class al extends com.heytap.nearx.a.a.b<al, a> {
    public static final com.heytap.nearx.a.a.e<al> c = new b();
    public static final Boolean d = Boolean.FALSE;
    private static final long serialVersionUID = 0;
    public final Boolean e;
    public final String f;
    public final String g;

    public static final class a extends b.a<al, a> {
        public Boolean c;
        public String d;
        public String e;

        public a a(Boolean bool) {
            this.c = bool;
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

        public al b() {
            return new al(this.c, this.d, this.e, super.a());
        }
    }

    public al(Boolean bool, String str, String str2, ByteString byteString) {
        super(c, byteString);
        this.e = bool;
        this.f = str;
        this.g = str2;
    }

    @Override // com.heytap.nearx.a.a.b
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.e != null) {
            sb.append(", installed=");
            sb.append(this.e);
        }
        if (this.f != null) {
            sb.append(", version=");
            sb.append(this.f);
        }
        if (this.g != null) {
            sb.append(", sdkVersion=");
            sb.append(this.g);
        }
        StringBuilder replace = sb.replace(0, 2, "XgameInfo{");
        replace.append('}');
        return replace.toString();
    }

    public static final class b extends com.heytap.nearx.a.a.e<al> {
        public b() {
            super(com.heytap.nearx.a.a.a.LENGTH_DELIMITED, al.class);
        }

        @Override // com.heytap.nearx.a.a.e
        public int a(al alVar) {
            Boolean bool = alVar.e;
            int a2 = bool != null ? com.heytap.nearx.a.a.e.c.a(1, (int) bool) : 0;
            String str = alVar.f;
            int a3 = a2 + (str != null ? com.heytap.nearx.a.a.e.p.a(2, (int) str) : 0);
            String str2 = alVar.g;
            return a3 + (str2 != null ? com.heytap.nearx.a.a.e.p.a(3, (int) str2) : 0) + alVar.a().size();
        }

        @Override // com.heytap.nearx.a.a.e
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public al a(com.heytap.nearx.a.a.f fVar) throws IOException {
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
                } else if (b == 2) {
                    aVar.a(com.heytap.nearx.a.a.e.p.a(fVar));
                } else if (b != 3) {
                    com.heytap.nearx.a.a.a c = fVar.c();
                    aVar.a(b, c, c.a().a(fVar));
                } else {
                    aVar.b(com.heytap.nearx.a.a.e.p.a(fVar));
                }
            }
        }

        @Override // com.heytap.nearx.a.a.e
        public void a(com.heytap.nearx.a.a.g gVar, al alVar) throws IOException {
            Boolean bool = alVar.e;
            if (bool != null) {
                com.heytap.nearx.a.a.e.c.a(gVar, 1, bool);
            }
            String str = alVar.f;
            if (str != null) {
                com.heytap.nearx.a.a.e.p.a(gVar, 2, str);
            }
            String str2 = alVar.g;
            if (str2 != null) {
                com.heytap.nearx.a.a.e.p.a(gVar, 3, str2);
            }
            gVar.a(alVar.a());
        }
    }
}
