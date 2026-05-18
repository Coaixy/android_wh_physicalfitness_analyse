package com.opos.mobad.r.a;

import com.heytap.nearx.a.a.b;
import com.heytap.nearx.a.a.e;
import java.io.IOException;
import java.util.List;
import okio.ByteString;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class v extends com.heytap.nearx.a.a.b<v, a> {
    public static final com.heytap.nearx.a.a.e<v> c = new b();
    public static final Boolean d;
    public static final q e;
    public static final e f;
    public static final Long g;
    public static final Integer h;
    public static final Boolean i;
    public static final l j;
    public static final Boolean k;
    public static final Boolean l;
    public static final Integer m;
    public static final Integer n;
    public static final Boolean o;
    public static final Boolean p;
    private static final long serialVersionUID = 0;
    public final Boolean A;
    public final Integer B;
    public final Integer C;
    public final Boolean D;
    public final Boolean E;
    public final String q;
    public final List<h> r;
    public final Boolean s;
    public final q t;
    public final e u;
    public final Long v;
    public final Integer w;
    public final Boolean x;
    public final l y;
    public final Boolean z;

    public static final class a extends b.a<v, a> {
        public String c;
        public List<h> d = com.heytap.nearx.a.a.a.b.a();
        public Boolean e;
        public q f;
        public e g;
        public Long h;
        public Integer i;
        public Boolean j;
        public l k;
        public Boolean l;
        public Boolean m;
        public Integer n;
        public Integer o;
        public Boolean p;
        public Boolean q;

        public a a(e eVar) {
            this.g = eVar;
            return this;
        }

        public a b(Boolean bool) {
            this.j = bool;
            return this;
        }

        public a c(Boolean bool) {
            this.l = bool;
            return this;
        }

        public a d(Boolean bool) {
            this.m = bool;
            return this;
        }

        public a e(Boolean bool) {
            this.p = bool;
            return this;
        }

        public a f(Boolean bool) {
            this.q = bool;
            return this;
        }

        public a a(l lVar) {
            this.k = lVar;
            return this;
        }

        public a b(Integer num) {
            this.n = num;
            return this;
        }

        public a c(Integer num) {
            this.o = num;
            return this;
        }

        public a a(q qVar) {
            this.f = qVar;
            return this;
        }

        public v b() {
            String str = this.c;
            if (str == null || this.e == null || this.k == null) {
                throw com.heytap.nearx.a.a.a.b.a(str, "posId", this.e, "isConcurrentEnable", this.k, "distributionMode");
            }
            return new v(this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, super.a());
        }

        public a a(Boolean bool) {
            this.e = bool;
            return this;
        }

        public a a(Integer num) {
            this.i = num;
            return this;
        }

        public a a(Long l) {
            this.h = l;
            return this;
        }

        public a a(String str) {
            this.c = str;
            return this;
        }
    }

    static {
        Boolean bool = Boolean.FALSE;
        d = bool;
        e = q.HORIZONTAL;
        f = e.UNKNOWN;
        g = 3000L;
        h = 0;
        Boolean bool2 = Boolean.TRUE;
        i = bool2;
        j = l.UNKNOWN_MODE;
        k = bool;
        l = bool;
        m = 0;
        n = 0;
        o = bool;
        p = bool2;
    }

    public v(String str, List<h> list, Boolean bool, q qVar, e eVar, Long l2, Integer num, Boolean bool2, l lVar, Boolean bool3, Boolean bool4, Integer num2, Integer num3, Boolean bool5, Boolean bool6, ByteString byteString) {
        super(c, byteString);
        this.q = str;
        this.r = com.heytap.nearx.a.a.a.b.b("channelStrategy", list);
        this.s = bool;
        this.t = qVar;
        this.u = eVar;
        this.v = l2;
        this.w = num;
        this.x = bool2;
        this.y = lVar;
        this.z = bool3;
        this.A = bool4;
        this.B = num2;
        this.C = num3;
        this.D = bool5;
        this.E = bool6;
    }

    @Override // com.heytap.nearx.a.a.b
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", posId=");
        sb.append(this.q);
        if (!this.r.isEmpty()) {
            sb.append(", channelStrategy=");
            sb.append(this.r);
        }
        sb.append(", isConcurrentEnable=");
        sb.append(this.s);
        if (this.t != null) {
            sb.append(", orientation=");
            sb.append(this.t);
        }
        if (this.u != null) {
            sb.append(", baseChannel=");
            sb.append(this.u);
        }
        if (this.v != null) {
            sb.append(", unionTimeout=");
            sb.append(this.v);
        }
        if (this.w != null) {
            sb.append(", backgroundColor=");
            sb.append(this.w);
        }
        if (this.x != null) {
            sb.append(", isGameDrawerClose=");
            sb.append(this.x);
        }
        sb.append(", distributionMode=");
        sb.append(this.y);
        if (this.z != null) {
            sb.append(", isBiddingOutEnable=");
            sb.append(this.z);
        }
        if (this.A != null) {
            sb.append(", isUsedADS=");
            sb.append(this.A);
        }
        if (this.B != null) {
            sb.append(", posHeight=");
            sb.append(this.B);
        }
        if (this.C != null) {
            sb.append(", posWidth=");
            sb.append(this.C);
        }
        if (this.D != null) {
            sb.append(", isFullScreen=");
            sb.append(this.D);
        }
        if (this.E != null) {
            sb.append(", isCloseNative=");
            sb.append(this.E);
        }
        StringBuilder replace = sb.replace(0, 2, "StrategyInfo{");
        replace.append('}');
        return replace.toString();
    }

    public static final class b extends com.heytap.nearx.a.a.e<v> {
        public b() {
            super(com.heytap.nearx.a.a.a.LENGTH_DELIMITED, v.class);
        }

        @Override // com.heytap.nearx.a.a.e
        public int a(v vVar) {
            int a2 = com.heytap.nearx.a.a.e.p.a(1, (int) vVar.q) + h.c.a().a(2, (int) vVar.r);
            com.heytap.nearx.a.a.e<Boolean> eVar = com.heytap.nearx.a.a.e.c;
            int a3 = a2 + eVar.a(3, (int) vVar.s);
            q qVar = vVar.t;
            int a4 = a3 + (qVar != null ? q.c.a(4, (int) qVar) : 0);
            e eVar2 = vVar.u;
            int a5 = a4 + (eVar2 != null ? e.n.a(5, (int) eVar2) : 0);
            Long l = vVar.v;
            int a6 = a5 + (l != null ? com.heytap.nearx.a.a.e.i.a(6, (int) l) : 0);
            Integer num = vVar.w;
            int a7 = a6 + (num != null ? com.heytap.nearx.a.a.e.g.a(7, (int) num) : 0);
            Boolean bool = vVar.x;
            int a8 = a7 + (bool != null ? eVar.a(8, (int) bool) : 0) + l.e.a(9, (int) vVar.y);
            Boolean bool2 = vVar.z;
            int a9 = a8 + (bool2 != null ? eVar.a(10, (int) bool2) : 0);
            Boolean bool3 = vVar.A;
            int a10 = a9 + (bool3 != null ? eVar.a(11, (int) bool3) : 0);
            Integer num2 = vVar.B;
            int a11 = a10 + (num2 != null ? com.heytap.nearx.a.a.e.d.a(12, (int) num2) : 0);
            Integer num3 = vVar.C;
            int a12 = a11 + (num3 != null ? com.heytap.nearx.a.a.e.d.a(13, (int) num3) : 0);
            Boolean bool4 = vVar.D;
            int a13 = a12 + (bool4 != null ? eVar.a(14, (int) bool4) : 0);
            Boolean bool5 = vVar.E;
            return a13 + (bool5 != null ? eVar.a(15, (int) bool5) : 0) + vVar.a().size();
        }

        @Override // com.heytap.nearx.a.a.e
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public v a(com.heytap.nearx.a.a.f fVar) throws IOException {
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
                        aVar.d.add(h.c.a(fVar));
                        break;
                    case 3:
                        aVar.a(com.heytap.nearx.a.a.e.c.a(fVar));
                        break;
                    case 4:
                        aVar.a(q.c.a(fVar));
                        break;
                    case 5:
                        aVar.a(e.n.a(fVar));
                        break;
                    case 6:
                        aVar.a(com.heytap.nearx.a.a.e.i.a(fVar));
                        break;
                    case 7:
                        aVar.a(com.heytap.nearx.a.a.e.g.a(fVar));
                        break;
                    case 8:
                        aVar.b(com.heytap.nearx.a.a.e.c.a(fVar));
                        break;
                    case 9:
                        try {
                            aVar.a(l.e.a(fVar));
                            break;
                        } catch (e.a e) {
                            aVar.a(b, com.heytap.nearx.a.a.a.VARINT, Long.valueOf(e.f4925a));
                            break;
                        }
                    case 10:
                        aVar.c(com.heytap.nearx.a.a.e.c.a(fVar));
                        break;
                    case 11:
                        aVar.d(com.heytap.nearx.a.a.e.c.a(fVar));
                        break;
                    case 12:
                        aVar.b(com.heytap.nearx.a.a.e.d.a(fVar));
                        break;
                    case 13:
                        aVar.c(com.heytap.nearx.a.a.e.d.a(fVar));
                        break;
                    case 14:
                        aVar.e(com.heytap.nearx.a.a.e.c.a(fVar));
                        break;
                    case 15:
                        aVar.f(com.heytap.nearx.a.a.e.c.a(fVar));
                        break;
                    default:
                        com.heytap.nearx.a.a.a c = fVar.c();
                        aVar.a(b, c, c.a().a(fVar));
                        break;
                }
            }
        }

        @Override // com.heytap.nearx.a.a.e
        public void a(com.heytap.nearx.a.a.g gVar, v vVar) throws IOException {
            com.heytap.nearx.a.a.e.p.a(gVar, 1, vVar.q);
            h.c.a().a(gVar, 2, vVar.r);
            com.heytap.nearx.a.a.e<Boolean> eVar = com.heytap.nearx.a.a.e.c;
            eVar.a(gVar, 3, vVar.s);
            q qVar = vVar.t;
            if (qVar != null) {
                q.c.a(gVar, 4, qVar);
            }
            e eVar2 = vVar.u;
            if (eVar2 != null) {
                e.n.a(gVar, 5, eVar2);
            }
            Long l = vVar.v;
            if (l != null) {
                com.heytap.nearx.a.a.e.i.a(gVar, 6, l);
            }
            Integer num = vVar.w;
            if (num != null) {
                com.heytap.nearx.a.a.e.g.a(gVar, 7, num);
            }
            Boolean bool = vVar.x;
            if (bool != null) {
                eVar.a(gVar, 8, bool);
            }
            l.e.a(gVar, 9, vVar.y);
            Boolean bool2 = vVar.z;
            if (bool2 != null) {
                eVar.a(gVar, 10, bool2);
            }
            Boolean bool3 = vVar.A;
            if (bool3 != null) {
                eVar.a(gVar, 11, bool3);
            }
            Integer num2 = vVar.B;
            if (num2 != null) {
                com.heytap.nearx.a.a.e.d.a(gVar, 12, num2);
            }
            Integer num3 = vVar.C;
            if (num3 != null) {
                com.heytap.nearx.a.a.e.d.a(gVar, 13, num3);
            }
            Boolean bool4 = vVar.D;
            if (bool4 != null) {
                eVar.a(gVar, 14, bool4);
            }
            Boolean bool5 = vVar.E;
            if (bool5 != null) {
                eVar.a(gVar, 15, bool5);
            }
            gVar.a(vVar.a());
        }
    }
}
