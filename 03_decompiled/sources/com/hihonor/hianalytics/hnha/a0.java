package com.hihonor.hianalytics.hnha;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.hihonor.hianalytics.hnha.a0;
import com.hihonor.hianalytics.hnha.e0;
import com.hihonor.hianalytics.hnha.j0;
import com.hihonor.hianalytics.hnha.l0;
import com.hihonor.hianalytics.hnha.m0;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class a0 extends w implements e0.a {
    private final ContentValues b = new ContentValues();
    private long c = -1;
    private final s3 d = new s3(new Runnable() { // from class: md1
        @Override // java.lang.Runnable
        public final void run() {
            a0.this.i();
        }
    });

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    private final e0 f5059a = new e0(this);

    private int a(@NonNull SQLiteDatabase sQLiteDatabase, @NonNull List<n0> list) {
        ContentValues b = v.b(1);
        int i = 0;
        for (Pair<String, String[]> pair : v.d(list)) {
            i += sQLiteDatabase.updateWithOnConflict("events", b, (String) pair.first, (String[]) pair.second, 5);
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ j0 d(long j) {
        Cursor rawQuery;
        long a2 = com.hihonor.hianalytics.util.r.a();
        int i = 0;
        SQLiteDatabase a3 = this.f5059a.a(false);
        Cursor cursor = null;
        if (j > 0) {
            try {
                rawQuery = a3.rawQuery("SELECT * FROM idsInfo WHERE _id = ?", new String[]{String.valueOf(j)});
            } catch (Throwable th) {
                th = th;
            }
            try {
                if (rawQuery.moveToFirst()) {
                    j0 a4 = a(rawQuery);
                    if (!TextUtils.isEmpty(a4.g())) {
                        j2.a("EventSqliteHandler", "getStatUseIdAttrs spendTime=" + com.hihonor.hianalytics.util.r.e(a2) + ",memId=" + j + ",idAttrs=" + a4);
                        com.hihonor.hianalytics.util.k.a(rawQuery);
                        this.f5059a.b();
                        return a4;
                    }
                    j2.g("EventSqliteHandler", "getStatUseIdAttrs spendTime=" + com.hihonor.hianalytics.util.r.e(a2) + ",memId=" + j + ",illegalIdAttrs=" + a4);
                }
                com.hihonor.hianalytics.util.k.a(rawQuery);
            } catch (Throwable th2) {
                th = th2;
                cursor = rawQuery;
                com.hihonor.hianalytics.util.k.a(cursor);
                this.f5059a.b();
                throw th;
            }
        }
        Cursor rawQuery2 = a3.rawQuery("SELECT * FROM idsInfo ORDER BY _priority DESC", null);
        if (!rawQuery2.moveToFirst()) {
            j2.g("EventSqliteHandler", "getStatUseIdAttrs spendTime2=" + com.hihonor.hianalytics.util.r.e(a2) + ",memId=" + j + ",noIdAttrs");
            com.hihonor.hianalytics.util.k.a(rawQuery2);
            this.f5059a.b();
            return null;
        }
        int count = rawQuery2.getCount();
        do {
            j0 a5 = a(rawQuery2);
            if (!TextUtils.isEmpty(a5.g())) {
                j2.a("EventSqliteHandler", "getStatUseIdAttrs spendTime2=" + com.hihonor.hianalytics.util.r.e(a2) + ",memId=" + j + ",failCount=" + i + ",totalCount=" + count + ",idAttrs=" + a5);
                com.hihonor.hianalytics.util.k.a(rawQuery2);
                this.f5059a.b();
                return a5;
            }
            i++;
        } while (rawQuery2.moveToNext());
        j2.g("EventSqliteHandler", "getStatUseIdAttrs spendTime2=" + com.hihonor.hianalytics.util.r.e(a2) + ",memId=" + j + ",failCount=" + i + ",totalCount=" + count + ",noIdAttrs2");
        com.hihonor.hianalytics.util.k.a(rawQuery2);
        this.f5059a.b();
        return null;
    }

    private synchronized void h() {
        long a2 = com.hihonor.hianalytics.util.r.a(true);
        t3.a(this.d);
        long j = this.c;
        long j2 = a2 - j;
        long j3 = j <= 0 ? -1000L : 10000 - j2;
        if (j3 <= 0) {
            j3 = 10;
        }
        j2.a("EventSqliteHandler", "checkToClearDeletableEvents lastMillis=" + this.c + ",interval=" + j2);
        t3.a(this.d, j3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        String str;
        this.c = com.hihonor.hianalytics.util.r.a(true);
        long a2 = com.hihonor.hianalytics.util.r.a();
        int intValue = ((Integer) u3.a(3, 0, new q3() { // from class: od1
            @Override // com.hihonor.hianalytics.hnha.q3
            public final Object a() {
                Integer j;
                j = a0.this.j();
                return j;
            }
        })).intValue();
        long d = com.hihonor.hianalytics.util.h.d(intValue);
        StringBuilder sb = new StringBuilder();
        sb.append("doClearDeletableEvents spendTime=");
        sb.append(com.hihonor.hianalytics.util.r.e(a2));
        sb.append(",delNum=");
        sb.append(intValue);
        if (d > 0) {
            str = ",totalDelNum=" + d;
        } else {
            str = "";
        }
        sb.append(str);
        j2.c("EventSqliteHandler", sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer j() {
        SQLiteDatabase a2 = this.f5059a.a(true);
        a2.beginTransaction();
        try {
            int delete = a2.delete("events", "_dataState = 1", null);
            a2.setTransactionSuccessful();
            return Integer.valueOf(delete);
        } finally {
            a2.endTransaction();
            this.f5059a.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List k() {
        long a2 = com.hihonor.hianalytics.util.r.a();
        SQLiteDatabase a3 = this.f5059a.a(false);
        LinkedList linkedList = new LinkedList();
        Cursor cursor = null;
        try {
            cursor = a3.rawQuery("SELECT tagTypes._id as ttId,tagTypes._cTime as ttTime,_tag,_type,processes._id as pId,processes._cTime as pTime,_pName FROM tagTypes INNER JOIN processes ON tagTypes._ttpId = processes._id", null);
            int columnIndexOrThrow = cursor.getColumnIndexOrThrow("pId");
            int columnIndexOrThrow2 = cursor.getColumnIndexOrThrow("pTime");
            int columnIndexOrThrow3 = cursor.getColumnIndexOrThrow("_pName");
            int columnIndexOrThrow4 = cursor.getColumnIndexOrThrow("ttId");
            int columnIndexOrThrow5 = cursor.getColumnIndexOrThrow("ttTime");
            int columnIndexOrThrow6 = cursor.getColumnIndexOrThrow("_tag");
            int columnIndexOrThrow7 = cursor.getColumnIndexOrThrow("_type");
            while (cursor.moveToNext()) {
                linkedList.add(new p0(cursor.getLong(columnIndexOrThrow4), cursor.getLong(columnIndexOrThrow5), cursor.getString(columnIndexOrThrow6), cursor.getInt(columnIndexOrThrow7), new o0(cursor.getLong(columnIndexOrThrow), cursor.getLong(columnIndexOrThrow2), cursor.getString(columnIndexOrThrow3))));
            }
            j2.a("EventSqliteHandler", "getAllTagTypeList spendTime=" + com.hihonor.hianalytics.util.r.e(a2) + ",size=" + linkedList.size());
            return linkedList;
        } finally {
            com.hihonor.hianalytics.util.k.a(cursor);
            this.f5059a.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer l() {
        int valueOf;
        int i;
        int i2;
        Integer valueOf2;
        long a2 = com.hihonor.hianalytics.util.r.a();
        int i3 = 1;
        SQLiteDatabase a3 = this.f5059a.a(true);
        a3.beginTransaction();
        try {
            LinkedList linkedList = new LinkedList();
            try {
                Pair<String, String[]> c = v.c(40);
                Cursor rawQuery = a3.rawQuery((String) c.first, (String[]) c.second);
                if (rawQuery.moveToFirst()) {
                    List<String> c2 = j.c();
                    int columnIndexOrThrow = rawQuery.getColumnIndexOrThrow("_id");
                    int columnIndexOrThrow2 = rawQuery.getColumnIndexOrThrow("_iiTtId");
                    HashMap hashMap = new HashMap();
                    while (rawQuery.moveToNext()) {
                        String valueOf3 = String.valueOf(rawQuery.getLong(columnIndexOrThrow2));
                        if (c2.contains(valueOf3)) {
                            String valueOf4 = String.valueOf(rawQuery.getLong(columnIndexOrThrow));
                            Integer num = (Integer) hashMap.get(valueOf3);
                            if (num == null) {
                                valueOf2 = Integer.valueOf(i3);
                                i2 = i3;
                            } else if (num.intValue() < 30) {
                                i2 = 1;
                                valueOf2 = Integer.valueOf(num.intValue() + 1);
                            } else {
                                i2 = 1;
                                linkedList.add(valueOf4);
                                i3 = i2;
                            }
                            hashMap.put(valueOf3, valueOf2);
                            i3 = i2;
                        }
                    }
                    com.hihonor.hianalytics.util.k.a(rawQuery);
                    if (linkedList.isEmpty()) {
                        j2.a("EventSqliteHandler", "removeNoUsedIdsInfo spendTime=" + com.hihonor.hianalytics.util.r.e(a2) + " with emptyList");
                        i = 0;
                    } else {
                        Pair<String, String[]> b = v.b(linkedList);
                        try {
                            rawQuery = a3.rawQuery((String) b.first, (String[]) b.second);
                            int columnIndexOrThrow3 = rawQuery.getColumnIndexOrThrow("_eIdsId");
                            int columnIndexOrThrow4 = rawQuery.getColumnIndexOrThrow("totalCount");
                            while (rawQuery.moveToNext()) {
                                String valueOf5 = String.valueOf(rawQuery.getLong(columnIndexOrThrow3));
                                if (rawQuery.getInt(columnIndexOrThrow4) > 0) {
                                    linkedList.remove(valueOf5);
                                }
                            }
                            com.hihonor.hianalytics.util.k.a(rawQuery);
                            if (linkedList.isEmpty()) {
                                j2.a("EventSqliteHandler", "removeNoUsedIdsInfo spendTime=" + com.hihonor.hianalytics.util.r.e(a2) + " with noNeedRemove");
                                i = 0;
                            } else {
                                Pair<String, String[]> e = v.e(linkedList);
                                int delete = a3.delete("idsInfo", (String) e.first, (String[]) e.second);
                                j.a(linkedList);
                                a3.setTransactionSuccessful();
                                j2.c("EventSqliteHandler", "removeNoUsedIdsInfo spendTime=" + com.hihonor.hianalytics.util.r.e(a2) + ",num=" + delete + ",delIds=" + Arrays.toString(linkedList.toArray()));
                                valueOf = Integer.valueOf(delete);
                            }
                        } finally {
                            com.hihonor.hianalytics.util.k.a(rawQuery);
                        }
                    }
                    valueOf = Integer.valueOf(i);
                } else {
                    j2.a("EventSqliteHandler", "removeNoUsedIdsInfo spendTime=" + com.hihonor.hianalytics.util.r.e(a2) + " with no overNum");
                    valueOf = 0;
                }
                return valueOf;
            } catch (Throwable th) {
                com.hihonor.hianalytics.util.k.a((Closeable) null);
                throw th;
            }
        } finally {
            a3.endTransaction();
            this.f5059a.b();
        }
    }

    @Override // com.hihonor.hianalytics.hnha.w
    public int b() {
        final ContentValues a2 = v.a(1);
        return ((Integer) u3.a(3, 0, new q3() { // from class: sd1
            @Override // com.hihonor.hianalytics.hnha.q3
            public final Object a() {
                Integer a3;
                a3 = a0.this.a(a2);
                return a3;
            }
        })).intValue();
    }

    @Override // com.hihonor.hianalytics.hnha.w
    public int c(List<n0> list, boolean z) {
        int size = list == null ? 0 : list.size();
        if (size <= 0) {
            j2.a("EventSqliteHandler", "updateEventsRequestId empty directReturn Success");
            return 0;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("_uTime", Long.valueOf(System.currentTimeMillis()));
        return a(d(list), z, size, contentValues).intValue();
    }

    @Override // com.hihonor.hianalytics.hnha.w
    public int e() {
        return ((Integer) u3.a(3, 0, new q3() { // from class: ud1
            @Override // com.hihonor.hianalytics.hnha.q3
            public final Object a() {
                Integer l;
                l = a0.this.l();
                return l;
            }
        })).intValue();
    }

    @Override // com.hihonor.hianalytics.hnha.w
    public int f() {
        final ContentValues b = v.b(0);
        final Pair<String, String[]> a2 = v.a();
        return ((Integer) u3.a(3, 0, new q3() { // from class: wd1
            @Override // com.hihonor.hianalytics.hnha.q3
            public final Object a() {
                Integer a3;
                a3 = a0.this.a(b, a2);
                return a3;
            }
        })).intValue();
    }

    @Override // com.hihonor.hianalytics.hnha.w
    public int g() {
        final ContentValues b = v.b(0);
        final Pair<String, String[]> b2 = v.b();
        return ((Integer) u3.a(3, 0, new q3() { // from class: rd1
            @Override // com.hihonor.hianalytics.hnha.q3
            public final Object a() {
                Integer b3;
                b3 = a0.this.b(b, b2);
                return b3;
            }
        })).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00e1, code lost:
    
        r3 = r0.size();
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00e9, code lost:
    
        if (r3 > 0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0125, code lost:
    
        r6 = r41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0127, code lost:
    
        r7 = com.hihonor.hianalytics.hnha.v.d(r0);
        r8 = com.hihonor.hianalytics.hnha.v.a(1);
        r7 = r7.iterator();
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x013a, code lost:
    
        if (r7.hasNext() == false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x013c, code lost:
    
        r10 = r7.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x014c, code lost:
    
        r15 = r23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x014e, code lost:
    
        r9 = r9 + r15.update("events", r8, (java.lang.String) r10.first, (java.lang.String[]) r10.second);
        r23 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x015f, code lost:
    
        r15 = r23;
        r15.setTransactionSuccessful();
        com.hihonor.hianalytics.hnha.j2.c("EventSqliteHandler", "delOldestEvent spendTime=" + com.hihonor.hianalytics.util.r.e(r21) + ",delNum=" + r9 + ",overSize=" + r1 + ",eventSize=" + r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0192, code lost:
    
        com.hihonor.hianalytics.util.k.a(r14);
        r15.endTransaction();
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0114, code lost:
    
        r6.f5059a.b();
        h();
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x011c, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x015b, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x015c, code lost:
    
        r15 = r23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00eb, code lost:
    
        r23.setTransactionSuccessful();
        com.hihonor.hianalytics.hnha.j2.c("EventSqliteHandler", "delOldestEvent spendTime=" + com.hihonor.hianalytics.util.r.e(r21) + ",emptyEventWithOverSize=" + r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x010c, code lost:
    
        com.hihonor.hianalytics.util.k.a(r14);
        r23.endTransaction();
        r6 = r41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x011d, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x011e, code lost:
    
        r1 = r41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0121, code lost:
    
        r2 = r23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x019a, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x019b, code lost:
    
        r6 = r41;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ java.util.List c(long r42) {
        /*
            Method dump skipped, instructions count: 473
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hihonor.hianalytics.hnha.a0.c(long):java.util.List");
    }

    @Override // com.hihonor.hianalytics.hnha.w
    public int a(final String str) {
        if (!TextUtils.isEmpty(str)) {
            final Pair<String, String[]> a2 = v.a(str);
            final ContentValues a3 = v.a(1);
            return ((Integer) u3.a(3, 0, new q3() { // from class: nd1
                @Override // com.hihonor.hianalytics.hnha.q3
                public final Object a() {
                    Integer a4;
                    a4 = a0.this.a(a3, a2, str);
                    return a4;
                }
            })).intValue();
        }
        j2.g("EventSqliteHandler", "delEventsByTag illegal tag=" + str);
        return 0;
    }

    @Override // com.hihonor.hianalytics.hnha.w
    public Pair<Boolean, Throwable> b(final List<n0> list, final boolean z) {
        final int size = list == null ? 0 : list.size();
        if (size <= 0) {
            j2.g("EventSqliteHandler", "insertEventList illegal eventSize=" + size);
            return Pair.create(Boolean.FALSE, null);
        }
        if (b(list)) {
            final int i = z ? 5 : 4;
            return u3.b(3, Boolean.FALSE, new q3() { // from class: be1
                @Override // com.hihonor.hianalytics.hnha.q3
                public final Object a() {
                    Boolean a2;
                    a2 = a0.this.a(list, i, z, size);
                    return a2;
                }
            });
        }
        j2.g("EventSqliteHandler", "insertEvents checkEvents fail");
        return Pair.create(Boolean.FALSE, new IllegalStateException("associated info not ready"));
    }

    @Override // com.hihonor.hianalytics.hnha.w
    @NonNull
    public List<p0> d() {
        return (List) u3.a(3, Collections.emptyList(), new q3() { // from class: xd1
            @Override // com.hihonor.hianalytics.hnha.q3
            public final Object a() {
                List k;
                k = a0.this.k();
                return k;
            }
        });
    }

    private boolean c(@NonNull final List<p0> list) {
        if (list.isEmpty()) {
            return true;
        }
        final HashSet hashSet = new HashSet();
        final HashSet hashSet2 = new HashSet();
        for (p0 p0Var : list) {
            if (!p0Var.e.e()) {
                hashSet.add(p0Var.e);
            }
            if (!p0Var.f()) {
                hashSet2.add(p0Var);
            }
        }
        if (hashSet.isEmpty() && hashSet2.isEmpty()) {
            return true;
        }
        return ((Boolean) u3.a(3, Boolean.FALSE, new q3() { // from class: ae1
            @Override // com.hihonor.hianalytics.hnha.q3
            public final Object a() {
                Boolean a2;
                a2 = a0.this.a(hashSet, hashSet2, list);
                return a2;
            }
        })).booleanValue();
    }

    private Map<String, List<n0>> d(List<n0> list) {
        HashMap hashMap = new HashMap();
        if (list == null) {
            return hashMap;
        }
        for (n0 n0Var : list) {
            if (n0Var != null) {
                List list2 = (List) hashMap.get(n0Var.s());
                if (list2 == null) {
                    list2 = new ArrayList();
                    hashMap.put(n0Var.s(), list2);
                }
                list2.add(n0Var);
            }
        }
        return hashMap;
    }

    @Override // com.hihonor.hianalytics.hnha.w
    public int a(List<n0> list) {
        final int size = list == null ? 0 : list.size();
        if (size <= 0) {
            j2.g("EventSqliteHandler", "delEvents empty directReturn");
            return 0;
        }
        final List<Pair<String, String[]>> d = v.d(list);
        final ContentValues a2 = v.a(1);
        return ((Integer) u3.a(3, 0, new q3() { // from class: ld1
            @Override // com.hihonor.hianalytics.hnha.q3
            public final Object a() {
                Integer a3;
                a3 = a0.this.a(d, a2, size);
                return a3;
            }
        })).intValue();
    }

    @Override // com.hihonor.hianalytics.hnha.w
    public j0 b(final long j) {
        return (j0) u3.a(3, null, new q3() { // from class: qd1
            @Override // com.hihonor.hianalytics.hnha.q3
            public final Object a() {
                j0 d;
                d = a0.this.d(j);
                return d;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ l0 b(k0 k0Var) {
        SQLiteDatabase a2 = this.f5059a.a(true);
        a2.beginTransaction();
        try {
            return a(1, k0Var.c, k0Var, a2);
        } finally {
            a2.endTransaction();
            this.f5059a.b();
        }
    }

    @Override // com.hihonor.hianalytics.hnha.w
    public int a(List<n0> list, int i, final boolean z) {
        final int size = list == null ? 0 : list.size();
        if (size <= 0) {
            j2.a("EventSqliteHandler", "updateEventsSendMark empty directReturn Success");
            return 0;
        }
        final ContentValues b = v.b(i);
        final List<Pair<String, String[]>> d = v.d(list);
        final int i2 = z ? 5 : 4;
        return ((Integer) u3.a(3, 0, new q3() { // from class: yd1
            @Override // com.hihonor.hianalytics.hnha.q3
            public final Object a() {
                Integer a2;
                a2 = a0.this.a(d, b, i2, size, z);
                return a2;
            }
        })).intValue();
    }

    @NonNull
    private Pair<Boolean, Long> a(SQLiteDatabase sQLiteDatabase, @NonNull List<p0> list, long j, long j2) {
        Pair<String, String[]> c = v.c(list, j);
        try {
            Cursor rawQuery = sQLiteDatabase.rawQuery((String) c.first, (String[]) c.second);
            int columnIndexOrThrow = rawQuery.getColumnIndexOrThrow("evtId");
            int columnIndexOrThrow2 = rawQuery.getColumnIndexOrThrow("_size");
            if (!rawQuery.moveToFirst()) {
                Pair<Boolean, Long> create = Pair.create(Boolean.FALSE, -1L);
                com.hihonor.hianalytics.util.k.a(rawQuery);
                return create;
            }
            long j3 = 0;
            do {
                long j4 = rawQuery.getLong(columnIndexOrThrow);
                j3 += rawQuery.getInt(columnIndexOrThrow2);
                if (j3 > j2) {
                    Pair<Boolean, Long> create2 = Pair.create(Boolean.TRUE, Long.valueOf(j));
                    com.hihonor.hianalytics.util.k.a(rawQuery);
                    return create2;
                }
                if (j4 > j) {
                    j = j4;
                }
                if (j3 == j2) {
                    Pair<Boolean, Long> create3 = Pair.create(Boolean.valueOf(!rawQuery.isLast()), Long.valueOf(j));
                    com.hihonor.hianalytics.util.k.a(rawQuery);
                    return create3;
                }
            } while (rawQuery.moveToNext());
            Pair<Boolean, Long> create4 = Pair.create(Boolean.FALSE, Long.valueOf(j));
            com.hihonor.hianalytics.util.k.a(rawQuery);
            return create4;
        } catch (Throwable th) {
            com.hihonor.hianalytics.util.k.a((Closeable) null);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer b(ContentValues contentValues, Pair pair) {
        long a2 = com.hihonor.hianalytics.util.r.a();
        SQLiteDatabase a3 = this.f5059a.a(true);
        a3.beginTransaction();
        try {
            int updateWithOnConflict = a3.updateWithOnConflict("events", contentValues, (String) pair.first, (String[]) pair.second, 5);
            a3.setTransactionSuccessful();
            j2.a("EventSqliteHandler", "updateSendingMarkByStart spendTime=" + com.hihonor.hianalytics.util.r.e(a2) + ",num=" + updateWithOnConflict);
            return Integer.valueOf(updateWithOnConflict);
        } finally {
            a3.endTransaction();
            this.f5059a.b();
            h();
        }
    }

    private j0 a(@NonNull Cursor cursor) {
        long j = cursor.getLong(cursor.getColumnIndexOrThrow("_id"));
        long j2 = cursor.getLong(cursor.getColumnIndexOrThrow("_cTime"));
        return new j0(j, "com.hihonor.hianalytics", cursor.getString(cursor.getColumnIndexOrThrow("_url")), j2, cursor.getInt(cursor.getColumnIndexOrThrow("_priority")), cursor.getString(cursor.getColumnIndexOrThrow("_idsInfo")), new p0("hianalytics_sdk_tag", 0), cursor.getString(cursor.getColumnIndexOrThrow("_crMd")), cursor.getString(cursor.getColumnIndexOrThrow("_kMd")), cursor.getString(cursor.getColumnIndexOrThrow("_ksMd")));
    }

    private List<n0> b(SQLiteDatabase sQLiteDatabase, @NonNull List<p0> list, long j, long j2) {
        Pair<String, String[]> a2 = v.a(list, j, j2);
        return a(sQLiteDatabase, (String) a2.first, (String[]) a2.second, list, "newFirst");
    }

    private l0 a(int i, @NonNull List<String> list, @NonNull k0 k0Var, @NonNull SQLiteDatabase sQLiteDatabase) {
        long a2 = com.hihonor.hianalytics.util.r.a();
        List<p0> list2 = k0Var.f5094a;
        Pair<String, String[]> a3 = v.a(list2, list);
        List<n0> a4 = a(sQLiteDatabase, (String) a3.first, (String[]) a3.second, list2, "failRetry");
        int size = a4 == null ? 0 : a4.size();
        if (size == 0) {
            j2.a("EventSqliteHandler", "doGetToSendEventByReqId spendTime=" + com.hihonor.hianalytics.util.r.e(a2) + ",tagTypeSize=" + list2.size() + ",queryNum=" + i + ",size=" + size + ",nowSize=" + k0Var.b() + ",reqIdSize=" + list.size() + ",reqIdList=" + list);
            return i > 8 ? new l0(true, Collections.emptyList(), k0Var.e) : a(i + 1, false, k0Var, sQLiteDatabase);
        }
        int a5 = a(sQLiteDatabase, a4);
        sQLiteDatabase.setTransactionSuccessful();
        j2.a(a5 == size ? 3 : 5, "EventSqliteHandler", "doGetToSendEventByReqId spendTime=" + com.hihonor.hianalytics.util.r.e(a2) + ",tagTypeSize=" + list2.size() + ",queryNum=" + i + ",size=" + size + ",num=" + a5 + ",nowSize=" + k0Var.b() + ",reqIdSize=" + list.size() + ",reqIdList=" + list);
        return new l0(true, a4, k0Var.e);
    }

    private void b(@NonNull k0 k0Var, @NonNull SQLiteDatabase sQLiteDatabase) {
        long a2 = com.hihonor.hianalytics.util.r.a();
        List<p0> list = k0Var.f5094a;
        Pair<String, String[]> h = v.h(list);
        try {
            Cursor rawQuery = sQLiteDatabase.rawQuery((String) h.first, (String[]) h.second);
            int columnIndexOrThrow = rawQuery.getColumnIndexOrThrow("reqIdSize");
            int columnIndexOrThrow2 = rawQuery.getColumnIndexOrThrow("_reqId");
            if (!rawQuery.moveToFirst()) {
                j2.a("EventSqliteHandler", "fillToSendEventReqIdParam spendTime=" + com.hihonor.hianalytics.util.r.e(a2) + ",tagTypeSize=" + list.size() + " no sendFailData");
                com.hihonor.hianalytics.util.k.a(rawQuery);
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("(");
            int i = 0;
            do {
                long j = rawQuery.getLong(columnIndexOrThrow);
                String string = rawQuery.getString(columnIndexOrThrow2);
                sb.append(string);
                sb.append(",");
                sb.append(j);
                sb.append(",");
                k0Var.a(string, j);
                i++;
            } while (rawQuery.moveToNext());
            StringBuilder sb2 = new StringBuilder();
            sb2.append("fillToSendEventReqIdParam spendTime=");
            sb2.append(com.hihonor.hianalytics.util.r.e(a2));
            sb2.append(",tagTypeSize=");
            sb2.append(list.size());
            sb2.append(",num=");
            sb2.append(i);
            sb2.append(",nowSize=");
            sb2.append(k0Var.b());
            sb2.append(",reqIdValues=");
            sb.append(")");
            sb2.append((Object) sb);
            j2.a("EventSqliteHandler", sb2.toString());
            com.hihonor.hianalytics.util.k.a(rawQuery);
        } catch (Throwable th) {
            com.hihonor.hianalytics.util.k.a((Closeable) null);
            throw th;
        }
    }

    private l0 a(int i, boolean z, @NonNull k0 k0Var, @NonNull SQLiteDatabase sQLiteDatabase) {
        if (z) {
            b(k0Var, sQLiteDatabase);
            return a(i + 1, false, k0Var, sQLiteDatabase);
        }
        List<String> a2 = k0Var.a();
        return !a2.isEmpty() ? a(i, a2, k0Var, sQLiteDatabase) : a(k0Var, sQLiteDatabase);
    }

    private boolean b(@NonNull final List<n0> list) {
        if (list.isEmpty()) {
            return true;
        }
        final HashSet hashSet = new HashSet();
        final HashSet hashSet2 = new HashSet();
        final HashSet hashSet3 = new HashSet();
        for (n0 n0Var : list) {
            p0 x = n0Var.x();
            if (!x.e.e()) {
                o0 o0Var = (o0) com.hihonor.hianalytics.util.b.a(hashSet, x.e);
                if (o0Var != null) {
                    j2.a("EventSqliteHandler", "checkEvents same processInfo=" + o0Var);
                    x.a(o0Var);
                } else if (!hashSet.add(x.e)) {
                    j2.g("EventSqliteHandler", "checkEvents addFail processInfo=" + x.e);
                }
            }
            if (!x.f()) {
                p0 p0Var = (p0) com.hihonor.hianalytics.util.b.a(hashSet2, x);
                if (p0Var != null) {
                    j2.a("EventSqliteHandler", "checkEvents same tagTypeInfo=" + p0Var);
                    n0Var.a(p0Var);
                } else if (!hashSet2.add(x)) {
                    j2.g("EventSqliteHandler", "checkEvents addFail tagTypeInfo=" + x);
                }
            }
            j0 j = n0Var.j();
            if (!j.q()) {
                j0 j0Var = (j0) com.hihonor.hianalytics.util.b.a(hashSet3, j);
                if (j0Var != null) {
                    j2.a("EventSqliteHandler", "checkEvents same idAttrs=" + j0Var);
                    n0Var.a(j0Var);
                } else if (!hashSet3.add(j)) {
                    j2.g("EventSqliteHandler", "checkEvents addFail idAttrs=" + j);
                }
            }
        }
        if (hashSet.isEmpty() && hashSet2.isEmpty() && hashSet3.isEmpty()) {
            return true;
        }
        return ((Boolean) u3.a(3, Boolean.FALSE, new q3() { // from class: jd1
            @Override // com.hihonor.hianalytics.hnha.q3
            public final Object a() {
                Boolean a2;
                a2 = a0.this.a(hashSet, hashSet2, hashSet3, list);
                return a2;
            }
        })).booleanValue();
    }

    @Override // com.hihonor.hianalytics.hnha.w
    @NonNull
    public l0 a(final k0 k0Var) {
        if (k0Var == null || k0Var.c()) {
            j2.g("EventSqliteHandler", "getToSendEventByTagType emptyTagTypeList=" + k0Var);
            return new l0(false, Collections.emptyList());
        }
        return (l0) u3.a(3, new l0(false, Collections.emptyList()), new q3() { // from class: zd1
            @Override // com.hihonor.hianalytics.hnha.q3
            public final Object a() {
                l0 b;
                b = a0.this.b(k0Var);
                return b;
            }
        });
    }

    private l0 a(@NonNull k0 k0Var, @NonNull SQLiteDatabase sQLiteDatabase) {
        long a2 = com.hihonor.hianalytics.util.r.a();
        List<p0> list = k0Var.f5094a;
        long j = k0Var.b;
        long j2 = k0Var.d;
        Pair<Boolean, Long> a3 = a(sQLiteDatabase, list, j, j2);
        boolean booleanValue = ((Boolean) a3.first).booleanValue();
        if (((Long) a3.second).longValue() <= j) {
            j2.a("EventSqliteHandler", "doGetToSendEventByNoReqId spendTime=" + com.hihonor.hianalytics.util.r.e(a2) + ",tagTypeSize=" + list.size() + ",startId=" + j + ",maxId=" + a3.second + ",hasNext=" + booleanValue + ",limitSize=" + j2);
            return new l0(false, Collections.emptyList());
        }
        List<n0> b = b(sQLiteDatabase, list, j, ((Long) a3.second).longValue() + 1);
        int size = b == null ? 0 : b.size();
        if (size == 0) {
            j2.a("EventSqliteHandler", "doGetToSendEventByNoReqId spendTime=" + com.hihonor.hianalytics.util.r.e(a2) + ",tagTypeSize=" + list.size() + ",size=" + size + ",startId=" + j + ",maxId=" + a3.second + ",hasNext=" + booleanValue + ",limitSize=" + j2);
            return new l0(false, Collections.emptyList());
        }
        int a4 = a(sQLiteDatabase, b);
        sQLiteDatabase.setTransactionSuccessful();
        j2.a(a4 == size ? 3 : 5, "EventSqliteHandler", "doGetToSendEventByNoReqId spendTime=" + com.hihonor.hianalytics.util.r.e(a2) + ",tagTypeSize=" + list.size() + ",size=" + size + ",num=" + a4 + ",startId=" + j + ",maxId=" + a3.second + ",hasNext=" + booleanValue + ",limitSize=" + j2);
        return new l0(booleanValue, b);
    }

    @Override // com.hihonor.hianalytics.hnha.w
    public m0 a(final List<p0> list, final boolean z) {
        return (m0) u3.a(3, new m0(), new q3() { // from class: td1
            @Override // com.hihonor.hianalytics.hnha.q3
            public final Object a() {
                m0 a2;
                a2 = a0.this.a(z, list);
                return a2;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ m0 a(boolean z, List list) {
        long a2 = com.hihonor.hianalytics.util.r.a();
        m0 m0Var = new m0();
        SQLiteDatabase a3 = this.f5059a.a(false);
        Cursor cursor = null;
        try {
            if (z) {
                try {
                    cursor = a3.rawQuery("SELECT COUNT(*) as totalCount,SUM(_size) as totalSize FROM events WHERE _dataState != 1", null);
                    cursor.moveToFirst();
                    m0Var.a(cursor.getInt(cursor.getColumnIndexOrThrow("totalCount")));
                    m0Var.a(cursor.getLong(cursor.getColumnIndexOrThrow("totalSize")));
                    com.hihonor.hianalytics.util.k.a(cursor);
                } finally {
                    com.hihonor.hianalytics.util.k.a(cursor);
                }
            }
            if (list.isEmpty()) {
                this.f5059a.b();
                return m0Var;
            }
            if (!c((List<p0>) list)) {
                j2.g("EventSqliteHandler", "getEventStoreState checkTagTypeInfoList fail");
                this.f5059a.b();
                return m0Var;
            }
            Pair<String, String[]> c = v.c((List<p0>) list);
            try {
                cursor = a3.rawQuery((String) c.first, (String[]) c.second);
                int columnIndexOrThrow = cursor.getColumnIndexOrThrow("_eTtId");
                int columnIndexOrThrow2 = cursor.getColumnIndexOrThrow("totalCount");
                int columnIndexOrThrow3 = cursor.getColumnIndexOrThrow("totalSize");
                while (cursor.moveToNext()) {
                    long j = cursor.getLong(columnIndexOrThrow);
                    p0 b = v.b(list, j);
                    if (b == null) {
                        j2.g("EventSqliteHandler", "getEventStoreState failById=" + j);
                    } else {
                        m0Var.a(b, cursor.getLong(columnIndexOrThrow3), cursor.getInt(columnIndexOrThrow2));
                    }
                }
                this.f5059a.b();
                j2.a("EventSqliteHandler", "getTotalEventNum spendTime=" + com.hihonor.hianalytics.util.r.e(a2) + ",storeState=" + m0Var);
                return m0Var;
            } catch (Throwable th) {
                throw th;
            }
        } catch (Throwable th2) {
            this.f5059a.b();
            throw th2;
        }
    }

    @Override // com.hihonor.hianalytics.hnha.e0.a
    @NonNull
    public z a() {
        return new b0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean a(List list, int i, boolean z, int i2) {
        long a2 = com.hihonor.hianalytics.util.r.a();
        SQLiteDatabase a3 = this.f5059a.a(true);
        a3.beginTransaction();
        try {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                n0 n0Var = (n0) it.next();
                n0Var.a(a3.insertWithOnConflict("events", null, n0Var.a(this.b), i));
            }
            a3.setTransactionSuccessful();
            a3.endTransaction();
            this.f5059a.b();
            j2.a("EventSqliteHandler", "insertEvents spendTime=" + com.hihonor.hianalytics.util.r.e(a2) + ",isConflictReplace=" + z + ",size=" + i2);
            return Boolean.TRUE;
        } catch (Throwable th) {
            a3.endTransaction();
            this.f5059a.b();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean a(Set set, Set set2, List list) {
        long a2 = com.hihonor.hianalytics.util.r.a();
        SQLiteDatabase a3 = this.f5059a.a(true);
        a3.beginTransaction();
        try {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (!a(a3, (o0) it.next())) {
                    return Boolean.FALSE;
                }
            }
            Iterator it2 = set2.iterator();
            while (it2.hasNext()) {
                if (!a(a3, (p0) it2.next())) {
                    return Boolean.FALSE;
                }
            }
            a3.setTransactionSuccessful();
            a3.endTransaction();
            this.f5059a.b();
            j2.a("EventSqliteHandler", "checkTagTypeInfoList spendTime=" + com.hihonor.hianalytics.util.r.e(a2) + ",processSize=" + set.size() + ",tagTypeInfoSize=" + set2.size() + ",tagTypeSize=" + list.size());
            return Boolean.TRUE;
        } finally {
            a3.endTransaction();
            this.f5059a.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean a(Set set, Set set2, Set set3, List list) {
        o0 o0Var;
        long a2 = com.hihonor.hianalytics.util.r.a();
        SQLiteDatabase a3 = this.f5059a.a(true);
        a3.beginTransaction();
        try {
            Iterator it = set.iterator();
            do {
                if (!it.hasNext()) {
                    Iterator it2 = set2.iterator();
                    while (it2.hasNext()) {
                        p0 p0Var = (p0) it2.next();
                        if (!a(a3, p0Var)) {
                            j2.g("EventSqliteHandler", "checkEvents failByTagTypeInfo=" + p0Var);
                            return Boolean.FALSE;
                        }
                    }
                    Iterator it3 = set3.iterator();
                    while (it3.hasNext()) {
                        j0 j0Var = (j0) it3.next();
                        if (!a(a3, j0Var)) {
                            j2.g("EventSqliteHandler", "checkEvents failByIdAttrs=" + j0Var);
                            return Boolean.FALSE;
                        }
                    }
                    a3.setTransactionSuccessful();
                    a3.endTransaction();
                    this.f5059a.b();
                    j2.a("EventSqliteHandler", "checkEvents spendTime=" + com.hihonor.hianalytics.util.r.e(a2) + ",processSize=" + set.size() + ",tagTypeInfoSize=" + set2.size() + ",idAttrsSize=" + set3.size() + ",eventSize=" + list.size());
                    return Boolean.TRUE;
                }
                o0Var = (o0) it.next();
            } while (a(a3, o0Var));
            j2.g("EventSqliteHandler", "checkEvents failByProcessInfo=" + o0Var);
            return Boolean.FALSE;
        } finally {
            a3.endTransaction();
            this.f5059a.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer a(ContentValues contentValues) {
        long a2 = com.hihonor.hianalytics.util.r.a();
        SQLiteDatabase a3 = this.f5059a.a(true);
        a3.beginTransaction();
        try {
            int update = a3.update("events", contentValues, null, null);
            a3.setTransactionSuccessful();
            j2.c("EventSqliteHandler", "clearEvents spendTime=" + com.hihonor.hianalytics.util.r.e(a2) + ",num=" + update);
            return Integer.valueOf(update);
        } finally {
            a3.endTransaction();
            this.f5059a.b();
            h();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer a(ContentValues contentValues, Pair pair) {
        long a2 = com.hihonor.hianalytics.util.r.a();
        SQLiteDatabase a3 = this.f5059a.a(true);
        a3.beginTransaction();
        try {
            int updateWithOnConflict = a3.updateWithOnConflict("events", contentValues, (String) pair.first, (String[]) pair.second, 5);
            a3.setTransactionSuccessful();
            j2.a(updateWithOnConflict > 0 ? 5 : 3, "EventSqliteHandler", "updateSendingMarkByMonitor spendTime=" + com.hihonor.hianalytics.util.r.e(a2) + ",num=" + updateWithOnConflict);
            return Integer.valueOf(updateWithOnConflict);
        } finally {
            a3.endTransaction();
            this.f5059a.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer a(ContentValues contentValues, Pair pair, String str) {
        long a2 = com.hihonor.hianalytics.util.r.a();
        SQLiteDatabase a3 = this.f5059a.a(true);
        a3.beginTransaction();
        try {
            int update = a3.update("events", contentValues, (String) pair.first, (String[]) pair.second);
            a3.setTransactionSuccessful();
            j2.c("EventSqliteHandler", "delEventsByTag spendTime=" + com.hihonor.hianalytics.util.r.e(a2) + ",num=" + update + ",tag=" + str);
            return Integer.valueOf(update);
        } finally {
            a3.endTransaction();
            this.f5059a.b();
            h();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer a(List list, ContentValues contentValues, int i) {
        long a2 = com.hihonor.hianalytics.util.r.a();
        SQLiteDatabase a3 = this.f5059a.a(true);
        a3.beginTransaction();
        try {
            Iterator it = list.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                i2 += a3.update("events", contentValues, (String) pair.first, (String[]) pair.second);
            }
            a3.setTransactionSuccessful();
            j2.a(i2 == i ? 4 : 5, "EventSqliteHandler", "delEvents spendTime=" + com.hihonor.hianalytics.util.r.e(a2) + ",num=" + i2 + ",size=" + i);
            Integer valueOf = Integer.valueOf(i2);
            a3.endTransaction();
            this.f5059a.b();
            h();
            return valueOf;
        } catch (Throwable th) {
            a3.endTransaction();
            this.f5059a.b();
            h();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer a(List list, ContentValues contentValues, int i, int i2, boolean z) {
        long a2 = com.hihonor.hianalytics.util.r.a();
        SQLiteDatabase a3 = this.f5059a.a(true);
        a3.beginTransaction();
        try {
            Iterator it = list.iterator();
            int i3 = 0;
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                i3 += a3.updateWithOnConflict("events", contentValues, (String) pair.first, (String[]) pair.second, i);
            }
            a3.setTransactionSuccessful();
            j2.a(i3 != i2 ? 5 : 3, "EventSqliteHandler", "updateEventsSendMark spendTime=" + com.hihonor.hianalytics.util.r.e(a2) + ",isConflictReplace=" + z + ",num=" + i3 + ",size=" + i2);
            Integer valueOf = Integer.valueOf(i3);
            a3.endTransaction();
            this.f5059a.b();
            return valueOf;
        } catch (Throwable th) {
            a3.endTransaction();
            this.f5059a.b();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer a(Map map, ContentValues contentValues, int i, int i2, boolean z) {
        long a2 = com.hihonor.hianalytics.util.r.a();
        SQLiteDatabase a3 = this.f5059a.a(true);
        a3.beginTransaction();
        try {
            int i3 = 0;
            for (Map.Entry entry : map.entrySet()) {
                List list = (List) entry.getValue();
                if ((list == null ? 0 : list.size()) <= 0) {
                    j2.a("EventSqliteHandler", "updateEventsSendMark eventListByReqIdSize empty");
                } else {
                    List<Pair<String, String[]>> d = v.d(list);
                    if ("requestIdMapDefault".equals(entry.getKey())) {
                        contentValues.remove("_reqId");
                    } else {
                        contentValues.put("_reqId", (String) entry.getKey());
                    }
                    int i4 = i3;
                    for (Pair<String, String[]> pair : d) {
                        i4 += a3.updateWithOnConflict("events", contentValues, (String) pair.first, (String[]) pair.second, i);
                    }
                    i3 = i4;
                }
            }
            a3.setTransactionSuccessful();
            j2.a(i3 != i2 ? 5 : 3, "EventSqliteHandler", "updateEventsRequestIdSql spendTime=" + com.hihonor.hianalytics.util.r.e(a2) + ",isConflictReplace=" + z + ",num=" + i3 + ",size=" + i2);
            Integer valueOf = Integer.valueOf(i3);
            a3.endTransaction();
            this.f5059a.b();
            return valueOf;
        } catch (Throwable th) {
            a3.endTransaction();
            this.f5059a.b();
            throw th;
        }
    }

    private Integer a(final Map<String, List<n0>> map, final boolean z, final int i, final ContentValues contentValues) {
        final int i2 = z ? 5 : 4;
        return (Integer) u3.a(3, 0, new q3() { // from class: vd1
            @Override // com.hihonor.hianalytics.hnha.q3
            public final Object a() {
                Integer a2;
                a2 = a0.this.a(map, contentValues, i2, i, z);
                return a2;
            }
        });
    }

    @Override // com.hihonor.hianalytics.hnha.w
    @NonNull
    public List<n0> a(final long j) {
        if (j > 0) {
            return (List) u3.a(3, Collections.emptyList(), new q3() { // from class: pd1
                @Override // com.hihonor.hianalytics.hnha.q3
                public final Object a() {
                    List c;
                    c = a0.this.c(j);
                    return c;
                }
            });
        }
        j2.a("EventSqliteHandler", "delOldestEvent illegal overSize=" + j);
        return Collections.emptyList();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0267 A[Catch: all -> 0x01be, TryCatch #1 {all -> 0x01be, blocks: (B:39:0x01b7, B:21:0x0278, B:23:0x02aa, B:24:0x02d8, B:27:0x02c5, B:29:0x01d9, B:31:0x0267, B:33:0x026d, B:49:0x01ad, B:51:0x030a, B:53:0x031d, B:57:0x035f, B:58:0x0354, B:67:0x0370), top: B:38:0x01b7 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x026d A[Catch: all -> 0x01be, TryCatch #1 {all -> 0x01be, blocks: (B:39:0x01b7, B:21:0x0278, B:23:0x02aa, B:24:0x02d8, B:27:0x02c5, B:29:0x01d9, B:31:0x0267, B:33:0x026d, B:49:0x01ad, B:51:0x030a, B:53:0x031d, B:57:0x035f, B:58:0x0354, B:67:0x0370), top: B:38:0x01b7 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.util.List<com.hihonor.hianalytics.hnha.n0> a(android.database.sqlite.SQLiteDatabase r79, java.lang.String r80, java.lang.String[] r81, @androidx.annotation.NonNull java.util.List<com.hihonor.hianalytics.hnha.p0> r82, java.lang.String r83) {
        /*
            Method dump skipped, instructions count: 948
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hihonor.hianalytics.hnha.a0.a(android.database.sqlite.SQLiteDatabase, java.lang.String, java.lang.String[], java.util.List, java.lang.String):java.util.List");
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x00c8, code lost:
    
        if (android.text.TextUtils.isEmpty(r8.getString(r11)) == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00cd, code lost:
    
        r9 = r5;
        r5 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0131 A[Catch: all -> 0x00e9, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x00e9, blocks: (B:27:0x00dd, B:33:0x0131, B:39:0x00ef), top: B:24:0x00d7 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00eb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean a(@androidx.annotation.NonNull android.database.sqlite.SQLiteDatabase r18, @androidx.annotation.NonNull com.hihonor.hianalytics.hnha.j0 r19) {
        /*
            Method dump skipped, instructions count: 319
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hihonor.hianalytics.hnha.a0.a(android.database.sqlite.SQLiteDatabase, com.hihonor.hianalytics.hnha.j0):boolean");
    }

    private boolean a(@NonNull SQLiteDatabase sQLiteDatabase, @NonNull o0 o0Var) {
        Cursor rawQuery;
        Cursor cursor = null;
        try {
            rawQuery = sQLiteDatabase.rawQuery("SELECT _id FROM processes WHERE _pName = ?", new String[]{o0Var.c});
        } catch (Throwable th) {
            th = th;
        }
        try {
            long j = rawQuery.moveToFirst() ? rawQuery.getLong(rawQuery.getColumnIndexOrThrow("_id")) : sQLiteDatabase.insertWithOnConflict("processes", null, o0Var.a(this.b), 5);
            if (j < 0) {
                com.hihonor.hianalytics.util.k.a(rawQuery);
                return false;
            }
            o0Var.a(j);
            com.hihonor.hianalytics.util.k.a(rawQuery);
            return true;
        } catch (Throwable th2) {
            th = th2;
            cursor = rawQuery;
            com.hihonor.hianalytics.util.k.a(cursor);
            throw th;
        }
    }

    private boolean a(@NonNull SQLiteDatabase sQLiteDatabase, @NonNull p0 p0Var) {
        Cursor rawQuery;
        Cursor cursor = null;
        try {
            rawQuery = sQLiteDatabase.rawQuery("SELECT _id FROM tagTypes WHERE _tag = ? AND _type = ? AND _ttpId = ?", new String[]{p0Var.b, String.valueOf(p0Var.c), String.valueOf(p0Var.e.a())});
        } catch (Throwable th) {
            th = th;
        }
        try {
            long j = rawQuery.moveToFirst() ? rawQuery.getLong(rawQuery.getColumnIndexOrThrow("_id")) : sQLiteDatabase.insertWithOnConflict("tagTypes", null, p0Var.a(this.b), 5);
            if (j < 0) {
                com.hihonor.hianalytics.util.k.a(rawQuery);
                return false;
            }
            p0Var.a(j);
            com.hihonor.hianalytics.util.k.a(rawQuery);
            return true;
        } catch (Throwable th2) {
            th = th2;
            cursor = rawQuery;
            com.hihonor.hianalytics.util.k.a(cursor);
            throw th;
        }
    }
}
