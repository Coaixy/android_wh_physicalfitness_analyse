package com.hihonor.hianalytics.hnha;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.hihonor.hianalytics.hnha.e0;
import com.hihonor.hianalytics.hnha.f0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class f0 extends y implements e0.a {
    private final ContentValues b = new ContentValues();
    private long c = -1;
    private final s3 d = new s3(new Runnable() { // from class: jo1
        @Override // java.lang.Runnable
        public final void run() {
            f0.this.e();
        }
    });

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    private final e0 f5078a = new e0(this);

    private int a(SQLiteDatabase sQLiteDatabase, String str, String str2, int[] iArr) {
        Cursor cursor = null;
        try {
            StringBuilder sb = new StringBuilder();
            int length = iArr.length;
            for (int i = 0; i < length; i++) {
                sb.append(iArr[i]);
                if (i != length - 1) {
                    sb.append(",");
                }
            }
            cursor = sQLiteDatabase.rawQuery("SELECT COUNT(*) FROM " + str + " WHERE  _dataState != 1 AND " + str2 + " NOT IN (" + ((Object) sb) + ")", null);
            cursor.moveToFirst();
            int i2 = cursor.getInt(0);
            com.hihonor.hianalytics.util.k.a(cursor);
            return i2;
        } catch (Throwable th) {
            com.hihonor.hianalytics.util.k.a(cursor);
            throw th;
        }
    }

    private synchronized void d() {
        long a2 = com.hihonor.hianalytics.util.r.a(true);
        t3.a(this.d);
        long j = this.c;
        long j2 = a2 - j;
        long j3 = j <= 0 ? -1000L : 10000 - j2;
        if (j3 <= 0) {
            j3 = 10;
        }
        j2.a("StatSqliteHandler", "checkToClearDeletableStats lastMillis=" + this.c + ",interval=" + j2);
        t3.a(this.d, j3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        this.c = com.hihonor.hianalytics.util.r.a(true);
        u3.a(3, new Runnable() { // from class: io1
            @Override // java.lang.Runnable
            public final void run() {
                f0.this.f();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f() {
        long a2 = com.hihonor.hianalytics.util.r.a();
        SQLiteDatabase a3 = this.f5078a.a(true);
        a3.beginTransaction();
        try {
            j2.c("StatSqliteHandler", "doClearDeletableStats spendTime=" + com.hihonor.hianalytics.util.r.e(a2) + ",num=(" + a3.delete("statEvents", "_dataState = 1", null) + "," + a3.delete("statReports", "_dataState = 1", null) + "," + a3.delete("statNetSends", "_dataState = 1", null) + ")");
            a3.setTransactionSuccessful();
        } finally {
            a3.endTransaction();
            this.f5078a.b();
        }
    }

    @Override // com.hihonor.hianalytics.hnha.y
    public int b(List<h3> list, final boolean z) {
        final int size = list == null ? 0 : list.size();
        if (size <= 0) {
            j2.a("StatSqliteHandler", "updateStatRequestId empty directReturn Success");
            return 0;
        }
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        LinkedList linkedList3 = new LinkedList();
        a(list, linkedList, linkedList2, linkedList3);
        final int size2 = linkedList.size();
        final int size3 = linkedList2.size();
        final int size4 = linkedList3.size();
        final Map<String, List<h3>> b = b(linkedList);
        final Map<String, List<h3>> b2 = b(linkedList2);
        final Map<String, List<h3>> b3 = b(linkedList3);
        final ContentValues contentValues = new ContentValues();
        final int i = z ? 5 : 4;
        return ((Integer) u3.a(3, 0, new q3() { // from class: ko1
            @Override // com.hihonor.hianalytics.hnha.q3
            public final Object a() {
                Integer a2;
                a2 = f0.this.a(size2, b, contentValues, i, size3, b2, size4, b3, size, z);
                return a2;
            }
        })).intValue();
    }

    @Override // com.hihonor.hianalytics.hnha.y
    public void c() {
        d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:59:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x023e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ android.util.Pair b(long r39, long r41, int r43, long r44, int r46, long r47, int r49) {
        /*
            Method dump skipped, instructions count: 768
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hihonor.hianalytics.hnha.f0.b(long, long, int, long, int, long, int):android.util.Pair");
    }

    private void c(@NonNull Cursor cursor, @NonNull List<h3> list) {
        Cursor cursor2 = cursor;
        int columnIndexOrThrow = cursor2.getColumnIndexOrThrow("_id");
        int columnIndexOrThrow2 = cursor2.getColumnIndexOrThrow("_statType");
        int columnIndexOrThrow3 = cursor2.getColumnIndexOrThrow("_sTime");
        int columnIndexOrThrow4 = cursor2.getColumnIndexOrThrow("_sTimeZone");
        int columnIndexOrThrow5 = cursor2.getColumnIndexOrThrow("_cTime");
        int columnIndexOrThrow6 = cursor2.getColumnIndexOrThrow("_appId");
        int columnIndexOrThrow7 = cursor2.getColumnIndexOrThrow("_sdkVersion");
        int columnIndexOrThrow8 = cursor2.getColumnIndexOrThrow("_appVersion");
        int columnIndexOrThrow9 = cursor2.getColumnIndexOrThrow("_statNum");
        int columnIndexOrThrow10 = cursor2.getColumnIndexOrThrow("_state");
        int columnIndexOrThrow11 = cursor2.getColumnIndexOrThrow("_tag");
        int columnIndexOrThrow12 = cursor2.getColumnIndexOrThrow("_type");
        int columnIndexOrThrow13 = cursor2.getColumnIndexOrThrow("_reportType");
        int columnIndexOrThrow14 = cursor2.getColumnIndexOrThrow("_reqId");
        int columnIndexOrThrow15 = cursor2.getColumnIndexOrThrow("_otherDesc");
        while (cursor.moveToNext()) {
            long j = cursor2.getLong(columnIndexOrThrow);
            int i = cursor2.getInt(columnIndexOrThrow2);
            long j2 = cursor2.getLong(columnIndexOrThrow3);
            String string = cursor2.getString(columnIndexOrThrow4);
            int i2 = columnIndexOrThrow;
            long j3 = cursor2.getLong(columnIndexOrThrow5);
            String string2 = cursor2.getString(columnIndexOrThrow6);
            String string3 = cursor2.getString(columnIndexOrThrow7);
            String string4 = cursor2.getString(columnIndexOrThrow8);
            int i3 = cursor2.getInt(columnIndexOrThrow9);
            int i4 = cursor2.getInt(columnIndexOrThrow10);
            String string5 = cursor2.getString(columnIndexOrThrow11);
            int i5 = cursor2.getInt(columnIndexOrThrow12);
            int i6 = cursor2.getInt(columnIndexOrThrow13);
            String string6 = cursor2.getString(columnIndexOrThrow14);
            int i7 = columnIndexOrThrow3;
            list.add(new k3(j, string5, i5, i6, i, j2, string, string2, string3, string4, i3, i4, string6).b(j3).a(cursor2.getString(columnIndexOrThrow15)));
            cursor2 = cursor;
            columnIndexOrThrow = i2;
            columnIndexOrThrow2 = columnIndexOrThrow2;
            columnIndexOrThrow3 = i7;
        }
    }

    @Override // com.hihonor.hianalytics.hnha.y
    public int a(List<h3> list) {
        final int size = list == null ? 0 : list.size();
        if (size <= 0) {
            j2.g("StatSqliteHandler", "delStatList empty directReturn");
            return 0;
        }
        final LinkedList linkedList = new LinkedList();
        final LinkedList linkedList2 = new LinkedList();
        final LinkedList linkedList3 = new LinkedList();
        a(list, linkedList, linkedList2, linkedList3);
        final int size2 = linkedList.size();
        final int size3 = linkedList2.size();
        final int size4 = linkedList3.size();
        final ContentValues a2 = v.a(1);
        return ((Integer) u3.a(3, 0, new q3() { // from class: lo1
            @Override // com.hihonor.hianalytics.hnha.q3
            public final Object a() {
                Integer a3;
                a3 = f0.this.a(size2, linkedList, a2, size3, linkedList2, size4, linkedList3, size);
                return a3;
            }
        })).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean b(String str, String str2, int[] iArr) {
        try {
            return Boolean.valueOf(a(this.f5078a.a(false), str, str2, iArr) > 0);
        } finally {
            this.f5078a.b();
        }
    }

    @Override // com.hihonor.hianalytics.hnha.y
    public int a(List<h3> list, int i, final boolean z) {
        final int size = list == null ? 0 : list.size();
        if (size <= 0) {
            j2.a("StatSqliteHandler", "updateStatSendMark empty directReturn Success");
            return 0;
        }
        final LinkedList linkedList = new LinkedList();
        final LinkedList linkedList2 = new LinkedList();
        final LinkedList linkedList3 = new LinkedList();
        a(list, linkedList, linkedList2, linkedList3);
        final int size2 = linkedList.size();
        final int size3 = linkedList2.size();
        final int size4 = linkedList3.size();
        final ContentValues contentValues = new ContentValues();
        contentValues.put("_state", Integer.valueOf(i));
        final int i2 = z ? 5 : 4;
        return ((Integer) u3.a(3, 0, new q3() { // from class: mo1
            @Override // com.hihonor.hianalytics.hnha.q3
            public final Object a() {
                Integer a2;
                a2 = f0.this.a(size2, linkedList, contentValues, i2, size3, linkedList2, size4, linkedList3, size, z);
                return a2;
            }
        })).intValue();
    }

    private Map<String, List<h3>> b(List<h3> list) {
        HashMap hashMap = new HashMap();
        if (list == null) {
            return hashMap;
        }
        for (h3 h3Var : list) {
            if (h3Var != null) {
                List list2 = (List) hashMap.get(h3Var.d());
                if (list2 == null) {
                    list2 = new ArrayList();
                    hashMap.put(h3Var.d(), list2);
                }
                list2.add(h3Var);
            }
        }
        return hashMap;
    }

    @Override // com.hihonor.hianalytics.hnha.y
    @NonNull
    public Pair<Boolean, Map<String, List<h3>>> a(final long j, final long j2, final int i, final long j3, final int i2, final long j4, final int i3) {
        return (Pair) u3.a(3, Pair.create(Boolean.FALSE, Collections.emptyMap()), new q3() { // from class: go1
            @Override // com.hihonor.hianalytics.hnha.q3
            public final Object a() {
                Pair b;
                b = f0.this.b(j, j2, i, j3, i2, j4, i3);
                return b;
            }
        });
    }

    private Pair<Integer, Integer> a(SQLiteDatabase sQLiteDatabase, int i, String str, @NonNull List<h3> list, @NonNull List<h3> list2) {
        int i2 = 0;
        int i3 = 0;
        for (h3 h3Var : list) {
            int indexOf = list2.indexOf(h3Var);
            if (indexOf < 0) {
                h3Var.a(sQLiteDatabase.insertWithOnConflict(str, null, h3Var.a(this.b), i));
                if (h3Var.b()) {
                    i3++;
                }
            } else {
                h3 h3Var2 = list2.get(indexOf);
                h3Var2.a(h3Var.c());
                ContentValues contentValues = new ContentValues();
                contentValues.put("_statNum", Integer.valueOf(h3Var2.c()));
                i2 += sQLiteDatabase.updateWithOnConflict(str, contentValues, "_id = ?", new String[]{String.valueOf(h3Var2.a())}, i);
            }
        }
        return Pair.create(Integer.valueOf(i2), Integer.valueOf(i3));
    }

    private void b(@NonNull Cursor cursor, @NonNull List<h3> list) {
        Cursor cursor2 = cursor;
        int columnIndexOrThrow = cursor2.getColumnIndexOrThrow("_id");
        int columnIndexOrThrow2 = cursor2.getColumnIndexOrThrow("_statType");
        int columnIndexOrThrow3 = cursor2.getColumnIndexOrThrow("_sTime");
        int columnIndexOrThrow4 = cursor2.getColumnIndexOrThrow("_sTimeZone");
        int columnIndexOrThrow5 = cursor2.getColumnIndexOrThrow("_cTime");
        int columnIndexOrThrow6 = cursor2.getColumnIndexOrThrow("_appId");
        int columnIndexOrThrow7 = cursor2.getColumnIndexOrThrow("_sdkVersion");
        int columnIndexOrThrow8 = cursor2.getColumnIndexOrThrow("_appVersion");
        int columnIndexOrThrow9 = cursor2.getColumnIndexOrThrow("_statNum");
        int columnIndexOrThrow10 = cursor2.getColumnIndexOrThrow("_state");
        int columnIndexOrThrow11 = cursor2.getColumnIndexOrThrow("_type");
        int columnIndexOrThrow12 = cursor2.getColumnIndexOrThrow("_reportType");
        int columnIndexOrThrow13 = cursor2.getColumnIndexOrThrow("_url");
        int columnIndexOrThrow14 = cursor2.getColumnIndexOrThrow("_netCode");
        int columnIndexOrThrow15 = cursor2.getColumnIndexOrThrow("_reqId");
        int columnIndexOrThrow16 = cursor2.getColumnIndexOrThrow("_otherDesc");
        while (cursor.moveToNext()) {
            long j = cursor2.getLong(columnIndexOrThrow);
            int i = cursor2.getInt(columnIndexOrThrow2);
            long j2 = cursor2.getLong(columnIndexOrThrow3);
            String string = cursor2.getString(columnIndexOrThrow4);
            int i2 = columnIndexOrThrow;
            long j3 = cursor2.getLong(columnIndexOrThrow5);
            String string2 = cursor2.getString(columnIndexOrThrow6);
            String string3 = cursor2.getString(columnIndexOrThrow7);
            String string4 = cursor2.getString(columnIndexOrThrow8);
            int i3 = cursor2.getInt(columnIndexOrThrow9);
            int i4 = cursor2.getInt(columnIndexOrThrow10);
            int i5 = cursor2.getInt(columnIndexOrThrow12);
            String string5 = cursor2.getString(columnIndexOrThrow13);
            int i6 = cursor2.getInt(columnIndexOrThrow11);
            int i7 = cursor2.getInt(columnIndexOrThrow14);
            int i8 = columnIndexOrThrow3;
            String string6 = cursor2.getString(columnIndexOrThrow15);
            list.add(new j3(j, i6, i5, i, i7, string5, j2, string, string2, string3, string4, i3, i4, string6).b(j3).a(cursor2.getString(columnIndexOrThrow16)));
            cursor2 = cursor;
            columnIndexOrThrow = i2;
            columnIndexOrThrow2 = columnIndexOrThrow2;
            columnIndexOrThrow3 = i8;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x00aa, code lost:
    
        if (r10.equals("statEvents") != false) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d3 A[Catch: all -> 0x0098, TRY_LEAVE, TryCatch #0 {all -> 0x0098, blocks: (B:24:0x006c, B:36:0x00b6, B:39:0x00cb, B:40:0x00cf, B:41:0x00d3, B:42:0x008e, B:45:0x009a, B:48:0x00a4), top: B:23:0x006c }] */
    @androidx.annotation.NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.util.Pair<java.lang.Integer, java.lang.Integer> a(android.database.sqlite.SQLiteDatabase r9, java.lang.String r10, int r11, @androidx.annotation.NonNull java.util.List<com.hihonor.hianalytics.hnha.h3> r12) {
        /*
            r8 = this;
            boolean r0 = r12.isEmpty()
            r1 = 0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            if (r0 == 0) goto L10
            android.util.Pair r9 = android.util.Pair.create(r2, r2)
            return r9
        L10:
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            java.util.HashSet r2 = new java.util.HashSet
            r2.<init>()
            java.util.HashSet r3 = new java.util.HashSet
            r3.<init>()
            java.util.Iterator r4 = r12.iterator()
        L23:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L62
            java.lang.Object r5 = r4.next()
            com.hihonor.hianalytics.hnha.h3 r5 = (com.hihonor.hianalytics.hnha.h3) r5
            int r6 = r5.f()
            java.lang.String r6 = java.lang.String.valueOf(r6)
            r0.add(r6)
            long r6 = r5.e()
            java.lang.String r6 = java.lang.String.valueOf(r6)
            r2.add(r6)
            boolean r6 = r5 instanceof com.hihonor.hianalytics.hnha.k3
            if (r6 == 0) goto L57
            com.hihonor.hianalytics.hnha.k3 r5 = (com.hihonor.hianalytics.hnha.k3) r5
            int r5 = r5.i()
        L4f:
            java.lang.String r5 = java.lang.String.valueOf(r5)
            r3.add(r5)
            goto L23
        L57:
            boolean r6 = r5 instanceof com.hihonor.hianalytics.hnha.j3
            if (r6 == 0) goto L23
            com.hihonor.hianalytics.hnha.j3 r5 = (com.hihonor.hianalytics.hnha.j3) r5
            int r5 = r5.i()
            goto L4f
        L62:
            android.util.Pair r0 = com.hihonor.hianalytics.hnha.v.a(r10, r0, r2, r3)
            java.util.LinkedList r7 = new java.util.LinkedList
            r7.<init>()
            r2 = 0
            java.lang.Object r3 = r0.first     // Catch: java.lang.Throwable -> L98
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Throwable -> L98
            java.lang.Object r0 = r0.second     // Catch: java.lang.Throwable -> L98
            java.lang.String[] r0 = (java.lang.String[]) r0     // Catch: java.lang.Throwable -> L98
            android.database.Cursor r2 = r9.rawQuery(r3, r0)     // Catch: java.lang.Throwable -> L98
            int r0 = r10.hashCode()     // Catch: java.lang.Throwable -> L98
            r3 = -1122909043(0xffffffffbd11c48d, float:-0.035587836)
            r4 = 2
            r5 = 1
            if (r0 == r3) goto La4
            r1 = -77014846(0xfffffffffb68d8c2, float:-1.20900924E36)
            if (r0 == r1) goto L9a
            r1 = 2020662475(0x7870dccb, float:1.9541085E34)
            if (r0 == r1) goto L8e
            goto Lad
        L8e:
            java.lang.String r0 = "statReports"
            boolean r0 = r10.equals(r0)     // Catch: java.lang.Throwable -> L98
            if (r0 == 0) goto Lad
            r1 = r5
            goto Lae
        L98:
            r9 = move-exception
            goto Le3
        L9a:
            java.lang.String r0 = "statNetSends"
            boolean r0 = r10.equals(r0)     // Catch: java.lang.Throwable -> L98
            if (r0 == 0) goto Lad
            r1 = r4
            goto Lae
        La4:
            java.lang.String r0 = "statEvents"
            boolean r0 = r10.equals(r0)     // Catch: java.lang.Throwable -> L98
            if (r0 == 0) goto Lad
            goto Lae
        Lad:
            r1 = -1
        Lae:
            if (r1 == 0) goto Ld3
            if (r1 == r5) goto Lcf
            if (r1 == r4) goto Lcb
            java.lang.String r0 = "StatSqliteHandler"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L98
            r1.<init>()     // Catch: java.lang.Throwable -> L98
            java.lang.String r3 = "checkAddOrUpdateStatList illegal tableName="
            r1.append(r3)     // Catch: java.lang.Throwable -> L98
            r1.append(r10)     // Catch: java.lang.Throwable -> L98
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L98
            com.hihonor.hianalytics.hnha.j2.g(r0, r1)     // Catch: java.lang.Throwable -> L98
            goto Ld6
        Lcb:
            r8.b(r2, r7)     // Catch: java.lang.Throwable -> L98
            goto Ld6
        Lcf:
            r8.c(r2, r7)     // Catch: java.lang.Throwable -> L98
            goto Ld6
        Ld3:
            r8.a(r2, r7)     // Catch: java.lang.Throwable -> L98
        Ld6:
            com.hihonor.hianalytics.util.k.a(r2)
            r2 = r8
            r3 = r9
            r4 = r11
            r5 = r10
            r6 = r12
            android.util.Pair r9 = r2.a(r3, r4, r5, r6, r7)
            return r9
        Le3:
            com.hihonor.hianalytics.util.k.a(r2)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hihonor.hianalytics.hnha.f0.a(android.database.sqlite.SQLiteDatabase, java.lang.String, int, java.util.List):android.util.Pair");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00dc A[Catch: all -> 0x0082, TryCatch #0 {all -> 0x0082, blocks: (B:3:0x000a, B:15:0x00a2, B:17:0x00dc, B:21:0x00e6, B:22:0x00e9, B:28:0x00cf, B:29:0x00d3, B:30:0x00d7, B:31:0x0078, B:34:0x0085, B:37:0x008f), top: B:2:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00e6 A[Catch: all -> 0x0082, TryCatch #0 {all -> 0x0082, blocks: (B:3:0x000a, B:15:0x00a2, B:17:0x00dc, B:21:0x00e6, B:22:0x00e9, B:28:0x00cf, B:29:0x00d3, B:30:0x00d7, B:31:0x0078, B:34:0x0085, B:37:0x008f), top: B:2:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d7 A[Catch: all -> 0x0082, TryCatch #0 {all -> 0x0082, blocks: (B:3:0x000a, B:15:0x00a2, B:17:0x00dc, B:21:0x00e6, B:22:0x00e9, B:28:0x00cf, B:29:0x00d3, B:30:0x00d7, B:31:0x0078, B:34:0x0085, B:37:0x008f), top: B:2:0x000a }] */
    @androidx.annotation.NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.util.Pair<java.lang.Boolean, java.util.List<com.hihonor.hianalytics.hnha.h3>> a(android.database.sqlite.SQLiteDatabase r7, java.lang.String r8, long r9, long r11, int r13) {
        /*
            Method dump skipped, instructions count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hihonor.hianalytics.hnha.f0.a(android.database.sqlite.SQLiteDatabase, java.lang.String, long, long, int):android.util.Pair");
    }

    @Override // com.hihonor.hianalytics.hnha.e0.a
    @NonNull
    public z a() {
        return new g0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean a(int i, List list, List list2, List list3, int i2, int i3, int i4, boolean z, int i5) {
        long a2 = com.hihonor.hianalytics.util.r.a();
        SQLiteDatabase a3 = this.f5078a.a(true);
        a3.beginTransaction();
        try {
            Pair<Integer, Integer> a4 = a(a3, "statEvents", i, (List<h3>) list);
            Pair<Integer, Integer> a5 = a(a3, "statReports", i, (List<h3>) list2);
            Pair<Integer, Integer> a6 = a(a3, "statNetSends", i, (List<h3>) list3);
            a3.setTransactionSuccessful();
            j2.a((((Integer) a4.first).intValue() + ((Integer) a4.second).intValue() == i2 && ((Integer) a5.first).intValue() + ((Integer) a5.second).intValue() == i3 && ((Integer) a6.first).intValue() + ((Integer) a6.second).intValue() == i4) ? 2 : 5, "StatSqliteHandler", "insertEvents spendTime=" + com.hihonor.hianalytics.util.r.e(a2) + ",isConflictReplace=" + z + ",size=(" + i5 + "," + i2 + "," + i3 + "," + i4 + ")result=(" + a4.first + "-" + a4.second + "," + a5.first + "-" + a5.second + "," + a6.first + "-" + a6.second + ")");
            return Boolean.TRUE;
        } finally {
            a3.endTransaction();
            this.f5078a.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer a(int i, List list, ContentValues contentValues, int i2, int i3, List list2, int i4, List list3, int i5, boolean z) {
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        f0 f0Var = this;
        long a2 = com.hihonor.hianalytics.util.r.a();
        SQLiteDatabase a3 = f0Var.f5078a.a(true);
        a3.beginTransaction();
        if (i > 0) {
            try {
                int i11 = 0;
                for (Pair<String, String[]> pair : v.g(list)) {
                    i11 += a3.updateWithOnConflict("statEvents", contentValues, (String) pair.first, (String[]) pair.second, i2);
                }
                i6 = i11;
            } catch (Throwable th) {
                th = th;
                a3.endTransaction();
                f0Var.f5078a.b();
                throw th;
            }
        } else {
            i6 = 0;
        }
        if (i3 > 0) {
            int i12 = 0;
            for (Pair<String, String[]> pair2 : v.g(list2)) {
                int i13 = i6;
                i12 += a3.updateWithOnConflict("statReports", contentValues, (String) pair2.first, (String[]) pair2.second, i2);
                i6 = i13;
            }
            i7 = i6;
            i8 = i12;
        } else {
            i7 = i6;
            i8 = 0;
        }
        if (i4 > 0) {
            try {
                int i14 = 0;
                for (Pair<String, String[]> pair3 : v.g(list3)) {
                    i14 += a3.updateWithOnConflict("statNetSends", contentValues, (String) pair3.first, (String[]) pair3.second, i2);
                    i8 = i8;
                }
                i9 = i8;
                i10 = i14;
            } catch (Throwable th2) {
                th = th2;
                f0Var = this;
                a3.endTransaction();
                f0Var.f5078a.b();
                throw th;
            }
        } else {
            i9 = i8;
            i10 = 0;
        }
        a3.setTransactionSuccessful();
        int i15 = i7 + i9 + i10;
        j2.a(i15 != i5 ? 5 : 3, "StatSqliteHandler", "updateStatSendMark spendTime=" + com.hihonor.hianalytics.util.r.e(a2) + ",isConflictReplace=" + z + ",num=(" + i7 + "," + i9 + "," + i10 + "),size=(" + i5 + "," + i + "," + i3 + "," + i4 + ")");
        Integer valueOf = Integer.valueOf(i15);
        a3.endTransaction();
        this.f5078a.b();
        return valueOf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer a(int i, List list, ContentValues contentValues, int i2, List list2, int i3, List list3, int i4) {
        int i5;
        int i6;
        long a2 = com.hihonor.hianalytics.util.r.a();
        SQLiteDatabase a3 = this.f5078a.a(true);
        a3.beginTransaction();
        int i7 = 0;
        if (i > 0) {
            try {
                i5 = 0;
                for (Pair<String, String[]> pair : v.g(list)) {
                    i5 += a3.update("statEvents", contentValues, (String) pair.first, (String[]) pair.second);
                }
            } catch (Throwable th) {
                a3.endTransaction();
                this.f5078a.b();
                throw th;
            }
        } else {
            i5 = 0;
        }
        if (i2 > 0) {
            i6 = 0;
            for (Pair<String, String[]> pair2 : v.g(list2)) {
                i6 += a3.update("statReports", contentValues, (String) pair2.first, (String[]) pair2.second);
            }
        } else {
            i6 = 0;
        }
        if (i3 > 0) {
            for (Pair<String, String[]> pair3 : v.g(list3)) {
                i7 += a3.update("statNetSends", contentValues, (String) pair3.first, (String[]) pair3.second);
            }
        }
        a3.setTransactionSuccessful();
        j2.a("StatSqliteHandler", "delStatList spendTime=" + com.hihonor.hianalytics.util.r.e(a2) + ",num=(" + i5 + "," + i6 + "," + i7 + "),size=(" + i4 + "," + i + "," + i2 + "," + i3 + ")");
        d();
        Integer valueOf = Integer.valueOf(i5 + i6 + i7);
        a3.endTransaction();
        this.f5078a.b();
        return valueOf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer a(int i, Map map, ContentValues contentValues, int i2, int i3, Map map2, int i4, Map map3, int i5, boolean z) {
        String str;
        String str2;
        String str3;
        String str4;
        int i6;
        int i7;
        int i8;
        String str5;
        int i9;
        int i10;
        f0 f0Var = this;
        String str6 = ",";
        long a2 = com.hihonor.hianalytics.util.r.a();
        SQLiteDatabase a3 = f0Var.f5078a.a(true);
        a3.beginTransaction();
        String str7 = "requestIdMapDefault";
        String str8 = "StatSqliteHandler";
        String str9 = "_reqId";
        if (i > 0) {
            try {
                int i11 = 0;
                for (Map.Entry entry : map.entrySet()) {
                    List list = (List) entry.getValue();
                    if ((list == null ? 0 : list.size()) <= 0) {
                        try {
                            j2.a(str8, "updateStatRequestId eventStatListByReqId empty");
                        } catch (Throwable th) {
                            th = th;
                            a3.endTransaction();
                            f0Var.f5078a.b();
                            throw th;
                        }
                    } else {
                        int i12 = i11;
                        if (str7.equals(entry.getKey())) {
                            contentValues.remove(str9);
                        } else {
                            contentValues.put(str9, (String) entry.getKey());
                        }
                        int i13 = i12;
                        for (Pair<String, String[]> pair : v.g(list)) {
                            i13 += a3.updateWithOnConflict("statEvents", contentValues, (String) pair.first, (String[]) pair.second, i2);
                            str8 = str8;
                            str9 = str9;
                            str7 = str7;
                            str6 = str6;
                        }
                        f0Var = this;
                        i11 = i13;
                    }
                }
                str = str9;
                str2 = str8;
                str3 = str6;
                str4 = str7;
                i6 = i11;
            } catch (Throwable th2) {
                th = th2;
                f0Var = this;
            }
        } else {
            str = "_reqId";
            str2 = "StatSqliteHandler";
            str3 = ",";
            str4 = "requestIdMapDefault";
            i6 = 0;
        }
        if (i3 > 0) {
            int i14 = 0;
            for (Map.Entry entry2 : map2.entrySet()) {
                List list2 = (List) entry2.getValue();
                if ((list2 == null ? 0 : list2.size()) <= 0) {
                    j2.a(str2, "updateStatRequestId reportStatListByReqId empty");
                } else {
                    if (str4.equals(entry2.getKey())) {
                        contentValues.remove(str);
                    } else {
                        contentValues.put(str, (String) entry2.getKey());
                    }
                    int i15 = i14;
                    for (Pair<String, String[]> pair2 : v.g(list2)) {
                        i15 += a3.updateWithOnConflict("statReports", contentValues, (String) pair2.first, (String[]) pair2.second, i2);
                        i6 = i6;
                    }
                    i14 = i15;
                }
            }
            i7 = i6;
            i8 = i14;
        } else {
            i7 = i6;
            i8 = 0;
        }
        if (i4 > 0) {
            i10 = 0;
            for (Map.Entry entry3 : map3.entrySet()) {
                List list3 = (List) entry3.getValue();
                if ((list3 == null ? 0 : list3.size()) <= 0) {
                    j2.a(str2, "updateStatRequestId netSendStatListByReqId empty");
                } else {
                    if (str4.equals(entry3.getKey())) {
                        contentValues.remove(str);
                    } else {
                        contentValues.put(str, (String) entry3.getKey());
                    }
                    int i16 = i10;
                    for (Pair<String, String[]> pair3 : v.g(list3)) {
                        i16 += a3.updateWithOnConflict("statNetSends", contentValues, (String) pair3.first, (String[]) pair3.second, i2);
                        i8 = i8;
                        str2 = str2;
                    }
                    i10 = i16;
                }
            }
            str5 = str2;
            i9 = i8;
        } else {
            str5 = str2;
            i9 = i8;
            i10 = 0;
        }
        a3.setTransactionSuccessful();
        int i17 = i7 + i9 + i10;
        int i18 = i17 != i5 ? 5 : 3;
        StringBuilder sb = new StringBuilder();
        sb.append("updateStatRequestId spendTime=");
        sb.append(com.hihonor.hianalytics.util.r.e(a2));
        sb.append(",isConflictReplace=");
        sb.append(z);
        sb.append(",num=(");
        sb.append(i7);
        String str10 = str3;
        sb.append(str10);
        sb.append(i9);
        sb.append(str10);
        sb.append(i10);
        sb.append("),size=(");
        sb.append(i5);
        sb.append(str10);
        sb.append(i);
        sb.append(str10);
        sb.append(i3);
        sb.append(str10);
        sb.append(i4);
        sb.append(")");
        j2.a(i18, str5, sb.toString());
        Integer valueOf = Integer.valueOf(i17);
        a3.endTransaction();
        this.f5078a.b();
        return valueOf;
    }

    @Override // com.hihonor.hianalytics.hnha.y
    public void a(final long j) {
        final Pair<String, String[]> a2 = v.a(j);
        final ContentValues a3 = v.a(1);
        u3.a(3, new Runnable() { // from class: no1
            @Override // java.lang.Runnable
            public final void run() {
                f0.this.a(a3, a2, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(ContentValues contentValues, Pair pair, long j) {
        long a2 = com.hihonor.hianalytics.util.r.a();
        SQLiteDatabase a3 = this.f5078a.a(true);
        a3.beginTransaction();
        try {
            int update = a3.update("statEvents", contentValues, (String) pair.first, (String[]) pair.second);
            int update2 = a3.update("statReports", contentValues, (String) pair.first, (String[]) pair.second);
            int update3 = a3.update("statNetSends", contentValues, (String) pair.first, (String[]) pair.second);
            a3.setTransactionSuccessful();
            j2.a((update + update2) + update3 > 0 ? 5 : 3, "StatSqliteHandler", "delExpiredStatInfo spendTime=" + com.hihonor.hianalytics.util.r.e(a2) + ",num=(" + update + "," + update2 + "," + update3 + "),time=" + com.hihonor.hianalytics.util.r.a(j));
            d();
        } finally {
            a3.endTransaction();
            this.f5078a.b();
        }
    }

    private void a(@NonNull Cursor cursor, @NonNull List<h3> list) {
        Cursor cursor2 = cursor;
        if (!cursor.moveToFirst()) {
            return;
        }
        int columnIndexOrThrow = cursor2.getColumnIndexOrThrow("_id");
        int columnIndexOrThrow2 = cursor2.getColumnIndexOrThrow("_statType");
        int columnIndexOrThrow3 = cursor2.getColumnIndexOrThrow("_sTime");
        int columnIndexOrThrow4 = cursor2.getColumnIndexOrThrow("_sTimeZone");
        int columnIndexOrThrow5 = cursor2.getColumnIndexOrThrow("_cTime");
        int columnIndexOrThrow6 = cursor2.getColumnIndexOrThrow("_appId");
        int columnIndexOrThrow7 = cursor2.getColumnIndexOrThrow("_sdkVersion");
        int columnIndexOrThrow8 = cursor2.getColumnIndexOrThrow("_appVersion");
        int columnIndexOrThrow9 = cursor2.getColumnIndexOrThrow("_statNum");
        int columnIndexOrThrow10 = cursor2.getColumnIndexOrThrow("_state");
        int columnIndexOrThrow11 = cursor2.getColumnIndexOrThrow("_tag");
        int columnIndexOrThrow12 = cursor2.getColumnIndexOrThrow("_type");
        int columnIndexOrThrow13 = cursor2.getColumnIndexOrThrow("_evtId");
        int columnIndexOrThrow14 = cursor2.getColumnIndexOrThrow("_sourceType");
        int columnIndexOrThrow15 = cursor2.getColumnIndexOrThrow("_reqId");
        int columnIndexOrThrow16 = cursor2.getColumnIndexOrThrow("_otherDesc");
        while (true) {
            long j = cursor2.getLong(columnIndexOrThrow);
            int i = cursor2.getInt(columnIndexOrThrow2);
            long j2 = cursor2.getLong(columnIndexOrThrow3);
            String string = cursor2.getString(columnIndexOrThrow4);
            int i2 = columnIndexOrThrow;
            int i3 = columnIndexOrThrow2;
            long j3 = cursor2.getLong(columnIndexOrThrow5);
            String string2 = cursor2.getString(columnIndexOrThrow6);
            String string3 = cursor2.getString(columnIndexOrThrow7);
            String string4 = cursor2.getString(columnIndexOrThrow8);
            int i4 = cursor2.getInt(columnIndexOrThrow9);
            int i5 = cursor2.getInt(columnIndexOrThrow10);
            String string5 = cursor2.getString(columnIndexOrThrow11);
            int i6 = cursor2.getInt(columnIndexOrThrow12);
            String string6 = cursor2.getString(columnIndexOrThrow13);
            int i7 = cursor2.getInt(columnIndexOrThrow14);
            int i8 = columnIndexOrThrow3;
            String string7 = cursor2.getString(columnIndexOrThrow15);
            list.add(new i3(j, string5, i6, string6, i7, i, j2, string, string2, string3, string4, i4, i5, string7).b(j3).a(cursor2.getString(columnIndexOrThrow16)));
            if (!cursor.moveToNext()) {
                return;
            }
            cursor2 = cursor;
            columnIndexOrThrow = i2;
            columnIndexOrThrow2 = i3;
            columnIndexOrThrow3 = i8;
        }
    }

    private void a(@NonNull List<h3> list, @NonNull List<h3> list2, @NonNull List<h3> list3, @NonNull List<h3> list4) {
        for (h3 h3Var : list) {
            if (h3Var instanceof i3) {
                list2.add(h3Var);
            } else if (h3Var instanceof k3) {
                list3.add(h3Var);
            } else if (h3Var instanceof j3) {
                list4.add(h3Var);
            }
        }
    }

    @Override // com.hihonor.hianalytics.hnha.y
    public boolean a(final String str, final String str2, final int[] iArr) {
        return ((Boolean) u3.a(3, Boolean.FALSE, new q3() { // from class: oo1
            @Override // com.hihonor.hianalytics.hnha.q3
            public final Object a() {
                Boolean b;
                b = f0.this.b(str, str2, iArr);
                return b;
            }
        })).booleanValue();
    }

    @Override // com.hihonor.hianalytics.hnha.y
    public boolean a(List<h3> list, final boolean z) {
        final int size = list == null ? 0 : list.size();
        if (size <= 0) {
            j2.g("StatSqliteHandler", "insertStatInfoList illegal statSize=" + size);
            return false;
        }
        final LinkedList linkedList = new LinkedList();
        final LinkedList linkedList2 = new LinkedList();
        final LinkedList linkedList3 = new LinkedList();
        a(list, linkedList, linkedList2, linkedList3);
        final int size2 = linkedList.size();
        final int size3 = linkedList2.size();
        final int size4 = linkedList3.size();
        final int i = z ? 5 : 4;
        return ((Boolean) u3.a(3, Boolean.FALSE, new q3() { // from class: ho1
            @Override // com.hihonor.hianalytics.hnha.q3
            public final Object a() {
                Boolean a2;
                a2 = f0.this.a(i, linkedList, linkedList2, linkedList3, size2, size3, size4, z, size);
                return a2;
            }
        })).booleanValue();
    }
}
