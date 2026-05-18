package com.opos.mobad.b.a;

import com.heytap.nearx.a.a.b;
import com.heytap.nearx.a.a.e;
import java.io.IOException;
import java.util.List;
import okio.ByteString;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class r extends com.heytap.nearx.a.a.b<r, a> {
    public static final com.heytap.nearx.a.a.e<r> c = new c();
    public static final b d = b.NO_TYPE;
    private static final long serialVersionUID = 0;
    public final b e;
    public final List<String> f;

    public static final class a extends b.a<r, a> {
        public b c;
        public List<String> d = com.heytap.nearx.a.a.a.b.a();

        public a a(b bVar) {
            this.c = bVar;
            return this;
        }

        public r b() {
            return new r(this.c, this.d, super.a());
        }
    }

    public enum b implements com.heytap.nearx.a.a.i {
        NO_TYPE(0),
        DOWNLOAD_START(1),
        DOWNLOAD_COMPLETE(2),
        INSTALL_COMPLETE(3);

        public static final com.heytap.nearx.a.a.e<b> e = com.heytap.nearx.a.a.e.a(b.class);
        private final int f;

        b(int i) {
            this.f = i;
        }

        public static b fromValue(int i) {
            if (i == 0) {
                return NO_TYPE;
            }
            if (i == 1) {
                return DOWNLOAD_START;
            }
            if (i == 2) {
                return DOWNLOAD_COMPLETE;
            }
            if (i != 3) {
                return null;
            }
            return INSTALL_COMPLETE;
        }

        @Override // com.heytap.nearx.a.a.i
        public int getValue() {
            return this.f;
        }
    }

    public r(b bVar, List<String> list, ByteString byteString) {
        super(c, byteString);
        this.e = bVar;
        this.f = com.heytap.nearx.a.a.a.b.b("trackUrls", list);
    }

    @Override // com.heytap.nearx.a.a.b
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.e != null) {
            sb.append(", downLoadTrackType=");
            sb.append(this.e);
        }
        if (!this.f.isEmpty()) {
            sb.append(", trackUrls=");
            sb.append(this.f);
        }
        StringBuilder replace = sb.replace(0, 2, "DownLoadTrackEvent{");
        replace.append('}');
        return replace.toString();
    }

    public static final class c extends com.heytap.nearx.a.a.e<r> {
        public c() {
            super(com.heytap.nearx.a.a.a.LENGTH_DELIMITED, r.class);
        }

        @Override // com.heytap.nearx.a.a.e
        public int a(r rVar) {
            b bVar = rVar.e;
            return (bVar != null ? b.e.a(1, (int) bVar) : 0) + com.heytap.nearx.a.a.e.p.a().a(2, (int) rVar.f) + rVar.a().size();
        }

        @Override // com.heytap.nearx.a.a.e
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public r a(com.heytap.nearx.a.a.f fVar) throws IOException {
            a aVar = new a();
            long a2 = fVar.a();
            while (true) {
                int b = fVar.b();
                if (b == -1) {
                    fVar.a(a2);
                    return aVar.b();
                }
                if (b == 1) {
                    try {
                        aVar.a(b.e.a(fVar));
                    } catch (e.a e) {
                        aVar.a(b, com.heytap.nearx.a.a.a.VARINT, Long.valueOf(e.f4925a));
                    }
                } else if (b != 2) {
                    com.heytap.nearx.a.a.a c = fVar.c();
                    aVar.a(b, c, c.a().a(fVar));
                } else {
                    aVar.d.add(com.heytap.nearx.a.a.e.p.a(fVar));
                }
            }
        }

        @Override // com.heytap.nearx.a.a.e
        public void a(com.heytap.nearx.a.a.g gVar, r rVar) throws IOException {
            b bVar = rVar.e;
            if (bVar != null) {
                b.e.a(gVar, 1, bVar);
            }
            com.heytap.nearx.a.a.e.p.a().a(gVar, 2, rVar.f);
            gVar.a(rVar.a());
        }
    }
}
