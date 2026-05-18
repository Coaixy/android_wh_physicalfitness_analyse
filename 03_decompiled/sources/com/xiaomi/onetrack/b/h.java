package com.xiaomi.onetrack.b;

import android.content.ContentValues;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.xiaomi.onetrack.util.p;
import ijiami_1011.s.s.s;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    private static final String f11924a = s.d(new byte[]{115, 89, 15, 87, 90, 81, 37, 7, Byte.MAX_VALUE, 81, 89, 7, 87, 83, 19}, "06a136");
    private static final int e = 100;
    private g b;
    private ConcurrentHashMap<String, l> c;
    private ConcurrentHashMap<String, Boolean> d;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private static final h f11925a = new h(null);

        private a() {
        }
    }

    private h() {
        this.c = new ConcurrentHashMap<>();
        this.d = new ConcurrentHashMap<>();
        this.b = new g(com.xiaomi.onetrack.f.a.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int b(JSONObject jSONObject) {
        try {
            int optInt = jSONObject.optInt(s.d(new byte[]{Ascii.DC2, 2, 88, 70, 13, 87}, "ac56a2"), 100);
            if (optInt < 0 || optInt > 100) {
                return 100;
            }
            return optInt;
        } catch (Exception e2) {
            p.a(f11924a, s.d(new byte[]{2, 4, Ascii.ETB, 112, 94, 95, 12, 10, 92, 99, 86, 11, Ascii.NAK, 13, 6, 19, 116, 74, 2, 0, 66, 68, 94, 9, 11, 91}, "eac312") + e2.getMessage());
            return 100;
        }
    }

    public double a(String str, String str2, String str3, double d) {
        try {
            JSONObject c = c(str, str2);
            if (c != null) {
                return c.getDouble(str3);
            }
            p.a(f11924a, s.d(new byte[]{90, 10, 91, 95, 94, 82, 65, 11, 93, 68, Ascii.ETB, 7, 79, 4, 92, 85, 86, 87, 13, 0, Ascii.RS, 16, 66, Ascii.NAK, 92, 69, 81, 92, 81, 84, Ascii.DC4, 9, 70, 16, 65, 7, 85, 16, 80}, "9e5975"));
            return d;
        } catch (Exception e2) {
            p.b(f11924a, s.d(new byte[]{81, 6, 69, 117, 93, Ascii.SYN, 3, 9, 87, 10, Ascii.ETB}, "6c112c") + e2.toString());
            return d;
        }
    }

    public String c(String str) {
        JSONObject jSONObject;
        l f = f(str);
        return (f == null || (jSONObject = f.e) == null) ? "" : jSONObject.optString(s.d(new byte[]{82, 88, 87, 12, 92, 86, 49, 4, SignedBytes.MAX_POWER_OF_TWO, 81, 90, Ascii.NAK}, "099b92"));
    }

    public String d(String str) {
        l f = f(str);
        return f != null ? f.d : "";
    }

    public int e(String str) {
        JSONObject jSONObject;
        l f = f(str);
        if (f == null || (jSONObject = f.e) == null) {
            return 0;
        }
        return jSONObject.optInt(s.d(new byte[]{66, 7, 71, 74, 80, 86, 15}, "4b5999"));
    }

    public l f(String str) {
        p.a(f11924a, s.d(new byte[]{82, 3, Ascii.ETB, 39, Ascii.NAK, 69, 34, 10, 92, 86, 94, 1, 113, 7, Ascii.ETB, 7, 69, 70, Ascii.NAK, 4, SignedBytes.MAX_POWER_OF_TWO, 68, Ascii.ESC, 70, 84, Ascii.SYN, 19, 47, 1, 15, 65}, "5fcfe5") + str);
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
        } catch (Exception e2) {
            p.b(f11924a, s.d(new byte[]{82, 93, 65, 117, 12, 87, 7, 12, 85, 16, 82, Ascii.DC4, 71, 87, 71, 12, 67}, "5856c9") + e2.getMessage());
        }
        if (this.c.get(str) != null) {
            if (this.d.containsKey(str) && this.d.get(str).booleanValue()) {
            }
            return this.c.get(str);
        }
        b(str);
        return this.c.get(str);
    }

    public /* synthetic */ h(i iVar) {
        this();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005c A[Catch: Exception -> 0x0032, TryCatch #0 {Exception -> 0x0032, blocks: (B:6:0x0013, B:8:0x001b, B:10:0x0023, B:13:0x0037, B:15:0x0041, B:17:0x0045, B:19:0x0056, B:21:0x005c, B:25:0x0076, B:28:0x007c, B:33:0x0034), top: B:5:0x0013 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private org.json.JSONObject c(java.lang.String r7, java.lang.String r8) {
        /*
            r6 = this;
            r0 = 6
            r1 = 15
            r2 = 0
            boolean r3 = android.text.TextUtils.isEmpty(r7)
            r4 = 0
            if (r3 != 0) goto Lc6
            boolean r3 = android.text.TextUtils.isEmpty(r8)
            if (r3 == 0) goto L13
            goto Lc6
        L13:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.xiaomi.onetrack.b.l> r3 = r6.c     // Catch: java.lang.Exception -> L32
            java.lang.Object r3 = r3.get(r7)     // Catch: java.lang.Exception -> L32
            if (r3 == 0) goto L34
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Boolean> r3 = r6.d     // Catch: java.lang.Exception -> L32
            boolean r3 = r3.containsKey(r7)     // Catch: java.lang.Exception -> L32
            if (r3 == 0) goto L37
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Boolean> r3 = r6.d     // Catch: java.lang.Exception -> L32
            java.lang.Object r3 = r3.get(r7)     // Catch: java.lang.Exception -> L32
            java.lang.Boolean r3 = (java.lang.Boolean) r3     // Catch: java.lang.Exception -> L32
            boolean r3 = r3.booleanValue()     // Catch: java.lang.Exception -> L32
            if (r3 == 0) goto L37
            goto L34
        L32:
            r7 = move-exception
            goto La1
        L34:
            r6.b(r7)     // Catch: java.lang.Exception -> L32
        L37:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.xiaomi.onetrack.b.l> r3 = r6.c     // Catch: java.lang.Exception -> L32
            java.lang.Object r7 = r3.get(r7)     // Catch: java.lang.Exception -> L32
            com.xiaomi.onetrack.b.l r7 = (com.xiaomi.onetrack.b.l) r7     // Catch: java.lang.Exception -> L32
            if (r7 == 0) goto Lc6
            org.json.JSONObject r7 = r7.e     // Catch: java.lang.Exception -> L32
            if (r7 == 0) goto Lc6
            byte[] r0 = new byte[r0]     // Catch: java.lang.Exception -> L32
            r0 = {x00c8: FILL_ARRAY_DATA , data: [0, 67, 1, 86, 77, 21} // fill-array     // Catch: java.lang.Exception -> L32
            java.lang.String r3 = "e5d89f"
            java.lang.String r0 = ijiami_1011.s.s.s.d(r0, r3)     // Catch: java.lang.Exception -> L32
            org.json.JSONArray r7 = r7.optJSONArray(r0)     // Catch: java.lang.Exception -> L32
            if (r7 == 0) goto Lc6
        L56:
            int r0 = r7.length()     // Catch: java.lang.Exception -> L32
            if (r2 >= r0) goto Lc6
            org.json.JSONObject r0 = r7.getJSONObject(r2)     // Catch: java.lang.Exception -> L32
            r3 = 5
            byte[] r3 = new byte[r3]     // Catch: java.lang.Exception -> L32
            r3 = {x00d0: FILL_ARRAY_DATA , data: [85, 20, 0, 87, 77} // fill-array     // Catch: java.lang.Exception -> L32
            java.lang.String r5 = "0be996"
            java.lang.String r3 = ijiami_1011.s.s.s.d(r3, r5)     // Catch: java.lang.Exception -> L32
            java.lang.String r3 = r0.optString(r3)     // Catch: java.lang.Exception -> L32
            boolean r3 = android.text.TextUtils.equals(r8, r3)     // Catch: java.lang.Exception -> L32
            if (r3 == 0) goto L9e
            boolean r7 = com.xiaomi.onetrack.util.p.f12021a     // Catch: java.lang.Exception -> L32
            if (r7 == 0) goto L9d
            java.lang.String r7 = com.xiaomi.onetrack.b.h.f11924a
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L32
            r8.<init>()     // Catch: java.lang.Exception -> L32
            byte[] r1 = new byte[r1]     // Catch: java.lang.Exception -> L32
            r1 = {x00d8: FILL_ARRAY_DATA , data: [94, 82, 71, 112, 69, 86, 15, 17, 113, 95, 89, 0, 80, 80, 9} // fill-array     // Catch: java.lang.Exception -> L32
            java.lang.String r2 = "973533"
            java.lang.String r1 = ijiami_1011.s.s.s.d(r1, r2)     // Catch: java.lang.Exception -> L32
            r8.append(r1)     // Catch: java.lang.Exception -> L32
            java.lang.String r1 = r0.toString()     // Catch: java.lang.Exception -> L32
            r8.append(r1)     // Catch: java.lang.Exception -> L32
            java.lang.String r8 = r8.toString()     // Catch: java.lang.Exception -> L32
            com.xiaomi.onetrack.util.p.a(r7, r8)     // Catch: java.lang.Exception -> L32
        L9d:
            return r0
        L9e:
            int r2 = r2 + 1
            goto L56
        La1:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r0 = 22
            byte[] r0 = new byte[r0]
            r0 = {x00e4: FILL_ARRAY_DATA , data: [86, 92, 70, 32, 19, 6, 15, 17, 113, 95, 89, 0, 88, 94, 18, 0, 23, 17, 14, 23, 8, 16} // fill-array
            java.lang.String r1 = "192eec"
            java.lang.String r0 = ijiami_1011.s.s.s.d(r0, r1)
            r8.append(r0)
            java.lang.String r7 = r7.toString()
            r8.append(r7)
            java.lang.String r7 = r8.toString()
            java.lang.String r8 = com.xiaomi.onetrack.b.h.f11924a
            android.util.Log.e(r8, r7)
        Lc6:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.onetrack.b.h.c(java.lang.String, java.lang.String):org.json.JSONObject");
    }

    public int a(String str, String str2, String str3, int i) {
        try {
            JSONObject c = c(str, str2);
            if (c != null) {
                return c.getInt(str3);
            }
            p.a(f11924a, s.d(new byte[]{7, 86, 10, 82, 88, 87, 65, 11, 93, 68, Ascii.ETB, 7, Ascii.DC2, 88, 13, 88, 80, 82, 13, 0, Ascii.RS, 16, 66, Ascii.NAK, 1, Ascii.EM, 0, 81, 87, 81, Ascii.DC4, 9, 70, 16, 65, 7, 8, 76, 1}, "d9d410"));
            return i;
        } catch (Exception e2) {
            p.b(f11924a, s.d(new byte[]{80, 93, 71, 47, 12, 17, 91, 69}, "783fbe") + e2.toString());
            return i;
        }
    }

    public long b(String str, String str2) {
        l lVar;
        if (TextUtils.isEmpty(str)) {
            return 100L;
        }
        try {
            if (this.c.get(str) == null) {
                b(str);
            }
            if (this.c.get(str) != null) {
                int a2 = a(str, str2, s.d(new byte[]{74, 2, 92, 67, 89, 1}, "9c135d"), -1);
                if (a2 != -1 || (lVar = this.c.get(str)) == null) {
                    p.a(f11924a, s.d(new byte[]{68, 8, 8, 90, 68, 71, 4, 17, 71, 66, 89, 70, 86, Ascii.ETB, 1, 88, 16, Ascii.NAK, Ascii.DC2, 4, 95, SignedBytes.MAX_POWER_OF_TWO, 91, 3, 19}, "3ad6d5") + a2);
                    return a2;
                }
                p.a(f11924a, s.d(new byte[]{Ascii.DC4, 10, 90, 90, 70, Ascii.DC4, 4, 17, 71, 66, 89, 70, 0, 12, 91, 91, 9, 8, 65, Ascii.SYN, 83, 93, 71, 10, 6, 67}, "cc66ff") + lVar.b);
                return lVar.b;
            }
        } catch (Exception e2) {
            p.b(f11924a, s.d(new byte[]{82, 81, 67, 37, Ascii.SYN, 71, 36, 19, 87, 94, 67, 53, 84, 89, 71, 8, 3}, "547df7") + e2.toString());
        }
        p.a(f11924a, s.d(new byte[]{19, 15, 85, 94, Ascii.NAK, Ascii.SYN, 4, 17, 71, 66, 89, 70, 0, 3, 95, Ascii.DC2, 70, 5, 12, Ascii.NAK, 94, 85}, "df925d"));
        return 100L;
    }

    public void b(String str) {
        FutureTask futureTask = new FutureTask(new k(this, str));
        com.xiaomi.onetrack.c.b.a(futureTask);
        try {
            l lVar = (l) futureTask.get(5L, TimeUnit.SECONDS);
            if (lVar != null) {
                this.c.put(str, lVar);
                this.d.put(str, Boolean.FALSE);
            }
        } catch (Exception e2) {
            p.b(f11924a, s.d(new byte[]{86, 85, 77, 119, 14, 90, 7, 12, 85, 16, 82, Ascii.DC4, 67, 95, 75, 14, 65}, "1094a4") + e2.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(ArrayList<l> arrayList) {
        Throwable th;
        Exception exc;
        StringBuilder sb;
        String d;
        SQLiteDatabase writableDatabase;
        String str;
        String str2;
        int i = 6;
        SQLiteDatabase sQLiteDatabase = null;
        try {
            try {
                writableDatabase = this.b.getWritableDatabase();
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e2) {
            e = e2;
        }
        try {
            writableDatabase.beginTransaction();
            String d2 = s.d(new byte[]{0, 68, Ascii.SYN, 60, 94, 82, 92, 90}, "a4fc76");
            Iterator<l> it = arrayList.iterator();
            while (it.hasNext()) {
                l next = it.next();
                ContentValues contentValues = new ContentValues();
                byte[] bArr = new byte[i];
                // fill-array-data instruction
                bArr[0] = 82;
                bArr[1] = 73;
                bArr[2] = 71;
                bArr[3] = 104;
                bArr[4] = 10;
                bArr[5] = 85;
                contentValues.put(s.d(bArr, "3977c1"), next.f11929a);
                contentValues.put(s.d(new byte[]{71, 15, 85, 84, 69, 71, 0, 8, 66}, "3f8163"), Long.valueOf(next.c));
                JSONObject jSONObject = next.e;
                if (jSONObject != null) {
                    contentValues.put(s.d(new byte[]{81, 95, 91, 65, 5, 102, 5, 4, 70, 81}, "2344a9"), jSONObject.toString());
                }
                String str3 = next.d;
                if (str3 != null) {
                    contentValues.put(s.d(new byte[]{0, 81, 16, 85, 106, 92, 0, Ascii.SYN, 90}, "d0d454"), str3);
                }
                if (DatabaseUtils.queryNumEntries(writableDatabase, s.d(new byte[]{3, 19, 87, 13, Ascii.SYN, 74, 62, 6, 94, 95, 66, 2}, "fe2cb9"), d2, new String[]{next.f11929a}) > 0) {
                    int update = writableDatabase.update(s.d(new byte[]{3, Ascii.DC4, 93, 15, Ascii.DC2, 17, 62, 6, 94, 95, 66, 2}, "fb8afb"), contentValues, d2, new String[]{next.f11929a});
                    str2 = f11924a;
                    str = s.d(new byte[]{92, 80, 76, 5, 7, 5, Ascii.DC2, 0, Ascii.DC2, 69, 71, 2, 89, 69, 93, 0, 73, 68, 19, 10, 69, 10, Ascii.ETB}, "818ded") + update;
                } else {
                    long insert = writableDatabase.insert(s.d(new byte[]{4, 66, 3, 92, 17, 66, 62, 6, 94, 95, 66, 2}, "a4f2e1"), null, contentValues);
                    String str4 = f11924a;
                    str = s.d(new byte[]{87, 2, Ascii.ETB, 7, 81, 81, Ascii.DC2, 0, Ascii.DC2, 89, 89, Ascii.NAK, 86, 17, Ascii.ETB, 3, 87, Ascii.FS, 65, Ascii.ETB, 93, 71, 13, 70}, "3ccf30") + insert;
                    str2 = str4;
                }
                p.a(str2, str);
                this.d.put(next.f11929a, Boolean.TRUE);
                i = 6;
            }
            writableDatabase.setTransactionSuccessful();
            try {
                writableDatabase.endTransaction();
            } catch (Exception e3) {
                exc = e3;
                sb = new StringBuilder();
                d = s.d(new byte[]{119, 74, 5, 0, 19, 71, 8, 10, 92, 16, SignedBytes.MAX_POWER_OF_TWO, 14, 91, 94, 3, 69, 6, 93, 5, 49, SignedBytes.MAX_POWER_OF_TWO, 81, 89, Ascii.NAK, 83, 81, Ascii.DC2, 12, 12, 93, 91}, "22fec3");
                sb.append(d);
                sb.append(exc);
                p.b(f11924a, sb.toString());
            }
        } catch (Exception e4) {
            e = e4;
            sQLiteDatabase = writableDatabase;
            p.b(f11924a, s.d(new byte[]{76, SignedBytes.MAX_POWER_OF_TWO, 5, 80, 66, 7, 53, 10, 118, 82, Ascii.ETB, 3, 75, 66, 14, 67, 12, 66}, "90a16b"), e);
            if (sQLiteDatabase != null) {
                try {
                    sQLiteDatabase.endTransaction();
                } catch (Exception e5) {
                    exc = e5;
                    sb = new StringBuilder();
                    d = s.d(new byte[]{119, Ascii.ESC, 90, 4, 66, 68, 8, 10, 92, 16, SignedBytes.MAX_POWER_OF_TWO, 14, 91, 15, 92, 65, 87, 94, 5, 49, SignedBytes.MAX_POWER_OF_TWO, 81, 89, Ascii.NAK, 83, 0, 77, 8, 93, 94, 91}, "2c9a20");
                    sb.append(d);
                    sb.append(exc);
                    p.b(f11924a, sb.toString());
                }
            }
        } catch (Throwable th3) {
            th = th3;
            sQLiteDatabase = writableDatabase;
            if (sQLiteDatabase == null) {
                throw th;
            }
            try {
                sQLiteDatabase.endTransaction();
                throw th;
            } catch (Exception e6) {
                p.b(f11924a, s.d(new byte[]{35, 76, 91, 0, 67, 17, 8, 10, 92, 16, SignedBytes.MAX_POWER_OF_TWO, 14, 15, 88, 93, 69, 86, 11, 5, 49, SignedBytes.MAX_POWER_OF_TWO, 81, 89, Ascii.NAK, 7, 87, 76, 12, 92, 11, 91}, "f48e3e") + e6);
                throw th;
            }
        }
    }

    public long a(String str, String str2, String str3, long j) {
        try {
            JSONObject c = c(str, str2);
            if (c != null) {
                return c.getLong(str3);
            }
            p.a(f11924a, s.d(new byte[]{1, 13, 13, 3, 81, 82, 65, 11, 93, 68, Ascii.ETB, 7, Ascii.DC4, 3, 10, 9, 89, 87, 13, 0, Ascii.RS, 16, 66, Ascii.NAK, 7, 66, 7, 0, 94, 84, Ascii.DC4, 9, 70, 16, 65, 7, 14, Ascii.ETB, 6}, "bbce85"));
            return j;
        } catch (Exception e2) {
            p.b(f11924a, s.d(new byte[]{84, 0, SignedBytes.MAX_POWER_OF_TWO, 125, 95, 89, 6, 95, Ascii.DC2}, "3e4107") + e2.toString());
            return j;
        }
    }

    public static h a() {
        return a.f11925a;
    }

    public String a(String str, String str2, String str3, String str4) {
        try {
            JSONObject c = c(str, str2);
            if (c != null) {
                return c.getString(str3);
            }
            p.a(f11924a, s.d(new byte[]{0, 12, 87, 3, 88, 83, 65, 11, 93, 68, Ascii.ETB, 7, Ascii.NAK, 2, 80, 9, 80, 86, 13, 0, Ascii.RS, 16, 66, Ascii.NAK, 6, 67, 93, 0, 87, 85, Ascii.DC4, 9, 70, 16, 65, 7, 15, Ascii.SYN, 92}, "cc9e14"));
            return str4;
        } catch (Exception e2) {
            p.b(f11924a, s.d(new byte[]{94, 81, 76, 97, 66, 16, 8, 11, 85, 10, Ascii.ETB}, "94826b") + e2.toString());
            return str4;
        }
    }

    public void a(String str) {
        FutureTask futureTask = new FutureTask(new j(this, str), null);
        com.xiaomi.onetrack.c.b.a(futureTask);
        try {
            futureTask.get();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void a(ArrayList<l> arrayList) {
        com.xiaomi.onetrack.c.b.a(new i(this, arrayList));
    }

    public boolean a(String str, String str2) {
        JSONObject jSONObject;
        try {
            l f = f(str);
            if (f != null && (jSONObject = f.e) != null && jSONObject.has(str2)) {
                return f.e.optBoolean(str2);
            }
        } catch (Exception e2) {
            p.b(f11924a, s.d(new byte[]{5, 92, 69, 36, 69, Ascii.SYN, 45, 0, 68, 85, 91, 36, 13, 86, 93, 0, 84, 8}, "b91e5f") + e2.toString());
        }
        return false;
    }

    public boolean a(String str, String str2, String str3, boolean z) {
        try {
            JSONObject c = c(str, str2);
            if (c != null) {
                return c.getBoolean(str3);
            }
            p.a(f11924a, s.d(new byte[]{5, 93, 88, 82, 15, 83, 65, 11, 93, 68, Ascii.ETB, 7, 16, 83, 95, 88, 7, 86, 13, 0, Ascii.RS, 16, 66, Ascii.NAK, 3, Ascii.DC2, 82, 81, 0, 85, Ascii.DC4, 9, 70, 16, 65, 7, 10, 71, 83}, "f264f4"));
            return z;
        } catch (Exception e2) {
            p.b(f11924a, s.d(new byte[]{1, 86, Ascii.NAK, 38, 91, 11, 13, 0, 83, 94, 13, 70}, "f3ad4d") + e2.toString());
            return z;
        }
    }
}
