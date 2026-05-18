package com.opos.mobad.r.a;

import com.heytap.nearx.a.a.b;
import com.heytap.nearx.a.a.e;
import java.io.IOException;
import okio.ByteString;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class g extends com.heytap.nearx.a.a.b<g, a> {
    public static final com.heytap.nearx.a.a.e<g> c = new b();
    public static final e d = e.UNKNOWN;
    private static final long serialVersionUID = 0;
    public final e e;
    public final String f;
    public final String g;
    public final f h;
    public final f i;
    public final f j;
    public final f k;
    public final f l;
    public final f m;
    public final f n;
    public final String o;

    public static final class a extends b.a<g, a> {
        public e c;
        public String d;
        public String e;
        public f f;
        public f g;
        public f h;
        public f i;
        public f j;
        public f k;
        public f l;
        public String m;

        public a a(e eVar) {
            this.c = eVar;
            return this;
        }

        public a b(f fVar) {
            this.g = fVar;
            return this;
        }

        public a c(f fVar) {
            this.h = fVar;
            return this;
        }

        public a d(f fVar) {
            this.i = fVar;
            return this;
        }

        public a e(f fVar) {
            this.j = fVar;
            return this;
        }

        public a f(f fVar) {
            this.k = fVar;
            return this;
        }

        public a g(f fVar) {
            this.l = fVar;
            return this;
        }

        public a a(f fVar) {
            this.f = fVar;
            return this;
        }

        public a b(String str) {
            this.e = str;
            return this;
        }

        public a c(String str) {
            this.m = str;
            return this;
        }

        public a a(String str) {
            this.d = str;
            return this;
        }

        public g b() {
            e eVar = this.c;
            if (eVar == null || this.d == null) {
                throw com.heytap.nearx.a.a.a.b.a(eVar, "channel", this.d, "appId");
            }
            return new g(this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, super.a());
        }
    }

    public g(e eVar, String str, String str2, f fVar, f fVar2, f fVar3, f fVar4, f fVar5, f fVar6, f fVar7, String str3, ByteString byteString) {
        super(c, byteString);
        this.e = eVar;
        this.f = str;
        this.g = str2;
        this.h = fVar;
        this.i = fVar2;
        this.j = fVar3;
        this.k = fVar4;
        this.l = fVar5;
        this.m = fVar6;
        this.n = fVar7;
        this.o = str3;
    }

    @Override // com.heytap.nearx.a.a.b
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", channel=");
        sb.append(this.e);
        sb.append(", appId=");
        sb.append(this.f);
        if (this.g != null) {
            sb.append(", logoUrl=");
            sb.append(this.g);
        }
        if (this.h != null) {
            sb.append(", bannerAdConfig=");
            sb.append(this.h);
        }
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
            sb.append(", splashAdConfig=");
            sb.append(this.n);
        }
        if (this.o != null) {
            sb.append(", appKey=");
            sb.append(this.o);
        }
        StringBuilder replace = sb.replace(0, 2, "ChannelInfo{");
        replace.append('}');
        return replace.toString();
    }

    public static final class b extends com.heytap.nearx.a.a.e<g> {
        public b() {
            super(com.heytap.nearx.a.a.a.LENGTH_DELIMITED, g.class);
        }

        @Override // com.heytap.nearx.a.a.e
        public int a(g gVar) {
            int a2 = e.n.a(1, (int) gVar.e);
            com.heytap.nearx.a.a.e<String> eVar = com.heytap.nearx.a.a.e.p;
            int a3 = a2 + eVar.a(2, (int) gVar.f);
            String str = gVar.g;
            int a4 = a3 + (str != null ? eVar.a(3, (int) str) : 0);
            f fVar = gVar.h;
            int a5 = a4 + (fVar != null ? f.c.a(4, (int) fVar) : 0);
            f fVar2 = gVar.i;
            int a6 = a5 + (fVar2 != null ? f.c.a(5, (int) fVar2) : 0);
            f fVar3 = gVar.j;
            int a7 = a6 + (fVar3 != null ? f.c.a(6, (int) fVar3) : 0);
            f fVar4 = gVar.k;
            int a8 = a7 + (fVar4 != null ? f.c.a(7, (int) fVar4) : 0);
            f fVar5 = gVar.l;
            int a9 = a8 + (fVar5 != null ? f.c.a(8, (int) fVar5) : 0);
            f fVar6 = gVar.m;
            int a10 = a9 + (fVar6 != null ? f.c.a(9, (int) fVar6) : 0);
            f fVar7 = gVar.n;
            int a11 = a10 + (fVar7 != null ? f.c.a(10, (int) fVar7) : 0);
            String str2 = gVar.o;
            return a11 + (str2 != null ? eVar.a(11, (int) str2) : 0) + gVar.a().size();
        }

        @Override // com.heytap.nearx.a.a.e
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public g a(com.heytap.nearx.a.a.f fVar) throws IOException {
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
                        try {
                            aVar.a(e.n.a(fVar));
                            break;
                        } catch (e.a e) {
                            aVar.a(b, com.heytap.nearx.a.a.a.VARINT, Long.valueOf(e.f4925a));
                            break;
                        }
                    case 2:
                        aVar.a(com.heytap.nearx.a.a.e.p.a(fVar));
                        break;
                    case 3:
                        aVar.b(com.heytap.nearx.a.a.e.p.a(fVar));
                        break;
                    case 4:
                        aVar.a(f.c.a(fVar));
                        break;
                    case 5:
                        aVar.b(f.c.a(fVar));
                        break;
                    case 6:
                        aVar.c(f.c.a(fVar));
                        break;
                    case 7:
                        aVar.d(f.c.a(fVar));
                        break;
                    case 8:
                        aVar.e(f.c.a(fVar));
                        break;
                    case 9:
                        aVar.f(f.c.a(fVar));
                        break;
                    case 10:
                        aVar.g(f.c.a(fVar));
                        break;
                    case 11:
                        aVar.c(com.heytap.nearx.a.a.e.p.a(fVar));
                        break;
                    default:
                        com.heytap.nearx.a.a.a c = fVar.c();
                        aVar.a(b, c, c.a().a(fVar));
                        break;
                }
            }
        }

        @Override // com.heytap.nearx.a.a.e
        public void a(com.heytap.nearx.a.a.g gVar, g gVar2) throws IOException {
            e.n.a(gVar, 1, gVar2.e);
            com.heytap.nearx.a.a.e<String> eVar = com.heytap.nearx.a.a.e.p;
            eVar.a(gVar, 2, gVar2.f);
            String str = gVar2.g;
            if (str != null) {
                eVar.a(gVar, 3, str);
            }
            f fVar = gVar2.h;
            if (fVar != null) {
                f.c.a(gVar, 4, fVar);
            }
            f fVar2 = gVar2.i;
            if (fVar2 != null) {
                f.c.a(gVar, 5, fVar2);
            }
            f fVar3 = gVar2.j;
            if (fVar3 != null) {
                f.c.a(gVar, 6, fVar3);
            }
            f fVar4 = gVar2.k;
            if (fVar4 != null) {
                f.c.a(gVar, 7, fVar4);
            }
            f fVar5 = gVar2.l;
            if (fVar5 != null) {
                f.c.a(gVar, 8, fVar5);
            }
            f fVar6 = gVar2.m;
            if (fVar6 != null) {
                f.c.a(gVar, 9, fVar6);
            }
            f fVar7 = gVar2.n;
            if (fVar7 != null) {
                f.c.a(gVar, 10, fVar7);
            }
            String str2 = gVar2.o;
            if (str2 != null) {
                eVar.a(gVar, 11, str2);
            }
            gVar.a(gVar2.a());
        }
    }
}
