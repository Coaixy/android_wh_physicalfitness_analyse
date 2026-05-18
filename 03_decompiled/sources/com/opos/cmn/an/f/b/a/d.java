package com.opos.cmn.an.f.b.a;

import android.text.TextUtils;
import com.oplus.log.b;
import com.oplus.log.c;
import com.oplus.log.g.c;
import com.opos.cmn.an.f.c.f;
import com.usertrace.cdo.usertrace.domain.dto.UserTraceConfigDto;
import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class d implements com.opos.cmn.an.f.b.a.b {

    /* renamed from: a, reason: collision with root package name */
    private com.opos.cmn.an.f.a.b f7224a;
    private com.oplus.log.b b;

    public class a implements c.b {
        public a() {
        }

        @Override // com.oplus.log.c.b
        public String a() {
            return "";
        }

        @Override // com.oplus.log.c.b
        public String b() {
            return d.this.f7224a.i.a();
        }

        @Override // com.oplus.log.c.b
        public String c() {
            return "";
        }
    }

    public class b implements c.a {
        public b() {
        }

        @Override // com.oplus.log.c.a
        public String a() {
            return d.this.f7224a.h.a();
        }
    }

    public class c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.opos.cmn.an.f.a.c f7227a;
        final /* synthetic */ com.opos.cmn.an.f.a.a b;

        public class a implements c.e {

            /* renamed from: com.opos.cmn.an.f.b.a.d$c$a$a, reason: collision with other inner class name */
            public class C0841a implements c.g {
                public C0841a() {
                }

                @Override // com.oplus.log.g.c.g
                public void a() {
                    com.opos.cmn.an.f.a.a aVar = c.this.b;
                    if (aVar != null) {
                        aVar.onUploaderSuccess();
                    }
                }

                @Override // com.oplus.log.g.c.g
                public void a(String str) {
                    com.opos.cmn.an.f.a.a aVar = c.this.b;
                    if (aVar != null) {
                        aVar.onUploaderFailed(str);
                    }
                }
            }

            public a() {
            }

            @Override // com.oplus.log.g.c.e
            public void a(UserTraceConfigDto userTraceConfigDto) {
                try {
                    if (userTraceConfigDto != null) {
                        d.this.b.a(new C0841a());
                        d.this.b.a("advertise_sdk", String.valueOf(userTraceConfigDto.getTraceId()), userTraceConfigDto.getBeginTime(), userTraceConfigDto.getEndTime(), userTraceConfigDto.getForce() == 1, c.this.f7227a.f7220a);
                    } else {
                        com.opos.cmn.an.f.a.a aVar = c.this.b;
                        if (aVar != null) {
                            aVar.onDontNeedUpload("userTraceConfigDto is null");
                        }
                    }
                } catch (Throwable unused) {
                }
            }

            @Override // com.oplus.log.g.c.e
            public void a(String str) {
                com.opos.cmn.an.f.a.a aVar = c.this.b;
                if (aVar != null) {
                    aVar.onDontNeedUpload(str);
                }
            }
        }

        public c(com.opos.cmn.an.f.a.c cVar, com.opos.cmn.an.f.a.a aVar) {
            this.f7227a = cVar;
            this.b = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                d.this.b.a("advertise_sdk", this.f7227a.f7220a, new a());
            } catch (Throwable unused) {
                com.opos.cmn.an.f.a.a aVar = this.b;
                if (aVar != null) {
                    aVar.onUploaderFailed("unkown error");
                }
            }
        }
    }

    private String c() {
        try {
            if (f.e()) {
                return this.f7224a.g.getExternalFilesDir(null) + File.separator + ".opos_ad_mmap_cache_log";
            }
        } catch (Throwable unused) {
        }
        return "";
    }

    private String b() {
        try {
            if (f.e()) {
                return this.f7224a.g.getExternalFilesDir(null) + File.separator + ".opos_ad_log";
            }
        } catch (Throwable unused) {
        }
        return "";
    }

    @Override // com.opos.cmn.an.f.b.a.b
    public void a() {
        com.oplus.log.b bVar = this.b;
        if (bVar == null) {
            return;
        }
        try {
            bVar.b();
        } catch (Throwable unused) {
        }
    }

    @Override // com.opos.cmn.an.f.b.a.b
    public void a(int i) {
        if (this.b != null) {
            if (f.b()) {
                i = 1;
            }
            try {
                this.b.b(i);
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.opos.cmn.an.f.b.a.b
    public void b(int i) {
        com.oplus.log.b bVar = this.b;
        if (bVar != null) {
            try {
                bVar.a(i);
            } catch (Throwable unused) {
            }
        }
    }

    private void a(int i, String str, String str2) {
        try {
            com.oplus.log.b bVar = this.b;
            if (bVar != null && bVar.a() != null) {
                if (i == 1) {
                    this.b.a().b(str, str2, com.opos.cmn.an.f.b.c.b());
                } else if (i == 2) {
                    this.b.a().a(str, str2, com.opos.cmn.an.f.b.c.b());
                } else if (i == 3) {
                    this.b.a().c(str, str2, com.opos.cmn.an.f.b.c.b());
                } else if (i == 4) {
                    this.b.a().d(str, str2, com.opos.cmn.an.f.b.c.b());
                } else if (i == 5) {
                    this.b.a().e(str, str2, com.opos.cmn.an.f.b.c.b());
                }
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.opos.cmn.an.f.b.a.b
    public void a(com.opos.cmn.an.f.a.b bVar) {
        int i;
        this.f7224a = bVar;
        try {
            f.a();
            if (f.b()) {
                com.opos.cmn.an.f.b.c.a();
                f.c();
                i = 1;
            } else {
                i = this.f7224a.c;
            }
            b.a a2 = com.oplus.log.b.e().a(new com.opos.cmn.an.f.b.a.c()).d("ad").c(b()).b(c()).c(this.f7224a.d).a(this.f7224a.b).b(i).a(this.f7224a.f).a(new b()).a(new a());
            String f = f.f();
            if (!TextUtils.isEmpty(f)) {
                a2.e(f);
            }
            this.b = a2.a(this.f7224a.g);
            com.oplus.log.b.b(false);
        } catch (Throwable unused) {
        }
    }

    @Override // com.opos.cmn.an.f.b.a.b
    public void a(com.opos.cmn.an.f.a.c cVar, com.opos.cmn.an.f.a.a aVar) {
        if (cVar == null) {
            if (aVar != null) {
                aVar.onUploaderFailed("uploadParams is null");
                return;
            }
            return;
        }
        if (com.opos.cmn.an.d.a.a(cVar.f7220a)) {
            if (aVar != null) {
                aVar.onUploaderFailed("businessType is null");
            }
        } else {
            if (this.b == null) {
                if (aVar != null) {
                    aVar.onUploaderFailed("mLogger is null");
                    return;
                }
                return;
            }
            com.opos.cmn.an.f.a.b bVar = this.f7224a;
            if (bVar == null || com.opos.cmn.an.f.b.a.a(bVar.g)) {
                new Thread(new c(cVar, aVar)).start();
            } else if (aVar != null) {
                aVar.onUploaderFailed("log buried point switch is closed, cannot upload log");
            }
        }
    }

    @Override // com.opos.cmn.an.f.b.a.b
    public void a(com.opos.cmn.an.f.b.b.d dVar) {
        com.oplus.log.b bVar;
        if (dVar != null) {
            try {
                if (dVar.b != null && dVar.f7233a != null && (bVar = this.b) != null && bVar.a() != null) {
                    int i = dVar.d;
                    String a2 = f.a(dVar);
                    if (a2.length() > 3072 && com.opos.cmn.an.f.b.c.b()) {
                        int length = a2.length();
                        int i2 = 0;
                        while (length > i2) {
                            int i3 = i2 + 3072;
                            if (length <= i3) {
                                i3 = length;
                            }
                            a(i, this.f7224a.f7216a, a2.substring(i2, i3));
                            i2 = i3;
                        }
                        return;
                    }
                    a(i, this.f7224a.f7216a, a2);
                }
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.opos.cmn.an.f.b.a.b
    public void a(boolean z) {
        com.oplus.log.b bVar = this.b;
        if (bVar == null) {
            return;
        }
        try {
            bVar.a(z);
        } catch (Throwable unused) {
        }
    }
}
