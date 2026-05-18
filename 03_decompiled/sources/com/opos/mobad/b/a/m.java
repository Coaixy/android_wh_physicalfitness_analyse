package com.opos.mobad.b.a;

import com.heytap.nearx.a.a.b;
import java.io.IOException;
import okio.ByteString;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class m extends com.heytap.nearx.a.a.b<m, a> {
    public static final com.heytap.nearx.a.a.e<m> c = new b();
    public static final Integer d = 0;
    private static final long serialVersionUID = 0;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final String l;
    public final String m;
    public final String n;
    public final String o;
    public final Integer p;
    public final String q;

    public static final class a extends b.a<m, a> {
        public String c;
        public String d;
        public String e;
        public String f;
        public String g;
        public String h;
        public String i;
        public String j;
        public String k;
        public String l;
        public String m;
        public Integer n;
        public String o;

        public a a(Integer num) {
            this.n = num;
            return this;
        }

        public a b(String str) {
            this.d = str;
            return this;
        }

        public a c(String str) {
            this.e = str;
            return this;
        }

        public a d(String str) {
            this.f = str;
            return this;
        }

        public a e(String str) {
            this.g = str;
            return this;
        }

        public a f(String str) {
            this.h = str;
            return this;
        }

        public a g(String str) {
            this.i = str;
            return this;
        }

        public a h(String str) {
            this.j = str;
            return this;
        }

        public a i(String str) {
            this.k = str;
            return this;
        }

        public a j(String str) {
            this.l = str;
            return this;
        }

        public a k(String str) {
            this.m = str;
            return this;
        }

        public a l(String str) {
            this.o = str;
            return this;
        }

        public a a(String str) {
            this.c = str;
            return this;
        }

        public m b() {
            return new m(this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, super.a());
        }
    }

    public m(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, Integer num, String str12, ByteString byteString) {
        super(c, byteString);
        this.e = str;
        this.f = str2;
        this.g = str3;
        this.h = str4;
        this.i = str5;
        this.j = str6;
        this.k = str7;
        this.l = str8;
        this.m = str9;
        this.n = str10;
        this.o = str11;
        this.p = num;
        this.q = str12;
    }

    @Override // com.heytap.nearx.a.a.b
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.e != null) {
            sb.append(", imei=");
            sb.append(this.e);
        }
        if (this.f != null) {
            sb.append(", anId=");
            sb.append(this.f);
        }
        if (this.g != null) {
            sb.append(", mac=");
            sb.append(this.g);
        }
        if (this.h != null) {
            sb.append(", oaId=");
            sb.append(this.h);
        }
        if (this.i != null) {
            sb.append(", vaId=");
            sb.append(this.i);
        }
        if (this.j != null) {
            sb.append(", udId=");
            sb.append(this.j);
        }
        if (this.k != null) {
            sb.append(", ouId=");
            sb.append(this.k);
        }
        if (this.l != null) {
            sb.append(", duId=");
            sb.append(this.l);
        }
        if (this.m != null) {
            sb.append(", guId=");
            sb.append(this.m);
        }
        if (this.n != null) {
            sb.append(", mkDuId=");
            sb.append(this.n);
        }
        if (this.o != null) {
            sb.append(", serialId=");
            sb.append(this.o);
        }
        if (this.p != null) {
            sb.append(", imeiType=");
            sb.append(this.p);
        }
        if (this.q != null) {
            sb.append(", osId=");
            sb.append(this.q);
        }
        StringBuilder replace = sb.replace(0, 2, "DevId{");
        replace.append('}');
        return replace.toString();
    }

    public static final class b extends com.heytap.nearx.a.a.e<m> {
        public b() {
            super(com.heytap.nearx.a.a.a.LENGTH_DELIMITED, m.class);
        }

        @Override // com.heytap.nearx.a.a.e
        public int a(m mVar) {
            String str = mVar.e;
            int a2 = str != null ? com.heytap.nearx.a.a.e.p.a(1, (int) str) : 0;
            String str2 = mVar.f;
            int a3 = a2 + (str2 != null ? com.heytap.nearx.a.a.e.p.a(2, (int) str2) : 0);
            String str3 = mVar.g;
            int a4 = a3 + (str3 != null ? com.heytap.nearx.a.a.e.p.a(3, (int) str3) : 0);
            String str4 = mVar.h;
            int a5 = a4 + (str4 != null ? com.heytap.nearx.a.a.e.p.a(4, (int) str4) : 0);
            String str5 = mVar.i;
            int a6 = a5 + (str5 != null ? com.heytap.nearx.a.a.e.p.a(5, (int) str5) : 0);
            String str6 = mVar.j;
            int a7 = a6 + (str6 != null ? com.heytap.nearx.a.a.e.p.a(6, (int) str6) : 0);
            String str7 = mVar.k;
            int a8 = a7 + (str7 != null ? com.heytap.nearx.a.a.e.p.a(7, (int) str7) : 0);
            String str8 = mVar.l;
            int a9 = a8 + (str8 != null ? com.heytap.nearx.a.a.e.p.a(8, (int) str8) : 0);
            String str9 = mVar.m;
            int a10 = a9 + (str9 != null ? com.heytap.nearx.a.a.e.p.a(9, (int) str9) : 0);
            String str10 = mVar.n;
            int a11 = a10 + (str10 != null ? com.heytap.nearx.a.a.e.p.a(10, (int) str10) : 0);
            String str11 = mVar.o;
            int a12 = a11 + (str11 != null ? com.heytap.nearx.a.a.e.p.a(11, (int) str11) : 0);
            Integer num = mVar.p;
            int a13 = a12 + (num != null ? com.heytap.nearx.a.a.e.d.a(12, (int) num) : 0);
            String str12 = mVar.q;
            return a13 + (str12 != null ? com.heytap.nearx.a.a.e.p.a(13, (int) str12) : 0) + mVar.a().size();
        }

        @Override // com.heytap.nearx.a.a.e
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public m a(com.heytap.nearx.a.a.f fVar) throws IOException {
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
                        aVar.b(com.heytap.nearx.a.a.e.p.a(fVar));
                        break;
                    case 3:
                        aVar.c(com.heytap.nearx.a.a.e.p.a(fVar));
                        break;
                    case 4:
                        aVar.d(com.heytap.nearx.a.a.e.p.a(fVar));
                        break;
                    case 5:
                        aVar.e(com.heytap.nearx.a.a.e.p.a(fVar));
                        break;
                    case 6:
                        aVar.f(com.heytap.nearx.a.a.e.p.a(fVar));
                        break;
                    case 7:
                        aVar.g(com.heytap.nearx.a.a.e.p.a(fVar));
                        break;
                    case 8:
                        aVar.h(com.heytap.nearx.a.a.e.p.a(fVar));
                        break;
                    case 9:
                        aVar.i(com.heytap.nearx.a.a.e.p.a(fVar));
                        break;
                    case 10:
                        aVar.j(com.heytap.nearx.a.a.e.p.a(fVar));
                        break;
                    case 11:
                        aVar.k(com.heytap.nearx.a.a.e.p.a(fVar));
                        break;
                    case 12:
                        aVar.a(com.heytap.nearx.a.a.e.d.a(fVar));
                        break;
                    case 13:
                        aVar.l(com.heytap.nearx.a.a.e.p.a(fVar));
                        break;
                    default:
                        com.heytap.nearx.a.a.a c = fVar.c();
                        aVar.a(b, c, c.a().a(fVar));
                        break;
                }
            }
        }

        @Override // com.heytap.nearx.a.a.e
        public void a(com.heytap.nearx.a.a.g gVar, m mVar) throws IOException {
            String str = mVar.e;
            if (str != null) {
                com.heytap.nearx.a.a.e.p.a(gVar, 1, str);
            }
            String str2 = mVar.f;
            if (str2 != null) {
                com.heytap.nearx.a.a.e.p.a(gVar, 2, str2);
            }
            String str3 = mVar.g;
            if (str3 != null) {
                com.heytap.nearx.a.a.e.p.a(gVar, 3, str3);
            }
            String str4 = mVar.h;
            if (str4 != null) {
                com.heytap.nearx.a.a.e.p.a(gVar, 4, str4);
            }
            String str5 = mVar.i;
            if (str5 != null) {
                com.heytap.nearx.a.a.e.p.a(gVar, 5, str5);
            }
            String str6 = mVar.j;
            if (str6 != null) {
                com.heytap.nearx.a.a.e.p.a(gVar, 6, str6);
            }
            String str7 = mVar.k;
            if (str7 != null) {
                com.heytap.nearx.a.a.e.p.a(gVar, 7, str7);
            }
            String str8 = mVar.l;
            if (str8 != null) {
                com.heytap.nearx.a.a.e.p.a(gVar, 8, str8);
            }
            String str9 = mVar.m;
            if (str9 != null) {
                com.heytap.nearx.a.a.e.p.a(gVar, 9, str9);
            }
            String str10 = mVar.n;
            if (str10 != null) {
                com.heytap.nearx.a.a.e.p.a(gVar, 10, str10);
            }
            String str11 = mVar.o;
            if (str11 != null) {
                com.heytap.nearx.a.a.e.p.a(gVar, 11, str11);
            }
            Integer num = mVar.p;
            if (num != null) {
                com.heytap.nearx.a.a.e.d.a(gVar, 12, num);
            }
            String str12 = mVar.q;
            if (str12 != null) {
                com.heytap.nearx.a.a.e.p.a(gVar, 13, str12);
            }
            gVar.a(mVar.a());
        }
    }
}
