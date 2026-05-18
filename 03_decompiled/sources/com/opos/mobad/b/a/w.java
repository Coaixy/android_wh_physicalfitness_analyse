package com.opos.mobad.b.a;

import com.heytap.nearx.a.a.b;
import java.io.IOException;
import okio.ByteString;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class w extends com.heytap.nearx.a.a.b<w, a> {
    public static final com.heytap.nearx.a.a.e<w> c = new b();
    public static final Boolean d = Boolean.FALSE;
    public static final Long e = 0L;
    public static final Long f = 0L;
    private static final long serialVersionUID = 0;
    public final Boolean g;
    public final String h;
    public final String i;
    public final Long j;
    public final Long k;

    public static final class a extends b.a<w, a> {
        public Boolean c;
        public String d;
        public String e;
        public Long f;
        public Long g;

        public a a(Boolean bool) {
            this.c = bool;
            return this;
        }

        public a b(Long l) {
            this.g = l;
            return this;
        }

        public a a(Long l) {
            this.f = l;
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

        public w b() {
            return new w(this.c, this.d, this.e, this.f, this.g, super.a());
        }
    }

    public w(Boolean bool, String str, String str2, Long l, Long l2, ByteString byteString) {
        super(c, byteString);
        this.g = bool;
        this.h = str;
        this.i = str2;
        this.j = l;
        this.k = l2;
    }

    @Override // com.heytap.nearx.a.a.b
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.g != null) {
            sb.append(", installed=");
            sb.append(this.g);
        }
        if (this.h != null) {
            sb.append(", version=");
            sb.append(this.h);
        }
        if (this.i != null) {
            sb.append(", sdkVersion=");
            sb.append(this.i);
        }
        if (this.j != null) {
            sb.append(", firstActiveTime=");
            sb.append(this.j);
        }
        if (this.k != null) {
            sb.append(", dayFirstActiveTime=");
            sb.append(this.k);
        }
        StringBuilder replace = sb.replace(0, 2, "InstantInfo{");
        replace.append('}');
        return replace.toString();
    }

    public static final class b extends com.heytap.nearx.a.a.e<w> {
        public b() {
            super(com.heytap.nearx.a.a.a.LENGTH_DELIMITED, w.class);
        }

        @Override // com.heytap.nearx.a.a.e
        public int a(w wVar) {
            Boolean bool = wVar.g;
            int a2 = bool != null ? com.heytap.nearx.a.a.e.c.a(1, (int) bool) : 0;
            String str = wVar.h;
            int a3 = a2 + (str != null ? com.heytap.nearx.a.a.e.p.a(2, (int) str) : 0);
            String str2 = wVar.i;
            int a4 = a3 + (str2 != null ? com.heytap.nearx.a.a.e.p.a(3, (int) str2) : 0);
            Long l = wVar.j;
            int a5 = a4 + (l != null ? com.heytap.nearx.a.a.e.i.a(4, (int) l) : 0);
            Long l2 = wVar.k;
            return a5 + (l2 != null ? com.heytap.nearx.a.a.e.i.a(5, (int) l2) : 0) + wVar.a().size();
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
                    aVar.a(com.heytap.nearx.a.a.e.c.a(fVar));
                } else if (b == 2) {
                    aVar.a(com.heytap.nearx.a.a.e.p.a(fVar));
                } else if (b == 3) {
                    aVar.b(com.heytap.nearx.a.a.e.p.a(fVar));
                } else if (b == 4) {
                    aVar.a(com.heytap.nearx.a.a.e.i.a(fVar));
                } else if (b != 5) {
                    com.heytap.nearx.a.a.a c = fVar.c();
                    aVar.a(b, c, c.a().a(fVar));
                } else {
                    aVar.b(com.heytap.nearx.a.a.e.i.a(fVar));
                }
            }
        }

        @Override // com.heytap.nearx.a.a.e
        public void a(com.heytap.nearx.a.a.g gVar, w wVar) throws IOException {
            Boolean bool = wVar.g;
            if (bool != null) {
                com.heytap.nearx.a.a.e.c.a(gVar, 1, bool);
            }
            String str = wVar.h;
            if (str != null) {
                com.heytap.nearx.a.a.e.p.a(gVar, 2, str);
            }
            String str2 = wVar.i;
            if (str2 != null) {
                com.heytap.nearx.a.a.e.p.a(gVar, 3, str2);
            }
            Long l = wVar.j;
            if (l != null) {
                com.heytap.nearx.a.a.e.i.a(gVar, 4, l);
            }
            Long l2 = wVar.k;
            if (l2 != null) {
                com.heytap.nearx.a.a.e.i.a(gVar, 5, l2);
            }
            gVar.a(wVar.a());
        }
    }
}
