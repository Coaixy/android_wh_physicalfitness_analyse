package com.ta.utdid2.b.a;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Environment;
import com.ta.utdid2.a.a.g;
import com.ta.utdid2.b.a.b;
import java.io.File;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class c {

    /* renamed from: a, reason: collision with other field name */
    private SharedPreferences f19a;

    /* renamed from: a, reason: collision with other field name */
    private b f21a;

    /* renamed from: a, reason: collision with other field name */
    private d f22a;
    private String b;
    private String c;
    private boolean f;
    private boolean g;
    private boolean h;
    private boolean i;
    private Context mContext;

    /* renamed from: a, reason: collision with root package name */
    private SharedPreferences.Editor f9849a = null;

    /* renamed from: a, reason: collision with other field name */
    private b.a f20a = null;

    /* JADX WARN: Removed duplicated region for block: B:16:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x014c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0168 A[Catch: Exception -> 0x0172, TRY_LEAVE, TryCatch #3 {Exception -> 0x0172, blocks: (B:37:0x0164, B:39:0x0168), top: B:36:0x0164 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public c(android.content.Context r10, java.lang.String r11, java.lang.String r12, boolean r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 371
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ta.utdid2.b.a.c.<init>(android.content.Context, java.lang.String, java.lang.String, boolean, boolean):void");
    }

    private d a(String str) {
        File m121a = m121a(str);
        if (m121a == null) {
            return null;
        }
        d dVar = new d(m121a.getAbsolutePath());
        this.f22a = dVar;
        return dVar;
    }

    private void b() {
        b bVar;
        SharedPreferences sharedPreferences;
        if (this.f9849a == null && (sharedPreferences = this.f19a) != null) {
            this.f9849a = sharedPreferences.edit();
        }
        if (this.h && this.f20a == null && (bVar = this.f21a) != null) {
            this.f20a = bVar.a();
        }
        c();
    }

    private boolean c() {
        b bVar = this.f21a;
        if (bVar == null) {
            return false;
        }
        boolean b = bVar.b();
        if (!b) {
            commit();
        }
        return b;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:0|1|(4:3|(1:7)|8|(8:10|11|(1:15)|16|17|18|(4:20|(2:22|(2:24|(3:26|(1:28)(1:30)|29))(3:31|32|(1:34)))|39|(3:45|46|(1:48)))|51))|56|11|(2:13|15)|16|17|18|(0)|51|(1:(7:36|39|(2:41|43)|45|46|(0)|51))) */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x007d, code lost:
    
        if (r4.commit() == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0036, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0037, code lost:
    
        r1.printStackTrace();
        r1 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0096 A[Catch: Exception -> 0x009e, TRY_LEAVE, TryCatch #1 {Exception -> 0x009e, blocks: (B:46:0x0092, B:48:0x0096), top: B:45:0x0092 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean commit() {
        /*
            r6 = this;
            long r0 = java.lang.System.currentTimeMillis()
            android.content.SharedPreferences$Editor r2 = r6.f9849a
            r3 = 0
            if (r2 == 0) goto L20
            boolean r4 = r6.i
            if (r4 != 0) goto L16
            android.content.SharedPreferences r4 = r6.f19a
            if (r4 == 0) goto L16
            java.lang.String r4 = "t"
            r2.putLong(r4, r0)
        L16:
            android.content.SharedPreferences$Editor r0 = r6.f9849a
            boolean r0 = r0.commit()
            if (r0 != 0) goto L20
            r0 = r3
            goto L21
        L20:
            r0 = 1
        L21:
            android.content.SharedPreferences r1 = r6.f19a
            if (r1 == 0) goto L31
            android.content.Context r1 = r6.mContext
            if (r1 == 0) goto L31
            java.lang.String r2 = r6.b
            android.content.SharedPreferences r1 = r1.getSharedPreferences(r2, r3)
            r6.f19a = r1
        L31:
            java.lang.String r1 = android.os.Environment.getExternalStorageState()     // Catch: java.lang.Exception -> L36
            goto L3b
        L36:
            r1 = move-exception
            r1.printStackTrace()
            r1 = 0
        L3b:
            boolean r2 = com.ta.utdid2.a.a.g.m120a(r1)
            if (r2 != 0) goto L9e
            java.lang.String r2 = "mounted"
            boolean r4 = r1.equals(r2)
            if (r4 == 0) goto L80
            com.ta.utdid2.b.a.b r4 = r6.f21a
            if (r4 != 0) goto L75
            java.lang.String r4 = r6.c
            com.ta.utdid2.b.a.d r4 = r6.a(r4)
            if (r4 == 0) goto L80
            java.lang.String r5 = r6.b
            com.ta.utdid2.b.a.b r4 = r4.a(r5, r3)
            r6.f21a = r4
            boolean r5 = r6.i
            if (r5 != 0) goto L67
            android.content.SharedPreferences r5 = r6.f19a
            r6.a(r5, r4)
            goto L6c
        L67:
            android.content.SharedPreferences r5 = r6.f19a
            r6.a(r4, r5)
        L6c:
            com.ta.utdid2.b.a.b r4 = r6.f21a
            com.ta.utdid2.b.a.b$a r4 = r4.a()
            r6.f20a = r4
            goto L80
        L75:
            com.ta.utdid2.b.a.b$a r4 = r6.f20a     // Catch: java.lang.Exception -> L7f
            if (r4 == 0) goto L80
            boolean r4 = r4.commit()     // Catch: java.lang.Exception -> L7f
            if (r4 != 0) goto L80
        L7f:
            r0 = r3
        L80:
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L92
            java.lang.String r2 = "mounted_ro"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L9e
            com.ta.utdid2.b.a.b r1 = r6.f21a
            if (r1 == 0) goto L9e
        L92:
            com.ta.utdid2.b.a.d r1 = r6.f22a     // Catch: java.lang.Exception -> L9e
            if (r1 == 0) goto L9e
            java.lang.String r2 = r6.b     // Catch: java.lang.Exception -> L9e
            com.ta.utdid2.b.a.b r1 = r1.a(r2, r3)     // Catch: java.lang.Exception -> L9e
            r6.f21a = r1     // Catch: java.lang.Exception -> L9e
        L9e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ta.utdid2.b.a.c.commit():boolean");
    }

    public String getString(String str) {
        c();
        SharedPreferences sharedPreferences = this.f19a;
        if (sharedPreferences != null) {
            String string = sharedPreferences.getString(str, "");
            if (!g.m120a(string)) {
                return string;
            }
        }
        b bVar = this.f21a;
        return bVar != null ? bVar.getString(str, "") : "";
    }

    public void putString(String str, String str2) {
        if (g.m120a(str) || str.equals("t")) {
            return;
        }
        b();
        SharedPreferences.Editor editor = this.f9849a;
        if (editor != null) {
            editor.putString(str, str2);
        }
        b.a aVar = this.f20a;
        if (aVar != null) {
            aVar.a(str, str2);
        }
    }

    public void remove(String str) {
        if (g.m120a(str) || str.equals("t")) {
            return;
        }
        b();
        SharedPreferences.Editor editor = this.f9849a;
        if (editor != null) {
            editor.remove(str);
        }
        b.a aVar = this.f20a;
        if (aVar != null) {
            aVar.a(str);
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    private File m121a(String str) {
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        if (externalStorageDirectory == null) {
            return null;
        }
        File file = new File(String.format("%s%s%s", externalStorageDirectory.getAbsolutePath(), File.separator, str));
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    private void a(SharedPreferences sharedPreferences, b bVar) {
        b.a a2;
        if (sharedPreferences == null || bVar == null || (a2 = bVar.a()) == null) {
            return;
        }
        a2.b();
        for (Map.Entry<String, ?> entry : sharedPreferences.getAll().entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof String) {
                a2.a(key, (String) value);
            } else if (value instanceof Integer) {
                a2.a(key, ((Integer) value).intValue());
            } else if (value instanceof Long) {
                a2.a(key, ((Long) value).longValue());
            } else if (value instanceof Float) {
                a2.a(key, ((Float) value).floatValue());
            } else if (value instanceof Boolean) {
                a2.a(key, ((Boolean) value).booleanValue());
            }
        }
        try {
            a2.commit();
        } catch (Exception unused) {
        }
    }

    private void a(b bVar, SharedPreferences sharedPreferences) {
        SharedPreferences.Editor edit;
        if (bVar == null || sharedPreferences == null || (edit = sharedPreferences.edit()) == null) {
            return;
        }
        edit.clear();
        for (Map.Entry<String, ?> entry : bVar.getAll().entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof String) {
                edit.putString(key, (String) value);
            } else if (value instanceof Integer) {
                edit.putInt(key, ((Integer) value).intValue());
            } else if (value instanceof Long) {
                edit.putLong(key, ((Long) value).longValue());
            } else if (value instanceof Float) {
                edit.putFloat(key, ((Float) value).floatValue());
            } else if (value instanceof Boolean) {
                edit.putBoolean(key, ((Boolean) value).booleanValue());
            }
        }
        edit.commit();
    }
}
