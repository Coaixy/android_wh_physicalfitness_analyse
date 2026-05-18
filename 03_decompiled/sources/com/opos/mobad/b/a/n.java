package com.opos.mobad.b.a;

import com.heytap.nearx.a.a.b;
import java.io.IOException;
import okio.ByteString;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class n extends com.heytap.nearx.a.a.b<n, a> {
    public static final com.heytap.nearx.a.a.e<n> c = new b();
    public static final Boolean d = Boolean.FALSE;
    public static final Integer e = 0;
    public static final Integer f = 0;
    public static final Integer g = 0;
    private static final long serialVersionUID = 0;
    public final m h;
    public final o i;
    public final p j;
    public final q k;
    public final String l;
    public final String m;
    public final String n;
    public final String o;
    public final String p;
    public final Boolean q;
    public final Integer r;
    public final Integer s;
    public final Integer t;

    public static final class a extends b.a<n, a> {
        public m c;
        public o d;
        public p e;
        public q f;
        public String g;
        public String h;
        public String i;
        public String j;
        public String k;
        public Boolean l;
        public Integer m;
        public Integer n;
        public Integer o;

        public a a(m mVar) {
            this.c = mVar;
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

        public a d(String str) {
            this.j = str;
            return this;
        }

        public a e(String str) {
            this.k = str;
            return this;
        }

        public a a(o oVar) {
            this.d = oVar;
            return this;
        }

        public a b(String str) {
            this.h = str;
            return this;
        }

        public a c(String str) {
            this.i = str;
            return this;
        }

        public a a(p pVar) {
            this.e = pVar;
            return this;
        }

        public n b() {
            return new n(this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, super.a());
        }

        public a a(q qVar) {
            this.f = qVar;
            return this;
        }

        public a a(Boolean bool) {
            this.l = bool;
            return this;
        }

        public a a(Integer num) {
            this.m = num;
            return this;
        }

        public a a(String str) {
            this.g = str;
            return this;
        }
    }

    public n(m mVar, o oVar, p pVar, q qVar, String str, String str2, String str3, String str4, String str5, Boolean bool, Integer num, Integer num2, Integer num3, ByteString byteString) {
        super(c, byteString);
        this.h = mVar;
        this.i = oVar;
        this.j = pVar;
        this.k = qVar;
        this.l = str;
        this.m = str2;
        this.n = str3;
        this.o = str4;
        this.p = str5;
        this.q = bool;
        this.r = num;
        this.s = num2;
        this.t = num3;
    }

    public a c() {
        a aVar = new a();
        aVar.c = this.h;
        aVar.d = this.i;
        aVar.e = this.j;
        aVar.f = this.k;
        aVar.g = this.l;
        aVar.h = this.m;
        aVar.i = this.n;
        aVar.j = this.o;
        aVar.k = this.p;
        aVar.l = this.q;
        aVar.m = this.r;
        aVar.n = this.s;
        aVar.o = this.t;
        aVar.a(a());
        return aVar;
    }

    @Override // com.heytap.nearx.a.a.b
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.h != null) {
            sb.append(", devId=");
            sb.append(this.h);
        }
        if (this.i != null) {
            sb.append(", devOs=");
            sb.append(this.i);
        }
        if (this.j != null) {
            sb.append(", devScreen=");
            sb.append(this.j);
        }
        if (this.k != null) {
            sb.append(", devStatus=");
            sb.append(this.k);
        }
        if (this.l != null) {
            sb.append(", model=");
            sb.append(this.l);
        }
        if (this.m != null) {
            sb.append(", ua=");
            sb.append(this.m);
        }
        if (this.n != null) {
            sb.append(", brand=");
            sb.append(this.n);
        }
        if (this.o != null) {
            sb.append(", bootMark=");
            sb.append(this.o);
        }
        if (this.p != null) {
            sb.append(", updateMark=");
            sb.append(this.p);
        }
        if (this.q != null) {
            sb.append(", touristMode=");
            sb.append(this.q);
        }
        if (this.r != null) {
            sb.append(", minorsMode=");
            sb.append(this.r);
        }
        if (this.s != null) {
            sb.append(", minorsModeEnable=");
            sb.append(this.s);
        }
        if (this.t != null) {
            sb.append(", minorsModeAgeRange=");
            sb.append(this.t);
        }
        StringBuilder replace = sb.replace(0, 2, "DevInfo{");
        replace.append('}');
        return replace.toString();
    }

    public static final class b extends com.heytap.nearx.a.a.e<n> {
        public b() {
            super(com.heytap.nearx.a.a.a.LENGTH_DELIMITED, n.class);
        }

        @Override // com.heytap.nearx.a.a.e
        public int a(n nVar) {
            m mVar = nVar.h;
            int a2 = mVar != null ? m.c.a(1, (int) mVar) : 0;
            o oVar = nVar.i;
            int a3 = a2 + (oVar != null ? o.c.a(2, (int) oVar) : 0);
            p pVar = nVar.j;
            int a4 = a3 + (pVar != null ? p.c.a(3, (int) pVar) : 0);
            q qVar = nVar.k;
            int a5 = a4 + (qVar != null ? q.c.a(4, (int) qVar) : 0);
            String str = nVar.l;
            int a6 = a5 + (str != null ? com.heytap.nearx.a.a.e.p.a(5, (int) str) : 0);
            String str2 = nVar.m;
            int a7 = a6 + (str2 != null ? com.heytap.nearx.a.a.e.p.a(6, (int) str2) : 0);
            String str3 = nVar.n;
            int a8 = a7 + (str3 != null ? com.heytap.nearx.a.a.e.p.a(7, (int) str3) : 0);
            String str4 = nVar.o;
            int a9 = a8 + (str4 != null ? com.heytap.nearx.a.a.e.p.a(8, (int) str4) : 0);
            String str5 = nVar.p;
            int a10 = a9 + (str5 != null ? com.heytap.nearx.a.a.e.p.a(9, (int) str5) : 0);
            Boolean bool = nVar.q;
            int a11 = a10 + (bool != null ? com.heytap.nearx.a.a.e.c.a(10, (int) bool) : 0);
            Integer num = nVar.r;
            int a12 = a11 + (num != null ? com.heytap.nearx.a.a.e.d.a(11, (int) num) : 0);
            Integer num2 = nVar.s;
            int a13 = a12 + (num2 != null ? com.heytap.nearx.a.a.e.d.a(12, (int) num2) : 0);
            Integer num3 = nVar.t;
            return a13 + (num3 != null ? com.heytap.nearx.a.a.e.d.a(13, (int) num3) : 0) + nVar.a().size();
        }

        @Override // com.heytap.nearx.a.a.e
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public n a(com.heytap.nearx.a.a.f fVar) throws IOException {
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
                        aVar.a(m.c.a(fVar));
                        break;
                    case 2:
                        aVar.a(o.c.a(fVar));
                        break;
                    case 3:
                        aVar.a(p.c.a(fVar));
                        break;
                    case 4:
                        aVar.a(q.c.a(fVar));
                        break;
                    case 5:
                        aVar.a(com.heytap.nearx.a.a.e.p.a(fVar));
                        break;
                    case 6:
                        aVar.b(com.heytap.nearx.a.a.e.p.a(fVar));
                        break;
                    case 7:
                        aVar.c(com.heytap.nearx.a.a.e.p.a(fVar));
                        break;
                    case 8:
                        aVar.d(com.heytap.nearx.a.a.e.p.a(fVar));
                        break;
                    case 9:
                        aVar.e(com.heytap.nearx.a.a.e.p.a(fVar));
                        break;
                    case 10:
                        aVar.a(com.heytap.nearx.a.a.e.c.a(fVar));
                        break;
                    case 11:
                        aVar.a(com.heytap.nearx.a.a.e.d.a(fVar));
                        break;
                    case 12:
                        aVar.b(com.heytap.nearx.a.a.e.d.a(fVar));
                        break;
                    case 13:
                        aVar.c(com.heytap.nearx.a.a.e.d.a(fVar));
                        break;
                    default:
                        com.heytap.nearx.a.a.a c = fVar.c();
                        aVar.a(b, c, c.a().a(fVar));
                        break;
                }
            }
        }

        @Override // com.heytap.nearx.a.a.e
        public void a(com.heytap.nearx.a.a.g gVar, n nVar) throws IOException {
            m mVar = nVar.h;
            if (mVar != null) {
                m.c.a(gVar, 1, mVar);
            }
            o oVar = nVar.i;
            if (oVar != null) {
                o.c.a(gVar, 2, oVar);
            }
            p pVar = nVar.j;
            if (pVar != null) {
                p.c.a(gVar, 3, pVar);
            }
            q qVar = nVar.k;
            if (qVar != null) {
                q.c.a(gVar, 4, qVar);
            }
            String str = nVar.l;
            if (str != null) {
                com.heytap.nearx.a.a.e.p.a(gVar, 5, str);
            }
            String str2 = nVar.m;
            if (str2 != null) {
                com.heytap.nearx.a.a.e.p.a(gVar, 6, str2);
            }
            String str3 = nVar.n;
            if (str3 != null) {
                com.heytap.nearx.a.a.e.p.a(gVar, 7, str3);
            }
            String str4 = nVar.o;
            if (str4 != null) {
                com.heytap.nearx.a.a.e.p.a(gVar, 8, str4);
            }
            String str5 = nVar.p;
            if (str5 != null) {
                com.heytap.nearx.a.a.e.p.a(gVar, 9, str5);
            }
            Boolean bool = nVar.q;
            if (bool != null) {
                com.heytap.nearx.a.a.e.c.a(gVar, 10, bool);
            }
            Integer num = nVar.r;
            if (num != null) {
                com.heytap.nearx.a.a.e.d.a(gVar, 11, num);
            }
            Integer num2 = nVar.s;
            if (num2 != null) {
                com.heytap.nearx.a.a.e.d.a(gVar, 12, num2);
            }
            Integer num3 = nVar.t;
            if (num3 != null) {
                com.heytap.nearx.a.a.e.d.a(gVar, 13, num3);
            }
            gVar.a(nVar.a());
        }
    }
}
