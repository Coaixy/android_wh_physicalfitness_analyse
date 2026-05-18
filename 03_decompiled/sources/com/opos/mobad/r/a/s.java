package com.opos.mobad.r.a;

import com.heytap.nearx.a.a.b;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.tencent.connect.common.Constants;
import java.io.IOException;
import okio.ByteString;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class s extends com.heytap.nearx.a.a.b<s, a> {
    public static final com.heytap.nearx.a.a.e<s> c = new b();
    public static final Integer d = 0;
    public static final Integer e = 0;
    public static final Long f = 0L;
    public static final Long g = 0L;
    public static final Long h = 0L;
    private static final long serialVersionUID = 0;
    public final String i;
    public final String j;
    public final Integer k;
    public final Integer l;
    public final Long m;
    public final String n;
    public final j o;
    public final p p;
    public final n q;
    public final aa r;
    public final o s;
    public final Long t;
    public final w u;
    public final com.opos.mobad.r.a.b v;
    public final Long w;

    public static final class a extends b.a<s, a> {
        public String c;
        public String d;
        public Integer e;
        public Integer f;
        public Long g;
        public String h;
        public j i;
        public p j;
        public n k;
        public aa l;
        public o m;
        public Long n;
        public w o;
        public com.opos.mobad.r.a.b p;
        public Long q;

        public a a(aa aaVar) {
            this.l = aaVar;
            return this;
        }

        public a b(Integer num) {
            this.f = num;
            return this;
        }

        public a c(Long l) {
            this.q = l;
            return this;
        }

        public a a(com.opos.mobad.r.a.b bVar) {
            this.p = bVar;
            return this;
        }

        public a b(Long l) {
            this.n = l;
            return this;
        }

        public a c(String str) {
            this.h = str;
            return this;
        }

        public a a(j jVar) {
            this.i = jVar;
            return this;
        }

        public a b(String str) {
            this.d = str;
            return this;
        }

        public a a(n nVar) {
            this.k = nVar;
            return this;
        }

        public s b() {
            String str = this.c;
            if (str == null || this.d == null || this.e == null || this.f == null) {
                throw com.heytap.nearx.a.a.a.b.a(str, "appId", this.d, CommonConstant.ReqAccessTokenParam.PACKAGE_NAME, this.e, Constants.PARAM_PLATFORM, this.f, "sdkVerCode");
            }
            return new s(this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, super.a());
        }

        public a a(o oVar) {
            this.m = oVar;
            return this;
        }

        public a a(p pVar) {
            this.j = pVar;
            return this;
        }

        public a a(w wVar) {
            this.o = wVar;
            return this;
        }

        public a a(Integer num) {
            this.e = num;
            return this;
        }

        public a a(Long l) {
            this.g = l;
            return this;
        }

        public a a(String str) {
            this.c = str;
            return this;
        }
    }

    public s(String str, String str2, Integer num, Integer num2, Long l, String str3, j jVar, p pVar, n nVar, aa aaVar, o oVar, Long l2, w wVar, com.opos.mobad.r.a.b bVar, Long l3, ByteString byteString) {
        super(c, byteString);
        this.i = str;
        this.j = str2;
        this.k = num;
        this.l = num2;
        this.m = l;
        this.n = str3;
        this.o = jVar;
        this.p = pVar;
        this.q = nVar;
        this.r = aaVar;
        this.s = oVar;
        this.t = l2;
        this.u = wVar;
        this.v = bVar;
        this.w = l3;
    }

    @Override // com.heytap.nearx.a.a.b
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", appId=");
        sb.append(this.i);
        sb.append(", packageName=");
        sb.append(this.j);
        sb.append(", platform=");
        sb.append(this.k);
        sb.append(", sdkVerCode=");
        sb.append(this.l);
        if (this.m != null) {
            sb.append(", firstActiveTime=");
            sb.append(this.m);
        }
        if (this.n != null) {
            sb.append(", platformPkgName=");
            sb.append(this.n);
        }
        if (this.o != null) {
            sb.append(", devInfo=");
            sb.append(this.o);
        }
        if (this.p != null) {
            sb.append(", marketInfo=");
            sb.append(this.p);
        }
        if (this.q != null) {
            sb.append(", instantInfo=");
            sb.append(this.q);
        }
        if (this.r != null) {
            sb.append(", xgameInfo=");
            sb.append(this.r);
        }
        if (this.s != null) {
            sb.append(", localInfo=");
            sb.append(this.s);
        }
        if (this.t != null) {
            sb.append(", curStrategyVersionCode=");
            sb.append(this.t);
        }
        if (this.u != null) {
            sb.append(", userAccountInfo=");
            sb.append(this.u);
        }
        if (this.v != null) {
            sb.append(", adsInfo=");
            sb.append(this.v);
        }
        if (this.w != null) {
            sb.append(", bottomAdCacheTime=");
            sb.append(this.w);
        }
        StringBuilder replace = sb.replace(0, 2, "Request{");
        replace.append('}');
        return replace.toString();
    }

    public static final class b extends com.heytap.nearx.a.a.e<s> {
        public b() {
            super(com.heytap.nearx.a.a.a.LENGTH_DELIMITED, s.class);
        }

        @Override // com.heytap.nearx.a.a.e
        public int a(s sVar) {
            com.heytap.nearx.a.a.e<String> eVar = com.heytap.nearx.a.a.e.p;
            int a2 = eVar.a(1, (int) sVar.i) + eVar.a(2, (int) sVar.j);
            com.heytap.nearx.a.a.e<Integer> eVar2 = com.heytap.nearx.a.a.e.d;
            int a3 = a2 + eVar2.a(3, (int) sVar.k) + eVar2.a(4, (int) sVar.l);
            Long l = sVar.m;
            int a4 = a3 + (l != null ? com.heytap.nearx.a.a.e.i.a(5, (int) l) : 0);
            String str = sVar.n;
            int a5 = a4 + (str != null ? eVar.a(6, (int) str) : 0);
            j jVar = sVar.o;
            int a6 = a5 + (jVar != null ? j.c.a(7, (int) jVar) : 0);
            p pVar = sVar.p;
            int a7 = a6 + (pVar != null ? p.c.a(8, (int) pVar) : 0);
            n nVar = sVar.q;
            int a8 = a7 + (nVar != null ? n.c.a(9, (int) nVar) : 0);
            aa aaVar = sVar.r;
            int a9 = a8 + (aaVar != null ? aa.c.a(10, (int) aaVar) : 0);
            o oVar = sVar.s;
            int a10 = a9 + (oVar != null ? o.c.a(11, (int) oVar) : 0);
            Long l2 = sVar.t;
            int a11 = a10 + (l2 != null ? com.heytap.nearx.a.a.e.i.a(12, (int) l2) : 0);
            w wVar = sVar.u;
            int a12 = a11 + (wVar != null ? w.c.a(13, (int) wVar) : 0);
            com.opos.mobad.r.a.b bVar = sVar.v;
            int a13 = a12 + (bVar != null ? com.opos.mobad.r.a.b.c.a(14, (int) bVar) : 0);
            Long l3 = sVar.w;
            return a13 + (l3 != null ? com.heytap.nearx.a.a.e.i.a(15, (int) l3) : 0) + sVar.a().size();
        }

        @Override // com.heytap.nearx.a.a.e
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public s a(com.heytap.nearx.a.a.f fVar) throws IOException {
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
                        aVar.a(com.heytap.nearx.a.a.e.i.a(fVar));
                        break;
                    case 6:
                        aVar.c(com.heytap.nearx.a.a.e.p.a(fVar));
                        break;
                    case 7:
                        aVar.a(j.c.a(fVar));
                        break;
                    case 8:
                        aVar.a(p.c.a(fVar));
                        break;
                    case 9:
                        aVar.a(n.c.a(fVar));
                        break;
                    case 10:
                        aVar.a(aa.c.a(fVar));
                        break;
                    case 11:
                        aVar.a(o.c.a(fVar));
                        break;
                    case 12:
                        aVar.b(com.heytap.nearx.a.a.e.i.a(fVar));
                        break;
                    case 13:
                        aVar.a(w.c.a(fVar));
                        break;
                    case 14:
                        aVar.a(com.opos.mobad.r.a.b.c.a(fVar));
                        break;
                    case 15:
                        aVar.c(com.heytap.nearx.a.a.e.i.a(fVar));
                        break;
                    default:
                        com.heytap.nearx.a.a.a c = fVar.c();
                        aVar.a(b, c, c.a().a(fVar));
                        break;
                }
            }
        }

        @Override // com.heytap.nearx.a.a.e
        public void a(com.heytap.nearx.a.a.g gVar, s sVar) throws IOException {
            com.heytap.nearx.a.a.e<String> eVar = com.heytap.nearx.a.a.e.p;
            eVar.a(gVar, 1, sVar.i);
            eVar.a(gVar, 2, sVar.j);
            com.heytap.nearx.a.a.e<Integer> eVar2 = com.heytap.nearx.a.a.e.d;
            eVar2.a(gVar, 3, sVar.k);
            eVar2.a(gVar, 4, sVar.l);
            Long l = sVar.m;
            if (l != null) {
                com.heytap.nearx.a.a.e.i.a(gVar, 5, l);
            }
            String str = sVar.n;
            if (str != null) {
                eVar.a(gVar, 6, str);
            }
            j jVar = sVar.o;
            if (jVar != null) {
                j.c.a(gVar, 7, jVar);
            }
            p pVar = sVar.p;
            if (pVar != null) {
                p.c.a(gVar, 8, pVar);
            }
            n nVar = sVar.q;
            if (nVar != null) {
                n.c.a(gVar, 9, nVar);
            }
            aa aaVar = sVar.r;
            if (aaVar != null) {
                aa.c.a(gVar, 10, aaVar);
            }
            o oVar = sVar.s;
            if (oVar != null) {
                o.c.a(gVar, 11, oVar);
            }
            Long l2 = sVar.t;
            if (l2 != null) {
                com.heytap.nearx.a.a.e.i.a(gVar, 12, l2);
            }
            w wVar = sVar.u;
            if (wVar != null) {
                w.c.a(gVar, 13, wVar);
            }
            com.opos.mobad.r.a.b bVar = sVar.v;
            if (bVar != null) {
                com.opos.mobad.r.a.b.c.a(gVar, 14, bVar);
            }
            Long l3 = sVar.w;
            if (l3 != null) {
                com.heytap.nearx.a.a.e.i.a(gVar, 15, l3);
            }
            gVar.a(sVar.a());
        }
    }
}
