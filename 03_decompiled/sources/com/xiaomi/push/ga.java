package com.xiaomi.push;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.xiaomi.push.ag;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ga {

    /* renamed from: a, reason: collision with other field name */
    private static ag f517a = new ag(true);

    /* renamed from: a, reason: collision with root package name */
    private static volatile int f12226a = -1;

    /* renamed from: a, reason: collision with other field name */
    private static long f516a = System.currentTimeMillis();

    /* renamed from: a, reason: collision with other field name */
    private static final Object f519a = new Object();

    /* renamed from: a, reason: collision with other field name */
    private static List<a> f521a = Collections.synchronizedList(new ArrayList());

    /* renamed from: a, reason: collision with other field name */
    private static String f520a = "";

    /* renamed from: a, reason: collision with other field name */
    private static com.xiaomi.push.providers.a f518a = null;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public int f12228a;

        /* renamed from: a, reason: collision with other field name */
        public long f522a;

        /* renamed from: a, reason: collision with other field name */
        public String f523a;
        public int b;

        /* renamed from: b, reason: collision with other field name */
        public long f524b;

        /* renamed from: b, reason: collision with other field name */
        public String f525b;

        public a(String str, long j, int i, int i2, String str2, long j2) {
            this.f523a = str;
            this.f522a = j;
            this.f12228a = i;
            this.b = i2;
            this.f525b = str2;
            this.f524b = j2;
        }

        public boolean a(a aVar) {
            return TextUtils.equals(aVar.f523a, this.f523a) && TextUtils.equals(aVar.f525b, this.f525b) && aVar.f12228a == this.f12228a && aVar.b == this.b && Math.abs(aVar.f522a - this.f522a) <= 5000;
        }
    }

    public static int a(Context context) {
        if (f12226a == -1) {
            f12226a = b(context);
        }
        return f12226a;
    }

    private static int b(Context context) {
        aw m227a = av.m227a();
        if (m227a == null) {
            return -1;
        }
        return m227a.a();
    }

    public static int a(String str) {
        try {
            return str.getBytes("UTF-8").length;
        } catch (UnsupportedEncodingException unused) {
            return str.getBytes().length;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(Context context, List<a> list) {
        try {
            synchronized (com.xiaomi.push.providers.a.f889a) {
                try {
                    SQLiteDatabase writableDatabase = m535a(context).getWritableDatabase();
                    writableDatabase.beginTransaction();
                    try {
                        for (a aVar : list) {
                            ContentValues contentValues = new ContentValues();
                            contentValues.put("package_name", aVar.f523a);
                            contentValues.put("message_ts", Long.valueOf(aVar.f522a));
                            contentValues.put("network_type", Integer.valueOf(aVar.f12228a));
                            contentValues.put("bytes", Long.valueOf(aVar.f524b));
                            contentValues.put("rcv", Integer.valueOf(aVar.b));
                            contentValues.put("imsi", aVar.f525b);
                            writableDatabase.insert(com.umeng.analytics.pro.f.F, null, contentValues);
                        }
                        writableDatabase.setTransactionSuccessful();
                        writableDatabase.endTransaction();
                    } catch (Throwable th) {
                        writableDatabase.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            com.xiaomi.channel.commonutils.logger.b.a(th3);
        }
    }

    private static long a(int i, long j, boolean z, long j2, boolean z2) {
        if (z && z2) {
            long j3 = f516a;
            f516a = j2;
            if (j2 - j3 > 30000 && j > 1024) {
                return j * 2;
            }
        }
        return (j * (i == 0 ? 13 : 11)) / 10;
    }

    /* renamed from: a, reason: collision with other method in class */
    private static com.xiaomi.push.providers.a m535a(Context context) {
        com.xiaomi.push.providers.a aVar = f518a;
        if (aVar != null) {
            return aVar;
        }
        com.xiaomi.push.providers.a aVar2 = new com.xiaomi.push.providers.a(context);
        f518a = aVar2;
        return aVar2;
    }

    /* renamed from: a, reason: collision with other method in class */
    private static synchronized String m536a(Context context) {
        synchronized (ga.class) {
            if (TextUtils.isEmpty(f520a)) {
                return "";
            }
            return f520a;
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public static void m538a(Context context) {
        f12226a = b(context);
    }

    private static void a(final Context context, String str, long j, boolean z, long j2) {
        int a2;
        boolean isEmpty;
        if (context == null || TextUtils.isEmpty(str) || !"com.xiaomi.xmsf".equals(context.getPackageName()) || "com.xiaomi.xmsf".equals(str) || -1 == (a2 = a(context))) {
            return;
        }
        synchronized (f519a) {
            try {
                isEmpty = f521a.isEmpty();
                a(new a(str, j2, a2, z ? 1 : 0, a2 == 0 ? m536a(context) : "", j));
            } catch (Throwable th) {
                throw th;
            }
        }
        if (isEmpty) {
            f517a.a(new ag.b() { // from class: com.xiaomi.push.ga.1
                @Override // com.xiaomi.push.ag.b
                public final void b() {
                    ArrayList arrayList;
                    synchronized (ga.f519a) {
                        arrayList = new ArrayList(ga.f521a);
                        ga.f521a.clear();
                    }
                    ga.b(context, arrayList);
                }
            }, 5000L);
        }
    }

    public static void a(Context context, String str, long j, boolean z, boolean z2, long j2) {
        a(context, str, a(a(context), j, z, j2, z2), z, j2);
    }

    private static void a(a aVar) {
        for (a aVar2 : f521a) {
            if (aVar2.a(aVar)) {
                aVar2.f524b += aVar.f524b;
                return;
            }
        }
        f521a.add(aVar);
    }

    /* renamed from: a, reason: collision with other method in class */
    public static synchronized void m539a(String str) {
        synchronized (ga.class) {
            if (!j.m714d() && !TextUtils.isEmpty(str)) {
                f520a = str;
            }
        }
    }
}
