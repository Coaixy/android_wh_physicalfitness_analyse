package com.opos.mobad.b.a;

import com.heytap.nearx.a.a.b;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.tencent.connect.common.Constants;
import java.io.IOException;
import okio.ByteString;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class j extends com.heytap.nearx.a.a.b<j, a> {
    public static final com.heytap.nearx.a.a.e<j> c = new b();
    public static final Integer d = 0;
    public static final Integer e = 0;
    public static final Boolean f;
    public static final Boolean g;
    private static final long serialVersionUID = 0;
    public final String h;
    public final String i;
    public final Integer j;
    public final Integer k;
    public final n l;
    public final Boolean m;
    public final Boolean n;

    public static final class a extends b.a<j, a> {
        public String c;
        public String d;
        public Integer e;
        public Integer f;
        public n g;
        public Boolean h;
        public Boolean i;

        public a a(n nVar) {
            this.g = nVar;
            return this;
        }

        public a b(Boolean bool) {
            this.i = bool;
            return this;
        }

        public a a(Boolean bool) {
            this.h = bool;
            return this;
        }

        public a b(Integer num) {
            this.f = num;
            return this;
        }

        public a a(Integer num) {
            this.e = num;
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

        public j b() {
            String str = this.c;
            if (str == null || this.d == null || this.e == null || this.f == null) {
                throw com.heytap.nearx.a.a.a.b.a(str, "appId", this.d, CommonConstant.ReqAccessTokenParam.PACKAGE_NAME, this.e, Constants.PARAM_PLATFORM, this.f, "sdkVerCode");
            }
            return new j(this.c, this.d, this.e, this.f, this.g, this.h, this.i, super.a());
        }
    }

    static {
        Boolean bool = Boolean.TRUE;
        f = bool;
        g = bool;
    }

    public j(String str, String str2, Integer num, Integer num2, n nVar, Boolean bool, Boolean bool2, ByteString byteString) {
        super(c, byteString);
        this.h = str;
        this.i = str2;
        this.j = num;
        this.k = num2;
        this.l = nVar;
        this.m = bool;
        this.n = bool2;
    }

    @Override // com.heytap.nearx.a.a.b
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", appId=");
        sb.append(this.h);
        sb.append(", packageName=");
        sb.append(this.i);
        sb.append(", platform=");
        sb.append(this.j);
        sb.append(", sdkVerCode=");
        sb.append(this.k);
        if (this.l != null) {
            sb.append(", devInfo=");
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
        StringBuilder replace = sb.replace(0, 2, "ControlRequest{");
        replace.append('}');
        return replace.toString();
    }

    public static final class b extends com.heytap.nearx.a.a.e<j> {
        public b() {
            super(com.heytap.nearx.a.a.a.LENGTH_DELIMITED, j.class);
        }

        @Override // com.heytap.nearx.a.a.e
        public int a(j jVar) {
            com.heytap.nearx.a.a.e<String> eVar = com.heytap.nearx.a.a.e.p;
            int a2 = eVar.a(1, (int) jVar.h) + eVar.a(2, (int) jVar.i);
            com.heytap.nearx.a.a.e<Integer> eVar2 = com.heytap.nearx.a.a.e.d;
            int a3 = a2 + eVar2.a(3, (int) jVar.j) + eVar2.a(4, (int) jVar.k);
            n nVar = jVar.l;
            int a4 = a3 + (nVar != null ? n.c.a(5, (int) nVar) : 0);
            Boolean bool = jVar.m;
            int a5 = a4 + (bool != null ? com.heytap.nearx.a.a.e.c.a(6, (int) bool) : 0);
            Boolean bool2 = jVar.n;
            return a5 + (bool2 != null ? com.heytap.nearx.a.a.e.c.a(7, (int) bool2) : 0) + jVar.a().size();
        }

        @Override // com.heytap.nearx.a.a.e
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public j a(com.heytap.nearx.a.a.f fVar) throws IOException {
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
                        aVar.a(n.c.a(fVar));
                        break;
                    case 6:
                        aVar.a(com.heytap.nearx.a.a.e.c.a(fVar));
                        break;
                    case 7:
                        aVar.b(com.heytap.nearx.a.a.e.c.a(fVar));
                        break;
                    default:
                        com.heytap.nearx.a.a.a c = fVar.c();
                        aVar.a(b, c, c.a().a(fVar));
                        break;
                }
            }
        }

        @Override // com.heytap.nearx.a.a.e
        public void a(com.heytap.nearx.a.a.g gVar, j jVar) throws IOException {
            com.heytap.nearx.a.a.e<String> eVar = com.heytap.nearx.a.a.e.p;
            eVar.a(gVar, 1, jVar.h);
            eVar.a(gVar, 2, jVar.i);
            com.heytap.nearx.a.a.e<Integer> eVar2 = com.heytap.nearx.a.a.e.d;
            eVar2.a(gVar, 3, jVar.j);
            eVar2.a(gVar, 4, jVar.k);
            n nVar = jVar.l;
            if (nVar != null) {
                n.c.a(gVar, 5, nVar);
            }
            Boolean bool = jVar.m;
            if (bool != null) {
                com.heytap.nearx.a.a.e.c.a(gVar, 6, bool);
            }
            Boolean bool2 = jVar.n;
            if (bool2 != null) {
                com.heytap.nearx.a.a.e.c.a(gVar, 7, bool2);
            }
            gVar.a(jVar.a());
        }
    }
}
