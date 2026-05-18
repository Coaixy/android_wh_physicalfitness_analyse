package com.tianmu.c.h;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import com.tianmu.TianmuSDK;
import com.tianmu.c.h.e.f;
import com.tianmu.c.h.e.h;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a {
    private static a b;

    /* renamed from: a, reason: collision with root package name */
    private com.tianmu.c.h.c.a f10633a;

    /* renamed from: com.tianmu.c.h.a$a, reason: collision with other inner class name */
    public class RunnableC1083a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final List f10634a;
        final String b;
        final a c;

        public RunnableC1083a(a aVar, List list, String str) {
            this.c = aVar;
            this.f10634a = list;
            this.b = str;
        }

        /* JADX WARN: Code restructure failed: missing block: B:24:0x0033, code lost:
        
            r2.setTransactionSuccessful();
         */
        /* JADX WARN: Removed duplicated region for block: B:53:0x0088  */
        /* JADX WARN: Removed duplicated region for block: B:55:? A[SYNTHETIC] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() {
            /*
                r9 = this;
                com.tianmu.c.h.a r0 = r9.c
                com.tianmu.c.h.c.a r0 = r0.a()
                r1 = 0
                android.database.sqlite.SQLiteDatabase r2 = r0.c()     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4f
                r2.beginTransaction()     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L31
                r3 = 0
            Lf:
                java.util.List r4 = r9.f10634a     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L31
                int r4 = r4.size()     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L31
                if (r3 >= r4) goto L33
                java.util.List r4 = r9.f10634a     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L31
                java.lang.Object r4 = r4.get(r3)     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L31
                android.content.ContentValues r4 = (android.content.ContentValues) r4     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L31
                java.lang.String r5 = r9.b     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L31
                long r4 = r2.replace(r5, r1, r4)     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L31
                r6 = 0
                int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                if (r4 > 0) goto L2c
                goto L36
            L2c:
                int r3 = r3 + 1
                goto Lf
            L2f:
                r1 = move-exception
                goto L71
            L31:
                r1 = move-exception
                goto L53
            L33:
                r2.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L31
            L36:
                java.util.List r1 = r9.f10634a
                r1.clear()
                boolean r1 = r2.inTransaction()
                if (r1 == 0) goto L6d
                r2.endTransaction()     // Catch: java.lang.Exception -> L45
                goto L6d
            L45:
                r1 = move-exception
                r1.printStackTrace()
                goto L6d
            L4a:
                r2 = move-exception
                r8 = r2
                r2 = r1
                r1 = r8
                goto L71
            L4f:
                r2 = move-exception
                r8 = r2
                r2 = r1
                r1 = r8
            L53:
                r1.printStackTrace()     // Catch: java.lang.Throwable -> L2f
                java.util.List r1 = r9.f10634a
                r1.clear()
                if (r2 == 0) goto L6b
                boolean r1 = r2.inTransaction()
                if (r1 == 0) goto L6b
                r2.endTransaction()     // Catch: java.lang.Exception -> L67
                goto L6b
            L67:
                r1 = move-exception
                r1.printStackTrace()
            L6b:
                if (r0 == 0) goto L70
            L6d:
                r0.a()
            L70:
                return
            L71:
                java.util.List r3 = r9.f10634a
                r3.clear()
                if (r2 == 0) goto L86
                boolean r3 = r2.inTransaction()
                if (r3 == 0) goto L86
                r2.endTransaction()     // Catch: java.lang.Exception -> L82
                goto L86
            L82:
                r2 = move-exception
                r2.printStackTrace()
            L86:
                if (r0 == 0) goto L8b
                r0.a()
            L8b:
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tianmu.c.h.a.RunnableC1083a.run():void");
        }
    }

    public class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final String f10635a;
        final String[] b;
        final String c;
        final String[] d;
        final String e;
        final h f;
        final a g;

        public b(a aVar, String str, String[] strArr, String str2, String[] strArr2, String str3, h hVar) {
            this.g = aVar;
            this.f10635a = str;
            this.b = strArr;
            this.c = str2;
            this.d = strArr2;
            this.e = str3;
            this.f = hVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.tianmu.c.h.c.a a2 = this.g.a();
            try {
                try {
                    Cursor query = a2.b().query(this.f10635a, this.b, this.c, this.d, null, null, this.e);
                    if (query == null || query.getCount() <= 0) {
                        this.f.b();
                    } else {
                        while (query.moveToNext()) {
                            this.f.a(query);
                        }
                    }
                    if (query != null) {
                        query.close();
                    }
                    this.f.a();
                } catch (Exception e) {
                    e.printStackTrace();
                    this.f.a();
                    if (a2 == null) {
                        return;
                    }
                }
                a2.a();
            } catch (Throwable th) {
                if (a2 != null) {
                    a2.a();
                }
                throw th;
            }
        }
    }

    public class c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final String f10636a;
        final ContentValues b;
        final String c;
        final String[] d;
        final a e;

        public c(a aVar, String str, ContentValues contentValues, String str2, String[] strArr) {
            this.e = aVar;
            this.f10636a = str;
            this.b = contentValues;
            this.c = str2;
            this.d = strArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.tianmu.c.h.c.a a2 = this.e.a();
            try {
                try {
                    a2.b().update(this.f10636a, this.b, this.c, this.d);
                } catch (Exception e) {
                    e.printStackTrace();
                    if (a2 == null) {
                        return;
                    }
                }
                a2.a();
            } catch (Throwable th) {
                if (a2 != null) {
                    a2.a();
                }
                throw th;
            }
        }
    }

    public class d implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final String f10637a;
        final String b;
        final String[] c;
        final f d;
        final a e;

        public d(a aVar, String str, String str2, String[] strArr, f fVar) {
            this.e = aVar;
            this.f10637a = str;
            this.b = str2;
            this.c = strArr;
            this.d = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.tianmu.c.h.c.a a2 = this.e.a();
            try {
                try {
                    a2.b().delete(this.f10637a, this.b, this.c);
                    f fVar = this.d;
                    if (fVar != null) {
                        fVar.b();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    if (a2 == null) {
                        return;
                    }
                }
                a2.a();
            } catch (Throwable th) {
                if (a2 != null) {
                    a2.a();
                }
                throw th;
            }
        }
    }

    public class e implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final String f10638a;
        final String[] b;
        final a c;

        public e(a aVar, String str, String[] strArr) {
            this.c = aVar;
            this.f10638a = str;
            this.b = strArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.tianmu.c.h.c.a a2 = this.c.a();
            try {
                try {
                    a2.b().execSQL(this.f10638a, this.b);
                } catch (Exception e) {
                    e.printStackTrace();
                    if (a2 == null) {
                        return;
                    }
                }
                a2.a();
            } catch (Throwable th) {
                if (a2 != null) {
                    a2.a();
                }
                throw th;
            }
        }
    }

    private a() {
    }

    public static a b() {
        if (b == null) {
            synchronized (a.class) {
                try {
                    if (b == null) {
                        b = new a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return b;
    }

    public com.tianmu.c.h.c.a a() {
        com.tianmu.c.h.c.a aVar;
        synchronized (this) {
            if (TianmuSDK.getInstance().getContext() != null) {
                try {
                    this.f10633a = com.tianmu.c.h.c.a.a(TianmuSDK.getInstance().getContext(), 8);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            aVar = this.f10633a;
        }
        return aVar;
    }

    public void a(String str, String str2, String[] strArr) {
        a(str, str2, strArr, (f) null);
    }

    public void a(String str, String str2, String[] strArr, ContentValues contentValues) {
        com.tianmu.c.l.f.e().c().execute(new c(this, str, contentValues, str2, strArr));
    }

    public void a(String str, String str2, String[] strArr, f fVar) {
        com.tianmu.c.l.f.e().c().execute(new d(this, str, str2, strArr, fVar));
    }

    public void a(String str, String str2, String[] strArr, String str3, h hVar) {
        a(str, null, str2, strArr, str3, hVar);
    }

    public void a(String str, List<ContentValues> list) {
        if (TextUtils.isEmpty(str) || list == null || list.size() <= 0) {
            return;
        }
        com.tianmu.c.l.f.e().c().execute(new RunnableC1083a(this, list, str));
    }

    public void a(String str, String[] strArr) {
        com.tianmu.c.l.f.e().c().execute(new e(this, str, strArr));
    }

    public void a(String str, String[] strArr, String str2, String[] strArr2, String str3, h hVar) {
        com.tianmu.c.l.f.e().c().execute(new b(this, str, strArr, str2, strArr2, str3, hVar));
    }
}
