package com.opos.mobad.b.a;

import com.heytap.nearx.a.a.b;
import com.zjwh.android_wh_physicalfitness.utils.CacheDataUtils;
import java.io.IOException;
import okio.ByteString;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class i extends com.heytap.nearx.a.a.b<i, a> {
    public static final com.heytap.nearx.a.a.e<i> c = new b();
    private static final long serialVersionUID = 0;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;

    public static final class a extends b.a<i, a> {
        public String c;
        public String d;
        public String e;
        public String f;
        public String g;

        public a a(String str) {
            this.c = str;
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

        public i b() {
            String str = this.c;
            if (str == null || this.d == null || this.e == null || this.f == null || this.g == null) {
                throw com.heytap.nearx.a.a.a.b.a(str, "permissionUrl", this.d, "privacyUrl", this.e, CacheDataUtils.DEVICE_KEY_VERSION_NAME, this.f, "developerName", this.g, "appDescUrl");
            }
            return new i(this.c, this.d, this.e, this.f, this.g, super.a());
        }
    }

    public i(String str, String str2, String str3, String str4, String str5, ByteString byteString) {
        super(c, byteString);
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = str4;
        this.h = str5;
    }

    @Override // com.heytap.nearx.a.a.b
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", permissionUrl=");
        sb.append(this.d);
        sb.append(", privacyUrl=");
        sb.append(this.e);
        sb.append(", versionName=");
        sb.append(this.f);
        sb.append(", developerName=");
        sb.append(this.g);
        sb.append(", appDescUrl=");
        sb.append(this.h);
        StringBuilder replace = sb.replace(0, 2, "AppPrivacyInfo{");
        replace.append('}');
        return replace.toString();
    }

    public static final class b extends com.heytap.nearx.a.a.e<i> {
        public b() {
            super(com.heytap.nearx.a.a.a.LENGTH_DELIMITED, i.class);
        }

        @Override // com.heytap.nearx.a.a.e
        public int a(i iVar) {
            com.heytap.nearx.a.a.e<String> eVar = com.heytap.nearx.a.a.e.p;
            return eVar.a(1, (int) iVar.d) + eVar.a(2, (int) iVar.e) + eVar.a(3, (int) iVar.f) + eVar.a(4, (int) iVar.g) + eVar.a(5, (int) iVar.h) + iVar.a().size();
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
                if (b == 1) {
                    aVar.a(com.heytap.nearx.a.a.e.p.a(fVar));
                } else if (b == 2) {
                    aVar.b(com.heytap.nearx.a.a.e.p.a(fVar));
                } else if (b == 3) {
                    aVar.c(com.heytap.nearx.a.a.e.p.a(fVar));
                } else if (b == 4) {
                    aVar.d(com.heytap.nearx.a.a.e.p.a(fVar));
                } else if (b != 5) {
                    com.heytap.nearx.a.a.a c = fVar.c();
                    aVar.a(b, c, c.a().a(fVar));
                } else {
                    aVar.e(com.heytap.nearx.a.a.e.p.a(fVar));
                }
            }
        }

        @Override // com.heytap.nearx.a.a.e
        public void a(com.heytap.nearx.a.a.g gVar, i iVar) throws IOException {
            com.heytap.nearx.a.a.e<String> eVar = com.heytap.nearx.a.a.e.p;
            eVar.a(gVar, 1, iVar.d);
            eVar.a(gVar, 2, iVar.e);
            eVar.a(gVar, 3, iVar.f);
            eVar.a(gVar, 4, iVar.g);
            eVar.a(gVar, 5, iVar.h);
            gVar.a(iVar.a());
        }
    }
}
