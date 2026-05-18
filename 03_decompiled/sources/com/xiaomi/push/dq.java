package com.xiaomi.push;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class dq {

    public static final class a extends com.xiaomi.push.e {

        /* renamed from: a, reason: collision with other field name */
        private boolean f311a;

        /* renamed from: b, reason: collision with other field name */
        private boolean f314b;

        /* renamed from: c, reason: collision with other field name */
        private boolean f317c;

        /* renamed from: d, reason: collision with other field name */
        private boolean f319d;

        /* renamed from: e, reason: collision with other field name */
        private boolean f321e;

        /* renamed from: f, reason: collision with other field name */
        private boolean f322f;
        private boolean g;
        private boolean h;
        private boolean i;
        private boolean j;
        private boolean k;
        private boolean l;
        private boolean m;

        /* renamed from: a, reason: collision with root package name */
        private int f12147a = 0;

        /* renamed from: a, reason: collision with other field name */
        private long f309a = 0;

        /* renamed from: a, reason: collision with other field name */
        private String f310a = "";

        /* renamed from: b, reason: collision with other field name */
        private String f313b = "";

        /* renamed from: c, reason: collision with other field name */
        private String f316c = "";

        /* renamed from: d, reason: collision with other field name */
        private String f318d = "";

        /* renamed from: e, reason: collision with other field name */
        private String f320e = "";
        private int b = 1;
        private int c = 0;
        private int d = 0;
        private String f = "";

        /* renamed from: b, reason: collision with other field name */
        private long f312b = 0;

        /* renamed from: c, reason: collision with other field name */
        private long f315c = 0;
        private int e = -1;

        @Override // com.xiaomi.push.e
        public final int a() {
            if (this.e < 0) {
                b();
            }
            return this.e;
        }

        @Override // com.xiaomi.push.e
        public final int b() {
            int a2 = m367a() ? com.xiaomi.push.c.a(1, c()) : 0;
            if (m370b()) {
                a2 += com.xiaomi.push.c.b(2, m364a());
            }
            if (m373c()) {
                a2 += com.xiaomi.push.c.a(3, m366a());
            }
            if (m375d()) {
                a2 += com.xiaomi.push.c.a(4, m369b());
            }
            if (m377e()) {
                a2 += com.xiaomi.push.c.a(5, m372c());
            }
            if (m379f()) {
                a2 += com.xiaomi.push.c.a(6, m374d());
            }
            if (g()) {
                a2 += com.xiaomi.push.c.a(7, m376e());
            }
            if (h()) {
                a2 += com.xiaomi.push.c.a(8, d());
            }
            if (i()) {
                a2 += com.xiaomi.push.c.a(9, e());
            }
            if (j()) {
                a2 += com.xiaomi.push.c.a(10, f());
            }
            if (k()) {
                a2 += com.xiaomi.push.c.a(11, m378f());
            }
            if (l()) {
                a2 += com.xiaomi.push.c.b(12, m368b());
            }
            if (m()) {
                a2 += com.xiaomi.push.c.b(13, m371c());
            }
            this.e = a2;
            return a2;
        }

        public final int c() {
            return this.f12147a;
        }

        public final int d() {
            return this.b;
        }

        public final int e() {
            return this.c;
        }

        public final int f() {
            return this.d;
        }

        public final boolean g() {
            return this.g;
        }

        public final boolean h() {
            return this.h;
        }

        public final boolean i() {
            return this.i;
        }

        public final boolean j() {
            return this.j;
        }

        public final boolean k() {
            return this.k;
        }

        public final boolean l() {
            return this.l;
        }

        public final boolean m() {
            return this.m;
        }

        /* renamed from: a, reason: collision with other method in class */
        public final long m364a() {
            return this.f309a;
        }

        /* renamed from: b, reason: collision with other method in class */
        public final long m368b() {
            return this.f312b;
        }

        /* renamed from: c, reason: collision with other method in class */
        public final long m371c() {
            return this.f315c;
        }

        public final a d(int i) {
            this.j = true;
            this.d = i;
            return this;
        }

        public final a e(String str) {
            this.g = true;
            this.f320e = str;
            return this;
        }

        public final a f(String str) {
            this.k = true;
            this.f = str;
            return this;
        }

        /* renamed from: a, reason: collision with other method in class */
        public final a m365a() {
            this.f322f = false;
            this.f318d = "";
            return this;
        }

        public final a b(int i) {
            this.h = true;
            this.b = i;
            return this;
        }

        public final a c(int i) {
            this.i = true;
            this.c = i;
            return this;
        }

        public final a d(String str) {
            this.f322f = true;
            this.f318d = str;
            return this;
        }

        /* renamed from: e, reason: collision with other method in class */
        public final String m376e() {
            return this.f320e;
        }

        /* renamed from: f, reason: collision with other method in class */
        public final String m378f() {
            return this.f;
        }

        public final a a(int i) {
            this.f311a = true;
            this.f12147a = i;
            return this;
        }

        public final a b(long j) {
            this.l = true;
            this.f312b = j;
            return this;
        }

        public final a c(long j) {
            this.m = true;
            this.f315c = j;
            return this;
        }

        /* renamed from: d, reason: collision with other method in class */
        public final String m374d() {
            return this.f318d;
        }

        /* renamed from: e, reason: collision with other method in class */
        public final boolean m377e() {
            return this.f321e;
        }

        /* renamed from: f, reason: collision with other method in class */
        public final boolean m379f() {
            return this.f322f;
        }

        public final a a(long j) {
            this.f314b = true;
            this.f309a = j;
            return this;
        }

        public final a b(String str) {
            this.f319d = true;
            this.f313b = str;
            return this;
        }

        public final a c(String str) {
            this.f321e = true;
            this.f316c = str;
            return this;
        }

        /* renamed from: d, reason: collision with other method in class */
        public final boolean m375d() {
            return this.f319d;
        }

        @Override // com.xiaomi.push.e
        public final a a(com.xiaomi.push.b bVar) {
            while (true) {
                int m245a = bVar.m245a();
                switch (m245a) {
                    case 0:
                        return this;
                    case 8:
                        a(bVar.m254b());
                        break;
                    case 16:
                        a(bVar.m255b());
                        break;
                    case 26:
                        a(bVar.m248a());
                        break;
                    case 34:
                        b(bVar.m248a());
                        break;
                    case 42:
                        c(bVar.m248a());
                        break;
                    case 50:
                        d(bVar.m248a());
                        break;
                    case 58:
                        e(bVar.m248a());
                        break;
                    case 64:
                        b(bVar.m254b());
                        break;
                    case 72:
                        c(bVar.m254b());
                        break;
                    case 80:
                        d(bVar.m254b());
                        break;
                    case 90:
                        f(bVar.m248a());
                        break;
                    case 96:
                        b(bVar.m255b());
                        break;
                    case 104:
                        c(bVar.m255b());
                        break;
                    default:
                        if (!a(bVar, m245a)) {
                            return this;
                        }
                        break;
                }
            }
        }

        /* renamed from: b, reason: collision with other method in class */
        public final String m369b() {
            return this.f313b;
        }

        /* renamed from: c, reason: collision with other method in class */
        public final String m372c() {
            return this.f316c;
        }

        public final a a(String str) {
            this.f317c = true;
            this.f310a = str;
            return this;
        }

        /* renamed from: b, reason: collision with other method in class */
        public final boolean m370b() {
            return this.f314b;
        }

        /* renamed from: c, reason: collision with other method in class */
        public final boolean m373c() {
            return this.f317c;
        }

        /* renamed from: a, reason: collision with other method in class */
        public final String m366a() {
            return this.f310a;
        }

        @Override // com.xiaomi.push.e
        public final void a(com.xiaomi.push.c cVar) {
            if (m367a()) {
                cVar.m281a(1, c());
            }
            if (m370b()) {
                cVar.m295b(2, m364a());
            }
            if (m373c()) {
                cVar.m285a(3, m366a());
            }
            if (m375d()) {
                cVar.m285a(4, m369b());
            }
            if (m377e()) {
                cVar.m285a(5, m372c());
            }
            if (m379f()) {
                cVar.m285a(6, m374d());
            }
            if (g()) {
                cVar.m285a(7, m376e());
            }
            if (h()) {
                cVar.m281a(8, d());
            }
            if (i()) {
                cVar.m281a(9, e());
            }
            if (j()) {
                cVar.m281a(10, f());
            }
            if (k()) {
                cVar.m285a(11, m378f());
            }
            if (l()) {
                cVar.m295b(12, m368b());
            }
            if (m()) {
                cVar.m295b(13, m371c());
            }
        }

        /* renamed from: a, reason: collision with other method in class */
        public final boolean m367a() {
            return this.f311a;
        }
    }

    public static final class b extends com.xiaomi.push.e {

        /* renamed from: a, reason: collision with other field name */
        private boolean f323a;

        /* renamed from: c, reason: collision with other field name */
        private boolean f325c;

        /* renamed from: d, reason: collision with other field name */
        private boolean f326d;
        private boolean e;

        /* renamed from: b, reason: collision with other field name */
        private boolean f324b = false;

        /* renamed from: a, reason: collision with root package name */
        private int f12148a = 0;
        private int b = 0;
        private int c = 0;
        private int d = -1;

        @Override // com.xiaomi.push.e
        public final int a() {
            if (this.d < 0) {
                b();
            }
            return this.d;
        }

        @Override // com.xiaomi.push.e
        public final int b() {
            int a2 = m381b() ? com.xiaomi.push.c.a(1, m380a()) : 0;
            if (m382c()) {
                a2 += com.xiaomi.push.c.a(3, c());
            }
            if (m383d()) {
                a2 += com.xiaomi.push.c.a(4, d());
            }
            if (m384e()) {
                a2 += com.xiaomi.push.c.a(5, e());
            }
            this.d = a2;
            return a2;
        }

        public final int c() {
            return this.f12148a;
        }

        public final int d() {
            return this.b;
        }

        public final int e() {
            return this.c;
        }

        public final b a(int i) {
            this.f325c = true;
            this.f12148a = i;
            return this;
        }

        public final b b(int i) {
            this.f326d = true;
            this.b = i;
            return this;
        }

        public final b c(int i) {
            this.e = true;
            this.c = i;
            return this;
        }

        /* renamed from: d, reason: collision with other method in class */
        public final boolean m383d() {
            return this.f326d;
        }

        /* renamed from: e, reason: collision with other method in class */
        public final boolean m384e() {
            return this.e;
        }

        @Override // com.xiaomi.push.e
        public final b a(com.xiaomi.push.b bVar) {
            while (true) {
                int m245a = bVar.m245a();
                if (m245a == 0) {
                    return this;
                }
                if (m245a == 8) {
                    a(bVar.m251a());
                } else if (m245a == 24) {
                    a(bVar.m254b());
                } else if (m245a == 32) {
                    b(bVar.m254b());
                } else if (m245a == 40) {
                    c(bVar.m254b());
                } else if (!a(bVar, m245a)) {
                    return this;
                }
            }
        }

        /* renamed from: b, reason: collision with other method in class */
        public final boolean m381b() {
            return this.f323a;
        }

        /* renamed from: c, reason: collision with other method in class */
        public final boolean m382c() {
            return this.f325c;
        }

        public final b a(boolean z) {
            this.f323a = true;
            this.f324b = z;
            return this;
        }

        public static b a(byte[] bArr) {
            return (b) new b().a(bArr);
        }

        @Override // com.xiaomi.push.e
        public final void a(com.xiaomi.push.c cVar) {
            if (m381b()) {
                cVar.m286a(1, m380a());
            }
            if (m382c()) {
                cVar.m281a(3, c());
            }
            if (m383d()) {
                cVar.m281a(4, d());
            }
            if (m384e()) {
                cVar.m281a(5, e());
            }
        }

        /* renamed from: a, reason: collision with other method in class */
        public final boolean m380a() {
            return this.f324b;
        }
    }

    public static final class c extends com.xiaomi.push.e {

        /* renamed from: a, reason: collision with other field name */
        private boolean f328a;

        /* renamed from: b, reason: collision with other field name */
        private boolean f329b;

        /* renamed from: c, reason: collision with other field name */
        private boolean f330c;

        /* renamed from: d, reason: collision with other field name */
        private boolean f331d;

        /* renamed from: e, reason: collision with other field name */
        private boolean f332e;

        /* renamed from: f, reason: collision with other field name */
        private boolean f333f;

        /* renamed from: a, reason: collision with other field name */
        private String f327a = "";
        private String b = "";
        private String c = "";
        private String d = "";
        private String e = "";
        private String f = "";

        /* renamed from: a, reason: collision with root package name */
        private int f12149a = -1;

        @Override // com.xiaomi.push.e
        public final int a() {
            if (this.f12149a < 0) {
                b();
            }
            return this.f12149a;
        }

        @Override // com.xiaomi.push.e
        public final int b() {
            int a2 = m386a() ? com.xiaomi.push.c.a(1, m385a()) : 0;
            if (m388b()) {
                a2 += com.xiaomi.push.c.a(2, m387b());
            }
            if (m389c()) {
                a2 += com.xiaomi.push.c.a(3, c());
            }
            if (m390d()) {
                a2 += com.xiaomi.push.c.a(4, d());
            }
            if (m391e()) {
                a2 += com.xiaomi.push.c.a(5, e());
            }
            if (m392f()) {
                a2 += com.xiaomi.push.c.a(6, f());
            }
            this.f12149a = a2;
            return a2;
        }

        public final c c(String str) {
            this.f330c = true;
            this.c = str;
            return this;
        }

        public final c d(String str) {
            this.f331d = true;
            this.d = str;
            return this;
        }

        public final c e(String str) {
            this.f332e = true;
            this.e = str;
            return this;
        }

        public final c f(String str) {
            this.f333f = true;
            this.f = str;
            return this;
        }

        @Override // com.xiaomi.push.e
        public final c a(com.xiaomi.push.b bVar) {
            while (true) {
                int m245a = bVar.m245a();
                if (m245a == 0) {
                    return this;
                }
                if (m245a == 10) {
                    a(bVar.m248a());
                } else if (m245a == 18) {
                    b(bVar.m248a());
                } else if (m245a == 26) {
                    c(bVar.m248a());
                } else if (m245a == 34) {
                    d(bVar.m248a());
                } else if (m245a == 42) {
                    e(bVar.m248a());
                } else if (m245a == 50) {
                    f(bVar.m248a());
                } else if (!a(bVar, m245a)) {
                    return this;
                }
            }
        }

        public final c b(String str) {
            this.f329b = true;
            this.b = str;
            return this;
        }

        public final String c() {
            return this.c;
        }

        public final String d() {
            return this.d;
        }

        public final String e() {
            return this.e;
        }

        public final String f() {
            return this.f;
        }

        public final c a(String str) {
            this.f328a = true;
            this.f327a = str;
            return this;
        }

        /* renamed from: b, reason: collision with other method in class */
        public final String m387b() {
            return this.b;
        }

        /* renamed from: c, reason: collision with other method in class */
        public final boolean m389c() {
            return this.f330c;
        }

        /* renamed from: d, reason: collision with other method in class */
        public final boolean m390d() {
            return this.f331d;
        }

        /* renamed from: e, reason: collision with other method in class */
        public final boolean m391e() {
            return this.f332e;
        }

        /* renamed from: f, reason: collision with other method in class */
        public final boolean m392f() {
            return this.f333f;
        }

        /* renamed from: b, reason: collision with other method in class */
        public final boolean m388b() {
            return this.f329b;
        }

        /* renamed from: a, reason: collision with other method in class */
        public final String m385a() {
            return this.f327a;
        }

        @Override // com.xiaomi.push.e
        public final void a(com.xiaomi.push.c cVar) {
            if (m386a()) {
                cVar.m285a(1, m385a());
            }
            if (m388b()) {
                cVar.m285a(2, m387b());
            }
            if (m389c()) {
                cVar.m285a(3, c());
            }
            if (m390d()) {
                cVar.m285a(4, d());
            }
            if (m391e()) {
                cVar.m285a(5, e());
            }
            if (m392f()) {
                cVar.m285a(6, f());
            }
        }

        /* renamed from: a, reason: collision with other method in class */
        public final boolean m386a() {
            return this.f328a;
        }
    }

    public static final class d extends com.xiaomi.push.e {

        /* renamed from: a, reason: collision with other field name */
        private boolean f335a;

        /* renamed from: c, reason: collision with other field name */
        private boolean f337c;
        private boolean d;
        private boolean e;

        /* renamed from: b, reason: collision with other field name */
        private boolean f336b = false;

        /* renamed from: a, reason: collision with other field name */
        private String f334a = "";
        private String b = "";
        private String c = "";

        /* renamed from: a, reason: collision with root package name */
        private int f12150a = -1;

        @Override // com.xiaomi.push.e
        public final int a() {
            if (this.f12150a < 0) {
                b();
            }
            return this.f12150a;
        }

        @Override // com.xiaomi.push.e
        public final int b() {
            int a2 = m396b() ? com.xiaomi.push.c.a(1, m394a()) : 0;
            if (m397c()) {
                a2 += com.xiaomi.push.c.a(2, m393a());
            }
            if (d()) {
                a2 += com.xiaomi.push.c.a(3, m395b());
            }
            if (e()) {
                a2 += com.xiaomi.push.c.a(4, c());
            }
            this.f12150a = a2;
            return a2;
        }

        public final d c(String str) {
            this.e = true;
            this.c = str;
            return this;
        }

        public final boolean d() {
            return this.d;
        }

        public final boolean e() {
            return this.e;
        }

        @Override // com.xiaomi.push.e
        public final d a(com.xiaomi.push.b bVar) {
            while (true) {
                int m245a = bVar.m245a();
                if (m245a == 0) {
                    return this;
                }
                if (m245a == 8) {
                    a(bVar.m251a());
                } else if (m245a == 18) {
                    a(bVar.m248a());
                } else if (m245a == 26) {
                    b(bVar.m248a());
                } else if (m245a == 34) {
                    c(bVar.m248a());
                } else if (!a(bVar, m245a)) {
                    return this;
                }
            }
        }

        public final d b(String str) {
            this.d = true;
            this.b = str;
            return this;
        }

        public final String c() {
            return this.c;
        }

        public final d a(String str) {
            this.f337c = true;
            this.f334a = str;
            return this;
        }

        /* renamed from: b, reason: collision with other method in class */
        public final String m395b() {
            return this.b;
        }

        /* renamed from: c, reason: collision with other method in class */
        public final boolean m397c() {
            return this.f337c;
        }

        public final d a(boolean z) {
            this.f335a = true;
            this.f336b = z;
            return this;
        }

        /* renamed from: b, reason: collision with other method in class */
        public final boolean m396b() {
            return this.f335a;
        }

        public static d a(byte[] bArr) {
            return (d) new d().a(bArr);
        }

        /* renamed from: a, reason: collision with other method in class */
        public final String m393a() {
            return this.f334a;
        }

        @Override // com.xiaomi.push.e
        public final void a(com.xiaomi.push.c cVar) {
            if (m396b()) {
                cVar.m286a(1, m394a());
            }
            if (m397c()) {
                cVar.m285a(2, m393a());
            }
            if (d()) {
                cVar.m285a(3, m395b());
            }
            if (e()) {
                cVar.m285a(4, c());
            }
        }

        /* renamed from: a, reason: collision with other method in class */
        public final boolean m394a() {
            return this.f336b;
        }
    }

    public static final class e extends com.xiaomi.push.e {

        /* renamed from: a, reason: collision with other field name */
        private com.xiaomi.push.a f338a;

        /* renamed from: a, reason: collision with other field name */
        private boolean f341a;

        /* renamed from: b, reason: collision with other field name */
        private com.xiaomi.push.a f342b;

        /* renamed from: b, reason: collision with other field name */
        private boolean f344b;

        /* renamed from: c, reason: collision with other field name */
        private boolean f346c;
        private int d;

        /* renamed from: d, reason: collision with other field name */
        private boolean f348d;
        private int e;

        /* renamed from: e, reason: collision with other field name */
        private boolean f350e;

        /* renamed from: f, reason: collision with other field name */
        private boolean f351f;
        private boolean g;
        private boolean h;
        private boolean i;
        private boolean j;
        private boolean k;
        private boolean l;
        private boolean m;

        /* renamed from: a, reason: collision with root package name */
        private int f12151a = 0;

        /* renamed from: a, reason: collision with other field name */
        private String f340a = "";

        /* renamed from: b, reason: collision with other field name */
        private String f343b = "";

        /* renamed from: c, reason: collision with other field name */
        private String f345c = "";
        private int b = 0;

        /* renamed from: d, reason: collision with other field name */
        private String f347d = "";

        /* renamed from: e, reason: collision with other field name */
        private String f349e = "";
        private String f = "";

        /* renamed from: a, reason: collision with other field name */
        private b f339a = null;
        private int c = 0;

        public e() {
            com.xiaomi.push.a aVar = com.xiaomi.push.a.f12031a;
            this.f338a = aVar;
            this.f342b = aVar;
            this.d = 0;
            this.e = -1;
        }

        @Override // com.xiaomi.push.e
        public final int a() {
            if (this.e < 0) {
                b();
            }
            return this.e;
        }

        @Override // com.xiaomi.push.e
        public final int b() {
            int b = m401a() ? com.xiaomi.push.c.b(1, c()) : 0;
            if (m404b()) {
                b += com.xiaomi.push.c.a(2, m400a());
            }
            if (m406c()) {
                b += com.xiaomi.push.c.a(3, m403b());
            }
            if (m408d()) {
                b += com.xiaomi.push.c.a(4, m405c());
            }
            if (m410e()) {
                b += com.xiaomi.push.c.a(5, d());
            }
            if (m412f()) {
                b += com.xiaomi.push.c.a(6, m407d());
            }
            if (g()) {
                b += com.xiaomi.push.c.a(7, m409e());
            }
            if (h()) {
                b += com.xiaomi.push.c.a(8, m411f());
            }
            if (i()) {
                b += com.xiaomi.push.c.a(9, (com.xiaomi.push.e) m399a());
            }
            if (j()) {
                b += com.xiaomi.push.c.a(10, e());
            }
            if (k()) {
                b += com.xiaomi.push.c.a(11, m398a());
            }
            if (l()) {
                b += com.xiaomi.push.c.a(12, m402b());
            }
            if (m()) {
                b += com.xiaomi.push.c.a(13, f());
            }
            this.e = b;
            return b;
        }

        public final int c() {
            return this.f12151a;
        }

        public final int d() {
            return this.b;
        }

        public final int e() {
            return this.c;
        }

        public final int f() {
            return this.d;
        }

        public final boolean g() {
            return this.g;
        }

        public final boolean h() {
            return this.h;
        }

        public final boolean i() {
            return this.i;
        }

        public final boolean j() {
            return this.j;
        }

        public final boolean k() {
            return this.k;
        }

        public final boolean l() {
            return this.l;
        }

        public final boolean m() {
            return this.m;
        }

        /* renamed from: a, reason: collision with other method in class */
        public final com.xiaomi.push.a m398a() {
            return this.f338a;
        }

        /* renamed from: b, reason: collision with other method in class */
        public final com.xiaomi.push.a m402b() {
            return this.f342b;
        }

        public final e c(int i) {
            this.j = true;
            this.c = i;
            return this;
        }

        public final e d(int i) {
            this.m = true;
            this.d = i;
            return this;
        }

        public final e e(String str) {
            this.g = true;
            this.f349e = str;
            return this;
        }

        public final e f(String str) {
            this.h = true;
            this.f = str;
            return this;
        }

        /* renamed from: a, reason: collision with other method in class */
        public final b m399a() {
            return this.f339a;
        }

        public final e b(int i) {
            this.f350e = true;
            this.b = i;
            return this;
        }

        public final e c(String str) {
            this.f348d = true;
            this.f345c = str;
            return this;
        }

        public final e d(String str) {
            this.f351f = true;
            this.f347d = str;
            return this;
        }

        /* renamed from: e, reason: collision with other method in class */
        public final String m409e() {
            return this.f349e;
        }

        /* renamed from: f, reason: collision with other method in class */
        public final String m411f() {
            return this.f;
        }

        public final e a(int i) {
            this.f341a = true;
            this.f12151a = i;
            return this;
        }

        public final e b(com.xiaomi.push.a aVar) {
            this.l = true;
            this.f342b = aVar;
            return this;
        }

        /* renamed from: c, reason: collision with other method in class */
        public final String m405c() {
            return this.f345c;
        }

        /* renamed from: d, reason: collision with other method in class */
        public final String m407d() {
            return this.f347d;
        }

        /* renamed from: e, reason: collision with other method in class */
        public final boolean m410e() {
            return this.f350e;
        }

        /* renamed from: f, reason: collision with other method in class */
        public final boolean m412f() {
            return this.f351f;
        }

        public final e a(com.xiaomi.push.a aVar) {
            this.k = true;
            this.f338a = aVar;
            return this;
        }

        public final e b(String str) {
            this.f346c = true;
            this.f343b = str;
            return this;
        }

        /* renamed from: c, reason: collision with other method in class */
        public final boolean m406c() {
            return this.f346c;
        }

        /* renamed from: d, reason: collision with other method in class */
        public final boolean m408d() {
            return this.f348d;
        }

        @Override // com.xiaomi.push.e
        public final e a(com.xiaomi.push.b bVar) {
            while (true) {
                int m245a = bVar.m245a();
                switch (m245a) {
                    case 0:
                        return this;
                    case 8:
                        a(bVar.c());
                        break;
                    case 18:
                        a(bVar.m248a());
                        break;
                    case 26:
                        b(bVar.m248a());
                        break;
                    case 34:
                        c(bVar.m248a());
                        break;
                    case 40:
                        b(bVar.m254b());
                        break;
                    case 50:
                        d(bVar.m248a());
                        break;
                    case 58:
                        e(bVar.m248a());
                        break;
                    case 66:
                        f(bVar.m248a());
                        break;
                    case 74:
                        b bVar2 = new b();
                        bVar.a(bVar2);
                        a(bVar2);
                        break;
                    case 80:
                        c(bVar.m254b());
                        break;
                    case 90:
                        a(bVar.m247a());
                        break;
                    case 98:
                        b(bVar.m247a());
                        break;
                    case 104:
                        d(bVar.m254b());
                        break;
                    default:
                        if (!a(bVar, m245a)) {
                            return this;
                        }
                        break;
                }
            }
        }

        /* renamed from: b, reason: collision with other method in class */
        public final String m403b() {
            return this.f343b;
        }

        public final e a(b bVar) {
            bVar.getClass();
            this.i = true;
            this.f339a = bVar;
            return this;
        }

        /* renamed from: b, reason: collision with other method in class */
        public final boolean m404b() {
            return this.f344b;
        }

        public final e a(String str) {
            this.f344b = true;
            this.f340a = str;
            return this;
        }

        /* renamed from: a, reason: collision with other method in class */
        public final String m400a() {
            return this.f340a;
        }

        @Override // com.xiaomi.push.e
        public final void a(com.xiaomi.push.c cVar) {
            if (m401a()) {
                cVar.m294b(1, c());
            }
            if (m404b()) {
                cVar.m285a(2, m400a());
            }
            if (m406c()) {
                cVar.m285a(3, m403b());
            }
            if (m408d()) {
                cVar.m285a(4, m405c());
            }
            if (m410e()) {
                cVar.m281a(5, d());
            }
            if (m412f()) {
                cVar.m285a(6, m407d());
            }
            if (g()) {
                cVar.m285a(7, m409e());
            }
            if (h()) {
                cVar.m285a(8, m411f());
            }
            if (i()) {
                cVar.m284a(9, (com.xiaomi.push.e) m399a());
            }
            if (j()) {
                cVar.m281a(10, e());
            }
            if (k()) {
                cVar.m283a(11, m398a());
            }
            if (l()) {
                cVar.m283a(12, m402b());
            }
            if (m()) {
                cVar.m281a(13, f());
            }
        }

        /* renamed from: a, reason: collision with other method in class */
        public final boolean m401a() {
            return this.f341a;
        }
    }

    public static final class f extends com.xiaomi.push.e {

        /* renamed from: a, reason: collision with other field name */
        private boolean f354a;

        /* renamed from: b, reason: collision with other field name */
        private boolean f355b;
        private boolean c;

        /* renamed from: a, reason: collision with other field name */
        private String f353a = "";
        private String b = "";

        /* renamed from: a, reason: collision with other field name */
        private b f352a = null;

        /* renamed from: a, reason: collision with root package name */
        private int f12152a = -1;

        @Override // com.xiaomi.push.e
        public final int a() {
            if (this.f12152a < 0) {
                b();
            }
            return this.f12152a;
        }

        @Override // com.xiaomi.push.e
        public final int b() {
            int a2 = m415a() ? com.xiaomi.push.c.a(1, m414a()) : 0;
            if (m417b()) {
                a2 += com.xiaomi.push.c.a(2, m416b());
            }
            if (c()) {
                a2 += com.xiaomi.push.c.a(3, (com.xiaomi.push.e) m413a());
            }
            this.f12152a = a2;
            return a2;
        }

        public final boolean c() {
            return this.c;
        }

        /* renamed from: a, reason: collision with other method in class */
        public final b m413a() {
            return this.f352a;
        }

        public final f b(String str) {
            this.f355b = true;
            this.b = str;
            return this;
        }

        @Override // com.xiaomi.push.e
        public final f a(com.xiaomi.push.b bVar) {
            while (true) {
                int m245a = bVar.m245a();
                if (m245a == 0) {
                    return this;
                }
                if (m245a == 10) {
                    a(bVar.m248a());
                } else if (m245a == 18) {
                    b(bVar.m248a());
                } else if (m245a == 26) {
                    b bVar2 = new b();
                    bVar.a(bVar2);
                    a(bVar2);
                } else if (!a(bVar, m245a)) {
                    return this;
                }
            }
        }

        /* renamed from: b, reason: collision with other method in class */
        public final String m416b() {
            return this.b;
        }

        public final f a(b bVar) {
            bVar.getClass();
            this.c = true;
            this.f352a = bVar;
            return this;
        }

        /* renamed from: b, reason: collision with other method in class */
        public final boolean m417b() {
            return this.f355b;
        }

        public final f a(String str) {
            this.f354a = true;
            this.f353a = str;
            return this;
        }

        public static f a(byte[] bArr) {
            return (f) new f().a(bArr);
        }

        /* renamed from: a, reason: collision with other method in class */
        public final String m414a() {
            return this.f353a;
        }

        @Override // com.xiaomi.push.e
        public final void a(com.xiaomi.push.c cVar) {
            if (m415a()) {
                cVar.m285a(1, m414a());
            }
            if (m417b()) {
                cVar.m285a(2, m416b());
            }
            if (c()) {
                cVar.m284a(3, (com.xiaomi.push.e) m413a());
            }
        }

        /* renamed from: a, reason: collision with other method in class */
        public final boolean m415a() {
            return this.f354a;
        }
    }

    public static final class g extends com.xiaomi.push.e {

        /* renamed from: a, reason: collision with other field name */
        private boolean f357a;

        /* renamed from: b, reason: collision with other field name */
        private boolean f358b;

        /* renamed from: c, reason: collision with other field name */
        private boolean f359c;

        /* renamed from: a, reason: collision with other field name */
        private String f356a = "";
        private String b = "";
        private String c = "";

        /* renamed from: a, reason: collision with root package name */
        private int f12153a = -1;

        @Override // com.xiaomi.push.e
        public final int a() {
            if (this.f12153a < 0) {
                b();
            }
            return this.f12153a;
        }

        @Override // com.xiaomi.push.e
        public final int b() {
            int a2 = m419a() ? com.xiaomi.push.c.a(1, m418a()) : 0;
            if (m421b()) {
                a2 += com.xiaomi.push.c.a(2, m420b());
            }
            if (m422c()) {
                a2 += com.xiaomi.push.c.a(3, c());
            }
            this.f12153a = a2;
            return a2;
        }

        public final g c(String str) {
            this.f359c = true;
            this.c = str;
            return this;
        }

        @Override // com.xiaomi.push.e
        public final g a(com.xiaomi.push.b bVar) {
            while (true) {
                int m245a = bVar.m245a();
                if (m245a == 0) {
                    return this;
                }
                if (m245a == 10) {
                    a(bVar.m248a());
                } else if (m245a == 18) {
                    b(bVar.m248a());
                } else if (m245a == 26) {
                    c(bVar.m248a());
                } else if (!a(bVar, m245a)) {
                    return this;
                }
            }
        }

        public final g b(String str) {
            this.f358b = true;
            this.b = str;
            return this;
        }

        public final String c() {
            return this.c;
        }

        public final g a(String str) {
            this.f357a = true;
            this.f356a = str;
            return this;
        }

        /* renamed from: b, reason: collision with other method in class */
        public final String m420b() {
            return this.b;
        }

        /* renamed from: c, reason: collision with other method in class */
        public final boolean m422c() {
            return this.f359c;
        }

        public static g a(byte[] bArr) {
            return (g) new g().a(bArr);
        }

        /* renamed from: b, reason: collision with other method in class */
        public final boolean m421b() {
            return this.f358b;
        }

        /* renamed from: a, reason: collision with other method in class */
        public final String m418a() {
            return this.f356a;
        }

        @Override // com.xiaomi.push.e
        public final void a(com.xiaomi.push.c cVar) {
            if (m419a()) {
                cVar.m285a(1, m418a());
            }
            if (m421b()) {
                cVar.m285a(2, m420b());
            }
            if (m422c()) {
                cVar.m285a(3, c());
            }
        }

        /* renamed from: a, reason: collision with other method in class */
        public final boolean m419a() {
            return this.f357a;
        }
    }

    public static final class h extends com.xiaomi.push.e {

        /* renamed from: a, reason: collision with other field name */
        private boolean f361a;

        /* renamed from: b, reason: collision with other field name */
        private boolean f362b;

        /* renamed from: a, reason: collision with root package name */
        private int f12154a = 0;

        /* renamed from: a, reason: collision with other field name */
        private String f360a = "";
        private int b = -1;

        @Override // com.xiaomi.push.e
        public final int a() {
            if (this.b < 0) {
                b();
            }
            return this.b;
        }

        @Override // com.xiaomi.push.e
        public final int b() {
            int a2 = m424a() ? com.xiaomi.push.c.a(1, c()) : 0;
            if (m425b()) {
                a2 += com.xiaomi.push.c.a(2, m423a());
            }
            this.b = a2;
            return a2;
        }

        public final int c() {
            return this.f12154a;
        }

        public final h a(int i) {
            this.f361a = true;
            this.f12154a = i;
            return this;
        }

        /* renamed from: b, reason: collision with other method in class */
        public final boolean m425b() {
            return this.f362b;
        }

        @Override // com.xiaomi.push.e
        public final h a(com.xiaomi.push.b bVar) {
            while (true) {
                int m245a = bVar.m245a();
                if (m245a == 0) {
                    return this;
                }
                if (m245a == 8) {
                    a(bVar.m254b());
                } else if (m245a == 18) {
                    a(bVar.m248a());
                } else if (!a(bVar, m245a)) {
                    return this;
                }
            }
        }

        public final h a(String str) {
            this.f362b = true;
            this.f360a = str;
            return this;
        }

        public static h a(byte[] bArr) {
            return (h) new h().a(bArr);
        }

        /* renamed from: a, reason: collision with other method in class */
        public final String m423a() {
            return this.f360a;
        }

        @Override // com.xiaomi.push.e
        public final void a(com.xiaomi.push.c cVar) {
            if (m424a()) {
                cVar.m281a(1, c());
            }
            if (m425b()) {
                cVar.m285a(2, m423a());
            }
        }

        /* renamed from: a, reason: collision with other method in class */
        public final boolean m424a() {
            return this.f361a;
        }
    }

    public static final class i extends com.xiaomi.push.e {

        /* renamed from: a, reason: collision with other field name */
        private boolean f364a;

        /* renamed from: a, reason: collision with other field name */
        private com.xiaomi.push.a f363a = com.xiaomi.push.a.f12031a;

        /* renamed from: a, reason: collision with root package name */
        private int f12155a = -1;

        @Override // com.xiaomi.push.e
        public final int a() {
            if (this.f12155a < 0) {
                b();
            }
            return this.f12155a;
        }

        @Override // com.xiaomi.push.e
        public final int b() {
            int a2 = m427a() ? com.xiaomi.push.c.a(1, m426a()) : 0;
            this.f12155a = a2;
            return a2;
        }

        /* renamed from: a, reason: collision with other method in class */
        public final com.xiaomi.push.a m426a() {
            return this.f363a;
        }

        public final i a(com.xiaomi.push.a aVar) {
            this.f364a = true;
            this.f363a = aVar;
            return this;
        }

        @Override // com.xiaomi.push.e
        public final i a(com.xiaomi.push.b bVar) {
            while (true) {
                int m245a = bVar.m245a();
                if (m245a == 0) {
                    return this;
                }
                if (m245a == 10) {
                    a(bVar.m247a());
                } else if (!a(bVar, m245a)) {
                    return this;
                }
            }
        }

        public static i a(byte[] bArr) {
            return (i) new i().a(bArr);
        }

        @Override // com.xiaomi.push.e
        public final void a(com.xiaomi.push.c cVar) {
            if (m427a()) {
                cVar.m283a(1, m426a());
            }
        }

        /* renamed from: a, reason: collision with other method in class */
        public final boolean m427a() {
            return this.f364a;
        }
    }

    public static final class j extends com.xiaomi.push.e {

        /* renamed from: a, reason: collision with other field name */
        private boolean f367a;
        private boolean b;

        /* renamed from: a, reason: collision with other field name */
        private com.xiaomi.push.a f365a = com.xiaomi.push.a.f12031a;

        /* renamed from: a, reason: collision with other field name */
        private b f366a = null;

        /* renamed from: a, reason: collision with root package name */
        private int f12156a = -1;

        @Override // com.xiaomi.push.e
        public final int a() {
            if (this.f12156a < 0) {
                b();
            }
            return this.f12156a;
        }

        @Override // com.xiaomi.push.e
        public final int b() {
            int a2 = m430a() ? com.xiaomi.push.c.a(1, m428a()) : 0;
            if (m431b()) {
                a2 += com.xiaomi.push.c.a(2, (com.xiaomi.push.e) m429a());
            }
            this.f12156a = a2;
            return a2;
        }

        /* renamed from: a, reason: collision with other method in class */
        public final com.xiaomi.push.a m428a() {
            return this.f365a;
        }

        /* renamed from: b, reason: collision with other method in class */
        public final boolean m431b() {
            return this.b;
        }

        /* renamed from: a, reason: collision with other method in class */
        public final b m429a() {
            return this.f366a;
        }

        public final j a(com.xiaomi.push.a aVar) {
            this.f367a = true;
            this.f365a = aVar;
            return this;
        }

        @Override // com.xiaomi.push.e
        public final j a(com.xiaomi.push.b bVar) {
            while (true) {
                int m245a = bVar.m245a();
                if (m245a == 0) {
                    return this;
                }
                if (m245a == 10) {
                    a(bVar.m247a());
                } else if (m245a == 18) {
                    b bVar2 = new b();
                    bVar.a(bVar2);
                    a(bVar2);
                } else if (!a(bVar, m245a)) {
                    return this;
                }
            }
        }

        public final j a(b bVar) {
            bVar.getClass();
            this.b = true;
            this.f366a = bVar;
            return this;
        }

        public static j a(byte[] bArr) {
            return (j) new j().a(bArr);
        }

        @Override // com.xiaomi.push.e
        public final void a(com.xiaomi.push.c cVar) {
            if (m430a()) {
                cVar.m283a(1, m428a());
            }
            if (m431b()) {
                cVar.m284a(2, (com.xiaomi.push.e) m429a());
            }
        }

        /* renamed from: a, reason: collision with other method in class */
        public final boolean m430a() {
            return this.f367a;
        }
    }

    public static final class k extends com.xiaomi.push.e {

        /* renamed from: a, reason: collision with other field name */
        private boolean f370a;

        /* renamed from: b, reason: collision with other field name */
        private boolean f373b;
        private boolean c;
        private boolean d;
        private boolean e;
        private boolean g;

        /* renamed from: a, reason: collision with other field name */
        private String f369a = "";

        /* renamed from: b, reason: collision with other field name */
        private String f372b = "";

        /* renamed from: a, reason: collision with other field name */
        private long f368a = 0;

        /* renamed from: b, reason: collision with other field name */
        private long f371b = 0;
        private boolean f = false;

        /* renamed from: a, reason: collision with root package name */
        private int f12157a = 0;
        private int b = -1;

        @Override // com.xiaomi.push.e
        public final int a() {
            if (this.b < 0) {
                b();
            }
            return this.b;
        }

        @Override // com.xiaomi.push.e
        public final int b() {
            int a2 = m434a() ? com.xiaomi.push.c.a(1, m433a()) : 0;
            if (m437b()) {
                a2 += com.xiaomi.push.c.a(2, m436b());
            }
            if (m438c()) {
                a2 += com.xiaomi.push.c.a(3, m432a());
            }
            if (d()) {
                a2 += com.xiaomi.push.c.a(4, m435b());
            }
            if (f()) {
                a2 += com.xiaomi.push.c.a(5, e());
            }
            if (g()) {
                a2 += com.xiaomi.push.c.a(6, c());
            }
            this.b = a2;
            return a2;
        }

        public final int c() {
            return this.f12157a;
        }

        public final boolean d() {
            return this.d;
        }

        public final boolean e() {
            return this.f;
        }

        public final boolean f() {
            return this.e;
        }

        public final boolean g() {
            return this.g;
        }

        /* renamed from: a, reason: collision with other method in class */
        public final long m432a() {
            return this.f368a;
        }

        /* renamed from: b, reason: collision with other method in class */
        public final long m435b() {
            return this.f371b;
        }

        /* renamed from: c, reason: collision with other method in class */
        public final boolean m438c() {
            return this.c;
        }

        public final k a(int i) {
            this.g = true;
            this.f12157a = i;
            return this;
        }

        public final k b(long j) {
            this.d = true;
            this.f371b = j;
            return this;
        }

        public final k a(long j) {
            this.c = true;
            this.f368a = j;
            return this;
        }

        public final k b(String str) {
            this.f373b = true;
            this.f372b = str;
            return this;
        }

        @Override // com.xiaomi.push.e
        public final k a(com.xiaomi.push.b bVar) {
            while (true) {
                int m245a = bVar.m245a();
                if (m245a == 0) {
                    return this;
                }
                if (m245a == 10) {
                    a(bVar.m248a());
                } else if (m245a == 18) {
                    b(bVar.m248a());
                } else if (m245a == 24) {
                    a(bVar.m246a());
                } else if (m245a == 32) {
                    b(bVar.m246a());
                } else if (m245a == 40) {
                    a(bVar.m251a());
                } else if (m245a == 48) {
                    a(bVar.m254b());
                } else if (!a(bVar, m245a)) {
                    return this;
                }
            }
        }

        /* renamed from: b, reason: collision with other method in class */
        public final String m436b() {
            return this.f372b;
        }

        public final k a(String str) {
            this.f370a = true;
            this.f369a = str;
            return this;
        }

        /* renamed from: b, reason: collision with other method in class */
        public final boolean m437b() {
            return this.f373b;
        }

        public final k a(boolean z) {
            this.e = true;
            this.f = z;
            return this;
        }

        public static k a(byte[] bArr) {
            return (k) new k().a(bArr);
        }

        /* renamed from: a, reason: collision with other method in class */
        public final String m433a() {
            return this.f369a;
        }

        @Override // com.xiaomi.push.e
        public final void a(com.xiaomi.push.c cVar) {
            if (m434a()) {
                cVar.m285a(1, m433a());
            }
            if (m437b()) {
                cVar.m285a(2, m436b());
            }
            if (m438c()) {
                cVar.m282a(3, m432a());
            }
            if (d()) {
                cVar.m282a(4, m435b());
            }
            if (f()) {
                cVar.m286a(5, e());
            }
            if (g()) {
                cVar.m281a(6, c());
            }
        }

        /* renamed from: a, reason: collision with other method in class */
        public final boolean m434a() {
            return this.f370a;
        }
    }
}
