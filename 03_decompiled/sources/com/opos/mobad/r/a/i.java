package com.opos.mobad.r.a;

import com.heytap.nearx.a.a.b;
import java.io.IOException;
import okio.ByteString;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class i extends com.heytap.nearx.a.a.b<i, a> {
    public static final com.heytap.nearx.a.a.e<i> c = new b();
    public static final Boolean d;
    public static final Boolean e;
    public static final Integer f;
    private static final long serialVersionUID = 0;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final String l;
    public final Boolean m;
    public final Boolean n;
    public final String o;
    public final Integer p;

    public static final class a extends b.a<i, a> {
        public String c;
        public String d;
        public String e;
        public String f;
        public String g;
        public String h;
        public Boolean i;
        public Boolean j;
        public String k;
        public Integer l;

        public a a(Boolean bool) {
            this.i = bool;
            return this;
        }

        public a b(Boolean bool) {
            this.j = bool;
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
            this.k = str;
            return this;
        }

        public a a(Integer num) {
            this.l = num;
            return this;
        }

        public a b(String str) {
            this.d = str;
            return this;
        }

        public a a(String str) {
            this.c = str;
            return this;
        }

        public i b() {
            return new i(this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, super.a());
        }
    }

    static {
        Boolean bool = Boolean.TRUE;
        d = bool;
        e = bool;
        f = 0;
    }

    public i(String str, String str2, String str3, String str4, String str5, String str6, Boolean bool, Boolean bool2, String str7, Integer num, ByteString byteString) {
        super(c, byteString);
        this.g = str;
        this.h = str2;
        this.i = str3;
        this.j = str4;
        this.k = str5;
        this.l = str6;
        this.m = bool;
        this.n = bool2;
        this.o = str7;
        this.p = num;
    }

    @Override // com.heytap.nearx.a.a.b
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.g != null) {
            sb.append(", imei=");
            sb.append(this.g);
        }
        if (this.h != null) {
            sb.append(", anId=");
            sb.append(this.h);
        }
        if (this.i != null) {
            sb.append(", mac=");
            sb.append(this.i);
        }
        if (this.j != null) {
            sb.append(", ouId=");
            sb.append(this.j);
        }
        if (this.k != null) {
            sb.append(", duId=");
            sb.append(this.k);
        }
        if (this.l != null) {
            sb.append(", guId=");
            sb.append(this.l);
        }
        if (this.m != null) {
            sb.append(", ouIdOpenStatus=");
            sb.append(this.m);
        }
        if (this.n != null) {
            sb.append(", appOuidStatus=");
            sb.append(this.n);
        }
        if (this.o != null) {
            sb.append(", gaId=");
            sb.append(this.o);
        }
        if (this.p != null) {
            sb.append(", imeiType=");
            sb.append(this.p);
        }
        StringBuilder replace = sb.replace(0, 2, "DevId{");
        replace.append('}');
        return replace.toString();
    }

    public static final class b extends com.heytap.nearx.a.a.e<i> {
        public b() {
            super(com.heytap.nearx.a.a.a.LENGTH_DELIMITED, i.class);
        }

        @Override // com.heytap.nearx.a.a.e
        public int a(i iVar) {
            String str = iVar.g;
            int a2 = str != null ? com.heytap.nearx.a.a.e.p.a(1, (int) str) : 0;
            String str2 = iVar.h;
            int a3 = a2 + (str2 != null ? com.heytap.nearx.a.a.e.p.a(2, (int) str2) : 0);
            String str3 = iVar.i;
            int a4 = a3 + (str3 != null ? com.heytap.nearx.a.a.e.p.a(3, (int) str3) : 0);
            String str4 = iVar.j;
            int a5 = a4 + (str4 != null ? com.heytap.nearx.a.a.e.p.a(4, (int) str4) : 0);
            String str5 = iVar.k;
            int a6 = a5 + (str5 != null ? com.heytap.nearx.a.a.e.p.a(5, (int) str5) : 0);
            String str6 = iVar.l;
            int a7 = a6 + (str6 != null ? com.heytap.nearx.a.a.e.p.a(6, (int) str6) : 0);
            Boolean bool = iVar.m;
            int a8 = a7 + (bool != null ? com.heytap.nearx.a.a.e.c.a(7, (int) bool) : 0);
            Boolean bool2 = iVar.n;
            int a9 = a8 + (bool2 != null ? com.heytap.nearx.a.a.e.c.a(8, (int) bool2) : 0);
            String str7 = iVar.o;
            int a10 = a9 + (str7 != null ? com.heytap.nearx.a.a.e.p.a(9, (int) str7) : 0);
            Integer num = iVar.p;
            return a10 + (num != null ? com.heytap.nearx.a.a.e.d.a(10, (int) num) : 0) + iVar.a().size();
        }

        @Override // com.heytap.nearx.a.a.e
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public i a(com.heytap.nearx.a.a.f fVar) throws IOException {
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
                        aVar.a(com.heytap.nearx.a.a.e.c.a(fVar));
                        break;
                    case 8:
                        aVar.b(com.heytap.nearx.a.a.e.c.a(fVar));
                        break;
                    case 9:
                        aVar.g(com.heytap.nearx.a.a.e.p.a(fVar));
                        break;
                    case 10:
                        aVar.a(com.heytap.nearx.a.a.e.d.a(fVar));
                        break;
                    default:
                        com.heytap.nearx.a.a.a c = fVar.c();
                        aVar.a(b, c, c.a().a(fVar));
                        break;
                }
            }
        }

        @Override // com.heytap.nearx.a.a.e
        public void a(com.heytap.nearx.a.a.g gVar, i iVar) throws IOException {
            String str = iVar.g;
            if (str != null) {
                com.heytap.nearx.a.a.e.p.a(gVar, 1, str);
            }
            String str2 = iVar.h;
            if (str2 != null) {
                com.heytap.nearx.a.a.e.p.a(gVar, 2, str2);
            }
            String str3 = iVar.i;
            if (str3 != null) {
                com.heytap.nearx.a.a.e.p.a(gVar, 3, str3);
            }
            String str4 = iVar.j;
            if (str4 != null) {
                com.heytap.nearx.a.a.e.p.a(gVar, 4, str4);
            }
            String str5 = iVar.k;
            if (str5 != null) {
                com.heytap.nearx.a.a.e.p.a(gVar, 5, str5);
            }
            String str6 = iVar.l;
            if (str6 != null) {
                com.heytap.nearx.a.a.e.p.a(gVar, 6, str6);
            }
            Boolean bool = iVar.m;
            if (bool != null) {
                com.heytap.nearx.a.a.e.c.a(gVar, 7, bool);
            }
            Boolean bool2 = iVar.n;
            if (bool2 != null) {
                com.heytap.nearx.a.a.e.c.a(gVar, 8, bool2);
            }
            String str7 = iVar.o;
            if (str7 != null) {
                com.heytap.nearx.a.a.e.p.a(gVar, 9, str7);
            }
            Integer num = iVar.p;
            if (num != null) {
                com.heytap.nearx.a.a.e.d.a(gVar, 10, num);
            }
            gVar.a(iVar.a());
        }
    }
}
