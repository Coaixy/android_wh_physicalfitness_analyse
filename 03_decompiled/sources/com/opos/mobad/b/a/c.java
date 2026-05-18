package com.opos.mobad.b.a;

import com.heytap.nearx.a.a.b;
import com.heytap.nearx.a.a.e;
import java.io.IOException;
import java.util.List;
import okio.ByteString;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class c extends com.heytap.nearx.a.a.b<c, a> {
    public static final com.heytap.nearx.a.a.e<c> c = new b();
    public static final Integer d = 1;
    public static final Boolean e;
    public static final EnumC0915c f;
    public static final af g;
    public static final Boolean h;
    public static final Long i;
    public static final Long j;
    public static final Boolean k;
    private static final long serialVersionUID = 0;
    public final String A;
    public final Long B;
    public final String C;
    public final String D;
    public final String E;
    public final String F;
    public final e G;
    public final List<String> H;
    public final Long I;
    public final ak J;
    public final String K;
    public final Boolean L;
    public final Integer l;
    public final h m;
    public final ae n;
    public final ac o;
    public final n p;
    public final String q;
    public final z r;
    public final w s;
    public final Boolean t;
    public final al u;
    public final EnumC0915c v;
    public final String w;
    public final af x;
    public final List<f> y;
    public final Boolean z;

    public static final class a extends b.a<c, a> {
        public ak A;
        public String B;
        public Boolean C;
        public Integer c;
        public h d;
        public ae e;
        public ac f;
        public n g;
        public String h;
        public z i;
        public w j;
        public Boolean k;
        public al l;
        public EnumC0915c m;
        public String n;
        public af o;
        public Boolean q;
        public String r;
        public Long s;
        public String t;
        public String u;
        public String v;
        public String w;
        public e x;
        public Long z;
        public List<f> p = com.heytap.nearx.a.a.a.b.a();
        public List<String> y = com.heytap.nearx.a.a.a.b.a();

        public a a(ac acVar) {
            this.f = acVar;
            return this;
        }

        public a b(Boolean bool) {
            this.q = bool;
            return this;
        }

        public a c(Boolean bool) {
            this.C = bool;
            return this;
        }

        public a d(String str) {
            this.t = str;
            return this;
        }

        public a e(String str) {
            this.u = str;
            return this;
        }

        public a f(String str) {
            this.v = str;
            return this;
        }

        public a g(String str) {
            this.w = str;
            return this;
        }

        public a h(String str) {
            this.B = str;
            return this;
        }

        public a a(ae aeVar) {
            this.e = aeVar;
            return this;
        }

        public a b(Long l) {
            this.z = l;
            return this;
        }

        public a c(String str) {
            this.r = str;
            return this;
        }

        public a a(af afVar) {
            this.o = afVar;
            return this;
        }

        public a b(String str) {
            this.n = str;
            return this;
        }

        public a a(ak akVar) {
            this.A = akVar;
            return this;
        }

        public a b(List<String> list) {
            com.heytap.nearx.a.a.a.b.a(list);
            this.y = list;
            return this;
        }

        public a a(al alVar) {
            this.l = alVar;
            return this;
        }

        public c b() {
            return new c(this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, super.a());
        }

        public a a(EnumC0915c enumC0915c) {
            this.m = enumC0915c;
            return this;
        }

        public a a(e eVar) {
            this.x = eVar;
            return this;
        }

        public a a(h hVar) {
            this.d = hVar;
            return this;
        }

        public a a(n nVar) {
            this.g = nVar;
            return this;
        }

        public a a(w wVar) {
            this.j = wVar;
            return this;
        }

        public a a(z zVar) {
            this.i = zVar;
            return this;
        }

        public a a(Boolean bool) {
            this.k = bool;
            return this;
        }

        public a a(Integer num) {
            this.c = num;
            return this;
        }

        public a a(Long l) {
            this.s = l;
            return this;
        }

        public a a(String str) {
            this.h = str;
            return this;
        }

        public a a(List<f> list) {
            com.heytap.nearx.a.a.a.b.a(list);
            this.p = list;
            return this;
        }
    }

    /* renamed from: com.opos.mobad.b.a.c$c, reason: collision with other inner class name */
    public enum EnumC0915c implements com.heytap.nearx.a.a.i {
        SDK(0),
        QG(1),
        ADS(2),
        SDK_SERVER(3);

        public static final com.heytap.nearx.a.a.e<EnumC0915c> e = com.heytap.nearx.a.a.e.a(EnumC0915c.class);
        private final int f;

        EnumC0915c(int i) {
            this.f = i;
        }

        public static EnumC0915c fromValue(int i) {
            if (i == 0) {
                return SDK;
            }
            if (i == 1) {
                return QG;
            }
            if (i == 2) {
                return ADS;
            }
            if (i != 3) {
                return null;
            }
            return SDK_SERVER;
        }

        @Override // com.heytap.nearx.a.a.i
        public int getValue() {
            return this.f;
        }
    }

    static {
        Boolean bool = Boolean.TRUE;
        e = bool;
        f = EnumC0915c.SDK;
        g = af.MODE_ONE;
        h = bool;
        i = 0L;
        j = 0L;
        k = Boolean.FALSE;
    }

    public c(Integer num, h hVar, ae aeVar, ac acVar, n nVar, String str, z zVar, w wVar, Boolean bool, al alVar, EnumC0915c enumC0915c, String str2, af afVar, List<f> list, Boolean bool2, String str3, Long l, String str4, String str5, String str6, String str7, e eVar, List<String> list2, Long l2, ak akVar, String str8, Boolean bool3, ByteString byteString) {
        super(c, byteString);
        this.l = num;
        this.m = hVar;
        this.n = aeVar;
        this.o = acVar;
        this.p = nVar;
        this.q = str;
        this.r = zVar;
        this.s = wVar;
        this.t = bool;
        this.u = alVar;
        this.v = enumC0915c;
        this.w = str2;
        this.x = afVar;
        this.y = com.heytap.nearx.a.a.a.b.b("apkSigner", list);
        this.z = bool2;
        this.A = str3;
        this.B = l;
        this.C = str4;
        this.D = str5;
        this.E = str6;
        this.F = str7;
        this.G = eVar;
        this.H = com.heytap.nearx.a.a.a.b.b("bidIds", list2);
        this.I = l2;
        this.J = akVar;
        this.K = str8;
        this.L = bool3;
    }

    @Override // com.heytap.nearx.a.a.b
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.l != null) {
            sb.append(", apiVer=");
            sb.append(this.l);
        }
        if (this.m != null) {
            sb.append(", appInfo=");
            sb.append(this.m);
        }
        if (this.n != null) {
            sb.append(", sdkInfo=");
            sb.append(this.n);
        }
        if (this.o != null) {
            sb.append(", posInfo=");
            sb.append(this.o);
        }
        if (this.p != null) {
            sb.append(", devInfo=");
            sb.append(this.p);
        }
        if (this.q != null) {
            sb.append(", ext=");
            sb.append(this.q);
        }
        if (this.r != null) {
            sb.append(", marketInfo=");
            sb.append(this.r);
        }
        if (this.s != null) {
            sb.append(", instantInfo=");
            sb.append(this.s);
        }
        if (this.t != null) {
            sb.append(", ouIdOpenStatus=");
            sb.append(this.t);
        }
        if (this.u != null) {
            sb.append(", xgameInfo=");
            sb.append(this.u);
        }
        if (this.v != null) {
            sb.append(", scenes=");
            sb.append(this.v);
        }
        if (this.w != null) {
            sb.append(", clReqId=");
            sb.append(this.w);
        }
        if (this.x != null) {
            sb.append(", selfType=");
            sb.append(this.x);
        }
        if (!this.y.isEmpty()) {
            sb.append(", apkSigner=");
            sb.append(this.y);
        }
        if (this.z != null) {
            sb.append(", appOuidStatus=");
            sb.append(this.z);
        }
        if (this.A != null) {
            sb.append(", platformPkgName=");
            sb.append(this.A);
        }
        if (this.B != null) {
            sb.append(", strategyVersionCode=");
            sb.append(this.B);
        }
        if (this.C != null) {
            sb.append(", classifyByAge=");
            sb.append(this.C);
        }
        if (this.D != null) {
            sb.append(", enterSource=");
            sb.append(this.D);
        }
        if (this.E != null) {
            sb.append(", keyWords=");
            sb.append(this.E);
        }
        if (this.F != null) {
            sb.append(", adTraceData=");
            sb.append(this.F);
        }
        if (this.G != null) {
            sb.append(", adsInfo=");
            sb.append(this.G);
        }
        if (!this.H.isEmpty()) {
            sb.append(", bidIds=");
            sb.append(this.H);
        }
        if (this.I != null) {
            sb.append(", switchFlags=");
            sb.append(this.I);
        }
        if (this.J != null) {
            sb.append(", wxInfo=");
            sb.append(this.J);
        }
        if (this.K != null) {
            sb.append(", adAbilities=");
            sb.append(this.K);
        }
        if (this.L != null) {
            sb.append(", isBottomReq=");
            sb.append(this.L);
        }
        StringBuilder replace = sb.replace(0, 2, "AdRequest{");
        replace.append('}');
        return replace.toString();
    }

    public static final class b extends com.heytap.nearx.a.a.e<c> {
        public b() {
            super(com.heytap.nearx.a.a.a.LENGTH_DELIMITED, c.class);
        }

        @Override // com.heytap.nearx.a.a.e
        public int a(c cVar) {
            Integer num = cVar.l;
            int a2 = num != null ? com.heytap.nearx.a.a.e.d.a(1, (int) num) : 0;
            h hVar = cVar.m;
            int a3 = a2 + (hVar != null ? h.c.a(2, (int) hVar) : 0);
            ae aeVar = cVar.n;
            int a4 = a3 + (aeVar != null ? ae.c.a(3, (int) aeVar) : 0);
            ac acVar = cVar.o;
            int a5 = a4 + (acVar != null ? ac.c.a(4, (int) acVar) : 0);
            n nVar = cVar.p;
            int a6 = a5 + (nVar != null ? n.c.a(5, (int) nVar) : 0);
            String str = cVar.q;
            int a7 = a6 + (str != null ? com.heytap.nearx.a.a.e.p.a(6, (int) str) : 0);
            z zVar = cVar.r;
            int a8 = a7 + (zVar != null ? z.c.a(7, (int) zVar) : 0);
            w wVar = cVar.s;
            int a9 = a8 + (wVar != null ? w.c.a(8, (int) wVar) : 0);
            Boolean bool = cVar.t;
            int a10 = a9 + (bool != null ? com.heytap.nearx.a.a.e.c.a(9, (int) bool) : 0);
            al alVar = cVar.u;
            int a11 = a10 + (alVar != null ? al.c.a(10, (int) alVar) : 0);
            EnumC0915c enumC0915c = cVar.v;
            int a12 = a11 + (enumC0915c != null ? EnumC0915c.e.a(11, (int) enumC0915c) : 0);
            String str2 = cVar.w;
            int a13 = a12 + (str2 != null ? com.heytap.nearx.a.a.e.p.a(12, (int) str2) : 0);
            af afVar = cVar.x;
            int a14 = a13 + (afVar != null ? af.c.a(13, (int) afVar) : 0) + f.c.a().a(14, (int) cVar.y);
            Boolean bool2 = cVar.z;
            int a15 = a14 + (bool2 != null ? com.heytap.nearx.a.a.e.c.a(15, (int) bool2) : 0);
            String str3 = cVar.A;
            int a16 = a15 + (str3 != null ? com.heytap.nearx.a.a.e.p.a(16, (int) str3) : 0);
            Long l = cVar.B;
            int a17 = a16 + (l != null ? com.heytap.nearx.a.a.e.i.a(17, (int) l) : 0);
            String str4 = cVar.C;
            int a18 = a17 + (str4 != null ? com.heytap.nearx.a.a.e.p.a(18, (int) str4) : 0);
            String str5 = cVar.D;
            int a19 = a18 + (str5 != null ? com.heytap.nearx.a.a.e.p.a(19, (int) str5) : 0);
            String str6 = cVar.E;
            int a20 = a19 + (str6 != null ? com.heytap.nearx.a.a.e.p.a(20, (int) str6) : 0);
            String str7 = cVar.F;
            int a21 = a20 + (str7 != null ? com.heytap.nearx.a.a.e.p.a(21, (int) str7) : 0);
            e eVar = cVar.G;
            int a22 = a21 + (eVar != null ? e.c.a(22, (int) eVar) : 0);
            com.heytap.nearx.a.a.e<String> eVar2 = com.heytap.nearx.a.a.e.p;
            int a23 = a22 + eVar2.a().a(23, (int) cVar.H);
            Long l2 = cVar.I;
            int a24 = a23 + (l2 != null ? com.heytap.nearx.a.a.e.i.a(24, (int) l2) : 0);
            ak akVar = cVar.J;
            int a25 = a24 + (akVar != null ? ak.c.a(25, (int) akVar) : 0);
            String str8 = cVar.K;
            int a26 = a25 + (str8 != null ? eVar2.a(26, (int) str8) : 0);
            Boolean bool3 = cVar.L;
            return a26 + (bool3 != null ? com.heytap.nearx.a.a.e.c.a(27, (int) bool3) : 0) + cVar.a().size();
        }

        @Override // com.heytap.nearx.a.a.e
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public c a(com.heytap.nearx.a.a.f fVar) throws IOException {
            List list;
            com.heytap.nearx.a.a.e eVar;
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
                        continue;
                    case 2:
                        aVar.a(h.c.a(fVar));
                        continue;
                    case 3:
                        aVar.a(ae.c.a(fVar));
                        continue;
                    case 4:
                        aVar.a(ac.c.a(fVar));
                        continue;
                    case 5:
                        aVar.a(n.c.a(fVar));
                        continue;
                    case 6:
                        aVar.a(com.heytap.nearx.a.a.e.p.a(fVar));
                        continue;
                    case 7:
                        aVar.a(z.c.a(fVar));
                        continue;
                    case 8:
                        aVar.a(w.c.a(fVar));
                        continue;
                    case 9:
                        aVar.a(com.heytap.nearx.a.a.e.c.a(fVar));
                        continue;
                    case 10:
                        aVar.a(al.c.a(fVar));
                        continue;
                    case 11:
                        aVar.a(EnumC0915c.e.a(fVar));
                        continue;
                    case 12:
                        aVar.b(com.heytap.nearx.a.a.e.p.a(fVar));
                        continue;
                    case 13:
                        try {
                            aVar.a(af.c.a(fVar));
                            continue;
                        } catch (e.a e) {
                            aVar.a(b, com.heytap.nearx.a.a.a.VARINT, Long.valueOf(e.f4925a));
                            break;
                        }
                    case 14:
                        list = aVar.p;
                        eVar = f.c;
                        break;
                    case 15:
                        aVar.b(com.heytap.nearx.a.a.e.c.a(fVar));
                        continue;
                    case 16:
                        aVar.c(com.heytap.nearx.a.a.e.p.a(fVar));
                        continue;
                    case 17:
                        aVar.a(com.heytap.nearx.a.a.e.i.a(fVar));
                        continue;
                    case 18:
                        aVar.d(com.heytap.nearx.a.a.e.p.a(fVar));
                        continue;
                    case 19:
                        aVar.e(com.heytap.nearx.a.a.e.p.a(fVar));
                        continue;
                    case 20:
                        aVar.f(com.heytap.nearx.a.a.e.p.a(fVar));
                        continue;
                    case 21:
                        aVar.g(com.heytap.nearx.a.a.e.p.a(fVar));
                        continue;
                    case 22:
                        aVar.a(e.c.a(fVar));
                        continue;
                    case 23:
                        list = aVar.y;
                        eVar = com.heytap.nearx.a.a.e.p;
                        break;
                    case 24:
                        aVar.b(com.heytap.nearx.a.a.e.i.a(fVar));
                        continue;
                    case 25:
                        aVar.a(ak.c.a(fVar));
                        continue;
                    case 26:
                        aVar.h(com.heytap.nearx.a.a.e.p.a(fVar));
                        continue;
                    case 27:
                        aVar.c(com.heytap.nearx.a.a.e.c.a(fVar));
                        continue;
                    default:
                        com.heytap.nearx.a.a.a c = fVar.c();
                        aVar.a(b, c, c.a().a(fVar));
                        continue;
                }
                list.add(eVar.a(fVar));
            }
        }

        @Override // com.heytap.nearx.a.a.e
        public void a(com.heytap.nearx.a.a.g gVar, c cVar) throws IOException {
            Integer num = cVar.l;
            if (num != null) {
                com.heytap.nearx.a.a.e.d.a(gVar, 1, num);
            }
            h hVar = cVar.m;
            if (hVar != null) {
                h.c.a(gVar, 2, hVar);
            }
            ae aeVar = cVar.n;
            if (aeVar != null) {
                ae.c.a(gVar, 3, aeVar);
            }
            ac acVar = cVar.o;
            if (acVar != null) {
                ac.c.a(gVar, 4, acVar);
            }
            n nVar = cVar.p;
            if (nVar != null) {
                n.c.a(gVar, 5, nVar);
            }
            String str = cVar.q;
            if (str != null) {
                com.heytap.nearx.a.a.e.p.a(gVar, 6, str);
            }
            z zVar = cVar.r;
            if (zVar != null) {
                z.c.a(gVar, 7, zVar);
            }
            w wVar = cVar.s;
            if (wVar != null) {
                w.c.a(gVar, 8, wVar);
            }
            Boolean bool = cVar.t;
            if (bool != null) {
                com.heytap.nearx.a.a.e.c.a(gVar, 9, bool);
            }
            al alVar = cVar.u;
            if (alVar != null) {
                al.c.a(gVar, 10, alVar);
            }
            EnumC0915c enumC0915c = cVar.v;
            if (enumC0915c != null) {
                EnumC0915c.e.a(gVar, 11, enumC0915c);
            }
            String str2 = cVar.w;
            if (str2 != null) {
                com.heytap.nearx.a.a.e.p.a(gVar, 12, str2);
            }
            af afVar = cVar.x;
            if (afVar != null) {
                af.c.a(gVar, 13, afVar);
            }
            f.c.a().a(gVar, 14, cVar.y);
            Boolean bool2 = cVar.z;
            if (bool2 != null) {
                com.heytap.nearx.a.a.e.c.a(gVar, 15, bool2);
            }
            String str3 = cVar.A;
            if (str3 != null) {
                com.heytap.nearx.a.a.e.p.a(gVar, 16, str3);
            }
            Long l = cVar.B;
            if (l != null) {
                com.heytap.nearx.a.a.e.i.a(gVar, 17, l);
            }
            String str4 = cVar.C;
            if (str4 != null) {
                com.heytap.nearx.a.a.e.p.a(gVar, 18, str4);
            }
            String str5 = cVar.D;
            if (str5 != null) {
                com.heytap.nearx.a.a.e.p.a(gVar, 19, str5);
            }
            String str6 = cVar.E;
            if (str6 != null) {
                com.heytap.nearx.a.a.e.p.a(gVar, 20, str6);
            }
            String str7 = cVar.F;
            if (str7 != null) {
                com.heytap.nearx.a.a.e.p.a(gVar, 21, str7);
            }
            e eVar = cVar.G;
            if (eVar != null) {
                e.c.a(gVar, 22, eVar);
            }
            com.heytap.nearx.a.a.e<String> eVar2 = com.heytap.nearx.a.a.e.p;
            eVar2.a().a(gVar, 23, cVar.H);
            Long l2 = cVar.I;
            if (l2 != null) {
                com.heytap.nearx.a.a.e.i.a(gVar, 24, l2);
            }
            ak akVar = cVar.J;
            if (akVar != null) {
                ak.c.a(gVar, 25, akVar);
            }
            String str8 = cVar.K;
            if (str8 != null) {
                eVar2.a(gVar, 26, str8);
            }
            Boolean bool3 = cVar.L;
            if (bool3 != null) {
                com.heytap.nearx.a.a.e.c.a(gVar, 27, bool3);
            }
            gVar.a(cVar.a());
        }
    }
}
