package com.igexin.push.core.e;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.os.SystemClock;
import android.text.TextUtils;
import com.igexin.push.g.g;
import com.igexin.push.g.k;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class f implements a {
    private static final int A = 48;
    private static final int B = 49;
    private static final int C = 50;
    private static final int D = 51;
    private static final int E = 53;
    private static final int F = 54;
    private static final int G = 60;
    private static final int H = 61;
    private static final int I = 63;
    private static final int J = 64;
    private static final int K = 65;
    private static final int L = 66;
    private static final int M = 67;
    private static final int N = 68;
    private static final int O = 69;
    private static volatile f P = null;

    /* renamed from: a, reason: collision with root package name */
    public static final String f6153a = "com.igexin.push.core.e.f";
    private static final int c = 1;
    private static final int d = 2;
    private static final int e = 3;
    private static final int f = 4;
    private static final int g = 6;
    private static final int h = 8;
    private static final int i = 12;
    private static final int j = 13;
    private static final int k = 14;
    private static final int l = 15;
    private static final int m = 16;
    private static final int n = 17;
    private static final int o = 18;
    private static final int p = 20;
    private static final int q = 21;
    private static final int r = 22;
    private static final int s = 23;
    private static final int t = 25;
    private static final int u = 30;
    private static final int v = 31;
    private static final int w = 32;
    private static final int x = 40;
    private static final int y = 46;
    private static final int z = 47;
    public boolean b;

    /* renamed from: com.igexin.push.core.e.f$11, reason: invalid class name */
    public class AnonymousClass11 extends com.igexin.push.b.d {
        public AnonymousClass11() {
        }

        @Override // com.igexin.push.b.d
        public final void a_() {
            f.a();
            f.b(this.d, 16, String.valueOf(com.igexin.push.core.e.X));
        }
    }

    /* renamed from: com.igexin.push.core.e.f$19, reason: invalid class name */
    public class AnonymousClass19 extends com.igexin.push.b.d {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f6164a;

        public AnonymousClass19(String str) {
            this.f6164a = str;
        }

        @Override // com.igexin.push.b.d
        public final void a_() throws Exception {
            f.a();
            f.b(this.d, 3, this.f6164a);
        }
    }

    /* renamed from: com.igexin.push.core.e.f$24, reason: invalid class name */
    public class AnonymousClass24 extends com.igexin.push.b.d {
        public AnonymousClass24() {
        }

        @Override // com.igexin.push.b.d
        public final void a_() {
            f.a();
            f.b(this.d, 67, String.valueOf(com.igexin.push.core.e.J));
        }
    }

    /* renamed from: com.igexin.push.core.e.f$27, reason: invalid class name */
    public class AnonymousClass27 extends com.igexin.push.b.d {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f6173a;
        final /* synthetic */ String b;

        public AnonymousClass27(String str, String str2) {
            this.f6173a = str;
            this.b = str2;
        }

        @Override // com.igexin.push.b.d
        public final void a_() throws Exception {
            if (!TextUtils.isEmpty(this.f6173a)) {
                f.a();
                f.b(this.d, 53, this.f6173a);
            }
            if (TextUtils.isEmpty(this.b)) {
                return;
            }
            f.a();
            f.b(this.d, 54, this.b);
        }
    }

    /* renamed from: com.igexin.push.core.e.f$28, reason: invalid class name */
    public class AnonymousClass28 extends com.igexin.push.b.d {
        public AnonymousClass28() {
        }

        @Override // com.igexin.push.b.d
        public final void a_() throws Exception {
            f.a();
            f.b(this.d, 60, String.valueOf(com.igexin.push.core.e.c));
        }
    }

    /* renamed from: com.igexin.push.core.e.f$31, reason: invalid class name */
    public class AnonymousClass31 extends com.igexin.push.b.d {
        public AnonymousClass31() {
        }

        @Override // com.igexin.push.b.d
        public final void a_() throws Exception {
            f.a();
            f.b(this.d, 64, String.valueOf(com.igexin.push.core.e.ax));
        }
    }

    /* renamed from: com.igexin.push.core.e.f$35, reason: invalid class name */
    public class AnonymousClass35 extends com.igexin.push.b.d {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f6182a;

        public AnonymousClass35(String str) {
            this.f6182a = str;
        }

        @Override // com.igexin.push.b.d
        public final void a_() throws Exception {
            f.a();
            f.b(this.d, 69, this.f6182a);
        }
    }

    /* renamed from: com.igexin.push.core.e.f$38, reason: invalid class name */
    public class AnonymousClass38 extends com.igexin.push.b.d {
        public AnonymousClass38() {
        }

        @Override // com.igexin.push.b.d
        public final void a_() {
            f.this.c(this.d);
            k.b();
        }
    }

    /* renamed from: com.igexin.push.core.e.f$39, reason: invalid class name */
    public class AnonymousClass39 extends com.igexin.push.b.d {
        public AnonymousClass39() {
        }

        @Override // com.igexin.push.b.d
        public final void a_() {
            f.a();
            f.b(this.d, 8, String.valueOf(com.igexin.push.core.e.R));
        }
    }

    /* renamed from: com.igexin.push.core.e.f$4, reason: invalid class name */
    public class AnonymousClass4 extends com.igexin.push.b.d {
        public AnonymousClass4() {
        }

        @Override // com.igexin.push.b.d
        public final void a_() {
            f.a();
            f.b(this.d, 51, com.igexin.push.core.e.C);
        }
    }

    /* renamed from: com.igexin.push.core.e.f$9, reason: invalid class name */
    public class AnonymousClass9 extends com.igexin.push.b.d {
        public AnonymousClass9() {
        }

        @Override // com.igexin.push.b.d
        public final void a_() {
            f.a();
            f.b(this.d, 13, com.igexin.push.core.e.V);
        }
    }

    private f() {
    }

    public static f a() {
        if (P == null) {
            synchronized (f.class) {
                try {
                    if (P == null) {
                        P = new f();
                    }
                } finally {
                }
            }
        }
        return P;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0042, code lost:
    
        if (r10 == null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0035, code lost:
    
        if (r10 != null) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0037, code lost:
    
        r10.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0045, code lost:
    
        return null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0048  */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String b(android.database.sqlite.SQLiteDatabase r10, int r11) {
        /*
            java.lang.String r0 = "value"
            r1 = 0
            java.lang.String r3 = "runtime"
            java.lang.String[] r4 = new java.lang.String[]{r0}     // Catch: java.lang.Throwable -> L3b java.lang.Exception -> L3d
            java.lang.String r2 = "id="
            java.lang.String r11 = java.lang.String.valueOf(r11)     // Catch: java.lang.Throwable -> L3b java.lang.Exception -> L3d
            java.lang.String r5 = r2.concat(r11)     // Catch: java.lang.Throwable -> L3b java.lang.Exception -> L3d
            r8 = 0
            r9 = 0
            r6 = 0
            r7 = 0
            r2 = r10
            android.database.Cursor r10 = r2.query(r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L3b java.lang.Exception -> L3d
            if (r10 == 0) goto L35
            boolean r11 = r10.moveToFirst()     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
            if (r11 == 0) goto L35
            int r11 = r10.getColumnIndex(r0)     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
            java.lang.String r11 = r10.getString(r11)     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
            r10.close()
            return r11
        L30:
            r11 = move-exception
            r1 = r10
            goto L46
        L33:
            r11 = move-exception
            goto L3f
        L35:
            if (r10 == 0) goto L45
        L37:
            r10.close()
            goto L45
        L3b:
            r11 = move-exception
            goto L46
        L3d:
            r11 = move-exception
            r10 = r1
        L3f:
            com.igexin.c.a.c.a.a(r11)     // Catch: java.lang.Throwable -> L30
            if (r10 == 0) goto L45
            goto L37
        L45:
            return r1
        L46:
            if (r1 == 0) goto L4b
            r1.close()
        L4b:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.igexin.push.core.e.f.b(android.database.sqlite.SQLiteDatabase, int):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0076 A[Catch: all -> 0x0017, TRY_LEAVE, TryCatch #0 {all -> 0x0017, blocks: (B:3:0x0002, B:5:0x000e, B:8:0x003c, B:10:0x0076, B:15:0x0019), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void d() {
        /*
            java.lang.String r0 = "-"
            java.lang.String r1 = com.igexin.push.core.e.D     // Catch: java.lang.Throwable -> L17
            java.util.UUID r2 = java.util.UUID.randomUUID()     // Catch: java.lang.Throwable -> L17
            boolean r3 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> L17
            if (r3 != 0) goto L19
            int r3 = r1.length()     // Catch: java.lang.Throwable -> L17
            r4 = 8
            if (r3 > r4) goto L3c
            goto L19
        L17:
            r1 = move-exception
            goto L82
        L19:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L17
            java.lang.String r3 = "V"
            r1.<init>(r3)     // Catch: java.lang.Throwable -> L17
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L17
            r3.<init>()     // Catch: java.lang.Throwable -> L17
            java.lang.String r4 = com.igexin.push.core.e.g     // Catch: java.lang.Throwable -> L17
            r3.append(r4)     // Catch: java.lang.Throwable -> L17
            r3.append(r2)     // Catch: java.lang.Throwable -> L17
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> L17
            java.lang.String r3 = com.igexin.c.b.a.b(r3)     // Catch: java.lang.Throwable -> L17
            r1.append(r3)     // Catch: java.lang.Throwable -> L17
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L17
        L3c:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L17
            java.lang.String r4 = "A-"
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L17
            r3.append(r1)     // Catch: java.lang.Throwable -> L17
            r3.append(r0)     // Catch: java.lang.Throwable -> L17
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L17
            r1.<init>()     // Catch: java.lang.Throwable -> L17
            long r4 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L17
            r1.append(r4)     // Catch: java.lang.Throwable -> L17
            r1.append(r2)     // Catch: java.lang.Throwable -> L17
            java.lang.String r2 = com.igexin.push.core.e.g     // Catch: java.lang.Throwable -> L17
            r1.append(r2)     // Catch: java.lang.Throwable -> L17
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L17
            java.lang.String r1 = com.igexin.c.b.a.b(r1)     // Catch: java.lang.Throwable -> L17
            r3.append(r1)     // Catch: java.lang.Throwable -> L17
            java.lang.String r1 = r3.toString()     // Catch: java.lang.Throwable -> L17
            com.igexin.push.core.e.L = r1     // Catch: java.lang.Throwable -> L17
            int r1 = r1.length()     // Catch: java.lang.Throwable -> L17
            r2 = 64
            if (r1 < r2) goto L81
            java.lang.String r1 = com.igexin.push.core.e.L     // Catch: java.lang.Throwable -> L17
            r2 = 0
            r3 = 62
            java.lang.String r1 = r1.substring(r2, r3)     // Catch: java.lang.Throwable -> L17
            com.igexin.push.core.e.L = r1     // Catch: java.lang.Throwable -> L17
        L81:
            return
        L82:
            com.igexin.c.a.c.a.a(r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "A-V"
            r1.<init>(r2)
            java.lang.String r2 = com.igexin.push.core.e.g
            r1.append(r2)
            r1.append(r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            long r2 = java.lang.System.currentTimeMillis()
            r0.append(r2)
            java.lang.String r2 = com.igexin.push.core.e.g
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.String r0 = com.igexin.c.b.a.b(r0)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            com.igexin.push.core.e.L = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.igexin.push.core.e.f.d():void");
    }

    public static /* synthetic */ void f() {
        k.b();
        String d2 = k.d();
        if (d2 == null || d2.length() <= 5) {
            k.f();
        }
    }

    private void g() {
        com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) new AnonymousClass38(), false, true);
    }

    private static void h() {
        k.b();
        String d2 = k.d();
        if (d2 == null || d2.length() <= 5) {
            k.f();
        }
    }

    private static void i() {
        String str = com.igexin.push.core.e.A;
        com.igexin.c.a.c.a.a(f6153a + "| found a duplicate cid " + com.igexin.push.core.e.A, new Object[0]);
        com.igexin.push.core.e.L = null;
        d();
        com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) a().new AnonymousClass19(com.igexin.push.core.e.L), false, true);
        a().b();
        com.igexin.push.core.e.r = 0;
        com.igexin.push.f.b.e.g().f6274a = SystemClock.elapsedRealtime();
    }

    private void j() {
        com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) new AnonymousClass31(), false, true);
    }

    private static void k(SQLiteDatabase sQLiteDatabase) {
        byte[] a2 = a(sQLiteDatabase, 1);
        if (a2 != null) {
            try {
                String str = new String(a2);
                com.igexin.push.core.e.z = str.equals(com.igexin.push.core.b.m) ? 0L : Long.parseLong(str);
            } catch (Exception e2) {
                com.igexin.c.a.c.a.a(e2);
            }
            com.igexin.c.a.c.a.a(f6153a + "|db version changed, save session = " + com.igexin.push.core.e.z, new Object[0]);
        }
    }

    private static void l(SQLiteDatabase sQLiteDatabase) {
        byte[] a2 = a(sQLiteDatabase, 20);
        if (a2 != null) {
            String str = new String(a2);
            if (str.equals(com.igexin.push.core.b.m)) {
                str = null;
            }
            com.igexin.push.core.e.B = str;
            com.igexin.push.core.e.A = str;
            com.igexin.c.a.c.a.a(f6153a + "|db version changed, save cid = " + str, new Object[0]);
        }
    }

    @Override // com.igexin.push.core.e.a
    public final void c(SQLiteDatabase sQLiteDatabase) {
        byte[] b = com.igexin.c.a.a.a.b(String.valueOf(com.igexin.push.core.e.z).getBytes(), com.igexin.push.core.e.M);
        long j2 = com.igexin.push.core.e.z;
        b(sQLiteDatabase, 1, b);
        b(sQLiteDatabase, 4, String.valueOf(com.igexin.push.core.e.t));
        b(sQLiteDatabase, 8, String.valueOf(com.igexin.push.core.e.R));
        b(sQLiteDatabase, 32, String.valueOf(com.igexin.push.core.e.U));
        b(sQLiteDatabase, 3, com.igexin.push.core.e.L);
        b(sQLiteDatabase, 12, String.valueOf(com.igexin.push.core.e.T));
        b(sQLiteDatabase, 20, com.igexin.c.a.a.a.b(com.igexin.push.core.e.A.getBytes(), com.igexin.push.core.e.M));
        b(sQLiteDatabase, 2, com.igexin.push.core.e.H);
        b(sQLiteDatabase, 25, com.igexin.c.a.a.a.b(com.igexin.push.core.e.M.getBytes(), com.igexin.c.b.a.b(com.igexin.push.core.e.l.getPackageName())));
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0051, code lost:
    
        if (com.igexin.push.core.e.M != null) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0053, code lost:
    
        r10 = com.igexin.push.core.e.D;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0055, code lost:
    
        if (r10 != null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0057, code lost:
    
        r10 = com.igexin.push.core.b.al;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0059, code lost:
    
        com.igexin.push.core.e.M = com.igexin.c.b.a.b(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005f, code lost:
    
        com.igexin.c.a.c.a.a(com.igexin.push.core.e.f.f6153a + "|storageKey = " + com.igexin.push.core.e.M, new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x007d, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004c, code lost:
    
        if (r1 == null) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void d(android.database.sqlite.SQLiteDatabase r10) {
        /*
            java.lang.String r0 = "value"
            r1 = 0
            java.lang.String r3 = "runtime"
            java.lang.String[] r4 = new java.lang.String[]{r0}     // Catch: java.lang.Throwable -> L3f java.lang.Exception -> L41
            java.lang.String r5 = "id=?"
            java.lang.String r2 = "25"
            java.lang.String[] r6 = new java.lang.String[]{r2}     // Catch: java.lang.Throwable -> L3f java.lang.Exception -> L41
            r8 = 0
            r9 = 0
            r7 = 0
            r2 = r10
            android.database.Cursor r1 = r2.query(r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L3f java.lang.Exception -> L41
            if (r1 == 0) goto L43
            boolean r10 = r1.moveToFirst()     // Catch: java.lang.Throwable -> L3f java.lang.Exception -> L41
            if (r10 == 0) goto L43
            java.lang.String r10 = new java.lang.String     // Catch: java.lang.Throwable -> L3f java.lang.Exception -> L41
            int r0 = r1.getColumnIndex(r0)     // Catch: java.lang.Throwable -> L3f java.lang.Exception -> L41
            byte[] r0 = r1.getBlob(r0)     // Catch: java.lang.Throwable -> L3f java.lang.Exception -> L41
            android.content.Context r2 = com.igexin.push.core.ServiceManager.b     // Catch: java.lang.Throwable -> L3f java.lang.Exception -> L41
            java.lang.String r2 = r2.getPackageName()     // Catch: java.lang.Throwable -> L3f java.lang.Exception -> L41
            java.lang.String r2 = com.igexin.c.b.a.b(r2)     // Catch: java.lang.Throwable -> L3f java.lang.Exception -> L41
            byte[] r0 = com.igexin.c.a.a.a.a(r0, r2)     // Catch: java.lang.Throwable -> L3f java.lang.Exception -> L41
            r10.<init>(r0)     // Catch: java.lang.Throwable -> L3f java.lang.Exception -> L41
            com.igexin.push.core.e.M = r10     // Catch: java.lang.Throwable -> L3f java.lang.Exception -> L41
            goto L43
        L3f:
            r10 = move-exception
            goto L7e
        L41:
            r10 = move-exception
            goto L49
        L43:
            if (r1 == 0) goto L4f
        L45:
            r1.close()
            goto L4f
        L49:
            com.igexin.c.a.c.a.a(r10)     // Catch: java.lang.Throwable -> L3f
            if (r1 == 0) goto L4f
            goto L45
        L4f:
            java.lang.String r10 = com.igexin.push.core.e.M
            if (r10 != 0) goto L5f
            java.lang.String r10 = com.igexin.push.core.e.D
            if (r10 != 0) goto L59
            java.lang.String r10 = "cantgetimei"
        L59:
            java.lang.String r10 = com.igexin.c.b.a.b(r10)
            com.igexin.push.core.e.M = r10
        L5f:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r0 = com.igexin.push.core.e.f.f6153a
            r10.append(r0)
            java.lang.String r0 = "|storageKey = "
            r10.append(r0)
            java.lang.String r0 = com.igexin.push.core.e.M
            r10.append(r0)
            java.lang.String r10 = r10.toString()
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            com.igexin.c.a.c.a.a(r10, r0)
            return
        L7e:
            if (r1 == 0) goto L83
            r1.close()
        L83:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.igexin.push.core.e.f.d(android.database.sqlite.SQLiteDatabase):void");
    }

    private static void f(SQLiteDatabase sQLiteDatabase) {
        String b = b(sQLiteDatabase, 2);
        if (TextUtils.isEmpty(b)) {
            return;
        }
        if (b.equals(com.igexin.push.core.b.m)) {
            b = null;
        }
        com.igexin.push.core.e.H = b;
    }

    private static void g(SQLiteDatabase sQLiteDatabase) {
        String b = b(sQLiteDatabase, 51);
        if (TextUtils.isEmpty(b) || b.length() == 13) {
            return;
        }
        if (b.equals(com.igexin.push.core.b.m)) {
            b = null;
        }
        com.igexin.push.core.e.C = b;
    }

    private static void h(SQLiteDatabase sQLiteDatabase) {
        String b = b(sQLiteDatabase, 46);
        if (TextUtils.isEmpty(b)) {
            return;
        }
        if (b.equals(com.igexin.push.core.b.m)) {
            b = null;
        }
        com.igexin.push.core.e.I = b;
    }

    private static void i(SQLiteDatabase sQLiteDatabase) {
        String b = b(sQLiteDatabase, 48);
        if (TextUtils.isEmpty(b)) {
            return;
        }
        if (b.equals(com.igexin.push.core.b.m)) {
            b = null;
        }
        com.igexin.push.core.e.K = b;
    }

    private static void j(SQLiteDatabase sQLiteDatabase) {
        String b = b(sQLiteDatabase, 3);
        if (!TextUtils.isEmpty(b)) {
            if (b.equals(com.igexin.push.core.b.m)) {
                b = null;
            }
            com.igexin.push.core.e.L = b;
        }
        String str = com.igexin.push.core.e.L;
    }

    private boolean k(String str) {
        return com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) new AnonymousClass19(str), false, true);
    }

    private void l(String str) {
        com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) new AnonymousClass35(str), false, true);
    }

    @Override // com.igexin.push.core.e.a
    public final void a(SQLiteDatabase sQLiteDatabase) {
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x03eb, code lost:
    
        if (com.igexin.push.core.e.z != 0) goto L259;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x03ed, code lost:
    
        r2 = com.igexin.push.g.k.e();
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x03f3, code lost:
    
        if (r2 == 0) goto L259;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x03f5, code lost:
    
        com.igexin.push.core.e.z = r2;
        com.igexin.c.a.b.e.a().a(new com.igexin.push.core.e.f.AnonymousClass1(r20), r12, r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0405, code lost:
    
        if (com.igexin.push.core.e.A != null) goto L264;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0407, code lost:
    
        r0 = com.igexin.push.g.k.c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x040b, code lost:
    
        if (r0 == null) goto L264;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x040d, code lost:
    
        com.igexin.push.core.e.B = r0;
        com.igexin.push.core.e.A = r0;
        com.igexin.c.a.b.e.a().a(new com.igexin.push.core.e.f.AnonymousClass12(r20), r12, r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x041f, code lost:
    
        if (com.igexin.push.core.e.A != null) goto L269;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0421, code lost:
    
        r2 = com.igexin.push.core.e.z;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0425, code lost:
    
        if (r2 == 0) goto L269;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0427, code lost:
    
        com.igexin.push.core.e.B = com.igexin.c.b.a.b(java.lang.String.valueOf(r2));
        com.igexin.push.core.e.a(com.igexin.push.core.e.z);
        com.igexin.c.a.b.e.a().a(new com.igexin.push.core.e.f.AnonymousClass23(r20), r12, r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x044a, code lost:
    
        if ("cfcd208495d565ef66e7dff9f98764da".equals(com.igexin.push.core.e.A) != false) goto L277;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x044c, code lost:
    
        r0 = com.igexin.push.core.e.A;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x044e, code lost:
    
        if (r0 == null) goto L276;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0456, code lost:
    
        if (r0.matches("([a-f]|[0-9]){32}") != false) goto L276;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0459, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x047f, code lost:
    
        if (android.text.TextUtils.isEmpty(com.igexin.push.core.e.an) != false) goto L285;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0487, code lost:
    
        if (com.igexin.push.core.b.m.equals(com.igexin.push.core.e.an) == false) goto L286;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x049b, code lost:
    
        r0 = com.igexin.push.g.k.d();
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x04a2, code lost:
    
        if (com.igexin.push.core.e.H != null) goto L292;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x04a4, code lost:
    
        if (r0 == null) goto L292;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x04aa, code lost:
    
        if (r0.length() <= 5) goto L292;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x04ac, code lost:
    
        com.igexin.push.core.e.H = r0;
        com.igexin.c.a.b.e.a().a(new com.igexin.push.core.e.f.AnonymousClass36(r20), r12, r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x04bc, code lost:
    
        if (com.igexin.push.core.e.L != null) goto L295;
     */
    /* JADX WARN: Code restructure failed: missing block: B:444:0x03e4, code lost:
    
        if (r7 != null) goto L244;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x04be, code lost:
    
        d();
        com.igexin.c.a.b.e.a().a(new com.igexin.push.core.e.f.AnonymousClass37(r20), r12, r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x04cd, code lost:
    
        r0 = com.igexin.push.core.e.d.a(com.igexin.push.core.e.l);
        r3 = r0.c();
        r2 = r3.optString("token", r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x04dd, code lost:
    
        if (r2 == null) goto L305;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x04e5, code lost:
    
        if (r2.equals(com.igexin.push.core.e.I) != false) goto L305;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x04e7, code lost:
    
        com.igexin.push.core.e.I = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x04ef, code lost:
    
        if (r3.optBoolean("isForce") == false) goto L302;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x04f1, code lost:
    
        c("");
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x04f6, code lost:
    
        r2 = com.igexin.push.core.e.I;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x04f8, code lost:
    
        if (r2 == null) goto L305;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x04fa, code lost:
    
        b(r2);
        r0.a(new org.json.JSONObject());
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0507, code lost:
    
        if (r20.b == false) goto L463;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0509, code lost:
    
        r20.b = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0511, code lost:
    
        if (android.text.TextUtils.isEmpty(com.igexin.push.core.e.M) != false) goto L310;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0513, code lost:
    
        b(r21, 25, com.igexin.c.a.a.a.b(com.igexin.push.core.e.M.getBytes(), com.igexin.c.b.a.b(com.igexin.push.core.e.l.getPackageName())));
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x052a, code lost:
    
        r2 = com.igexin.push.core.e.z;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x052e, code lost:
    
        if (r2 == 0) goto L313;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0530, code lost:
    
        b(r21, (int) r13, com.igexin.push.g.g.a(java.lang.String.valueOf(r2).getBytes()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0545, code lost:
    
        if (android.text.TextUtils.isEmpty(com.igexin.push.core.e.A) != false) goto L316;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0547, code lost:
    
        b(r21, 20, com.igexin.push.g.g.a(com.igexin.push.core.e.A.getBytes()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x055a, code lost:
    
        if (android.text.TextUtils.isEmpty(com.igexin.push.core.e.H) != false) goto L321;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0562, code lost:
    
        if (com.igexin.push.core.e.H.length() <= 5) goto L321;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0564, code lost:
    
        b(r21, 2, com.igexin.push.core.e.H);
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0570, code lost:
    
        if (android.text.TextUtils.isEmpty(com.igexin.push.core.e.L) != false) goto L324;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0572, code lost:
    
        b(r21, 3, com.igexin.push.core.e.L);
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x057e, code lost:
    
        if (android.text.TextUtils.isEmpty(com.igexin.push.core.e.I) != false) goto L327;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0580, code lost:
    
        b(r21, 46, com.igexin.push.core.e.I);
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x058d, code lost:
    
        if (android.text.TextUtils.isEmpty(com.igexin.push.core.e.C) != false) goto L330;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x058f, code lost:
    
        b(r21, 51, com.igexin.push.core.e.C);
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x059c, code lost:
    
        if (android.text.TextUtils.isEmpty(com.igexin.push.core.e.K) != false) goto L464;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x059e, code lost:
    
        b(r21, 48, com.igexin.push.core.e.K);
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x05a5, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0489, code lost:
    
        com.igexin.push.core.e.an = com.igexin.c.b.a.a();
        com.igexin.c.a.b.e.a().a(new com.igexin.push.core.e.f.AnonymousClass34(r20), r12, r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x045f, code lost:
    
        if (com.igexin.push.core.e.z == 0) goto L280;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x03c7, code lost:
    
        if (r7 != null) goto L244;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0461, code lost:
    
        a().a(com.igexin.push.core.e.z);
        com.igexin.push.core.e.B = com.igexin.push.core.e.A;
        com.igexin.push.g.k.g();
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0472, code lost:
    
        r2 = null;
        com.igexin.push.core.e.B = null;
        com.igexin.push.core.e.A = com.igexin.push.core.b.m;
        com.igexin.push.core.e.z = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x03c9, code lost:
    
        r7.close();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:452:0x05a8  */
    /* JADX WARN: Type inference failed for: r0v18, types: [com.igexin.c.a.b.e, com.igexin.c.a.d.g] */
    /* JADX WARN: Type inference failed for: r0v55, types: [com.igexin.c.a.b.e, com.igexin.c.a.d.g] */
    /* JADX WARN: Type inference failed for: r0v56, types: [com.igexin.c.a.b.e, com.igexin.c.a.d.g] */
    /* JADX WARN: Type inference failed for: r0v64, types: [com.igexin.c.a.b.e, com.igexin.c.a.d.g] */
    /* JADX WARN: Type inference failed for: r0v66, types: [com.igexin.c.a.b.e, com.igexin.c.a.d.g] */
    /* JADX WARN: Type inference failed for: r0v68, types: [com.igexin.c.a.b.e, com.igexin.c.a.d.g] */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    @Override // com.igexin.push.core.e.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(android.database.sqlite.SQLiteDatabase r21) {
        /*
            Method dump skipped, instructions count: 1518
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.igexin.push.core.e.f.b(android.database.sqlite.SQLiteDatabase):void");
    }

    public final boolean c() {
        return com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) new com.igexin.push.b.d() { // from class: com.igexin.push.core.e.f.40
            @Override // com.igexin.push.b.d
            public final void a_() {
                f.a();
                f.b(this.d, 2, com.igexin.push.core.e.H);
                f.b(this.d, 1, f.g(String.valueOf(com.igexin.push.core.e.z)));
                f.b(this.d, 20, f.g(com.igexin.push.core.e.A));
                f.b(this.d, 3, com.igexin.push.core.e.L);
                f.f();
            }
        }, false, true);
    }

    public final void e(long j2) {
        if (com.igexin.push.core.e.ay != j2) {
            com.igexin.push.core.e.ay = j2;
            com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) new com.igexin.push.b.d() { // from class: com.igexin.push.core.e.f.32
                @Override // com.igexin.push.b.d
                public final void a_() throws Exception {
                    f.a();
                    f.b(this.d, 65, String.valueOf(com.igexin.push.core.e.ay));
                }
            }, false, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(SQLiteDatabase sQLiteDatabase, int i2, String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", Integer.valueOf(i2));
        contentValues.put("value", str);
        sQLiteDatabase.replace(com.igexin.push.core.b.Y, null, contentValues);
    }

    private boolean c(int i2) {
        if (com.igexin.push.core.e.J == i2) {
            return false;
        }
        com.igexin.push.core.e.J = i2;
        return com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) new AnonymousClass24(), false, true);
    }

    private void e(SQLiteDatabase sQLiteDatabase) {
        this.b = true;
        d(sQLiteDatabase);
        byte[] a2 = a(sQLiteDatabase, 1);
        if (a2 != null) {
            try {
                String str = new String(a2);
                com.igexin.push.core.e.z = str.equals(com.igexin.push.core.b.m) ? 0L : Long.parseLong(str);
            } catch (Exception e2) {
                com.igexin.c.a.c.a.a(e2);
            }
            com.igexin.c.a.c.a.a(f6153a + "|db version changed, save session = " + com.igexin.push.core.e.z, new Object[0]);
        }
        byte[] a3 = a(sQLiteDatabase, 20);
        if (a3 != null) {
            String str2 = new String(a3);
            if (str2.equals(com.igexin.push.core.b.m)) {
                str2 = null;
            }
            com.igexin.push.core.e.B = str2;
            com.igexin.push.core.e.A = str2;
            com.igexin.c.a.c.a.a(f6153a + "|db version changed, save cid = " + str2, new Object[0]);
        }
        String b = b(sQLiteDatabase, 3);
        if (!TextUtils.isEmpty(b)) {
            if (b.equals(com.igexin.push.core.b.m)) {
                b = null;
            }
            com.igexin.push.core.e.L = b;
        }
        String str3 = com.igexin.push.core.e.L;
        String b2 = b(sQLiteDatabase, 2);
        if (!TextUtils.isEmpty(b2)) {
            if (b2.equals(com.igexin.push.core.b.m)) {
                b2 = null;
            }
            com.igexin.push.core.e.H = b2;
        }
        String b3 = b(sQLiteDatabase, 46);
        if (!TextUtils.isEmpty(b3)) {
            if (b3.equals(com.igexin.push.core.b.m)) {
                b3 = null;
            }
            com.igexin.push.core.e.I = b3;
        }
        String b4 = b(sQLiteDatabase, 48);
        if (!TextUtils.isEmpty(b4)) {
            if (b4.equals(com.igexin.push.core.b.m)) {
                b4 = null;
            }
            com.igexin.push.core.e.K = b4;
        }
        String b5 = b(sQLiteDatabase, 51);
        if (TextUtils.isEmpty(b5) || b5.length() == 13) {
            return;
        }
        com.igexin.push.core.e.C = b5.equals(com.igexin.push.core.b.m) ? null : b5;
    }

    private boolean g(long j2) {
        if (com.igexin.push.core.e.T == j2) {
            return false;
        }
        com.igexin.push.core.e.T = j2;
        com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) new com.igexin.push.b.d() { // from class: com.igexin.push.core.e.f.7
            @Override // com.igexin.push.b.d
            public final void a_() {
                f.a();
                f.b(this.d, 12, String.valueOf(com.igexin.push.core.e.T));
            }
        }, false, true);
        return true;
    }

    private boolean h(long j2) {
        if (com.igexin.push.core.e.X == j2) {
            return false;
        }
        com.igexin.push.core.e.X = j2;
        return com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) new AnonymousClass11(), false, true);
    }

    private boolean i(long j2) {
        if (com.igexin.push.core.e.U == j2) {
            return false;
        }
        com.igexin.push.core.e.U = j2;
        return com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) new com.igexin.push.b.d() { // from class: com.igexin.push.core.e.f.20
            @Override // com.igexin.push.b.d
            public final void a_() {
                f.a();
                f.b(this.d, 32, String.valueOf(com.igexin.push.core.e.U));
            }
        }, false, true);
    }

    private boolean j(long j2) {
        if (com.igexin.push.core.e.c == j2) {
            return false;
        }
        com.igexin.push.core.e.c = j2;
        return com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) new AnonymousClass28(), false, true);
    }

    public final boolean d(long j2) {
        if (com.igexin.push.core.e.aw == j2) {
            return false;
        }
        com.igexin.push.core.e.aw = j2;
        return com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) new com.igexin.push.b.d() { // from class: com.igexin.push.core.e.f.30
            @Override // com.igexin.push.b.d
            public final void a_() throws Exception {
                f.a();
                f.b(this.d, 63, String.valueOf(com.igexin.push.core.e.aw));
            }
        }, false, true);
    }

    public final void f(String str) {
        if (str.equals(com.igexin.push.core.e.aN)) {
            return;
        }
        com.igexin.push.core.e.aN = str;
        com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) new com.igexin.push.b.d() { // from class: com.igexin.push.core.e.f.33
            @Override // com.igexin.push.b.d
            public final void a_() throws Exception {
                f.a();
                f.b(this.d, 68, com.igexin.push.core.e.aN);
                f.a();
                f.b(this.d, 69, com.igexin.push.core.e.aN);
            }
        }, false, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(SQLiteDatabase sQLiteDatabase, int i2, byte[] bArr) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", Integer.valueOf(i2));
        contentValues.put("value", bArr);
        sQLiteDatabase.replace(com.igexin.push.core.b.Y, null, contentValues);
    }

    private boolean f(long j2) {
        if (j2 == com.igexin.push.core.e.R) {
            return false;
        }
        com.igexin.push.core.e.R = j2;
        return com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) new AnonymousClass39(), false, true);
    }

    public static /* synthetic */ byte[] g(String str) {
        return g.a(str.getBytes());
    }

    private static byte[] h(String str) {
        return g.a(str.getBytes());
    }

    private boolean i(String str) {
        com.igexin.push.core.e.C = str;
        return com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) new AnonymousClass4(), false, true);
    }

    private boolean j(String str) {
        if (str.equals(com.igexin.push.core.e.V)) {
            return false;
        }
        com.igexin.push.core.e.V = str;
        com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) new AnonymousClass9(), false, true);
        return true;
    }

    public final boolean c(long j2) {
        if (com.igexin.push.core.e.Q == j2) {
            return false;
        }
        com.igexin.push.core.e.Q = j2;
        return com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) new com.igexin.push.b.d() { // from class: com.igexin.push.core.e.f.21
            @Override // com.igexin.push.b.d
            public final void a_() {
                if (this.d != null) {
                    f.a();
                    f.b(this.d, 6, String.valueOf(com.igexin.push.core.e.Q));
                }
            }
        }, false, true);
    }

    public final boolean d(String str) {
        if (str.equals(com.igexin.push.core.e.Z)) {
            return false;
        }
        com.igexin.push.core.e.Z = str;
        return com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) new com.igexin.push.b.d() { // from class: com.igexin.push.core.e.f.13
            @Override // com.igexin.push.b.d
            public final void a_() {
                f.a();
                f.b(this.d, 17, String.valueOf(com.igexin.push.core.e.Z));
            }
        }, false, true);
    }

    public final boolean e(final String str) {
        com.igexin.push.core.e.d = str.equals(com.igexin.push.core.b.m) ? null : str;
        return com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) new com.igexin.push.b.d() { // from class: com.igexin.push.core.e.f.29
            @Override // com.igexin.push.b.d
            public final void a_() throws Exception {
                f.a();
                f.b(this.d, 61, g.a(str.getBytes()));
            }
        }, false, true);
    }

    public final void a(boolean z2) {
        com.igexin.push.core.e.W = z2;
        com.igexin.c.a.c.a.a(z2);
        com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) new com.igexin.push.b.d() { // from class: com.igexin.push.core.e.f.10
            @Override // com.igexin.push.b.d
            public final void a_() {
                f.a();
                f.b(this.d, 15, String.valueOf(com.igexin.push.core.e.W));
            }
        }, false, true);
    }

    public final boolean b() {
        com.igexin.push.core.e.z = 0L;
        com.igexin.push.core.e.A = com.igexin.push.core.b.m;
        d();
        return c();
    }

    public final boolean c(String str) {
        com.igexin.push.core.e.K = str;
        return com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) new com.igexin.push.b.d() { // from class: com.igexin.push.core.e.f.6
            @Override // com.igexin.push.b.d
            public final void a_() {
                f.a();
                f.b(this.d, 48, com.igexin.push.core.e.K);
            }
        }, false, true);
    }

    public final boolean a(int i2) {
        com.igexin.push.core.e.ab = i2;
        return com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) new com.igexin.push.b.d() { // from class: com.igexin.push.core.e.f.14
            @Override // com.igexin.push.b.d
            public final void a_() {
                f.a();
                f.b(this.d, 18, String.valueOf(com.igexin.push.core.e.ab));
            }
        }, false, true);
    }

    public final boolean b(int i2) {
        if (com.igexin.push.core.e.aA == i2) {
            return false;
        }
        com.igexin.push.core.e.aA = i2;
        return com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) new com.igexin.push.b.d() { // from class: com.igexin.push.core.e.f.22
            @Override // com.igexin.push.b.d
            public final void a_() {
                f.a();
                f.b(this.d, 47, String.valueOf(com.igexin.push.core.e.aA));
            }
        }, false, true);
    }

    public final boolean c(final String str, final boolean z2) {
        if (str == null) {
            return false;
        }
        String str2 = str.equals(com.igexin.push.core.b.m) ? null : str;
        if (z2 && !TextUtils.equals(com.igexin.push.core.e.au, str)) {
            com.igexin.push.core.e.au = str2;
        } else {
            if (z2 || TextUtils.equals(com.igexin.push.core.e.at, str)) {
                return false;
            }
            com.igexin.push.core.e.at = str2;
        }
        com.igexin.c.a.c.a.a(f6153a + "|saveLastRedirectCmList isMobile = " + z2 + ", lastRedirectCmList = " + str, new Object[0]);
        return com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) new com.igexin.push.b.d() { // from class: com.igexin.push.core.e.f.26
            @Override // com.igexin.push.b.d
            public final void a_() throws Exception {
                f.a();
                f.b(this.d, z2 ? 50 : 49, f.g(str));
            }
        }, false, true);
    }

    public final boolean a(long j2) {
        com.igexin.push.core.e.a(j2);
        return com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) new com.igexin.push.b.d() { // from class: com.igexin.push.core.e.f.2
            @Override // com.igexin.push.b.d
            public final void a_() {
                f.a();
                f.b(this.d, 1, g.a(String.valueOf(com.igexin.push.core.e.z).getBytes()));
                f.a();
                f.b(this.d, 20, f.g(com.igexin.push.core.e.A));
                k.b();
            }
        }, false, true);
    }

    public final boolean b(final long j2) {
        com.igexin.push.core.e.ao = j2;
        com.igexin.c.a.c.a.a(f6153a + "|save idc config failed time : " + j2, new Object[0]);
        return com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) new com.igexin.push.b.d() { // from class: com.igexin.push.core.e.f.8
            @Override // com.igexin.push.b.d
            public final void a_() {
                f.a();
                f.b(this.d, 21, String.valueOf(j2));
            }
        }, false, true);
    }

    public final boolean a(String str) {
        com.igexin.push.core.e.H = str;
        return com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) new com.igexin.push.b.d() { // from class: com.igexin.push.core.e.f.3
            @Override // com.igexin.push.b.d
            public final void a_() {
                f.a();
                f.b(this.d, 2, com.igexin.push.core.e.H);
                String d2 = k.d();
                if (d2 == null || d2.length() <= 5) {
                    k.f();
                }
            }
        }, false, true);
    }

    public final boolean b(String str) {
        com.igexin.push.core.e.I = str;
        return com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) new com.igexin.push.b.d() { // from class: com.igexin.push.core.e.f.5
            @Override // com.igexin.push.b.d
            public final void a_() {
                f.a();
                f.b(this.d, 46, com.igexin.push.core.e.I);
            }
        }, false, true);
    }

    private boolean a(String str, String str2) {
        return com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) new AnonymousClass27(str, str2), false, true);
    }

    public final boolean b(final String str, boolean z2) {
        com.igexin.c.a.b.e a2;
        com.igexin.push.b.d dVar;
        if (str == null) {
            return false;
        }
        if (z2) {
            if (!str.equals(com.igexin.push.core.e.ap)) {
                com.igexin.push.core.e.ap = str.equals(com.igexin.push.core.b.m) ? null : str;
                a2 = com.igexin.c.a.b.e.a();
                dVar = new com.igexin.push.b.d() { // from class: com.igexin.push.core.e.f.17
                    @Override // com.igexin.push.b.d
                    public final void a_() throws Exception {
                        f.a();
                        f.b(this.d, 23, f.g(str));
                    }
                };
                return a2.a((com.igexin.c.a.d.f) dVar, false, true);
            }
            return false;
        }
        if (!str.equals(com.igexin.push.core.e.aq)) {
            com.igexin.push.core.e.aq = str.equals(com.igexin.push.core.b.m) ? null : str;
            a2 = com.igexin.c.a.b.e.a();
            dVar = new com.igexin.push.b.d() { // from class: com.igexin.push.core.e.f.18
                @Override // com.igexin.push.b.d
                public final void a_() throws Exception {
                    f.a();
                    f.b(this.d, 22, f.g(str));
                }
            };
            return a2.a((com.igexin.c.a.d.f) dVar, false, true);
        }
        return false;
    }

    private boolean a(String str, String str2, long j2) {
        com.igexin.push.core.e.z = j2;
        if (TextUtils.isEmpty(com.igexin.push.core.e.H)) {
            com.igexin.push.core.e.H = str2;
        }
        com.igexin.push.core.e.A = str;
        return c();
    }

    public final boolean b(final boolean z2) {
        return com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) new com.igexin.push.b.d() { // from class: com.igexin.push.core.e.f.25
            @Override // com.igexin.push.b.d
            public final void a_() {
                f.a();
                f.b(this.d, 40, String.valueOf(z2));
            }
        }, false, true);
    }

    public final boolean a(final String str, boolean z2) {
        com.igexin.c.a.b.e a2;
        com.igexin.push.b.d dVar;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (z2) {
            if (!str.equals(com.igexin.push.core.e.ar)) {
                com.igexin.push.core.e.ar = str.equals(com.igexin.push.core.b.m) ? null : str;
                a2 = com.igexin.c.a.b.e.a();
                dVar = new com.igexin.push.b.d() { // from class: com.igexin.push.core.e.f.15
                    @Override // com.igexin.push.b.d
                    public final void a_() throws Exception {
                        f.a();
                        f.b(this.d, 31, f.g(str));
                    }
                };
                return a2.a((com.igexin.c.a.d.f) dVar, false, true);
            }
            return false;
        }
        if (!str.equals(com.igexin.push.core.e.as)) {
            com.igexin.push.core.e.as = str.equals(com.igexin.push.core.b.m) ? null : str;
            a2 = com.igexin.c.a.b.e.a();
            dVar = new com.igexin.push.b.d() { // from class: com.igexin.push.core.e.f.16
                @Override // com.igexin.push.b.d
                public final void a_() throws Exception {
                    f.a();
                    f.b(this.d, 30, f.g(str));
                }
            };
            return a2.a((com.igexin.c.a.d.f) dVar, false, true);
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0048, code lost:
    
        if (r10 == null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x003b, code lost:
    
        if (r10 != null) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x003d, code lost:
    
        r10.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x004b, code lost:
    
        return null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004e  */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static byte[] a(android.database.sqlite.SQLiteDatabase r10, int r11) {
        /*
            java.lang.String r0 = "value"
            r1 = 0
            java.lang.String r3 = "runtime"
            java.lang.String[] r4 = new java.lang.String[]{r0}     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L43
            java.lang.String r2 = "id="
            java.lang.String r11 = java.lang.String.valueOf(r11)     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L43
            java.lang.String r5 = r2.concat(r11)     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L43
            r8 = 0
            r9 = 0
            r6 = 0
            r7 = 0
            r2 = r10
            android.database.Cursor r10 = r2.query(r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L43
            if (r10 == 0) goto L3b
            boolean r11 = r10.moveToFirst()     // Catch: java.lang.Throwable -> L36 java.lang.Exception -> L39
            if (r11 == 0) goto L3b
            int r11 = r10.getColumnIndex(r0)     // Catch: java.lang.Throwable -> L36 java.lang.Exception -> L39
            byte[] r11 = r10.getBlob(r11)     // Catch: java.lang.Throwable -> L36 java.lang.Exception -> L39
            java.lang.String r0 = com.igexin.push.core.e.M     // Catch: java.lang.Throwable -> L36 java.lang.Exception -> L39
            byte[] r11 = com.igexin.c.a.a.a.a(r11, r0)     // Catch: java.lang.Throwable -> L36 java.lang.Exception -> L39
            r10.close()
            return r11
        L36:
            r11 = move-exception
            r1 = r10
            goto L4c
        L39:
            r11 = move-exception
            goto L45
        L3b:
            if (r10 == 0) goto L4b
        L3d:
            r10.close()
            goto L4b
        L41:
            r11 = move-exception
            goto L4c
        L43:
            r11 = move-exception
            r10 = r1
        L45:
            com.igexin.c.a.c.a.a(r11)     // Catch: java.lang.Throwable -> L36
            if (r10 == 0) goto L4b
            goto L3d
        L4b:
            return r1
        L4c:
            if (r1 == 0) goto L51
            r1.close()
        L51:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.igexin.push.core.e.f.a(android.database.sqlite.SQLiteDatabase, int):byte[]");
    }
}
