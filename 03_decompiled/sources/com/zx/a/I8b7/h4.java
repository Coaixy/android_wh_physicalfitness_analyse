package com.zx.a.I8b7;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import android.util.Base64;
import com.zx.a.I8b7.w2;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class h4 extends f {
    public SQLiteDatabase b = null;

    @Override // com.zx.a.I8b7.f
    public String a() {
        return "CREATE TABLE IF NOT EXISTS zx_table (key integer primary key, value text)";
    }

    public void b(int i) {
        if (i != x3.t) {
            x3.t = i;
            x3.v = -1;
            a(14, x3.t + "", false);
            a(7, x3.v + "", false);
        }
    }

    @Override // com.zx.a.I8b7.f
    public String c() {
        return "zx_table";
    }

    public void d(int i) {
        if (i != x3.p) {
            x3.p = i;
            w2.a.f12724a.f12723a.a(3, x3.p + "", false);
            c3.a("syncId had changed refresh:" + i);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0041, code lost:
    
        return com.zx.a.I8b7.x3.u;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0034, code lost:
    
        if (r1 != null) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int e() {
        /*
            r11 = this;
            java.lang.String r0 = "value"
            r1 = 0
            java.lang.String r2 = "key"
            java.lang.String[] r5 = new java.lang.String[]{r2, r0}     // Catch: java.lang.Throwable -> L32
            java.lang.String r6 = "key=20"
            android.database.sqlite.SQLiteDatabase r3 = r11.b()     // Catch: java.lang.Throwable -> L32
            java.lang.String r4 = r11.c()     // Catch: java.lang.Throwable -> L32
            r9 = 0
            r10 = 0
            r7 = 0
            r8 = 0
            android.database.Cursor r1 = r3.query(r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L32
            if (r1 == 0) goto L34
            boolean r2 = r1.moveToNext()     // Catch: java.lang.Throwable -> L32
            if (r2 == 0) goto L34
            int r0 = r1.getColumnIndex(r0)     // Catch: java.lang.Throwable -> L32
            java.lang.String r0 = r1.getString(r0)     // Catch: java.lang.Throwable -> L32
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.Throwable -> L32
            com.zx.a.I8b7.x3.u = r0     // Catch: java.lang.Throwable -> L32
            goto L34
        L32:
            r0 = move-exception
            goto L37
        L34:
            if (r1 == 0) goto L3f
            goto L3c
        L37:
            com.zx.a.I8b7.c3.a(r0)     // Catch: java.lang.Throwable -> L42
            if (r1 == 0) goto L3f
        L3c:
            r1.close()
        L3f:
            int r0 = com.zx.a.I8b7.x3.u
            return r0
        L42:
            r0 = move-exception
            if (r1 == 0) goto L48
            r1.close()
        L48:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zx.a.I8b7.h4.e():int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0041, code lost:
    
        return com.zx.a.I8b7.x3.t;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0034, code lost:
    
        if (r1 != null) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int f() {
        /*
            r11 = this;
            java.lang.String r0 = "value"
            r1 = 0
            java.lang.String r2 = "key"
            java.lang.String[] r5 = new java.lang.String[]{r2, r0}     // Catch: java.lang.Throwable -> L32
            java.lang.String r6 = "key=14"
            android.database.sqlite.SQLiteDatabase r3 = r11.b()     // Catch: java.lang.Throwable -> L32
            java.lang.String r4 = r11.c()     // Catch: java.lang.Throwable -> L32
            r9 = 0
            r10 = 0
            r7 = 0
            r8 = 0
            android.database.Cursor r1 = r3.query(r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L32
            if (r1 == 0) goto L34
            boolean r2 = r1.moveToNext()     // Catch: java.lang.Throwable -> L32
            if (r2 == 0) goto L34
            int r0 = r1.getColumnIndex(r0)     // Catch: java.lang.Throwable -> L32
            java.lang.String r0 = r1.getString(r0)     // Catch: java.lang.Throwable -> L32
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.Throwable -> L32
            com.zx.a.I8b7.x3.t = r0     // Catch: java.lang.Throwable -> L32
            goto L34
        L32:
            r0 = move-exception
            goto L37
        L34:
            if (r1 == 0) goto L3f
            goto L3c
        L37:
            com.zx.a.I8b7.c3.a(r0)     // Catch: java.lang.Throwable -> L42
            if (r1 == 0) goto L3f
        L3c:
            r1.close()
        L3f:
            int r0 = com.zx.a.I8b7.x3.t
            return r0
        L42:
            r0 = move-exception
            if (r1 == 0) goto L48
            r1.close()
        L48:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zx.a.I8b7.h4.f():int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0039, code lost:
    
        if (r2 != null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0046, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public javax.crypto.spec.IvParameterSpec g() {
        /*
            r11 = this;
            java.lang.String r0 = "value"
            r1 = 0
            java.lang.String r2 = "key"
            java.lang.String[] r5 = new java.lang.String[]{r2, r0}     // Catch: java.lang.Throwable -> L3c
            java.lang.String r6 = "key=10"
            android.database.sqlite.SQLiteDatabase r3 = r11.b()     // Catch: java.lang.Throwable -> L3c
            java.lang.String r4 = r11.c()     // Catch: java.lang.Throwable -> L3c
            r9 = 0
            r10 = 0
            r7 = 0
            r8 = 0
            android.database.Cursor r2 = r3.query(r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L3c
            if (r2 == 0) goto L39
            boolean r3 = r2.moveToNext()     // Catch: java.lang.Throwable -> L37
            if (r3 == 0) goto L39
            int r0 = r2.getColumnIndex(r0)     // Catch: java.lang.Throwable -> L37
            java.lang.String r0 = r2.getString(r0)     // Catch: java.lang.Throwable -> L37
            r3 = 0
            byte[] r0 = android.util.Base64.decode(r0, r3)     // Catch: java.lang.Throwable -> L37
            javax.crypto.spec.IvParameterSpec r3 = new javax.crypto.spec.IvParameterSpec     // Catch: java.lang.Throwable -> L37
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L37
            r1 = r3
            goto L39
        L37:
            r0 = move-exception
            goto L3e
        L39:
            if (r2 == 0) goto L46
            goto L43
        L3c:
            r0 = move-exception
            r2 = r1
        L3e:
            com.zx.a.I8b7.c3.a(r0)     // Catch: java.lang.Throwable -> L47
            if (r2 == 0) goto L46
        L43:
            r2.close()
        L46:
            return r1
        L47:
            r0 = move-exception
            if (r2 == 0) goto L4d
            r2.close()
        L4d:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zx.a.I8b7.h4.g():javax.crypto.spec.IvParameterSpec");
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0041, code lost:
    
        return com.zx.a.I8b7.x3.v;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0034, code lost:
    
        if (r1 != null) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int h() {
        /*
            r11 = this;
            java.lang.String r0 = "value"
            r1 = 0
            java.lang.String r2 = "key"
            java.lang.String[] r5 = new java.lang.String[]{r2, r0}     // Catch: java.lang.Throwable -> L32
            java.lang.String r6 = "key=7"
            android.database.sqlite.SQLiteDatabase r3 = r11.b()     // Catch: java.lang.Throwable -> L32
            java.lang.String r4 = r11.c()     // Catch: java.lang.Throwable -> L32
            r9 = 0
            r10 = 0
            r7 = 0
            r8 = 0
            android.database.Cursor r1 = r3.query(r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L32
            if (r1 == 0) goto L34
            boolean r2 = r1.moveToNext()     // Catch: java.lang.Throwable -> L32
            if (r2 == 0) goto L34
            int r0 = r1.getColumnIndex(r0)     // Catch: java.lang.Throwable -> L32
            java.lang.String r0 = r1.getString(r0)     // Catch: java.lang.Throwable -> L32
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.Throwable -> L32
            com.zx.a.I8b7.x3.v = r0     // Catch: java.lang.Throwable -> L32
            goto L34
        L32:
            r0 = move-exception
            goto L37
        L34:
            if (r1 == 0) goto L3f
            goto L3c
        L37:
            com.zx.a.I8b7.c3.a(r0)     // Catch: java.lang.Throwable -> L42
            if (r1 == 0) goto L3f
        L3c:
            r1.close()
        L3f:
            int r0 = com.zx.a.I8b7.x3.v
            return r0
        L42:
            r0 = move-exception
            if (r1 == 0) goto L48
            r1.close()
        L48:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zx.a.I8b7.h4.h():int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x003d, code lost:
    
        if (r2 != null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x004a, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public javax.crypto.SecretKey i() {
        /*
            r11 = this;
            java.lang.String r0 = "value"
            r1 = 0
            java.lang.String r2 = "key"
            java.lang.String[] r5 = new java.lang.String[]{r2, r0}     // Catch: java.lang.Throwable -> L40
            java.lang.String r6 = "key=9"
            android.database.sqlite.SQLiteDatabase r3 = r11.b()     // Catch: java.lang.Throwable -> L40
            java.lang.String r4 = r11.c()     // Catch: java.lang.Throwable -> L40
            r9 = 0
            r10 = 0
            r7 = 0
            r8 = 0
            android.database.Cursor r2 = r3.query(r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L40
            if (r2 == 0) goto L3d
            boolean r3 = r2.moveToNext()     // Catch: java.lang.Throwable -> L3b
            if (r3 == 0) goto L3d
            int r0 = r2.getColumnIndex(r0)     // Catch: java.lang.Throwable -> L3b
            java.lang.String r0 = r2.getString(r0)     // Catch: java.lang.Throwable -> L3b
            r3 = 0
            byte[] r0 = android.util.Base64.decode(r0, r3)     // Catch: java.lang.Throwable -> L3b
            java.lang.String r3 = "AES"
            java.security.SecureRandom r4 = com.zx.a.I8b7.w.f12722a     // Catch: java.lang.Throwable -> L3b
            javax.crypto.spec.SecretKeySpec r4 = new javax.crypto.spec.SecretKeySpec     // Catch: java.lang.Throwable -> L3b
            r4.<init>(r0, r3)     // Catch: java.lang.Throwable -> L3b
            r1 = r4
            goto L3d
        L3b:
            r0 = move-exception
            goto L42
        L3d:
            if (r2 == 0) goto L4a
            goto L47
        L40:
            r0 = move-exception
            r2 = r1
        L42:
            com.zx.a.I8b7.c3.a(r0)     // Catch: java.lang.Throwable -> L4b
            if (r2 == 0) goto L4a
        L47:
            r2.close()
        L4a:
            return r1
        L4b:
            r0 = move-exception
            if (r2 == 0) goto L51
            r2.close()
        L51:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zx.a.I8b7.h4.i():javax.crypto.SecretKey");
    }

    @Override // com.zx.a.I8b7.f
    public void a(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        c3.a("ZXID数据库升级, drop zx_table表");
        try {
            sQLiteDatabase.execSQL("drop table if exists zx_table");
        } catch (Exception e) {
            c3.a(e);
        }
        sQLiteDatabase.beginTransaction();
        try {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS zx_table (key integer primary key, value text)");
            sQLiteDatabase.setTransactionSuccessful();
        } finally {
            sQLiteDatabase.endTransaction();
        }
    }

    public void c(int i) {
        if (i != x3.v) {
            x3.v = i;
            a(7, x3.v + "", false);
        }
    }

    public void c(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        w2.a.f12724a.f12723a.a(6001, str, true);
        c3.a("vb had changed refresh:" + str);
    }

    public void b(String str) {
        if (TextUtils.equals(str, x3.o)) {
            return;
        }
        x3.o = str;
        w2.a.f12724a.f12723a.a(64, x3.o, true);
        c3.a("lastReportTB2MD5 had changed refresh:" + x3.o);
    }

    public void a(byte[] bArr) {
        String str = new String(Base64.encode(bArr, 0), StandardCharsets.UTF_8);
        a(9, str + "", false);
        c3.a("ZXID saveSecretKey secretStr:" + str);
    }

    public final void a(int i, String str, boolean z) {
        String str2;
        if (this.b == null) {
            this.b = d();
        }
        if (z) {
            try {
                str2 = new String(Base64.encode(w.b("AES/CBC/PKCS5Padding", x3.x, x3.y, str.getBytes()), 0), StandardCharsets.UTF_8);
            } catch (Exception e) {
                c3.b("ZXID updateDBValue valueID:" + i + ",value:" + str + ",error:" + e.toString());
                return;
            }
        } else {
            str2 = str;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("key", Integer.valueOf(i));
        contentValues.put("value", str2);
        c3.a("replace resultId = " + this.b.replace("zx_table", null, contentValues));
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0056, code lost:
    
        if (r2 != null) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0061, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String a(int r13) {
        /*
            r12 = this;
            java.lang.String r0 = "value"
            java.lang.String r1 = ""
            r2 = 0
            java.lang.String r3 = "key"
            java.lang.String[] r6 = new java.lang.String[]{r3, r0}     // Catch: java.lang.Throwable -> L54
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L54
            r3.<init>()     // Catch: java.lang.Throwable -> L54
            java.lang.String r4 = "key="
            r3.append(r4)     // Catch: java.lang.Throwable -> L54
            r3.append(r13)     // Catch: java.lang.Throwable -> L54
            java.lang.String r7 = r3.toString()     // Catch: java.lang.Throwable -> L54
            android.database.sqlite.SQLiteDatabase r4 = r12.b()     // Catch: java.lang.Throwable -> L54
            java.lang.String r5 = r12.c()     // Catch: java.lang.Throwable -> L54
            r10 = 0
            r11 = 0
            r8 = 0
            r9 = 0
            android.database.Cursor r2 = r4.query(r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L54
            if (r2 == 0) goto L56
            boolean r13 = r2.moveToNext()     // Catch: java.lang.Throwable -> L54
            if (r13 == 0) goto L56
            int r13 = r2.getColumnIndex(r0)     // Catch: java.lang.Throwable -> L54
            java.lang.String r1 = r2.getString(r13)     // Catch: java.lang.Throwable -> L54
            r13 = 0
            byte[] r13 = android.util.Base64.decode(r1, r13)     // Catch: java.lang.Throwable -> L54
            java.lang.String r0 = "AES/CBC/PKCS5Padding"
            javax.crypto.SecretKey r3 = com.zx.a.I8b7.x3.x     // Catch: java.lang.Throwable -> L54
            javax.crypto.spec.IvParameterSpec r4 = com.zx.a.I8b7.x3.y     // Catch: java.lang.Throwable -> L54
            byte[] r13 = com.zx.a.I8b7.w.a(r0, r3, r4, r13)     // Catch: java.lang.Throwable -> L54
            java.lang.String r0 = new java.lang.String     // Catch: java.lang.Throwable -> L54
            java.nio.charset.Charset r3 = java.nio.charset.StandardCharsets.UTF_8     // Catch: java.lang.Throwable -> L54
            r0.<init>(r13, r3)     // Catch: java.lang.Throwable -> L54
            r1 = r0
            goto L56
        L54:
            r13 = move-exception
            goto L59
        L56:
            if (r2 == 0) goto L61
            goto L5e
        L59:
            com.zx.a.I8b7.c3.a(r13)     // Catch: java.lang.Throwable -> L62
            if (r2 == 0) goto L61
        L5e:
            r2.close()
        L61:
            return r1
        L62:
            r13 = move-exception
            if (r2 == 0) goto L68
            r2.close()
        L68:
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zx.a.I8b7.h4.a(int):java.lang.String");
    }

    public void a(JSONObject jSONObject) {
        x3.m = jSONObject.toString();
        w2.a.f12724a.f12723a.a(30, x3.m, true);
        c3.a("zxc had changed refresh:" + x3.m);
    }

    public final void a(String str, byte[] bArr) throws Exception {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        File file = new File(x3.f12732a.getFilesDir().getAbsolutePath() + File.separator + "zx-core-" + str + ".zip");
        if (file.createNewFile()) {
            FileOutputStream fileOutputStream = new FileOutputStream(file, true);
            byte[] bArr2 = new byte[2048];
            while (true) {
                int read = byteArrayInputStream.read(bArr2);
                if (read != -1) {
                    fileOutputStream.write(bArr2, 0, read);
                } else {
                    fileOutputStream.close();
                    byteArrayInputStream.close();
                    return;
                }
            }
        } else {
            throw new IOException("zx createNewFile exception");
        }
    }

    public void a(String str) {
        IvParameterSpec g;
        SecretKey i;
        JSONObject a2;
        Cursor cursor = null;
        try {
            g = g();
            i = i();
            a2 = a(g, i);
        } catch (Throwable th) {
            try {
                c3.a(th);
                if (cursor == null) {
                    return;
                }
            } finally {
                if (0 != 0) {
                    cursor.close();
                }
            }
        }
        if (a2 == null) {
            return;
        }
        String string = a2.getString("mainVersion");
        String string2 = a2.getString("checksum");
        if (TextUtils.equals(string, str)) {
            cursor = b().query("zx_table", new String[]{"key", "value"}, "key=17", null, null, null, null);
            if (cursor != null && cursor.moveToNext()) {
                byte[] a3 = w.a("AES/CBC/PKCS5Padding", i, g, Base64.decode(cursor.getString(cursor.getColumnIndex("value")), 0));
                if (TextUtils.equals(string2, w.a("SHA256", a3))) {
                    a(str, a3);
                } else {
                    throw new IOException("zx checksum1 exception");
                }
            }
            if (cursor == null) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0046, code lost:
    
        if (r2 != null) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0053, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public org.json.JSONObject a(javax.crypto.spec.IvParameterSpec r12, javax.crypto.SecretKey r13) {
        /*
            r11 = this;
            java.lang.String r0 = "value"
            r1 = 0
            java.lang.String r2 = "key"
            java.lang.String[] r5 = new java.lang.String[]{r2, r0}     // Catch: java.lang.Throwable -> L49
            java.lang.String r6 = "key=18"
            android.database.sqlite.SQLiteDatabase r3 = r11.b()     // Catch: java.lang.Throwable -> L49
            java.lang.String r4 = "zx_table"
            r9 = 0
            r10 = 0
            r7 = 0
            r8 = 0
            android.database.Cursor r2 = r3.query(r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L49
            if (r2 == 0) goto L46
            boolean r3 = r2.moveToNext()     // Catch: java.lang.Throwable -> L44
            if (r3 == 0) goto L46
            int r0 = r2.getColumnIndex(r0)     // Catch: java.lang.Throwable -> L44
            java.lang.String r0 = r2.getString(r0)     // Catch: java.lang.Throwable -> L44
            r3 = 0
            byte[] r0 = android.util.Base64.decode(r0, r3)     // Catch: java.lang.Throwable -> L44
            java.lang.String r3 = "AES/CBC/PKCS5Padding"
            byte[] r12 = com.zx.a.I8b7.w.a(r3, r13, r12, r0)     // Catch: java.lang.Throwable -> L44
            org.json.JSONObject r13 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L44
            java.lang.String r0 = new java.lang.String     // Catch: java.lang.Throwable -> L44
            java.nio.charset.Charset r3 = java.nio.charset.StandardCharsets.UTF_8     // Catch: java.lang.Throwable -> L44
            r0.<init>(r12, r3)     // Catch: java.lang.Throwable -> L44
            r13.<init>(r0)     // Catch: java.lang.Throwable -> L44
            r2.close()
            return r13
        L44:
            r12 = move-exception
            goto L4b
        L46:
            if (r2 == 0) goto L53
            goto L50
        L49:
            r12 = move-exception
            r2 = r1
        L4b:
            com.zx.a.I8b7.c3.a(r12)     // Catch: java.lang.Throwable -> L54
            if (r2 == 0) goto L53
        L50:
            r2.close()
        L53:
            return r1
        L54:
            r12 = move-exception
            if (r2 == 0) goto L5a
            r2.close()
        L5a:
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zx.a.I8b7.h4.a(javax.crypto.spec.IvParameterSpec, javax.crypto.SecretKey):org.json.JSONObject");
    }
}
