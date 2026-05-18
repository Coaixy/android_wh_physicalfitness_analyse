package com.hihonor.hianalytics.util;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import com.hihonor.hianalytics.hnha.j2;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class a {
    private static final Map<String, a> d = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    private boolean f5157a = true;
    private final SharedPreferences b;
    private final String c;

    public a(String str, int i, boolean z) {
        Context e = z ? SystemUtils.e() : SystemUtils.getContext();
        j2.a("BaseSpUtils", "construct spName=" + str + ",mode=" + i + ",context=" + e);
        this.b = e.getSharedPreferences(str, i);
        this.c = str;
    }

    public static a c(String str) {
        return a(str, 0, false);
    }

    public float a(@NonNull String str, float f) {
        return this.b.getFloat(str, f);
    }

    public int b(@NonNull String str, int i) {
        return this.b.getInt(str, i);
    }

    public long d() {
        try {
            return c().length();
        } catch (Throwable th) {
            j2.g("BaseSpUtils", "getSpFileSize fail=" + SystemUtils.getDesensitizedException(th));
            return 0L;
        }
    }

    public static a b(String str, boolean z) {
        return a(str, 0, z);
    }

    public long a(@NonNull String str, long j) {
        return this.b.getLong(str, j);
    }

    public File c() {
        try {
            return new File(SystemUtils.getContext().getFilesDir(), "../shared_prefs/" + this.c + ".xml");
        } catch (Throwable th) {
            j2.g("BaseSpUtils", "getSpFile fail=" + SystemUtils.getDesensitizedException(th));
            return null;
        }
    }

    public boolean d(@NonNull String str) {
        return d(str, this.f5157a);
    }

    public static a a(String str, int i) {
        return a(str, i, false);
    }

    public Map<String, ?> b() {
        return this.b.getAll();
    }

    public boolean c(@NonNull String str, int i) {
        return b(str, i, this.f5157a);
    }

    public boolean d(@NonNull String str, boolean z) {
        if (z) {
            return this.b.edit().remove(str).commit();
        }
        this.b.edit().remove(str).apply();
        return true;
    }

    public static a a(String str, int i, boolean z) {
        if (b.c(str)) {
            str = "spUtils";
        }
        if (z) {
            str = str + "_directBoot";
        }
        Map<String, a> map = d;
        a aVar = map.get(str);
        if (aVar == null) {
            synchronized (a.class) {
                try {
                    aVar = map.get(str);
                    if (aVar == null) {
                        aVar = new a(str, i, z);
                        if (i != 4) {
                            map.put(str, aVar);
                        }
                    }
                } finally {
                }
            }
        }
        return aVar;
    }

    public boolean b(@NonNull String str) {
        return a(str, false);
    }

    public boolean c(@NonNull String str, boolean z) {
        return a(str, z, this.f5157a);
    }

    public String a(@NonNull String str, String str2) {
        return this.b.getString(str, str2);
    }

    public boolean b(@NonNull String str, float f) {
        return a(str, f, this.f5157a);
    }

    public boolean a() {
        return a(this.f5157a);
    }

    public boolean b(@NonNull String str, int i, boolean z) {
        if (z) {
            return this.b.edit().putInt(str, i).commit();
        }
        this.b.edit().putInt(str, i).apply();
        return true;
    }

    public boolean a(@NonNull String str) {
        return this.b.contains(str);
    }

    public boolean b(@NonNull String str, long j) {
        return a(str, j, this.f5157a);
    }

    public boolean a(@NonNull String str, float f, boolean z) {
        if (z) {
            return this.b.edit().putFloat(str, f).commit();
        }
        this.b.edit().putFloat(str, f).apply();
        return true;
    }

    public boolean b(@NonNull String str, String str2) {
        return a(str, str2, this.f5157a);
    }

    public boolean a(@NonNull String str, long j, boolean z) {
        if (z) {
            return this.b.edit().putLong(str, j).commit();
        }
        this.b.edit().putLong(str, j).apply();
        return true;
    }

    public boolean a(@NonNull String str, String str2, boolean z) {
        if (z) {
            return this.b.edit().putString(str, str2).commit();
        }
        this.b.edit().putString(str, str2).apply();
        return true;
    }

    public boolean a(@NonNull String str, boolean z) {
        return this.b.getBoolean(str, z);
    }

    public boolean a(@NonNull String str, boolean z, boolean z2) {
        if (z2) {
            return this.b.edit().putBoolean(str, z).commit();
        }
        this.b.edit().putBoolean(str, z).apply();
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x009e, code lost:
    
        if (r10 != false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:?, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:?, code lost:
    
        return r2.commit();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean a(java.util.Map<java.lang.String, ?> r9, boolean r10) {
        /*
            r8 = this;
            java.lang.String r0 = "BaseSpUtils"
            r1 = 1
            if (r9 == 0) goto Ld5
            boolean r2 = r9.isEmpty()
            if (r2 == 0) goto Ld
            goto Ld5
        Ld:
            r2 = 0
            android.content.SharedPreferences r3 = r8.b     // Catch: java.lang.Throwable -> L3a
            android.content.SharedPreferences$Editor r2 = r3.edit()     // Catch: java.lang.Throwable -> L3a
            java.util.Set r3 = r9.keySet()     // Catch: java.lang.Throwable -> L3a
            java.util.Iterator r3 = r3.iterator()     // Catch: java.lang.Throwable -> L3a
        L1c:
            boolean r4 = r3.hasNext()     // Catch: java.lang.Throwable -> L3a
            if (r4 == 0) goto L9c
            java.lang.Object r4 = r3.next()     // Catch: java.lang.Throwable -> L3a
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Throwable -> L3a
            java.lang.Object r5 = r9.get(r4)     // Catch: java.lang.Throwable -> L3a
            boolean r6 = r5 instanceof java.lang.Boolean     // Catch: java.lang.Throwable -> L3a
            if (r6 == 0) goto L3c
            java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch: java.lang.Throwable -> L3a
            boolean r5 = r5.booleanValue()     // Catch: java.lang.Throwable -> L3a
            r2.putBoolean(r4, r5)     // Catch: java.lang.Throwable -> L3a
            goto L1c
        L3a:
            r9 = move-exception
            goto La1
        L3c:
            boolean r6 = r5 instanceof java.lang.Integer     // Catch: java.lang.Throwable -> L3a
            if (r6 == 0) goto L4a
            java.lang.Integer r5 = (java.lang.Integer) r5     // Catch: java.lang.Throwable -> L3a
            int r5 = r5.intValue()     // Catch: java.lang.Throwable -> L3a
            r2.putInt(r4, r5)     // Catch: java.lang.Throwable -> L3a
            goto L1c
        L4a:
            boolean r6 = r5 instanceof java.lang.Long     // Catch: java.lang.Throwable -> L3a
            if (r6 == 0) goto L58
            java.lang.Long r5 = (java.lang.Long) r5     // Catch: java.lang.Throwable -> L3a
            long r5 = r5.longValue()     // Catch: java.lang.Throwable -> L3a
            r2.putLong(r4, r5)     // Catch: java.lang.Throwable -> L3a
            goto L1c
        L58:
            boolean r6 = r5 instanceof java.lang.String     // Catch: java.lang.Throwable -> L3a
            if (r6 == 0) goto L62
            java.lang.String r5 = (java.lang.String) r5     // Catch: java.lang.Throwable -> L3a
            r2.putString(r4, r5)     // Catch: java.lang.Throwable -> L3a
            goto L1c
        L62:
            boolean r6 = r5 instanceof java.lang.Float     // Catch: java.lang.Throwable -> L3a
            if (r6 == 0) goto L70
            java.lang.Float r5 = (java.lang.Float) r5     // Catch: java.lang.Throwable -> L3a
            float r5 = r5.floatValue()     // Catch: java.lang.Throwable -> L3a
            r2.putFloat(r4, r5)     // Catch: java.lang.Throwable -> L3a
            goto L1c
        L70:
            boolean r6 = r5 instanceof java.util.Set     // Catch: java.lang.Throwable -> L3a
            if (r6 == 0) goto L1c
            java.util.Set r5 = (java.util.Set) r5     // Catch: java.lang.Throwable -> L7a
            r2.putStringSet(r4, r5)     // Catch: java.lang.Throwable -> L7a
            goto L1c
        L7a:
            r5 = move-exception
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L3a
            r6.<init>()     // Catch: java.lang.Throwable -> L3a
            java.lang.String r7 = "putAll key="
            r6.append(r7)     // Catch: java.lang.Throwable -> L3a
            r6.append(r4)     // Catch: java.lang.Throwable -> L3a
            java.lang.String r4 = ",fail="
            r6.append(r4)     // Catch: java.lang.Throwable -> L3a
            java.lang.String r4 = com.hihonor.hianalytics.util.SystemUtils.getDesensitizedException(r5)     // Catch: java.lang.Throwable -> L3a
            r6.append(r4)     // Catch: java.lang.Throwable -> L3a
            java.lang.String r4 = r6.toString()     // Catch: java.lang.Throwable -> L3a
            com.hihonor.hianalytics.hnha.j2.g(r0, r4)     // Catch: java.lang.Throwable -> L3a
            goto L1c
        L9c:
            if (r2 == 0) goto Lc6
            if (r10 == 0) goto Lc2
            goto Lbd
        La1:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lc8
            r3.<init>()     // Catch: java.lang.Throwable -> Lc8
            java.lang.String r4 = "putAll fail="
            r3.append(r4)     // Catch: java.lang.Throwable -> Lc8
            java.lang.String r9 = com.hihonor.hianalytics.util.SystemUtils.getDesensitizedException(r9)     // Catch: java.lang.Throwable -> Lc8
            r3.append(r9)     // Catch: java.lang.Throwable -> Lc8
            java.lang.String r9 = r3.toString()     // Catch: java.lang.Throwable -> Lc8
            com.hihonor.hianalytics.hnha.j2.g(r0, r9)     // Catch: java.lang.Throwable -> Lc8
            if (r2 == 0) goto Lc6
            if (r10 == 0) goto Lc2
        Lbd:
            boolean r1 = r2.commit()
            goto Lc7
        Lc2:
            r2.apply()
            goto Lc7
        Lc6:
            r1 = 0
        Lc7:
            return r1
        Lc8:
            r9 = move-exception
            if (r2 == 0) goto Ld4
            if (r10 == 0) goto Ld1
            r2.commit()
            goto Ld4
        Ld1:
            r2.apply()
        Ld4:
            throw r9
        Ld5:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hihonor.hianalytics.util.a.a(java.util.Map, boolean):boolean");
    }

    public boolean a(boolean z) {
        if (z) {
            return this.b.edit().clear().commit();
        }
        this.b.edit().clear().apply();
        return true;
    }
}
