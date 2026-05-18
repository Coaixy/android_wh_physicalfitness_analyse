package com.opos.mobad.b.a;

import com.heytap.nearx.a.a.b;
import com.heytap.nearx.a.a.e;
import java.io.IOException;
import okio.ByteString;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class ac extends com.heytap.nearx.a.a.b<ac, a> {
    public static final com.heytap.nearx.a.a.e<ac> c = new c();
    public static final b d = b.UNKNOWN;
    public static final ag e = ag.UNKNOWN;
    public static final Integer f = -1;
    private static final long serialVersionUID = 0;
    public final String g;
    public final b h;
    public final ad i;
    public final ag j;
    public final Integer k;

    public static final class a extends b.a<ac, a> {
        public String c;
        public b d;
        public ad e;
        public ag f;
        public Integer g;

        public a a(b bVar) {
            this.d = bVar;
            return this;
        }

        public ac b() {
            return new ac(this.c, this.d, this.e, this.f, this.g, super.a());
        }

        public a a(ad adVar) {
            this.e = adVar;
            return this;
        }

        public a a(ag agVar) {
            this.f = agVar;
            return this;
        }

        public a a(Integer num) {
            this.g = num;
            return this;
        }

        public a a(String str) {
            this.c = str;
            return this;
        }
    }

    public enum b implements com.heytap.nearx.a.a.i {
        UNKNOWN(0),
        BANNER(1),
        POP_WINDOW(2),
        SPLASH_SCREEN(4),
        RAW(8),
        REWARD_VIDEO(64);

        public static final com.heytap.nearx.a.a.e<b> g = com.heytap.nearx.a.a.e.a(b.class);
        private final int h;

        b(int i2) {
            this.h = i2;
        }

        public static b fromValue(int i2) {
            if (i2 == 0) {
                return UNKNOWN;
            }
            if (i2 == 1) {
                return BANNER;
            }
            if (i2 == 2) {
                return POP_WINDOW;
            }
            if (i2 == 4) {
                return SPLASH_SCREEN;
            }
            if (i2 == 8) {
                return RAW;
            }
            if (i2 != 64) {
                return null;
            }
            return REWARD_VIDEO;
        }

        @Override // com.heytap.nearx.a.a.i
        public int getValue() {
            return this.h;
        }
    }

    public ac(String str, b bVar, ad adVar, ag agVar, Integer num, ByteString byteString) {
        super(c, byteString);
        this.g = str;
        this.h = bVar;
        this.i = adVar;
        this.j = agVar;
        this.k = num;
    }

    @Override // com.heytap.nearx.a.a.b
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.g != null) {
            sb.append(", posId=");
            sb.append(this.g);
        }
        if (this.h != null) {
            sb.append(", posType=");
            sb.append(this.h);
        }
        if (this.i != null) {
            sb.append(", posSize=");
            sb.append(this.i);
        }
        if (this.j != null) {
            sb.append(", startMode=");
            sb.append(this.j);
        }
        if (this.k != null) {
            sb.append(", renderOri=");
            sb.append(this.k);
        }
        StringBuilder replace = sb.replace(0, 2, "PosInfo{");
        replace.append('}');
        return replace.toString();
    }

    public static final class c extends com.heytap.nearx.a.a.e<ac> {
        public c() {
            super(com.heytap.nearx.a.a.a.LENGTH_DELIMITED, ac.class);
        }

        @Override // com.heytap.nearx.a.a.e
        public int a(ac acVar) {
            String str = acVar.g;
            int a2 = str != null ? com.heytap.nearx.a.a.e.p.a(1, (int) str) : 0;
            b bVar = acVar.h;
            int a3 = a2 + (bVar != null ? b.g.a(2, (int) bVar) : 0);
            ad adVar = acVar.i;
            int a4 = a3 + (adVar != null ? ad.c.a(3, (int) adVar) : 0);
            ag agVar = acVar.j;
            int a5 = a4 + (agVar != null ? ag.d.a(4, (int) agVar) : 0);
            Integer num = acVar.k;
            return a5 + (num != null ? com.heytap.nearx.a.a.e.d.a(5, (int) num) : 0) + acVar.a().size();
        }

        @Override // com.heytap.nearx.a.a.e
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ac a(com.heytap.nearx.a.a.f fVar) throws IOException {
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
                } else if (b == 2) {
                    aVar.a(b.g.a(fVar));
                } else if (b == 3) {
                    aVar.a(ad.c.a(fVar));
                } else if (b == 4) {
                    try {
                        aVar.a(ag.d.a(fVar));
                    } catch (e.a e) {
                        aVar.a(b, com.heytap.nearx.a.a.a.VARINT, Long.valueOf(e.f4925a));
                    }
                } else if (b != 5) {
                    com.heytap.nearx.a.a.a c = fVar.c();
                    aVar.a(b, c, c.a().a(fVar));
                } else {
                    aVar.a(com.heytap.nearx.a.a.e.d.a(fVar));
                }
            }
        }

        @Override // com.heytap.nearx.a.a.e
        public void a(com.heytap.nearx.a.a.g gVar, ac acVar) throws IOException {
            String str = acVar.g;
            if (str != null) {
                com.heytap.nearx.a.a.e.p.a(gVar, 1, str);
            }
            b bVar = acVar.h;
            if (bVar != null) {
                b.g.a(gVar, 2, bVar);
            }
            ad adVar = acVar.i;
            if (adVar != null) {
                ad.c.a(gVar, 3, adVar);
            }
            ag agVar = acVar.j;
            if (agVar != null) {
                ag.d.a(gVar, 4, agVar);
            }
            Integer num = acVar.k;
            if (num != null) {
                com.heytap.nearx.a.a.e.d.a(gVar, 5, num);
            }
            gVar.a(acVar.a());
        }
    }
}
