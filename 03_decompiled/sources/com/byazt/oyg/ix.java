package com.byazt.oyg;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.oeb.m;
import com.byazt.oeb.t;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 838, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public static final C0244ix[] l;
    public static final com.byazt.oyg.st[] re;
    public final st eb;
    public final com.byazt.yw.k k;
    public String mi;
    public static final int[] st = {1};
    public static final HashMap<String, com.byazt.oyg.st> ix = new HashMap<>();

    @com.byazt.od.st(st = {0, 1, 838, 293})
    /* renamed from: com.byazt.oyg.ix$ix, reason: collision with other inner class name */
    public static class C0244ix {
        public int ix;
        public int l;
        public String st;

        /* JADX INFO: Access modifiers changed from: private */
        public static void ix() {
            for (C0244ix c0244ix : ix.l) {
                c0244ix.st = "";
                c0244ix.ix = 0;
                c0244ix.l = 0;
            }
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(this.l);
            sb.append("-");
            sb.append(this.st);
            sb.append("-");
            sb.append(this.ix);
            return sb.toString();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void st(com.byazt.oyg.st stVar) {
            String lg = stVar.lg();
            if (lg == null || lg.length() <= this.ix) {
                return;
            }
            this.st = stVar.dm();
            this.ix = lg.length();
        }
    }

    @com.byazt.od.st(st = {0, 1, 838, 29})
    public static class st extends SQLiteOpenHelper {
        public st(@Nullable Context context, @Nullable String str, @Nullable SQLiteDatabase.CursorFactory cursorFactory, int i) {
            super(new com.byazt.nt.st(context), str, cursorFactory, i);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            try {
                sQLiteDatabase.beginTransaction();
                Iterator<com.byazt.oyg.st> it = ix.ix.values().iterator();
                while (it.hasNext()) {
                    String l = it.next().l();
                    if (l != null) {
                        sQLiteDatabase.execSQL(l);
                    }
                }
                sQLiteDatabase.setTransactionSuccessful();
            } catch (Throwable th) {
                try {
                    m.ix(th);
                } finally {
                    t.st(sQLiteDatabase);
                }
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            onUpgrade(sQLiteDatabase, i, i2);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            m.k("onUpgrade, " + i + ", " + i2, null);
            try {
                sQLiteDatabase.beginTransaction();
                Iterator<com.byazt.oyg.st> it = ix.ix.values().iterator();
                while (it.hasNext()) {
                    sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + it.next().k());
                }
                sQLiteDatabase.setTransactionSuccessful();
            } finally {
                try {
                    onCreate(sQLiteDatabase);
                } finally {
                }
            }
            onCreate(sQLiteDatabase);
        }
    }

    static {
        st(new dm());
        st(new re(true));
        st(new lg());
        st(new mi());
        com.byazt.oyg.st[] stVarArr = {new l(), new eb(null, false, null), new k("", new JSONObject())};
        re = stVarArr;
        for (int i = 0; i < 3; i++) {
            st(stVarArr[i]);
        }
        l = new C0244ix[]{new C0244ix(), new C0244ix(), new C0244ix()};
    }

    public ix(com.byazt.yw.k kVar) {
        this.eb = new st(kVar.getContext(), "bd_embed_tea_agent.db", null, 30);
        this.k = kVar;
    }

    private String ix(String str, boolean z) {
        StringBuilder sb = new StringBuilder("DELETE FROM page WHERE session_id");
        sb.append(z ? "='" : "!='");
        sb.append(str);
        sb.append("'");
        return sb.toString();
    }

    private String st(String str, boolean z) {
        StringBuilder sb = new StringBuilder("SELECT * FROM page WHERE session_id");
        sb.append(z ? "='" : "!='");
        sb.append(str);
        sb.append("' ORDER BY ");
        sb.append(z ? "session_id," : "");
        sb.append("duration DESC LIMIT 500");
        return sb.toString();
    }

    public void setResult(ArrayList<mi> arrayList, ArrayList<mi> arrayList2, ArrayList<mi> arrayList3) {
        SQLiteDatabase writableDatabase;
        SQLiteDatabase sQLiteDatabase = null;
        m.st("setResult, " + arrayList + ", " + arrayList2, null);
        Iterator<mi> it = arrayList2.iterator();
        while (it.hasNext()) {
            mi next = it.next();
            if (!arrayList3.contains(next) && Math.abs(System.currentTimeMillis() - next.ix) > 864000000) {
                arrayList.add(next);
                it.remove();
            }
        }
        try {
            writableDatabase = this.eb.getWritableDatabase();
        } catch (Throwable th) {
            th = th;
        }
        try {
            writableDatabase.beginTransaction();
            try {
                Iterator<mi> it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    mi next2 = it2.next();
                    if (arrayList3.contains(next2)) {
                        st(next2, true, writableDatabase, false);
                    } else {
                        writableDatabase.execSQL("DELETE FROM pack WHERE _id=?", new String[]{String.valueOf(next2.st)});
                    }
                }
            } catch (Throwable th2) {
                m.ix(th2);
            }
            Iterator<mi> it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                mi next3 = it3.next();
                if (next3.q != null) {
                    st((String) null);
                }
                if (!arrayList3.contains(next3)) {
                    long j = next3.st;
                    int i = next3.t + 1;
                    next3.t = i;
                    writableDatabase.execSQL(st(j, i));
                }
            }
            writableDatabase.setTransactionSuccessful();
            t.st(writableDatabase);
        } catch (Throwable th3) {
            th = th3;
            sQLiteDatabase = writableDatabase;
            try {
                m.ix(th);
            } finally {
                t.st(sQLiteDatabase);
            }
        }
    }

    private String st(com.byazt.oyg.st stVar, String str, boolean z, int i, int i2) {
        StringBuilder sb = new StringBuilder("SELECT * FROM ");
        sb.append(stVar.k());
        sb.append(" WHERE session_id");
        sb.append(z ? "='" : "!='");
        sb.append(str);
        sb.append("' AND event_type='");
        sb.append(i2);
        sb.append("' ORDER BY _id LIMIT ");
        sb.append(i);
        return sb.toString();
    }

    private String st(String str, int i, String str2, boolean z, long j) {
        StringBuilder sb = new StringBuilder("DELETE FROM ");
        sb.append(str);
        sb.append(" WHERE session_id");
        sb.append(z ? "='" : "!='");
        sb.append(str2);
        sb.append("' AND event_type='");
        sb.append(i);
        sb.append("' AND _id<=");
        sb.append(j);
        return sb.toString();
    }

    private String st(long j, int i) {
        return "UPDATE pack SET _fail=" + i + " WHERE _id=" + j;
    }

    private static void st(com.byazt.oyg.st stVar) {
        ix.put(stVar.k(), stVar);
    }

    private boolean st(String str) {
        m.st("needLaunch, " + this.mi + ", " + str);
        if (TextUtils.equals(str, this.mi)) {
            return false;
        }
        this.mi = str;
        return true;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(22:3|4|5|6|7|8|9|10|11|(9:15|16|17|(7:19|20|21|22|23|24|25)(7:62|63|64|(1:66)|67|(1:69)|70)|26|27|28|13|12)|77|78|(1:82)|84|85|(2:87|(8:89|90|91|92|94|95|96|35))|104|92|94|95|96|35) */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x013e, code lost:
    
        com.byazt.oeb.m.ix(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x013c, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0157 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized java.util.ArrayList<com.byazt.oyg.mi> st(org.json.JSONObject r31) {
        /*
            Method dump skipped, instructions count: 376
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.oyg.ix.st(org.json.JSONObject):java.util.ArrayList");
    }

    private void st(JSONObject jSONObject, boolean z, mi miVar, SQLiteDatabase sQLiteDatabase) {
        for (int i : st) {
            JSONArray[] jSONArrayArr = new JSONArray[3];
            long[] jArr = new long[3];
            int st2 = st(0, sQLiteDatabase, miVar.k, z, i, jSONArrayArr, jArr);
            if (st(jArr)) {
                int i2 = st2;
                while (true) {
                    miVar.st(jSONObject, null, null, null, jSONArrayArr, jArr, i);
                    st(miVar, z, sQLiteDatabase, true);
                    int i3 = i2;
                    while (i3 < re.length) {
                        i3 = st(i3, sQLiteDatabase, miVar.k, z, i, jSONArrayArr, jArr);
                        if (st(jArr)) {
                            break;
                        }
                    }
                    i2 = i3;
                }
            }
        }
    }

    private JSONObject st(re reVar, JSONObject jSONObject) {
        if (TextUtils.equals(reVar.t, this.k.k().l()) && reVar.sl == this.k.k().ix()) {
            return jSONObject;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            t.ix(jSONObject2, jSONObject);
            jSONObject2.put("app_version", reVar.t);
            jSONObject2.put("version_code", reVar.sl);
            return jSONObject2;
        } catch (JSONException e) {
            m.ix(e);
            return jSONObject;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void st(org.json.JSONObject r16, com.byazt.oyg.re r17, com.byazt.oyg.mi r18, android.database.sqlite.SQLiteDatabase r19, org.json.JSONArray[] r20, long[] r21, java.util.ArrayList<com.byazt.oyg.mi> r22) {
        /*
            r15 = this;
            r8 = r15
            r9 = r17
            r10 = r21
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "packCurrentData, "
            r0.<init>(r1)
            java.lang.String r1 = r9.k
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            com.byazt.oeb.m.st(r0)
            java.lang.String r0 = r9.k
            boolean r11 = r15.st(r0)
            java.lang.String r3 = r9.k
            r4 = 1
            r5 = 0
            r1 = 0
            r0 = r15
            r2 = r19
            r6 = r20
            r7 = r21
            int r12 = r0.st(r1, r2, r3, r4, r5, r6, r7)
            r13 = 0
            if (r11 != 0) goto L37
            boolean r0 = r15.st(r10)
            if (r0 == 0) goto L5d
        L37:
            if (r11 == 0) goto L3b
            r2 = r9
            goto L3c
        L3b:
            r2 = r13
        L3c:
            r4 = 0
            r7 = 0
            r3 = 0
            r0 = r18
            r1 = r16
            r5 = r20
            r6 = r21
            r0.st(r1, r2, r3, r4, r5, r6, r7)
            com.byazt.oyg.st[] r0 = com.byazt.oyg.ix.re
            int r0 = r0.length
            if (r12 < r0) goto L63
            com.byazt.oyg.st r0 = r18.clone()
            com.byazt.oyg.mi r0 = (com.byazt.oyg.mi) r0
            r0.m()
            r1 = r22
            r1.add(r0)
        L5d:
            r11 = r19
            r1 = r12
            r12 = r18
            goto L6d
        L63:
            r0 = r18
        L65:
            r1 = 1
            r11 = r19
            r15.st(r0, r1, r11, r1)
            r1 = r12
            r12 = r0
        L6d:
            com.byazt.oyg.st[] r0 = com.byazt.oyg.ix.re
            int r0 = r0.length
            if (r1 >= r0) goto La3
            java.lang.String r3 = r9.k
            r4 = 1
            r5 = 0
            r0 = r15
            r2 = r19
            r6 = r20
            r7 = r21
            int r14 = r0.st(r1, r2, r3, r4, r5, r6, r7)
            boolean r0 = r15.st(r10)
            if (r0 == 0) goto La1
            java.lang.String r0 = r9.k
            boolean r0 = r15.st(r0)
            if (r0 == 0) goto L91
            r2 = r9
            goto L92
        L91:
            r2 = r13
        L92:
            r4 = 0
            r7 = 0
            r3 = 0
            r0 = r12
            r1 = r16
            r5 = r20
            r6 = r21
            r0.st(r1, r2, r3, r4, r5, r6, r7)
            r12 = r14
            goto L65
        La1:
            r1 = r14
            goto L6d
        La3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.oyg.ix.st(org.json.JSONObject, com.byazt.oyg.re, com.byazt.oyg.mi, android.database.sqlite.SQLiteDatabase, org.json.JSONArray[], long[], java.util.ArrayList):void");
    }

    private void st(JSONObject jSONObject, re reVar, mi miVar, dm dmVar, lg lgVar, SQLiteDatabase sQLiteDatabase, JSONArray[] jSONArrayArr, long[] jArr) {
        boolean z;
        boolean z2;
        m.st("packHistoryData, " + reVar.k);
        JSONArray st2 = st(reVar, true, lgVar, dmVar, sQLiteDatabase);
        reVar.ax = st2.length() == 0;
        int st3 = st(0, sQLiteDatabase, reVar.k, true, 0, jSONArrayArr, jArr);
        if (reVar.ax) {
            miVar.st(jSONObject, st(reVar.k) ? reVar : null, null, null, jSONArrayArr, jArr, 0);
            z = true;
        } else {
            z = true;
            miVar.st(jSONObject, null, lgVar, st2, jSONArrayArr, jArr, 0);
        }
        mi miVar2 = miVar;
        SQLiteDatabase sQLiteDatabase2 = sQLiteDatabase;
        while (true) {
            st(miVar2, z, sQLiteDatabase2, z);
            int i = st3;
            while (i < re.length) {
                z2 = z;
                i = st(i, sQLiteDatabase, reVar.k, true, 0, jSONArrayArr, jArr);
                if (st(jArr)) {
                    break;
                } else {
                    z = z2;
                }
            }
            return;
            miVar.st(jSONObject, null, null, null, jSONArrayArr, jArr, 0);
            miVar2 = miVar;
            sQLiteDatabase2 = sQLiteDatabase;
            st3 = i;
            z = z2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void st(org.json.JSONObject r18, com.byazt.oyg.re r19, com.byazt.oyg.lg r20, com.byazt.oyg.dm r21, com.byazt.oyg.mi r22, android.database.sqlite.SQLiteDatabase r23, java.lang.String r24, org.json.JSONArray[] r25, long[] r26) {
        /*
            r17 = this;
            r8 = r17
            r9 = r19
            r10 = r24
            r11 = r26
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "packLostData, "
            r0.<init>(r1)
            r0.append(r10)
            java.lang.String r0 = r0.toString()
            com.byazt.oeb.m.st(r0)
            r9.k = r10
            r12 = 0
            r9.g = r12
            r13 = r22
            r13.k = r10
            r2 = 0
            r0 = r17
            r1 = r19
            r3 = r20
            r4 = r21
            r5 = r23
            org.json.JSONArray r14 = r0.st(r1, r2, r3, r4, r5)
            r4 = 0
            r5 = 0
            r1 = 0
            r2 = r23
            r3 = r24
            r6 = r25
            r7 = r26
            int r0 = r0.st(r1, r2, r3, r4, r5, r6, r7)
            int r1 = r14.length()
            r15 = 1
            if (r1 != 0) goto L49
            r1 = r15
            goto L4a
        L49:
            r1 = r12
        L4a:
            r9.ax = r1
            boolean r1 = r8.st(r11)
            r16 = 0
            if (r1 != 0) goto L5d
            boolean r1 = r9.ax
            if (r1 != 0) goto L59
            goto L5d
        L59:
            r14 = r23
            r1 = r0
            goto L82
        L5d:
            boolean r1 = r9.ax
            if (r1 != 0) goto L64
            r2 = r20
            goto L66
        L64:
            r2 = r16
        L66:
            if (r1 != 0) goto L6c
            r9 = r0
            r3 = r2
            r4 = r14
            goto L70
        L6c:
            r9 = r0
            r3 = r2
            r4 = r16
        L70:
            r7 = 0
            r2 = 0
            r0 = r13
            r1 = r18
            r5 = r25
            r6 = r26
            r0.st(r1, r2, r3, r4, r5, r6, r7)
            r14 = r23
            r8.st(r13, r12, r14, r15)
            r1 = r9
        L82:
            com.byazt.oyg.st[] r0 = com.byazt.oyg.ix.re
            int r0 = r0.length
            if (r1 >= r0) goto La1
            r4 = 0
            r5 = 0
            r0 = r17
            r2 = r23
            r3 = r24
            r6 = r25
            r7 = r26
            int r1 = r0.st(r1, r2, r3, r4, r5, r6, r7)
            boolean r0 = r8.st(r11)
            if (r0 == 0) goto L82
            r0 = r1
            r2 = r16
            goto L6c
        La1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.oyg.ix.st(org.json.JSONObject, com.byazt.oyg.re, com.byazt.oyg.lg, com.byazt.oyg.dm, com.byazt.oyg.mi, android.database.sqlite.SQLiteDatabase, java.lang.String, org.json.JSONArray[], long[]):void");
    }

    private boolean st(long[] jArr) {
        return jArr[0] > 0 || jArr[1] > 0 || jArr[2] > 0;
    }

    public void st(mi miVar, boolean z, SQLiteDatabase sQLiteDatabase, boolean z2) {
        boolean z3;
        if (sQLiteDatabase == null) {
            sQLiteDatabase = this.eb.getWritableDatabase();
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            try {
                sQLiteDatabase.beginTransaction();
            } catch (Throwable th) {
                try {
                    m.ix(th);
                    if (z3) {
                        t.st(sQLiteDatabase);
                        return;
                    }
                    return;
                } finally {
                    if (z3) {
                        t.st(sQLiteDatabase);
                    }
                }
            }
        }
        if (z2 && sQLiteDatabase.insert("pack", null, miVar.ix((ContentValues) null)) < 0) {
            if (miVar.q != null) {
                st((String) null);
            }
            if (z3) {
                return;
            } else {
                return;
            }
        }
        long j = miVar.e;
        if (j > 0) {
            sQLiteDatabase.execSQL(st("event", miVar.m, miVar.k, z, j));
        }
        long j2 = miVar.f;
        if (j2 > 0) {
            sQLiteDatabase.execSQL(st("eventv3", miVar.m, miVar.k, z, j2));
        }
        long j3 = miVar.jf;
        if (j3 > 0) {
            sQLiteDatabase.execSQL(st("event_misc", miVar.m, miVar.k, z, j3));
        }
        if (z3) {
            sQLiteDatabase.setTransactionSuccessful();
        }
        if (z3) {
            t.st(sQLiteDatabase);
        }
    }

    private int st(int i, SQLiteDatabase sQLiteDatabase, String str, boolean z, int i2, JSONArray[] jSONArrayArr, long[] jArr) {
        C0244ix.ix();
        int i3 = 0;
        while (i3 < i) {
            jSONArrayArr[i3] = null;
            jArr[i3] = 0;
            i3++;
        }
        int i4 = i3;
        int i5 = 200;
        while (i5 > 0 && i4 < re.length) {
            st(sQLiteDatabase, str, i5, i4, z, jSONArrayArr, jArr, i2);
            int length = jSONArrayArr[i4].length();
            i5 -= length;
            l[i4].l = length;
            if (i5 > 0) {
                i4++;
            }
        }
        for (int i6 = i4 + 1; i6 < jSONArrayArr.length; i6++) {
            jSONArrayArr[i6] = null;
            jArr[i6] = 0;
        }
        return i4;
    }

    private void st(SQLiteDatabase sQLiteDatabase, String str, int i, int i2, boolean z, JSONArray[] jSONArrayArr, long[] jArr, int i3) {
        com.byazt.oyg.st stVar = re[i2];
        JSONArray jSONArray = new JSONArray();
        Cursor cursor = null;
        long j = 0;
        try {
            Cursor rawQuery = sQLiteDatabase.rawQuery(st(stVar, str, z, i, i3), null);
            for (int i4 = 0; rawQuery.moveToNext() && i4 <= 200; i4++) {
                try {
                    stVar.st(rawQuery);
                    l[i2].st(stVar);
                    if (m.ix) {
                        m.st("queryEvent, " + stVar, null);
                    }
                    jSONArray.put(stVar.re());
                    long j2 = stVar.st;
                    if (j2 > j) {
                        j = j2;
                    }
                } catch (Throwable th) {
                    th = th;
                    cursor = rawQuery;
                    try {
                        m.ix(th);
                        if (cursor != null) {
                            cursor.close();
                        }
                        jSONArrayArr[i2] = jSONArray;
                        jArr[i2] = j;
                    } finally {
                    }
                }
            }
            rawQuery.close();
        } catch (Throwable th2) {
            th = th2;
        }
        jSONArrayArr[i2] = jSONArray;
        jArr[i2] = j;
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x00dd, code lost:
    
        if (r12 != null) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private org.json.JSONArray st(com.byazt.oyg.re r22, boolean r23, com.byazt.oyg.lg r24, com.byazt.oyg.dm r25, android.database.sqlite.SQLiteDatabase r26) {
        /*
            Method dump skipped, instructions count: 325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.oyg.ix.st(com.byazt.oyg.re, boolean, com.byazt.oyg.lg, com.byazt.oyg.dm, android.database.sqlite.SQLiteDatabase):org.json.JSONArray");
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x003a, code lost:
    
        if (r3 == null) goto L16;
     */
    @androidx.annotation.NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.ArrayList<com.byazt.oyg.mi> st() {
        /*
            r5 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.HashMap<java.lang.String, com.byazt.oyg.st> r1 = com.byazt.oyg.ix.ix
            java.lang.String r2 = "pack"
            java.lang.Object r1 = r1.get(r2)
            com.byazt.oyg.mi r1 = (com.byazt.oyg.mi) r1
            r2 = 0
            com.byazt.oyg.ix$st r3 = r5.eb     // Catch: java.lang.Throwable -> L35
            android.database.sqlite.SQLiteDatabase r3 = r3.getWritableDatabase()     // Catch: java.lang.Throwable -> L35
            java.lang.String r4 = "SELECT * FROM pack ORDER BY _id DESC LIMIT 8"
            android.database.Cursor r3 = r3.rawQuery(r4, r2)     // Catch: java.lang.Throwable -> L35
        L1c:
            boolean r4 = r3.moveToNext()     // Catch: java.lang.Throwable -> L2f
            if (r4 == 0) goto L31
            com.byazt.oyg.st r1 = r1.clone()     // Catch: java.lang.Throwable -> L2f
            com.byazt.oyg.mi r1 = (com.byazt.oyg.mi) r1     // Catch: java.lang.Throwable -> L2f
            r1.st(r3)     // Catch: java.lang.Throwable -> L2f
            r0.add(r1)     // Catch: java.lang.Throwable -> L2f
            goto L1c
        L2f:
            r1 = move-exception
            goto L37
        L31:
            r3.close()
            goto L3d
        L35:
            r1 = move-exception
            r3 = r2
        L37:
            com.byazt.oeb.m.ix(r1)     // Catch: java.lang.Throwable -> L4f
            if (r3 == 0) goto L3d
            goto L31
        L3d:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "queryPack, "
            r1.<init>(r3)
            r1.append(r0)
            java.lang.String r1 = r1.toString()
            com.byazt.oeb.m.st(r1, r2)
            return r0
        L4f:
            r0 = move-exception
            if (r3 == 0) goto L55
            r3.close()
        L55:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.oyg.ix.st():java.util.ArrayList");
    }

    public void st(@NonNull ArrayList<com.byazt.oyg.st> arrayList) {
        ArrayList arrayList2 = new ArrayList(4);
        ArrayList arrayList3 = new ArrayList(4);
        SQLiteDatabase sQLiteDatabase = null;
        try {
            SQLiteDatabase writableDatabase = this.eb.getWritableDatabase();
            try {
                writableDatabase.beginTransaction();
                Iterator<com.byazt.oyg.st> it = arrayList.iterator();
                ContentValues contentValues = null;
                while (it.hasNext()) {
                    com.byazt.oyg.st next = it.next();
                    String k = next.k();
                    contentValues = next.ix(contentValues);
                    next.st = writableDatabase.insert(k, null, contentValues);
                    if ("event".equals(next.k())) {
                        arrayList3.add(next);
                    } else if ("eventv3".equals(next.k())) {
                        arrayList3.add(next);
                    } else if (next instanceof re) {
                        arrayList2.add((re) next);
                    }
                }
                writableDatabase.setTransactionSuccessful();
                t.st(writableDatabase);
            } catch (Throwable th) {
                th = th;
                sQLiteDatabase = writableDatabase;
                try {
                    m.ix(th);
                } finally {
                    t.st(sQLiteDatabase);
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
