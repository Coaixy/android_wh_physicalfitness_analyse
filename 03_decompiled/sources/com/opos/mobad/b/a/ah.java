package com.opos.mobad.b.a;

import com.heytap.nearx.a.a.b;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.tencent.connect.common.Constants;
import java.io.IOException;
import okio.ByteString;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class ah extends com.heytap.nearx.a.a.b<ah, a> {
    public static final com.heytap.nearx.a.a.e<ah> c = new b();
    public static final Integer d = 0;
    public static final Integer e = 0;
    private static final long serialVersionUID = 0;
    public final String f;
    public final String g;
    public final Integer h;
    public final Integer i;
    public final String j;
    public final String k;
    public final n l;
    public final z m;
    public final w n;
    public final al o;
    public final y p;
    public final String q;

    public static final class a extends b.a<ah, a> {
        public String c;
        public String d;
        public Integer e;
        public Integer f;
        public String g;
        public String h;
        public n i;
        public z j;
        public w k;
        public al l;
        public y m;
        public String n;

        public a a(al alVar) {
            this.l = alVar;
            return this;
        }

        public a b(Integer num) {
            this.f = num;
            return this;
        }

        public a c(String str) {
            this.g = str;
            return this;
        }

        public a d(String str) {
            this.h = str;
            return this;
        }

        public a e(String str) {
            this.n = str;
            return this;
        }

        public a a(n nVar) {
            this.i = nVar;
            return this;
        }

        public a b(String str) {
            this.d = str;
            return this;
        }

        public a a(w wVar) {
            this.k = wVar;
            return this;
        }

        public ah b() {
            String str = this.c;
            if (str == null || this.d == null || this.e == null || this.f == null || this.g == null) {
                throw com.heytap.nearx.a.a.a.b.a(str, "appId", this.d, CommonConstant.ReqAccessTokenParam.PACKAGE_NAME, this.e, Constants.PARAM_PLATFORM, this.f, "sdkVerCode", this.g, "posId");
            }
            return new ah(this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, super.a());
        }

        public a a(y yVar) {
            this.m = yVar;
            return this;
        }

        public a a(z zVar) {
            this.j = zVar;
            return this;
        }

        public a a(Integer num) {
            this.e = num;
            return this;
        }

        public a a(String str) {
            this.c = str;
            return this;
        }
    }

    public ah(String str, String str2, Integer num, Integer num2, String str3, String str4, n nVar, z zVar, w wVar, al alVar, y yVar, String str5, ByteString byteString) {
        super(c, byteString);
        this.f = str;
        this.g = str2;
        this.h = num;
        this.i = num2;
        this.j = str3;
        this.k = str4;
        this.l = nVar;
        this.m = zVar;
        this.n = wVar;
        this.o = alVar;
        this.p = yVar;
        this.q = str5;
    }

    @Override // com.heytap.nearx.a.a.b
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", appId=");
        sb.append(this.f);
        sb.append(", packageName=");
        sb.append(this.g);
        sb.append(", platform=");
        sb.append(this.h);
        sb.append(", sdkVerCode=");
        sb.append(this.i);
        sb.append(", posId=");
        sb.append(this.j);
        if (this.k != null) {
            sb.append(", platformPkgName=");
            sb.append(this.k);
        }
        if (this.l != null) {
            sb.append(", devInfo=");
            sb.append(this.l);
        }
        if (this.m != null) {
            sb.append(", marketInfo=");
            sb.append(this.m);
        }
        if (this.n != null) {
            sb.append(", instantInfo=");
            sb.append(this.n);
        }
        if (this.o != null) {
            sb.append(", xgameInfo=");
            sb.append(this.o);
        }
        if (this.p != null) {
            sb.append(", localInfo=");
            sb.append(this.p);
        }
        if (this.q != null) {
            sb.append(", enterSource=");
            sb.append(this.q);
        }
        StringBuilder replace = sb.replace(0, 2, "StateRequest{");
        replace.append('}');
        return replace.toString();
    }

    public static final class b extends com.heytap.nearx.a.a.e<ah> {
        public b() {
            super(com.heytap.nearx.a.a.a.LENGTH_DELIMITED, ah.class);
        }

        @Override // com.heytap.nearx.a.a.e
        public int a(ah ahVar) {
            com.heytap.nearx.a.a.e<String> eVar = com.heytap.nearx.a.a.e.p;
            int a2 = eVar.a(1, (int) ahVar.f) + eVar.a(2, (int) ahVar.g);
            com.heytap.nearx.a.a.e<Integer> eVar2 = com.heytap.nearx.a.a.e.d;
            int a3 = a2 + eVar2.a(3, (int) ahVar.h) + eVar2.a(4, (int) ahVar.i) + eVar.a(5, (int) ahVar.j);
            String str = ahVar.k;
            int a4 = a3 + (str != null ? eVar.a(6, (int) str) : 0);
            n nVar = ahVar.l;
            int a5 = a4 + (nVar != null ? n.c.a(7, (int) nVar) : 0);
            z zVar = ahVar.m;
            int a6 = a5 + (zVar != null ? z.c.a(8, (int) zVar) : 0);
            w wVar = ahVar.n;
            int a7 = a6 + (wVar != null ? w.c.a(9, (int) wVar) : 0);
            al alVar = ahVar.o;
            int a8 = a7 + (alVar != null ? al.c.a(10, (int) alVar) : 0);
            y yVar = ahVar.p;
            int a9 = a8 + (yVar != null ? y.c.a(11, (int) yVar) : 0);
            String str2 = ahVar.q;
            return a9 + (str2 != null ? eVar.a(12, (int) str2) : 0) + ahVar.a().size();
        }

        @Override // com.heytap.nearx.a.a.e
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ah a(com.heytap.nearx.a.a.f fVar) throws IOException {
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
                        aVar.a(com.heytap.nearx.a.a.e.d.a(fVar));
                        break;
                    case 4:
                        aVar.b(com.heytap.nearx.a.a.e.d.a(fVar));
                        break;
                    case 5:
                        aVar.c(com.heytap.nearx.a.a.e.p.a(fVar));
                        break;
                    case 6:
                        aVar.d(com.heytap.nearx.a.a.e.p.a(fVar));
                        break;
                    case 7:
                        aVar.a(n.c.a(fVar));
                        break;
                    case 8:
                        aVar.a(z.c.a(fVar));
                        break;
                    case 9:
                        aVar.a(w.c.a(fVar));
                        break;
                    case 10:
                        aVar.a(al.c.a(fVar));
                        break;
                    case 11:
                        aVar.a(y.c.a(fVar));
                        break;
                    case 12:
                        aVar.e(com.heytap.nearx.a.a.e.p.a(fVar));
                        break;
                    default:
                        com.heytap.nearx.a.a.a c = fVar.c();
                        aVar.a(b, c, c.a().a(fVar));
                        break;
                }
            }
        }

        @Override // com.heytap.nearx.a.a.e
        public void a(com.heytap.nearx.a.a.g gVar, ah ahVar) throws IOException {
            com.heytap.nearx.a.a.e<String> eVar = com.heytap.nearx.a.a.e.p;
            eVar.a(gVar, 1, ahVar.f);
            eVar.a(gVar, 2, ahVar.g);
            com.heytap.nearx.a.a.e<Integer> eVar2 = com.heytap.nearx.a.a.e.d;
            eVar2.a(gVar, 3, ahVar.h);
            eVar2.a(gVar, 4, ahVar.i);
            eVar.a(gVar, 5, ahVar.j);
            String str = ahVar.k;
            if (str != null) {
                eVar.a(gVar, 6, str);
            }
            n nVar = ahVar.l;
            if (nVar != null) {
                n.c.a(gVar, 7, nVar);
            }
            z zVar = ahVar.m;
            if (zVar != null) {
                z.c.a(gVar, 8, zVar);
            }
            w wVar = ahVar.n;
            if (wVar != null) {
                w.c.a(gVar, 9, wVar);
            }
            al alVar = ahVar.o;
            if (alVar != null) {
                al.c.a(gVar, 10, alVar);
            }
            y yVar = ahVar.p;
            if (yVar != null) {
                y.c.a(gVar, 11, yVar);
            }
            String str2 = ahVar.q;
            if (str2 != null) {
                eVar.a(gVar, 12, str2);
            }
            gVar.a(ahVar.a());
        }
    }
}
