package com.opos.mobad.b.a;

import com.heytap.nearx.a.a.b;
import java.io.IOException;
import okio.ByteString;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class k extends com.heytap.nearx.a.a.b<k, a> {
    public static final com.heytap.nearx.a.a.e<k> c = new b();
    public static final Integer d = 0;
    public static final Boolean e;
    public static final Boolean f;
    public static final Boolean g;
    public static final Boolean h;
    public static final Boolean i;
    public static final Boolean j;
    public static final Boolean k;
    public static final Boolean l;
    public static final Boolean m;
    public static final Boolean n;
    public static final Boolean o;
    public static final Boolean p;
    private static final long serialVersionUID = 0;
    public final Boolean A;
    public final Boolean B;
    public final Boolean C;
    public final Boolean D;
    public final Integer q;
    public final String r;
    public final Boolean s;
    public final Boolean t;
    public final Boolean u;
    public final Boolean v;
    public final Boolean w;
    public final Boolean x;
    public final Boolean y;
    public final Boolean z;

    public static final class a extends b.a<k, a> {
        public Integer c;
        public String d;
        public Boolean e;
        public Boolean f;
        public Boolean g;
        public Boolean h;
        public Boolean i;
        public Boolean j;
        public Boolean k;
        public Boolean l;
        public Boolean m;
        public Boolean n;
        public Boolean o;
        public Boolean p;

        public a a(Boolean bool) {
            this.e = bool;
            return this;
        }

        public a b(Boolean bool) {
            this.f = bool;
            return this;
        }

        public a c(Boolean bool) {
            this.g = bool;
            return this;
        }

        public a d(Boolean bool) {
            this.h = bool;
            return this;
        }

        public a e(Boolean bool) {
            this.i = bool;
            return this;
        }

        public a f(Boolean bool) {
            this.j = bool;
            return this;
        }

        public a g(Boolean bool) {
            this.k = bool;
            return this;
        }

        public a h(Boolean bool) {
            this.l = bool;
            return this;
        }

        public a i(Boolean bool) {
            this.m = bool;
            return this;
        }

        public a j(Boolean bool) {
            this.n = bool;
            return this;
        }

        public a k(Boolean bool) {
            this.o = bool;
            return this;
        }

        public a l(Boolean bool) {
            this.p = bool;
            return this;
        }

        public a a(Integer num) {
            this.c = num;
            return this;
        }

        public k b() {
            Integer num = this.c;
            if (num != null) {
                return new k(this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, super.a());
            }
            throw com.heytap.nearx.a.a.a.b.a(num, "code");
        }

        public a a(String str) {
            this.d = str;
            return this;
        }
    }

    static {
        Boolean bool = Boolean.FALSE;
        e = bool;
        f = bool;
        g = bool;
        h = bool;
        i = bool;
        j = bool;
        k = bool;
        l = bool;
        m = bool;
        n = bool;
        o = bool;
        p = bool;
    }

    public k(Integer num, String str, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, Boolean bool7, Boolean bool8, Boolean bool9, Boolean bool10, Boolean bool11, Boolean bool12, ByteString byteString) {
        super(c, byteString);
        this.q = num;
        this.r = str;
        this.s = bool;
        this.t = bool2;
        this.u = bool3;
        this.v = bool4;
        this.w = bool5;
        this.x = bool6;
        this.y = bool7;
        this.z = bool8;
        this.A = bool9;
        this.B = bool10;
        this.C = bool11;
        this.D = bool12;
    }

    @Override // com.heytap.nearx.a.a.b
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", code=");
        sb.append(this.q);
        if (this.r != null) {
            sb.append(", msg=");
            sb.append(this.r);
        }
        if (this.s != null) {
            sb.append(", ttAdAllowed=");
            sb.append(this.s);
        }
        if (this.t != null) {
            sb.append(", gdtAdAllowed=");
            sb.append(this.t);
        }
        if (this.u != null) {
            sb.append(", cacheAdAllowed=");
            sb.append(this.u);
        }
        if (this.v != null) {
            sb.append(", ggAdAllowed=");
            sb.append(this.v);
        }
        if (this.w != null) {
            sb.append(", fbAdAllowed=");
            sb.append(this.w);
        }
        if (this.x != null) {
            sb.append(", quicEnable=");
            sb.append(this.x);
        }
        if (this.y != null) {
            sb.append(", jdAdAllowed=");
            sb.append(this.y);
        }
        if (this.z != null) {
            sb.append(", mtgAdAllowed=");
            sb.append(this.z);
        }
        if (this.A != null) {
            sb.append(", adsAllowed=");
            sb.append(this.A);
        }
        if (this.B != null) {
            sb.append(", pangleAdAllowed=");
            sb.append(this.B);
        }
        if (this.C != null) {
            sb.append(", ksAdAllowed=");
            sb.append(this.C);
        }
        if (this.D != null) {
            sb.append(", toponAllowed=");
            sb.append(this.D);
        }
        StringBuilder replace = sb.replace(0, 2, "ControlResponse{");
        replace.append('}');
        return replace.toString();
    }

    public static final class b extends com.heytap.nearx.a.a.e<k> {
        public b() {
            super(com.heytap.nearx.a.a.a.LENGTH_DELIMITED, k.class);
        }

        @Override // com.heytap.nearx.a.a.e
        public int a(k kVar) {
            int a2 = com.heytap.nearx.a.a.e.d.a(1, (int) kVar.q);
            String str = kVar.r;
            int a3 = a2 + (str != null ? com.heytap.nearx.a.a.e.p.a(2, (int) str) : 0);
            Boolean bool = kVar.s;
            int a4 = a3 + (bool != null ? com.heytap.nearx.a.a.e.c.a(3, (int) bool) : 0);
            Boolean bool2 = kVar.t;
            int a5 = a4 + (bool2 != null ? com.heytap.nearx.a.a.e.c.a(4, (int) bool2) : 0);
            Boolean bool3 = kVar.u;
            int a6 = a5 + (bool3 != null ? com.heytap.nearx.a.a.e.c.a(5, (int) bool3) : 0);
            Boolean bool4 = kVar.v;
            int a7 = a6 + (bool4 != null ? com.heytap.nearx.a.a.e.c.a(6, (int) bool4) : 0);
            Boolean bool5 = kVar.w;
            int a8 = a7 + (bool5 != null ? com.heytap.nearx.a.a.e.c.a(7, (int) bool5) : 0);
            Boolean bool6 = kVar.x;
            int a9 = a8 + (bool6 != null ? com.heytap.nearx.a.a.e.c.a(8, (int) bool6) : 0);
            Boolean bool7 = kVar.y;
            int a10 = a9 + (bool7 != null ? com.heytap.nearx.a.a.e.c.a(9, (int) bool7) : 0);
            Boolean bool8 = kVar.z;
            int a11 = a10 + (bool8 != null ? com.heytap.nearx.a.a.e.c.a(10, (int) bool8) : 0);
            Boolean bool9 = kVar.A;
            int a12 = a11 + (bool9 != null ? com.heytap.nearx.a.a.e.c.a(11, (int) bool9) : 0);
            Boolean bool10 = kVar.B;
            int a13 = a12 + (bool10 != null ? com.heytap.nearx.a.a.e.c.a(12, (int) bool10) : 0);
            Boolean bool11 = kVar.C;
            int a14 = a13 + (bool11 != null ? com.heytap.nearx.a.a.e.c.a(13, (int) bool11) : 0);
            Boolean bool12 = kVar.D;
            return a14 + (bool12 != null ? com.heytap.nearx.a.a.e.c.a(14, (int) bool12) : 0) + kVar.a().size();
        }

        @Override // com.heytap.nearx.a.a.e
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public k a(com.heytap.nearx.a.a.f fVar) throws IOException {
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
                        aVar.a(com.heytap.nearx.a.a.e.d.a(fVar));
                        break;
                    case 2:
                        aVar.a(com.heytap.nearx.a.a.e.p.a(fVar));
                        break;
                    case 3:
                        aVar.a(com.heytap.nearx.a.a.e.c.a(fVar));
                        break;
                    case 4:
                        aVar.b(com.heytap.nearx.a.a.e.c.a(fVar));
                        break;
                    case 5:
                        aVar.c(com.heytap.nearx.a.a.e.c.a(fVar));
                        break;
                    case 6:
                        aVar.d(com.heytap.nearx.a.a.e.c.a(fVar));
                        break;
                    case 7:
                        aVar.e(com.heytap.nearx.a.a.e.c.a(fVar));
                        break;
                    case 8:
                        aVar.f(com.heytap.nearx.a.a.e.c.a(fVar));
                        break;
                    case 9:
                        aVar.g(com.heytap.nearx.a.a.e.c.a(fVar));
                        break;
                    case 10:
                        aVar.h(com.heytap.nearx.a.a.e.c.a(fVar));
                        break;
                    case 11:
                        aVar.i(com.heytap.nearx.a.a.e.c.a(fVar));
                        break;
                    case 12:
                        aVar.j(com.heytap.nearx.a.a.e.c.a(fVar));
                        break;
                    case 13:
                        aVar.k(com.heytap.nearx.a.a.e.c.a(fVar));
                        break;
                    case 14:
                        aVar.l(com.heytap.nearx.a.a.e.c.a(fVar));
                        break;
                    default:
                        com.heytap.nearx.a.a.a c = fVar.c();
                        aVar.a(b, c, c.a().a(fVar));
                        break;
                }
            }
        }

        @Override // com.heytap.nearx.a.a.e
        public void a(com.heytap.nearx.a.a.g gVar, k kVar) throws IOException {
            com.heytap.nearx.a.a.e.d.a(gVar, 1, kVar.q);
            String str = kVar.r;
            if (str != null) {
                com.heytap.nearx.a.a.e.p.a(gVar, 2, str);
            }
            Boolean bool = kVar.s;
            if (bool != null) {
                com.heytap.nearx.a.a.e.c.a(gVar, 3, bool);
            }
            Boolean bool2 = kVar.t;
            if (bool2 != null) {
                com.heytap.nearx.a.a.e.c.a(gVar, 4, bool2);
            }
            Boolean bool3 = kVar.u;
            if (bool3 != null) {
                com.heytap.nearx.a.a.e.c.a(gVar, 5, bool3);
            }
            Boolean bool4 = kVar.v;
            if (bool4 != null) {
                com.heytap.nearx.a.a.e.c.a(gVar, 6, bool4);
            }
            Boolean bool5 = kVar.w;
            if (bool5 != null) {
                com.heytap.nearx.a.a.e.c.a(gVar, 7, bool5);
            }
            Boolean bool6 = kVar.x;
            if (bool6 != null) {
                com.heytap.nearx.a.a.e.c.a(gVar, 8, bool6);
            }
            Boolean bool7 = kVar.y;
            if (bool7 != null) {
                com.heytap.nearx.a.a.e.c.a(gVar, 9, bool7);
            }
            Boolean bool8 = kVar.z;
            if (bool8 != null) {
                com.heytap.nearx.a.a.e.c.a(gVar, 10, bool8);
            }
            Boolean bool9 = kVar.A;
            if (bool9 != null) {
                com.heytap.nearx.a.a.e.c.a(gVar, 11, bool9);
            }
            Boolean bool10 = kVar.B;
            if (bool10 != null) {
                com.heytap.nearx.a.a.e.c.a(gVar, 12, bool10);
            }
            Boolean bool11 = kVar.C;
            if (bool11 != null) {
                com.heytap.nearx.a.a.e.c.a(gVar, 13, bool11);
            }
            Boolean bool12 = kVar.D;
            if (bool12 != null) {
                com.heytap.nearx.a.a.e.c.a(gVar, 14, bool12);
            }
            gVar.a(kVar.a());
        }
    }
}
