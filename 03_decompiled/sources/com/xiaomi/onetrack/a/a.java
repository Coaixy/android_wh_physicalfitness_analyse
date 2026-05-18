package com.xiaomi.onetrack.a;

import android.content.ContentValues;
import android.content.Context;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.xiaomi.onetrack.b.n;
import com.xiaomi.onetrack.util.p;
import ijiami_1011.s.s.s;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a {
    private static final int b = 204800;
    private static final int c = 100;
    private static final int d = 4;
    private static final int e = 300;
    private static final int g = 7;
    private static a h;
    private final C1166a i = new C1166a(com.xiaomi.onetrack.f.a.a());

    /* renamed from: a, reason: collision with root package name */
    private static final String f11859a = s.d(new byte[]{118, 2, 47, 90, 90, 90, Ascii.NAK, 10, SignedBytes.MAX_POWER_OF_TWO, 125, 86, 8, 86, 1, 7, 71}, "7fb543");
    private static final String f = s.d(new byte[]{62, 81, 93, 65, 116, 100, 34}, "a89a57");

    /* renamed from: com.xiaomi.onetrack.a.a$a, reason: collision with other inner class name */
    public static class C1166a extends SQLiteOpenHelper {
        private static final int j = 1;

        /* renamed from: a, reason: collision with root package name */
        public static final String f11860a = s.d(new byte[]{91, 11, 7, 17, SignedBytes.MAX_POWER_OF_TWO, 7, 2, 14, 109, 81, 83}, "4ebe2f");
        public static final String b = s.d(new byte[]{94, 93, 15, 91, SignedBytes.MAX_POWER_OF_TWO, 86, 19}, "32a249");
        public static final String c = s.d(new byte[]{110, 11, 81}, "1b5618");
        public static final String d = s.d(new byte[]{82, Ascii.DC2, 17, 89, 83}, "3ba078");
        public static final String e = s.d(new byte[]{SignedBytes.MAX_POWER_OF_TWO, 2, 82, 10, 0, 95, 4}, "0c1aa8");
        public static final String f = s.d(new byte[]{0, 65, 92, 8, SignedBytes.MAX_POWER_OF_TWO, 102, 15, 4, 95, 85}, "e79f49");
        public static final String g = s.d(new byte[]{70, 74, 10}, "38f333");
        public static final String h = s.d(new byte[]{66, 81, 90, 3, 16, 69, 0, 8, 66}, "687fc1");
        public static final String i = s.d(new byte[]{75, 80, 12, 0, 57, 2, 14, 16, 92, 68}, "85bdfa");
        private static final String k = s.d(new byte[]{115, 97, 125, 119, 96, 125, 65, 49, 115, 114, 123, 35, 16, 94, 87, 88, 93, 76, 14, Ascii.ETB, Ascii.DC2, Ascii.CAN, 104, 15, 84, 19, 113, 120, 96, 125, 38, 32, 96, 16, 103, 52, 121, 126, 121, 100, 109, Ascii.CAN, 42, 32, 107, 16, 118, 51, 100, 124, 113, 120, 119, 106, 36, 40, 119, 126, 99, 74, 81, 67, 72, 95, 80, Ascii.CAN, 53, 32, 106, 100, Ascii.ESC, Ascii.SYN, 81, 80, 83, 87, 83, 93, 65, 49, 119, 104, 99, 74, 85, 69, 93, 88, SignedBytes.MAX_POWER_OF_TWO, 103, 15, 4, 95, 85, Ascii.ETB, 50, 117, 107, 108, 26, 65, 74, 13, 69, 102, 117, 111, 50, Ascii.FS, SignedBytes.MAX_POWER_OF_TWO, 93, 88, 80, 103, 2, 10, 71, 94, 67, 70, 121, 125, 108, 115, 115, 125, 51, 69, 118, 117, 113, 39, 101, Byte.MAX_VALUE, 108, Ascii.SYN, 4, Ascii.DC4, Ascii.NAK, 12, 95, 85, 68, Ascii.DC2, 81, 94, 72, Ascii.SYN, 125, 118, 53, 32, 117, 117, 101, 79}, "038648");

        public C1166a(Context context) {
            super(context, s.d(new byte[]{88, 89, 93, Ascii.NAK, 69, 84, 2, 14, 109, 81, 83}, "778a75"), (SQLiteDatabase.CursorFactory) null, 1);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.execSQL(k);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
        }
    }

    private a() {
        c();
    }

    private void f() {
        try {
            this.i.getWritableDatabase().delete(s.d(new byte[]{90, 91, 8, 94, 67, 11, 19}, "74f77d"), null, null);
            p.a(f11859a, s.d(new byte[]{2, 7, 14, 7, 66, 86, 65, 17, 83, 82, 91, 3, 70, 15, 13, 12, 95, 71, 14, Ascii.ETB}, "fbbb63"));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public int a(ArrayList<Integer> arrayList) {
        synchronized (this.i) {
            if (arrayList != null) {
                try {
                    if (arrayList.size() != 0) {
                        try {
                            SQLiteDatabase writableDatabase = this.i.getWritableDatabase();
                            StringBuilder sb = new StringBuilder(((Long.toString(arrayList.get(0).intValue()).length() + 1) * arrayList.size()) + 16);
                            sb.append(s.d(new byte[]{107, 89, 83}, "407d62"));
                            sb.append(s.d(new byte[]{67, 12, 89, 67, 16}, "ce7c86"));
                            sb.append(arrayList.get(0));
                            int size = arrayList.size();
                            for (int i = 1; i < size; i++) {
                                sb.append(s.d(new byte[]{26}, "6324c4"));
                                sb.append(arrayList.get(i));
                            }
                            sb.append(s.d(new byte[]{Ascii.RS}, "720902"));
                            int delete = writableDatabase.delete(s.d(new byte[]{88, 88, 87, 81, 69, 14, 19}, "57981a"), sb.toString(), null);
                            String str = f11859a;
                            p.a(str, s.d(new byte[]{26, 76, 19, 70, Ascii.CAN, 79, 75, 69, 86, 85, 91, 3, 68, 3, 93, 70, 83, 1, 65, 8, 93, 94, 94, Ascii.DC2, 95, Ascii.DC4, Ascii.EM, 5, 93, 16, 15, 17, Ascii.DC2}, "0f9f2e") + delete);
                            if (p.f12021a) {
                                p.a(str, s.d(new byte[]{80, 5, 68, 4, 66, Ascii.DC4, 5, 0, 94, 85, 67, 3, 17, 2, 84, 65, 93, 91, 15, 12, 70, 95, 69, 70, 67, 6, 83, 14, 66, 80, 65, Ascii.ETB, 87, 93, 86, 15, 95, 16, 13}, "1c0a04") + e());
                            }
                            return delete;
                        } catch (Exception e2) {
                            p.b(f11859a, s.d(new byte[]{81, 5}, "487538") + e2);
                            return 0;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return 0;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x016f, code lost:
    
        if (r11 == null) goto L48;
     */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x00ef: MOVE (r10 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY]), block:B:62:0x00ef */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.xiaomi.onetrack.a.c.a b() {
        /*
            Method dump skipped, instructions count: 492
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.onetrack.a.a.b():com.xiaomi.onetrack.a.c.a");
    }

    public void c() {
        com.xiaomi.onetrack.a.a.a.a(new c(this), 1000L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00d0, code lost:
    
        if (r3 == null) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void d() {
        /*
            r14 = this;
            r0 = 16
            r1 = 9
            com.xiaomi.onetrack.a.a$a r2 = r14.i
            monitor-enter(r2)
            r3 = 0
            com.xiaomi.onetrack.a.a$a r4 = r14.i     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            android.database.sqlite.SQLiteDatabase r4 = r4.getWritableDatabase()     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            byte[] r0 = new byte[r0]
            r0 = {x00e2: FILL_ARRAY_DATA , data: [22, 83, 11, 1, 109, 85, 14, 16, 92, 68, 23, 88, 88, 22, 90, 69} // fill-array
            java.lang.String r5 = "e6ee26"
            java.lang.String r0 = ijiami_1011.s.s.s.d(r0, r5)
            r5 = 4
            java.lang.String r5 = java.lang.Long.toString(r5)     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            java.lang.String[] r13 = new java.lang.String[]{r5}     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            r5 = 7
            byte[] r5 = new byte[r5]
            r5 = {x00ee: FILL_ARRAY_DATA , data: [89, 91, 87, 10, 67, 89, 19} // fill-array
            java.lang.String r6 = "449c76"
            java.lang.String r6 = ijiami_1011.s.s.s.d(r5, r6)
            byte[] r1 = new byte[r1]     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            r1 = {x00f6: FILL_ARRAY_DATA , data: [67, 12, 88, 92, 65, 69, 0, 8, 66} // fill-array     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            java.lang.String r5 = "7e5921"
            java.lang.String r1 = ijiami_1011.s.s.s.d(r1, r5)     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            java.lang.String[] r7 = new java.lang.String[]{r1}     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            java.lang.String r12 = com.xiaomi.onetrack.a.a.f     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            r10 = 0
            r11 = 0
            r5 = r4
            r8 = r0
            r9 = r13
            android.database.Cursor r3 = r5.query(r6, r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            int r1 = r3.getCount()     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            if (r1 == 0) goto L85
            r1 = 7
            byte[] r1 = new byte[r1]     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            r1 = {x0100: FILL_ARRAY_DATA , data: [12, 9, 92, 90, 68, 11, 19} // fill-array     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            java.lang.String r5 = "af230d"
            java.lang.String r1 = ijiami_1011.s.s.s.d(r1, r5)     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            int r0 = r4.delete(r1, r0, r13)     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            java.lang.String r1 = com.xiaomi.onetrack.a.a.f11859a
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            r4.<init>()     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            r5 = 38
            byte[] r5 = new byte[r5]     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            r5 = {x0108: FILL_ARRAY_DATA , data: [78, 79, 76, 70, 92, 3, 13, 0, 70, 85, 83, 70, 11, 7, 21, 9, 84, 3, 21, 0, 18, 81, 83, 70, 9, 10, 8, 15, 76, 9, 19, 69, 81, 95, 66, 8, 16, 88} // fill-array     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            java.lang.String r6 = "deff8f"
            java.lang.String r5 = ijiami_1011.s.s.s.d(r5, r6)     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            r4.append(r5)     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            r4.append(r0)     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            java.lang.String r0 = r4.toString()     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            com.xiaomi.onetrack.util.p.a(r1, r0)     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            goto L85
        L81:
            r0 = move-exception
            goto Lda
        L83:
            r0 = move-exception
            goto Laf
        L85:
            boolean r0 = com.xiaomi.onetrack.util.p.f12021a     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            if (r0 == 0) goto Ld2
            java.lang.String r0 = com.xiaomi.onetrack.a.a.f11859a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            r1.<init>()     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            r4 = 48
            byte[] r4 = new byte[r4]     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            r4 = {x0120: FILL_ARRAY_DATA , data: [3, 82, 65, 82, 20, 20, 5, 0, 94, 85, 67, 3, 66, 91, 87, 68, 9, 88, 4, 17, 87, 16, 86, 2, 66, 89, 90, 89, 15, 64, 14, 23, 18, 66, 82, 5, 13, 70, 81, 23, 20, 81, 12, 4, 91, 94, 68, 91} // fill-array     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            java.lang.String r5 = "b457f4"
            java.lang.String r4 = ijiami_1011.s.s.s.d(r4, r5)     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            r1.append(r4)     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            long r4 = r14.e()     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            r1.append(r4)     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            com.xiaomi.onetrack.util.p.a(r0, r1)     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L83
            goto Ld2
        Laf:
            java.lang.String r1 = com.xiaomi.onetrack.a.a.f11859a
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L81
            r4.<init>()     // Catch: java.lang.Throwable -> L81
            r5 = 39
            byte[] r5 = new byte[r5]     // Catch: java.lang.Throwable -> L81
            r5 = {x013c: FILL_ARRAY_DATA , data: [71, 92, 90, 92, 20, 87, 65, 10, 80, 67, 88, 10, 80, 77, 82, 19, 3, 86, 65, 8, 93, 94, 94, 18, 90, 75, 23, 85, 3, 91, 13, 0, 86, 16, 64, 15, 65, 81, 23} // fill-array     // Catch: java.lang.Throwable -> L81
            java.lang.String r6 = "5973b2"
            java.lang.String r5 = ijiami_1011.s.s.s.d(r5, r6)     // Catch: java.lang.Throwable -> L81
            r4.append(r5)     // Catch: java.lang.Throwable -> L81
            r4.append(r0)     // Catch: java.lang.Throwable -> L81
            java.lang.String r0 = r4.toString()     // Catch: java.lang.Throwable -> L81
            com.xiaomi.onetrack.util.p.d(r1, r0)     // Catch: java.lang.Throwable -> L81
            if (r3 == 0) goto Ld8
        Ld2:
            r3.close()     // Catch: java.lang.Throwable -> Ld6
            goto Ld8
        Ld6:
            r0 = move-exception
            goto Le0
        Ld8:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Ld6
            return
        Lda:
            if (r3 == 0) goto Ldf
            r3.close()     // Catch: java.lang.Throwable -> Ld6
        Ldf:
            throw r0     // Catch: java.lang.Throwable -> Ld6
        Le0:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Ld6
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.onetrack.a.a.d():void");
    }

    public long e() {
        try {
            return DatabaseUtils.queryNumEntries(this.i.getReadableDatabase(), s.d(new byte[]{11, 9, 8, 93, Ascii.DC2, 11, 19}, "fff4fd"));
        } catch (Exception e2) {
            p.b(f11859a, s.d(new byte[]{80, 7, 70, 49, 89, Ascii.NAK, 0, 9, 119, 70, 82, 8, 67, 17, 124, 16, 91, 3, 4, Ascii.ETB, 97, 73, 89, 5, Ascii.ETB, 4, 83, 12, 90, 4, 5, 69, 69, 89, 67, 14, Ascii.ETB}, "7b2e6a") + e2.getMessage());
            return 0L;
        }
    }

    public void b(ArrayList<Integer> arrayList) {
        String str;
        StringBuilder sb;
        synchronized (this.i) {
            try {
            } catch (Throwable th) {
                p.a(f11859a, s.d(new byte[]{4, 82, 86, 118, 85, 126, 14, 11, 91, 68, 88, Ascii.DC4, Ascii.SYN, 100, 87, 67, 67, 74, 34, 10, 71, 94, 67, 70, 49, 94, SignedBytes.MAX_POWER_OF_TWO, 88, 70, 82, 3, 9, 87, 10}, "e62713") + th.getMessage());
            } finally {
            }
            if (arrayList != null) {
                if (arrayList.size() > 0) {
                    SQLiteDatabase sQLiteDatabase = null;
                    try {
                        try {
                            sQLiteDatabase = this.i.getWritableDatabase();
                            sQLiteDatabase.beginTransaction();
                            Iterator<Integer> it = arrayList.iterator();
                            while (it.hasNext()) {
                                Integer next = it.next();
                                next.intValue();
                                sQLiteDatabase.execSQL(String.format(s.d(new byte[]{Ascii.SYN, Ascii.NAK, 86, 85, SignedBytes.MAX_POWER_OF_TWO, 6, 65, SignedBytes.MAX_POWER_OF_TWO, 65, 16, 68, 3, Ascii.ETB, 69, Ascii.ETB, 71, Ascii.DC4, 94, 65, SignedBytes.MAX_POWER_OF_TWO, 65, 16, Ascii.FS, 70, 82, 69, 69, 92, 81, 17, 4, 69, Ascii.ETB, 67, Ascii.ETB, 91, 67, SignedBytes.MAX_POWER_OF_TWO, 65}, "ce244c"), s.d(new byte[]{12, 13, 10, 10, Ascii.NAK, 14, 19}, "abdcaa"), s.d(new byte[]{74, 84, 94, 5, 62, 2, 14, 16, 92, 68}, "910aaa"), s.d(new byte[]{65, 86, 15, 0, 60, 90, 14, 16, 92, 68}, "23adc9"), s.d(new byte[]{106, 15, 83}, "5f7c29"), next));
                            }
                            sQLiteDatabase.setTransactionSuccessful();
                            try {
                                sQLiteDatabase.endTransaction();
                                sQLiteDatabase.close();
                            } catch (Exception e2) {
                                str = f11859a;
                                sb = new StringBuilder();
                                sb.append(s.d(new byte[]{4, 85, 82, 114, 82, 116, 14, 11, 91, 68, 88, Ascii.DC4, Ascii.SYN, 99, 83, 71, 68, SignedBytes.MAX_POWER_OF_TWO, 34, 10, 71, 94, 67, 70, 0, 95, 82, 103, 68, 88, 15, Ascii.SYN, 83, 83, 67, 15, 10, 95, Ascii.SYN, 86, 68, 75, 14, Ascii.ETB, 8, 16}, "e16369"));
                                sb.append(e2.getMessage());
                                p.b(str, sb.toString());
                            }
                        } finally {
                        }
                    } catch (Exception e3) {
                        p.b(f11859a, s.d(new byte[]{89, 0, 6, 121, 2, 122, 14, 11, 91, 68, 88, Ascii.DC4, 75, 54, 7, 76, Ascii.DC4, 78, 34, 10, 71, 94, 67, 70, 125, Ascii.FS, 1, 93, Ascii.SYN, 67, 8, 10, 92, 10, Ascii.ETB}, "8db8f7") + e3.getMessage());
                        if (sQLiteDatabase != null) {
                            try {
                                sQLiteDatabase.endTransaction();
                                sQLiteDatabase.close();
                            } catch (Exception e4) {
                                str = f11859a;
                                sb = new StringBuilder();
                                sb.append(s.d(new byte[]{86, 0, 0, 36, 87, 124, 14, 11, 91, 68, 88, Ascii.DC4, 68, 54, 1, 17, 65, 72, 34, 10, 71, 94, 67, 70, 82, 10, 0, 49, 65, 80, 15, Ascii.SYN, 83, 83, 67, 15, 88, 10, 68, 0, 65, 67, 14, Ascii.ETB, 8, 16}, "7dde31"));
                                sb.append(e4.getMessage());
                                p.b(str, sb.toString());
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long a(com.xiaomi.onetrack.a.b.a aVar) {
        synchronized (this.i) {
            try {
                if (!aVar.h()) {
                    p.c(f11859a, s.d(new byte[]{86, 0, 83, 35, 0, 47, 14, 11, 91, 68, 88, Ascii.DC4, 99, 11, 115, 3, 16, 3, 3, 4, 65, 85, Ascii.ETB, 3, 65, 1, 89, Ascii.SYN, 68, 11, Ascii.DC2, 69, 91, 94, 97, 7, 91, 13, 83, 78, 68, 7, Ascii.ETB, 0, 92, 68, 13}, "7d7bdb") + aVar.a());
                    return -1L;
                }
                SQLiteDatabase writableDatabase = this.i.getWritableDatabase();
                ContentValues contentValues = new ContentValues();
                contentValues.put(s.d(new byte[]{84, SignedBytes.MAX_POWER_OF_TWO, 67, 80, 84}, "50390f"), aVar.e());
                contentValues.put(s.d(new byte[]{72, 3, 7, 9, 0, 6, 4}, "8bdbaa"), aVar.f());
                contentValues.put(s.d(new byte[]{6, 67, 86, 94, 68, 108, 15, 4, 95, 85}, "c53003"), aVar.a());
                contentValues.put(s.d(new byte[]{Ascii.NAK, 93, 15, 1, 68, 70, 0, 8, 66}, "a4bd72"), Long.valueOf(aVar.d()));
                contentValues.put(s.d(new byte[]{Ascii.DC4, 68, 8}, "a6d118"), aVar.c());
                long insert = writableDatabase.insert(s.d(new byte[]{11, 95, 91, 15, Ascii.DC2, 9, 19}, "f05fff"), null, contentValues);
                String str = f11859a;
                p.a(str, s.d(new byte[]{33, 39, 78, 101, 81, Ascii.SYN, 4, 4, 86, 10, Ascii.ETB, 39, 1, 40, 12, 95, 80, 16, 14, Ascii.ETB, Byte.MAX_VALUE, 81, 89, 7, 2, 0, 17, Ascii.US, 88, 0, 5, 36, 86, 125, 88, 8, 12, 17, 12, 67, 109, 11, 37, 4, 70, 81, 85, 7, Ascii.SYN, 0, 67, Ascii.GS, Ascii.EM, Ascii.SYN, 14, Ascii.DC2, 15}, "eec19d") + insert);
                if (p.f12021a) {
                    p.a(str, s.d(new byte[]{-48, Byte.MIN_VALUE, -114, -125, -21, -103, -124, -11, -68, -33, -117, -22, 87, 83, Ascii.NAK, 11, 14, 87, 8, 17, 93, 66, Ascii.ETB, 19, 68, 91, Ascii.NAK, -126, -39, -108, -123, -33, -71, -44, -116, -48, -46, -113, -97, Byte.MIN_VALUE, -12, -119, -123, -35, -120, 16}, "675fa9") + e());
                }
                return insert;
            } catch (Throwable th) {
                p.a(f11859a, s.d(new byte[]{2, 83, 82, 112, 5, 117, 14, 11, 91, 68, 88, Ascii.DC4, 55, 88, 114, 80, Ascii.NAK, 89, 3, 4, 65, 85, Ascii.ETB, 50, 11, 69, 89, 70, 0, 90, 13, 0, -35, -116, -83}, "c761a8") + th.getMessage());
                return -1L;
            }
        }
    }

    public static a a() {
        if (h == null) {
            a(com.xiaomi.onetrack.f.a.a());
        }
        return h;
    }

    public static void a(Context context) {
        if (h == null) {
            synchronized (a.class) {
                try {
                    if (h == null) {
                        h = new a();
                    }
                } finally {
                }
            }
        }
    }

    public void a(com.xiaomi.onetrack.f.b bVar) {
        try {
            com.xiaomi.onetrack.a.a.a.a(new b(this, bVar));
        } catch (Throwable th) {
            p.a(f11859a, s.d(new byte[]{0, 80, 95, 67, 6, 71, 32, 1, Byte.MAX_VALUE, 95, 89, 15, Ascii.DC2, 86, 65, Ascii.ETB, 55, 93, 19, 10, 69, 81, 85, 10, 3, -42, -113, -83}, "f937c5") + th.getMessage());
        }
    }

    public boolean a(long j, long j2, int i) {
        if (i <= 0) {
            return true;
        }
        if (i < 4) {
            return Math.abs(j - j2) >= ((long) n.a(i - 1));
        }
        return false;
    }
}
