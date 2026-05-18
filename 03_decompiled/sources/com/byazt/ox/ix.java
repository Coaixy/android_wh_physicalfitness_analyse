package com.byazt.ox;

import android.content.ContentValues;
import com.byazt.hv.jf;

@com.byazt.od.st(st = {0, 1, 768, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public static final ix st = new ix();

    public void insert(st stVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("dev1", Long.valueOf(stVar.lg()));
        contentValues.put("dev2", Long.valueOf(stVar.m()));
        contentValues.put("dev3", Long.valueOf(stVar.v()));
        contentValues.put("dev4", Long.valueOf(stVar.sl()));
        contentValues.put("dev5", Integer.valueOf(stVar.t()));
        contentValues.put("dev6", Long.valueOf(stVar.dm()));
        contentValues.put("dev7", Long.valueOf(stVar.st()));
        contentValues.put("dev8", Long.valueOf(stVar.ix()));
        com.byazt.ma.st.insert(jf.getContext(), "sdk_launch", contentValues);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x00bd, code lost:
    
        if (r3 == null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00c0, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.List<com.byazt.ox.st> st(long r19) {
        /*
            r18 = this;
            r0 = 518400000(0x1ee62800, double:2.56123631E-315)
            long r0 = r19 - r0
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r3 = 0
            android.content.Context r4 = com.byazt.hv.jf.getContext()     // Catch: java.lang.Throwable -> La8 java.lang.Exception -> Lb0
            java.lang.String r5 = "sdk_launch"
            java.lang.String r7 = "dev1 > ?"
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch: java.lang.Throwable -> La8 java.lang.Exception -> Lb0
            java.lang.String[] r8 = new java.lang.String[]{r0}     // Catch: java.lang.Throwable -> La8 java.lang.Exception -> Lb0
            java.lang.String r11 = "dev1 DESC"
            r6 = 0
            r9 = 0
            r10 = 0
            android.database.Cursor r3 = com.byazt.ma.st.query(r4, r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> La8 java.lang.Exception -> Lb0
            if (r3 == 0) goto Lb3
        L26:
            boolean r0 = r3.moveToNext()     // Catch: java.lang.Throwable -> La8 java.lang.Exception -> Lb0
            if (r0 == 0) goto Lb3
            java.lang.String r0 = "dev1"
            int r0 = r3.getColumnIndex(r0)     // Catch: java.lang.Throwable -> La8 java.lang.Exception -> Lb0
            long r0 = r3.getLong(r0)     // Catch: java.lang.Throwable -> La8 java.lang.Exception -> Lb0
            java.lang.String r4 = "dev2"
            int r4 = r3.getColumnIndex(r4)     // Catch: java.lang.Throwable -> La8 java.lang.Exception -> Lb0
            long r4 = r3.getLong(r4)     // Catch: java.lang.Throwable -> La8 java.lang.Exception -> Lb0
            java.lang.String r6 = "dev3"
            int r6 = r3.getColumnIndex(r6)     // Catch: java.lang.Throwable -> La8 java.lang.Exception -> Lb0
            long r6 = r3.getLong(r6)     // Catch: java.lang.Throwable -> La8 java.lang.Exception -> Lb0
            java.lang.String r8 = "dev4"
            int r8 = r3.getColumnIndex(r8)     // Catch: java.lang.Throwable -> La8 java.lang.Exception -> Lb0
            long r8 = r3.getLong(r8)     // Catch: java.lang.Throwable -> La8 java.lang.Exception -> Lb0
            java.lang.String r10 = "dev5"
            int r10 = r3.getColumnIndex(r10)     // Catch: java.lang.Throwable -> La8 java.lang.Exception -> Lb0
            long r10 = r3.getLong(r10)     // Catch: java.lang.Throwable -> La8 java.lang.Exception -> Lb0
            java.lang.String r12 = "dev6"
            int r12 = r3.getColumnIndex(r12)     // Catch: java.lang.Throwable -> La8 java.lang.Exception -> Lb0
            long r12 = r3.getLong(r12)     // Catch: java.lang.Throwable -> La8 java.lang.Exception -> Lb0
            java.lang.String r14 = "dev7"
            int r14 = r3.getColumnIndex(r14)     // Catch: java.lang.Throwable -> La8 java.lang.Exception -> Lb0
            long r14 = r3.getLong(r14)     // Catch: java.lang.Throwable -> La8 java.lang.Exception -> Lb0
            r19 = r2
            java.lang.String r2 = "dev8"
            int r2 = r3.getColumnIndex(r2)     // Catch: java.lang.Throwable -> La8 java.lang.Exception -> Lac
            r16 = r14
            long r14 = r3.getLong(r2)     // Catch: java.lang.Throwable -> La8 java.lang.Exception -> Lac
            com.byazt.ox.st r2 = new com.byazt.ox.st     // Catch: java.lang.Throwable -> La8 java.lang.Exception -> Lac
            r2.<init>()     // Catch: java.lang.Throwable -> La8 java.lang.Exception -> Lac
            r2.k(r0)     // Catch: java.lang.Throwable -> La8 java.lang.Exception -> Lac
            r2.eb(r4)     // Catch: java.lang.Throwable -> La8 java.lang.Exception -> Lac
            r2.re(r6)     // Catch: java.lang.Throwable -> La8 java.lang.Exception -> Lac
            r2.mi(r8)     // Catch: java.lang.Throwable -> La8 java.lang.Exception -> Lac
            int r0 = (int) r10     // Catch: java.lang.Throwable -> La8 java.lang.Exception -> Lac
            r2.ix(r0)     // Catch: java.lang.Throwable -> La8 java.lang.Exception -> Lac
            r2.l(r12)     // Catch: java.lang.Throwable -> La8 java.lang.Exception -> Lac
            r0 = r16
            r2.st(r0)     // Catch: java.lang.Throwable -> La8 java.lang.Exception -> Lac
            r2.ix(r14)     // Catch: java.lang.Throwable -> La8 java.lang.Exception -> Lac
            r1 = r19
            r1.add(r2)     // Catch: java.lang.Throwable -> La8 java.lang.Exception -> Laa
            r2 = r1
            goto L26
        La8:
            r0 = move-exception
            goto Lc1
        Laa:
            r0 = move-exception
            goto Lba
        Lac:
            r0 = move-exception
            r1 = r19
            goto Lba
        Lb0:
            r0 = move-exception
            r1 = r2
            goto Lba
        Lb3:
            r1 = r2
            if (r3 == 0) goto Lc0
        Lb6:
            r3.close()
            goto Lc0
        Lba:
            com.byazt.hd.ax.st(r0)     // Catch: java.lang.Throwable -> La8
            if (r3 == 0) goto Lc0
            goto Lb6
        Lc0:
            return r1
        Lc1:
            if (r3 == 0) goto Lc6
            r3.close()
        Lc6:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.ox.ix.st(long):java.util.List");
    }

    public void st() {
        com.byazt.ma.st.delete(jf.getContext(), "sdk_launch", "dev1 < ?", new String[]{String.valueOf(l.eb().lg() - 2592000000L)});
    }
}
