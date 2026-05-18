package com.opos.mobad.r.a;

import com.heytap.nearx.a.a.b;
import java.io.IOException;
import okio.ByteString;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class c extends com.heytap.nearx.a.a.b<c, a> {
    public static final com.heytap.nearx.a.a.e<c> c = new b();
    public static final Boolean d = Boolean.FALSE;
    public static final Integer e = 3;
    public static final Boolean f;
    public static final Boolean g;
    public static final Integer h;
    private static final long serialVersionUID = 0;
    public final com.opos.mobad.r.a.a i;
    public final com.opos.mobad.r.a.a j;
    public final com.opos.mobad.r.a.a k;
    public final com.opos.mobad.r.a.a l;
    public final com.opos.mobad.r.a.a m;
    public final com.opos.mobad.r.a.a n;
    public final com.opos.mobad.r.a.a o;
    public final Boolean p;
    public final Integer q;
    public final Boolean r;
    public final Boolean s;
    public final Integer t;
    public final d u;

    public static final class a extends b.a<c, a> {
        public com.opos.mobad.r.a.a c;
        public com.opos.mobad.r.a.a d;
        public com.opos.mobad.r.a.a e;
        public com.opos.mobad.r.a.a f;
        public com.opos.mobad.r.a.a g;
        public com.opos.mobad.r.a.a h;
        public com.opos.mobad.r.a.a i;
        public Boolean j;
        public Integer k;
        public Boolean l;
        public Boolean m;
        public Integer n;
        public d o;

        public a a(com.opos.mobad.r.a.a aVar) {
            this.c = aVar;
            return this;
        }

        public a b(com.opos.mobad.r.a.a aVar) {
            this.d = aVar;
            return this;
        }

        public a c(com.opos.mobad.r.a.a aVar) {
            this.e = aVar;
            return this;
        }

        public a d(com.opos.mobad.r.a.a aVar) {
            this.f = aVar;
            return this;
        }

        public a e(com.opos.mobad.r.a.a aVar) {
            this.g = aVar;
            return this;
        }

        public a f(com.opos.mobad.r.a.a aVar) {
            this.h = aVar;
            return this;
        }

        public a g(com.opos.mobad.r.a.a aVar) {
            this.i = aVar;
            return this;
        }

        public a a(d dVar) {
            this.o = dVar;
            return this;
        }

        public a b(Boolean bool) {
            this.l = bool;
            return this;
        }

        public a c(Boolean bool) {
            this.m = bool;
            return this;
        }

        public a a(Boolean bool) {
            this.j = bool;
            return this;
        }

        public a b(Integer num) {
            this.n = num;
            return this;
        }

        public a a(Integer num) {
            this.k = num;
            return this;
        }

        public c b() {
            return new c(this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, super.a());
        }
    }

    static {
        Boolean bool = Boolean.TRUE;
        f = bool;
        g = bool;
        h = 0;
    }

    public c(com.opos.mobad.r.a.a aVar, com.opos.mobad.r.a.a aVar2, com.opos.mobad.r.a.a aVar3, com.opos.mobad.r.a.a aVar4, com.opos.mobad.r.a.a aVar5, com.opos.mobad.r.a.a aVar6, com.opos.mobad.r.a.a aVar7, Boolean bool, Integer num, Boolean bool2, Boolean bool3, Integer num2, d dVar, ByteString byteString) {
        super(c, byteString);
        this.i = aVar;
        this.j = aVar2;
        this.k = aVar3;
        this.l = aVar4;
        this.m = aVar5;
        this.n = aVar6;
        this.o = aVar7;
        this.p = bool;
        this.q = num;
        this.r = bool2;
        this.s = bool3;
        this.t = num2;
        this.u = dVar;
    }

    @Override // com.heytap.nearx.a.a.b
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.i != null) {
            sb.append(", interstitialAdConfig=");
            sb.append(this.i);
        }
        if (this.j != null) {
            sb.append(", interstitialVideoAdConfig=");
            sb.append(this.j);
        }
        if (this.k != null) {
            sb.append(", rewardVideoAdConfig=");
            sb.append(this.k);
        }
        if (this.l != null) {
            sb.append(", nativeAdConfig=");
            sb.append(this.l);
        }
        if (this.m != null) {
            sb.append(", nativeTemplateAdConfig=");
            sb.append(this.m);
        }
        if (this.n != null) {
            sb.append(", bannerAdConfig=");
            sb.append(this.n);
        }
        if (this.o != null) {
            sb.append(", splashAdConfig=");
            sb.append(this.o);
        }
        if (this.p != null) {
            sb.append(", deviceIdRequired=");
            sb.append(this.p);
        }
        if (this.q != null) {
            sb.append(", maxDownloadNums=");
            sb.append(this.q);
        }
        if (this.r != null) {
            sb.append(", isShowDownloadToastBar=");
            sb.append(this.r);
        }
        if (this.s != null) {
            sb.append(", isWifiRemindDownload=");
            sb.append(this.s);
        }
        if (this.t != null) {
            sb.append(", controlFlags=");
            sb.append(this.t);
        }
        if (this.u != null) {
            sb.append(", bottomAdConfig=");
            sb.append(this.u);
        }
        StringBuilder replace = sb.replace(0, 2, "AppConfig{");
        replace.append('}');
        return replace.toString();
    }

    public static final class b extends com.heytap.nearx.a.a.e<c> {
        public b() {
            super(com.heytap.nearx.a.a.a.LENGTH_DELIMITED, c.class);
        }

        @Override // com.heytap.nearx.a.a.e
        public int a(c cVar) {
            com.opos.mobad.r.a.a aVar = cVar.i;
            int a2 = aVar != null ? com.opos.mobad.r.a.a.c.a(1, (int) aVar) : 0;
            com.opos.mobad.r.a.a aVar2 = cVar.j;
            int a3 = a2 + (aVar2 != null ? com.opos.mobad.r.a.a.c.a(2, (int) aVar2) : 0);
            com.opos.mobad.r.a.a aVar3 = cVar.k;
            int a4 = a3 + (aVar3 != null ? com.opos.mobad.r.a.a.c.a(3, (int) aVar3) : 0);
            com.opos.mobad.r.a.a aVar4 = cVar.l;
            int a5 = a4 + (aVar4 != null ? com.opos.mobad.r.a.a.c.a(4, (int) aVar4) : 0);
            com.opos.mobad.r.a.a aVar5 = cVar.m;
            int a6 = a5 + (aVar5 != null ? com.opos.mobad.r.a.a.c.a(5, (int) aVar5) : 0);
            com.opos.mobad.r.a.a aVar6 = cVar.n;
            int a7 = a6 + (aVar6 != null ? com.opos.mobad.r.a.a.c.a(6, (int) aVar6) : 0);
            com.opos.mobad.r.a.a aVar7 = cVar.o;
            int a8 = a7 + (aVar7 != null ? com.opos.mobad.r.a.a.c.a(7, (int) aVar7) : 0);
            Boolean bool = cVar.p;
            int a9 = a8 + (bool != null ? com.heytap.nearx.a.a.e.c.a(8, (int) bool) : 0);
            Integer num = cVar.q;
            int a10 = a9 + (num != null ? com.heytap.nearx.a.a.e.d.a(9, (int) num) : 0);
            Boolean bool2 = cVar.r;
            int a11 = a10 + (bool2 != null ? com.heytap.nearx.a.a.e.c.a(10, (int) bool2) : 0);
            Boolean bool3 = cVar.s;
            int a12 = a11 + (bool3 != null ? com.heytap.nearx.a.a.e.c.a(11, (int) bool3) : 0);
            Integer num2 = cVar.t;
            int a13 = a12 + (num2 != null ? com.heytap.nearx.a.a.e.d.a(12, (int) num2) : 0);
            d dVar = cVar.u;
            return a13 + (dVar != null ? d.c.a(13, (int) dVar) : 0) + cVar.a().size();
        }

        @Override // com.heytap.nearx.a.a.e
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public c a(com.heytap.nearx.a.a.f fVar) throws IOException {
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
                        aVar.a(com.opos.mobad.r.a.a.c.a(fVar));
                        break;
                    case 2:
                        aVar.b(com.opos.mobad.r.a.a.c.a(fVar));
                        break;
                    case 3:
                        aVar.c(com.opos.mobad.r.a.a.c.a(fVar));
                        break;
                    case 4:
                        aVar.d(com.opos.mobad.r.a.a.c.a(fVar));
                        break;
                    case 5:
                        aVar.e(com.opos.mobad.r.a.a.c.a(fVar));
                        break;
                    case 6:
                        aVar.f(com.opos.mobad.r.a.a.c.a(fVar));
                        break;
                    case 7:
                        aVar.g(com.opos.mobad.r.a.a.c.a(fVar));
                        break;
                    case 8:
                        aVar.a(com.heytap.nearx.a.a.e.c.a(fVar));
                        break;
                    case 9:
                        aVar.a(com.heytap.nearx.a.a.e.d.a(fVar));
                        break;
                    case 10:
                        aVar.b(com.heytap.nearx.a.a.e.c.a(fVar));
                        break;
                    case 11:
                        aVar.c(com.heytap.nearx.a.a.e.c.a(fVar));
                        break;
                    case 12:
                        aVar.b(com.heytap.nearx.a.a.e.d.a(fVar));
                        break;
                    case 13:
                        aVar.a(d.c.a(fVar));
                        break;
                    default:
                        com.heytap.nearx.a.a.a c = fVar.c();
                        aVar.a(b, c, c.a().a(fVar));
                        break;
                }
            }
        }

        @Override // com.heytap.nearx.a.a.e
        public void a(com.heytap.nearx.a.a.g gVar, c cVar) throws IOException {
            com.opos.mobad.r.a.a aVar = cVar.i;
            if (aVar != null) {
                com.opos.mobad.r.a.a.c.a(gVar, 1, aVar);
            }
            com.opos.mobad.r.a.a aVar2 = cVar.j;
            if (aVar2 != null) {
                com.opos.mobad.r.a.a.c.a(gVar, 2, aVar2);
            }
            com.opos.mobad.r.a.a aVar3 = cVar.k;
            if (aVar3 != null) {
                com.opos.mobad.r.a.a.c.a(gVar, 3, aVar3);
            }
            com.opos.mobad.r.a.a aVar4 = cVar.l;
            if (aVar4 != null) {
                com.opos.mobad.r.a.a.c.a(gVar, 4, aVar4);
            }
            com.opos.mobad.r.a.a aVar5 = cVar.m;
            if (aVar5 != null) {
                com.opos.mobad.r.a.a.c.a(gVar, 5, aVar5);
            }
            com.opos.mobad.r.a.a aVar6 = cVar.n;
            if (aVar6 != null) {
                com.opos.mobad.r.a.a.c.a(gVar, 6, aVar6);
            }
            com.opos.mobad.r.a.a aVar7 = cVar.o;
            if (aVar7 != null) {
                com.opos.mobad.r.a.a.c.a(gVar, 7, aVar7);
            }
            Boolean bool = cVar.p;
            if (bool != null) {
                com.heytap.nearx.a.a.e.c.a(gVar, 8, bool);
            }
            Integer num = cVar.q;
            if (num != null) {
                com.heytap.nearx.a.a.e.d.a(gVar, 9, num);
            }
            Boolean bool2 = cVar.r;
            if (bool2 != null) {
                com.heytap.nearx.a.a.e.c.a(gVar, 10, bool2);
            }
            Boolean bool3 = cVar.s;
            if (bool3 != null) {
                com.heytap.nearx.a.a.e.c.a(gVar, 11, bool3);
            }
            Integer num2 = cVar.t;
            if (num2 != null) {
                com.heytap.nearx.a.a.e.d.a(gVar, 12, num2);
            }
            d dVar = cVar.u;
            if (dVar != null) {
                d.c.a(gVar, 13, dVar);
            }
            gVar.a(cVar.a());
        }
    }
}
