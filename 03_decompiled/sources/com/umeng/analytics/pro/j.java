package com.umeng.analytics.pro;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.huawei.openalliance.ad.views.PPSLabelView;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class j {
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003c, code lost:
    
        if (r1 != null) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean a(java.lang.String r12, android.database.sqlite.SQLiteDatabase r13) {
        /*
            r0 = 0
            if (r12 != 0) goto L4
            return r0
        L4:
            r1 = 0
            java.lang.String r2 = "count(*)"
            java.lang.String[] r5 = new java.lang.String[]{r2}     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L3c
            java.lang.String r2 = "table"
            java.lang.String r12 = r12.trim()     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L3c
            java.lang.String[] r7 = new java.lang.String[]{r2, r12}     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L3c
            java.lang.String r4 = "sqlite_master"
            java.lang.String r6 = "type=? and name=?"
            r10 = 0
            r11 = 0
            r8 = 0
            r9 = 0
            r3 = r13
            android.database.Cursor r1 = r3.query(r4, r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L3c
            boolean r12 = r1.moveToNext()     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L3c
            if (r12 == 0) goto L32
            int r12 = r1.getInt(r0)     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L3c
            if (r12 <= 0) goto L32
            r0 = 1
            goto L32
        L30:
            r12 = move-exception
            goto L36
        L32:
            r1.close()
            goto L3f
        L36:
            if (r1 == 0) goto L3b
            r1.close()
        L3b:
            throw r12
        L3c:
            if (r1 == 0) goto L3f
            goto L32
        L3f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.analytics.pro.j.a(java.lang.String, android.database.sqlite.SQLiteDatabase):boolean");
    }

    public static String b(Context context) {
        return context.getDatabasePath(g.b).getParent() + File.separator;
    }

    public static String c(Context context) {
        return b(context) + g.f11274a;
    }

    public static List<String> b(List<String> list) {
        ArrayList arrayList = new ArrayList();
        try {
            for (String str : list) {
                if (Collections.frequency(arrayList, str) < 1) {
                    arrayList.add(str);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return arrayList;
    }

    public static void a(Context context) {
        if (context == null) {
            return;
        }
        try {
            File databasePath = context.getDatabasePath(g.b);
            if (databasePath != null && databasePath.exists()) {
                databasePath.delete();
            }
            h.a(context).a();
        } catch (Throwable unused) {
        }
    }

    public static String a(List<String> list) {
        return TextUtils.join("!", list);
    }

    public static List<String> a(String str) {
        return new ArrayList(Arrays.asList(str.split("!")));
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0022, code lost:
    
        if (r1.isClosed() == false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0024, code lost:
    
        r1.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003a, code lost:
    
        if (r1.isClosed() == false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean a(android.database.sqlite.SQLiteDatabase r10, java.lang.String r11, java.lang.String r12) {
        /*
            r0 = 0
            r1 = 0
            java.lang.String r9 = "LIMIT 0"
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r2 = r10
            r3 = r11
            android.database.Cursor r1 = r2.query(r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L1a java.lang.Exception -> L34
            if (r1 == 0) goto L1c
            int r10 = r1.getColumnIndex(r12)     // Catch: java.lang.Throwable -> L1a java.lang.Exception -> L34
            r11 = -1
            if (r10 == r11) goto L1c
            r0 = 1
            goto L1c
        L1a:
            r10 = move-exception
            goto L28
        L1c:
            if (r1 == 0) goto L3d
            boolean r10 = r1.isClosed()
            if (r10 != 0) goto L3d
        L24:
            r1.close()
            goto L3d
        L28:
            if (r1 == 0) goto L33
            boolean r11 = r1.isClosed()
            if (r11 != 0) goto L33
            r1.close()
        L33:
            throw r10
        L34:
            if (r1 == 0) goto L3d
            boolean r10 = r1.isClosed()
            if (r10 != 0) goto L3d
            goto L24
        L3d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.analytics.pro.j.a(android.database.sqlite.SQLiteDatabase, java.lang.String, java.lang.String):boolean");
    }

    public static void a(SQLiteDatabase sQLiteDatabase, String str, String str2, String str3) {
        sQLiteDatabase.execSQL("alter table " + str + " add " + str2 + PPSLabelView.Code + str3);
    }
}
