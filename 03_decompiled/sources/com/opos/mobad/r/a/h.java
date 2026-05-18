package com.opos.mobad.r.a;

import com.heytap.nearx.a.a.b;
import com.heytap.nearx.a.a.e;
import java.io.IOException;
import okio.ByteString;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class h extends com.heytap.nearx.a.a.b<h, a> {
    public static final com.heytap.nearx.a.a.e<h> c = new b();
    public static final Integer d = 0;
    public static final Long e = 0L;
    public static final e f = e.UNKNOWN;
    public static final Integer g = 0;
    public static final Integer h = 0;
    public static final Integer i = 0;
    public static final Float j = Float.valueOf(0.0f);
    public static final Long k = 0L;
    private static final long serialVersionUID = 0;
    public final String l;
    public final Integer m;
    public final Long n;
    public final e o;
    public final Integer p;
    public final Integer q;
    public final Integer r;
    public final Float s;
    public final Long t;

    public static final class a extends b.a<h, a> {
        public String c;
        public Integer d;
        public Long e;
        public e f;
        public Integer g;
        public Integer h;
        public Integer i;
        public Float j;
        public Long k;

        public a a(e eVar) {
            this.f = eVar;
            return this;
        }

        public a b(Integer num) {
            this.g = num;
            return this;
        }

        public a c(Integer num) {
            this.h = num;
            return this;
        }

        public a d(Integer num) {
            this.i = num;
            return this;
        }

        public a a(Float f) {
            this.j = f;
            return this;
        }

        public a b(Long l) {
            this.k = l;
            return this;
        }

        public a a(Integer num) {
            this.d = num;
            return this;
        }

        public h b() {
            String str = this.c;
            if (str == null || this.d == null || this.e == null || this.f == null) {
                throw com.heytap.nearx.a.a.a.b.a(str, "channelPosId", this.d, "percent", this.e, "timeout", this.f, "channel");
            }
            return new h(this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, super.a());
        }

        public a a(Long l) {
            this.e = l;
            return this;
        }

        public a a(String str) {
            this.c = str;
            return this;
        }
    }

    public h(String str, Integer num, Long l, e eVar, Integer num2, Integer num3, Integer num4, Float f2, Long l2, ByteString byteString) {
        super(c, byteString);
        this.l = str;
        this.m = num;
        this.n = l;
        this.o = eVar;
        this.p = num2;
        this.q = num3;
        this.r = num4;
        this.s = f2;
        this.t = l2;
    }

    @Override // com.heytap.nearx.a.a.b
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", channelPosId=");
        sb.append(this.l);
        sb.append(", percent=");
        sb.append(this.m);
        sb.append(", timeout=");
        sb.append(this.n);
        sb.append(", channel=");
        sb.append(this.o);
        if (this.p != null) {
            sb.append(", imgHeight=");
            sb.append(this.p);
        }
        if (this.q != null) {
            sb.append(", imgWidth=");
            sb.append(this.q);
        }
        if (this.r != null) {
            sb.append(", posEcpm=");
            sb.append(this.r);
        }
        if (this.s != null) {
            sb.append(", ecpmFactor=");
            sb.append(this.s);
        }
        if (this.t != null) {
            sb.append(", ecpmFilterThreshold=");
            sb.append(this.t);
        }
        StringBuilder replace = sb.replace(0, 2, "ChannelStrategy{");
        replace.append('}');
        return replace.toString();
    }

    public static final class b extends com.heytap.nearx.a.a.e<h> {
        public b() {
            super(com.heytap.nearx.a.a.a.LENGTH_DELIMITED, h.class);
        }

        @Override // com.heytap.nearx.a.a.e
        public int a(h hVar) {
            int a2 = com.heytap.nearx.a.a.e.p.a(1, (int) hVar.l);
            com.heytap.nearx.a.a.e<Integer> eVar = com.heytap.nearx.a.a.e.d;
            int a3 = a2 + eVar.a(2, (int) hVar.m);
            com.heytap.nearx.a.a.e<Long> eVar2 = com.heytap.nearx.a.a.e.i;
            int a4 = a3 + eVar2.a(3, (int) hVar.n) + e.n.a(4, (int) hVar.o);
            Integer num = hVar.p;
            int a5 = a4 + (num != null ? eVar.a(5, (int) num) : 0);
            Integer num2 = hVar.q;
            int a6 = a5 + (num2 != null ? eVar.a(6, (int) num2) : 0);
            Integer num3 = hVar.r;
            int a7 = a6 + (num3 != null ? eVar.a(7, (int) num3) : 0);
            Float f = hVar.s;
            int a8 = a7 + (f != null ? com.heytap.nearx.a.a.e.n.a(8, (int) f) : 0);
            Long l = hVar.t;
            return a8 + (l != null ? eVar2.a(9, (int) l) : 0) + hVar.a().size();
        }

        @Override // com.heytap.nearx.a.a.e
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public h a(com.heytap.nearx.a.a.f fVar) throws IOException {
            a aVar = new a();
            long a2 = fVar.a();
            while (true) {
                int b = fVar.b();
                if (b == -1) {
                    fVar.a(a2);
                    return aVar.b();
                }
                switch (b) {
                    case 1:
                        aVar.a(com.heytap.nearx.a.a.e.p.a(fVar));
                        break;
                    case 2:
                        aVar.a(com.heytap.nearx.a.a.e.d.a(fVar));
                        break;
                    case 3:
                        aVar.a(com.heytap.nearx.a.a.e.i.a(fVar));
                        break;
                    case 4:
                        try {
                            aVar.a(e.n.a(fVar));
                            break;
                        } catch (e.a e) {
                            aVar.a(b, com.heytap.nearx.a.a.a.VARINT, Long.valueOf(e.f4925a));
                            break;
                        }
                    case 5:
                        aVar.b(com.heytap.nearx.a.a.e.d.a(fVar));
                        break;
                    case 6:
                        aVar.c(com.heytap.nearx.a.a.e.d.a(fVar));
                        break;
                    case 7:
                        aVar.d(com.heytap.nearx.a.a.e.d.a(fVar));
                        break;
                    case 8:
                        aVar.a(com.heytap.nearx.a.a.e.n.a(fVar));
                        break;
                    case 9:
                        aVar.b(com.heytap.nearx.a.a.e.i.a(fVar));
                        break;
                    default:
                        com.heytap.nearx.a.a.a c = fVar.c();
                        aVar.a(b, c, c.a().a(fVar));
                        break;
                }
            }
        }

        @Override // com.heytap.nearx.a.a.e
        public void a(com.heytap.nearx.a.a.g gVar, h hVar) throws IOException {
            com.heytap.nearx.a.a.e.p.a(gVar, 1, hVar.l);
            com.heytap.nearx.a.a.e<Integer> eVar = com.heytap.nearx.a.a.e.d;
            eVar.a(gVar, 2, hVar.m);
            com.heytap.nearx.a.a.e<Long> eVar2 = com.heytap.nearx.a.a.e.i;
            eVar2.a(gVar, 3, hVar.n);
            e.n.a(gVar, 4, hVar.o);
            Integer num = hVar.p;
            if (num != null) {
                eVar.a(gVar, 5, num);
            }
            Integer num2 = hVar.q;
            if (num2 != null) {
                eVar.a(gVar, 6, num2);
            }
            Integer num3 = hVar.r;
            if (num3 != null) {
                eVar.a(gVar, 7, num3);
            }
            Float f = hVar.s;
            if (f != null) {
                com.heytap.nearx.a.a.e.n.a(gVar, 8, f);
            }
            Long l = hVar.t;
            if (l != null) {
                eVar2.a(gVar, 9, l);
            }
            gVar.a(hVar.a());
        }
    }
}
