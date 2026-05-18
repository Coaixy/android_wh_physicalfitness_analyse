package com.xiaomi.onetrack.c;

import android.content.BroadcastReceiver;
import android.content.ContentValues;
import android.content.Context;
import android.content.IntentFilter;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.xiaomi.onetrack.util.aa;
import java.util.ArrayList;
import kotlin.io.encoding.Base64;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class c {
    private static final boolean b = false;
    private static final int c = 204800;
    private static final int d = 307200;
    private static final int e = 300;
    private static final int g = 7;
    private static c h;
    private a i;

    /* renamed from: a, reason: collision with root package name */
    private static final String f11934a = ijiami_1011.s.s.s.d(new byte[]{38, 65, 7, 13, 77, 120, 0, 11, 83, 87, 82, Ascii.DC4}, "c7bc95");
    private static final String f = ijiami_1011.s.s.s.d(new byte[]{69, 19, 81, 14, 69, 95, Ascii.NAK, Ascii.FS, Ascii.DC2, 113, 100, 37, Ascii.EM, 65, 103, 8, 83, Ascii.SYN, 32, 54, 113}, "5a8a76");
    private static BroadcastReceiver j = new d();

    public static class a extends SQLiteOpenHelper {
        private static final int j = 1;

        /* renamed from: a, reason: collision with root package name */
        public static final String f11935a = ijiami_1011.s.s.s.d(new byte[]{87, 87, 84, 67, 17, 84, 2, 14}, "8917c5");
        public static final String b = ijiami_1011.s.s.s.d(new byte[]{85, 69, 81, 13, 16, 16}, "034cdc");
        public static final String c = ijiami_1011.s.s.s.d(new byte[]{109, 12, 0}, "2eded0");
        public static final String d = ijiami_1011.s.s.s.d(new byte[]{89, 65, 66, 80, 86}, "81292c");
        public static final String e = ijiami_1011.s.s.s.d(new byte[]{17, 4, 0, 93, 85, 82, 4}, "aec645");
        public static final String f = ijiami_1011.s.s.s.d(new byte[]{4, 71, 85, 90, 65, 103, 15, 4, 95, 85}, "a10458");
        public static final String g = ijiami_1011.s.s.s.d(new byte[]{71, 70, 92, 14, 67, 90, Ascii.NAK, Ascii.FS}, "745a13");
        public static final String h = ijiami_1011.s.s.s.d(new byte[]{84, 85, 66, 80}, "04619c");
        public static final String i = ijiami_1011.s.s.s.d(new byte[]{65, 94, 14, 82, 70, 68, 0, 8, 66}, "57c750");
        private static final String k = ijiami_1011.s.s.s.d(new byte[]{33, 107, 32, 34, 50, 35, 65, 49, 115, 114, 123, 35, 66, 92, 19, 6, 8, Ascii.DC2, Ascii.DC2, 69, 26, 111, 94, 2, 66, 112, 43, 55, 35, 33, 36, 55, Ascii.DC2, 96, 101, 47, 47, 120, 55, 58, 70, 45, 36, 60, Ascii.DC2, 113, 98, 50, 45, 112, 43, 32, 52, 35, 44, 32, 124, 100, Ascii.ESC, 7, Ascii.DC2, 73, 12, 7, 70, 50, 36, Base64.padSymbol, 102, Ascii.FS, 71, 7, 1, 82, 4, 4, 3, 70, 53, 32, 106, 100, Ascii.ESC, 3, Ascii.DC4, 92, 11, Ascii.ETB, 57, 8, 0, 8, 87, 16, 99, 35, 58, 109, 73, 19, Ascii.DC4, 15, 14, Ascii.ETB, 91, 68, 78, 70, 43, 119, 49, 38, 33, 35, 51, 73, 86, 81, 67, 7, 66, 123, 41, 44, 36, 74, Ascii.NAK, 12, 95, 85, 68, Ascii.DC2, 3, 84, Ascii.NAK, 67, 47, 40, 53, 32, 117, 117, 101, 79}, "b9ecff");

        public a(Context context) {
            super(context, ijiami_1011.s.s.s.d(new byte[]{91, 12, 85, 67, 75, 82, 2, 14}, "4b0793"), (SQLiteDatabase.CursorFactory) null, 1);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.execSQL(k);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
        }
    }

    private c() {
        Context a2 = com.xiaomi.onetrack.f.a.a();
        this.i = new a(a2);
        b();
        b(a2);
    }

    private void d() {
        try {
            this.i.getWritableDatabase().delete(ijiami_1011.s.s.s.d(new byte[]{3, 78, 0, 13, Ascii.NAK, SignedBytes.MAX_POWER_OF_TWO}, "f8eca3"), null, null);
            com.xiaomi.onetrack.util.p.a(f11934a, ijiami_1011.s.s.s.d(new byte[]{92, 3, 89, 0, 68, 4, 65, 17, 83, 82, 91, 3, Ascii.CAN, 3, 67, 0, 94, Ascii.NAK, Ascii.DC2}, "8f5e0a"));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public int a(ArrayList<Long> arrayList) {
        boolean z = true;
        synchronized (this.i) {
            if (arrayList != null) {
                try {
                    if (arrayList.size() != 0) {
                        try {
                            SQLiteDatabase writableDatabase = this.i.getWritableDatabase();
                            StringBuilder sb = new StringBuilder(((Long.toString(arrayList.get(0).longValue()).length() + 1) * arrayList.size()) + 16);
                            sb.append(ijiami_1011.s.s.s.d(new byte[]{58, 91, 7}, "e2c972"));
                            sb.append(ijiami_1011.s.s.s.d(new byte[]{19, 15, 93, Ascii.NAK, Ascii.US}, "3f357a"));
                            sb.append(arrayList.get(0));
                            int size = arrayList.size();
                            for (int i = 1; i < size; i++) {
                                sb.append(ijiami_1011.s.s.s.d(new byte[]{73}, "ecdd3e"));
                                sb.append(arrayList.get(i));
                            }
                            sb.append(ijiami_1011.s.s.s.d(new byte[]{Ascii.GS}, "4f1bdd"));
                            int delete = writableDatabase.delete(ijiami_1011.s.s.s.d(new byte[]{7, 71, 93, 88, 69, Ascii.NAK}, "b1861f"), sb.toString(), null);
                            String str = f11934a;
                            com.xiaomi.onetrack.util.p.a(str, ijiami_1011.s.s.s.d(new byte[]{92, 92, 93, 83, 70, 83, 5, 69, 87, 70, 82, 8, 76, 74, 17, 85, 93, 67, 15, 17, Ascii.DC2}, "891626") + delete);
                            long c2 = a().c();
                            if (c2 != 0) {
                                z = false;
                            }
                            com.xiaomi.onetrack.b.n.a(z);
                            com.xiaomi.onetrack.util.p.a(str, ijiami_1011.s.s.s.d(new byte[]{3, 83, 68, 92, 19, 19, 5, 0, 94, 85, 67, 3, 66, 113, 114, Ascii.EM, 19, 86, 2, 10, SignedBytes.MAX_POWER_OF_TWO, 84, Ascii.ETB, Ascii.DC4, 7, 88, 81, 80, 15, SignedBytes.MAX_POWER_OF_TWO, 92}, "b509a3") + c2);
                            return delete;
                        } catch (Exception e2) {
                            com.xiaomi.onetrack.util.p.b(f11934a, ijiami_1011.s.s.s.d(new byte[]{4, 10}, "a73eca") + e2);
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

    public void b() {
        b.a(new g(this), 1000L);
    }

    public long c() {
        try {
            return DatabaseUtils.queryNumEntries(this.i.getReadableDatabase(), ijiami_1011.s.s.s.d(new byte[]{3, 69, 92, 11, 76, 70}, "f39e85"));
        } catch (Exception e2) {
            com.xiaomi.onetrack.util.p.b(f11934a, ijiami_1011.s.s.s.d(new byte[]{6, 93, 65, 100, 90, Ascii.DC2, 0, 9, 119, 70, 82, 8, Ascii.NAK, 75, 123, 69, 88, 4, 4, Ascii.ETB, 97, 73, 89, 5, 65, 94, 84, 89, 89, 3, 5, 69, 69, 89, 67, 14, 65}, "a8505f") + e2.getMessage());
            return 0L;
        }
    }

    private static void b(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(ijiami_1011.s.s.s.d(new byte[]{2, 91, 86, 74, 9, 91, 5, 75, 91, 94, 67, 3, 13, 65, Ascii.FS, 89, 5, 70, 8, 10, 92, Ascii.RS, 100, 37, 49, 112, 119, 118, 57, 125, 47}, "c528f2"));
        intentFilter.addAction(ijiami_1011.s.s.s.d(new byte[]{5, 12, 93, 71, 86, 90, 5, 75, 91, 94, 67, 3, 10, Ascii.SYN, Ascii.ETB, 84, 90, 71, 8, 10, 92, Ascii.RS, 100, 37, 54, 39, 124, 123, 102, 124, 39, 35}, "db9593"));
        context.registerReceiver(j, intentFilter);
    }

    public static c a() {
        if (h == null) {
            a(com.xiaomi.onetrack.f.a.b());
        }
        return h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(com.xiaomi.onetrack.f.b bVar) {
        synchronized (this.i) {
            try {
                if (!bVar.i()) {
                    com.xiaomi.onetrack.util.p.c(f11934a, ijiami_1011.s.s.s.d(new byte[]{88, 92, 92, 36, 67, 81, 15, 17, 102, 95, 115, 7, 77, 89, 90, 0, 70, 81, 65, 0, 68, 85, 89, Ascii.DC2, Ascii.EM, 81, 75, 65, 92, 90, 55, 4, 94, 89, 83, 74, Ascii.EM, 93, 78, 4, 91, SignedBytes.MAX_POWER_OF_TWO, 91}, "988a54") + bVar.e());
                    return;
                }
                SQLiteDatabase writableDatabase = this.i.getWritableDatabase();
                ContentValues contentValues = new ContentValues();
                contentValues.put(ijiami_1011.s.s.s.d(new byte[]{89, SignedBytes.MAX_POWER_OF_TWO, Ascii.DC2, 11, 7}, "80bbcb"), bVar.c());
                contentValues.put(ijiami_1011.s.s.s.d(new byte[]{68, 5, 84, 83, 85, 4, 4}, "4d784c"), bVar.d());
                contentValues.put(ijiami_1011.s.s.s.d(new byte[]{81, 78, 84, 13, 66, 59, 15, 4, 95, 85}, "481c6d"), bVar.e());
                contentValues.put(ijiami_1011.s.s.s.d(new byte[]{65, 70, 92, 92, 65, 95, Ascii.NAK, Ascii.FS}, "145336"), Integer.valueOf(bVar.f()));
                contentValues.put(ijiami_1011.s.s.s.d(new byte[]{65, 80, 93, 0, SignedBytes.MAX_POWER_OF_TWO, 67, 0, 8, 66}, "590e37"), Long.valueOf(System.currentTimeMillis()));
                byte[] a2 = a(bVar.g().toString());
                if (a2.length > c) {
                    com.xiaomi.onetrack.util.p.b(f11934a, ijiami_1011.s.s.s.d(new byte[]{108, 95, 89, 17, 14, 5, 19, 2, 87, 16, 83, 7, 76, 81, 26, 17, 6, 13, Ascii.DC2, 6, 83, 66, 83, 70, Ascii.DC2, 26, Ascii.FS}, "8061bd"));
                    return;
                }
                contentValues.put(ijiami_1011.s.s.s.d(new byte[]{80, 84, SignedBytes.MAX_POWER_OF_TWO, 83}, "4542b2"), a2);
                long insert = writableDatabase.insert(ijiami_1011.s.s.s.d(new byte[]{83, 19, 93, 95, 70, SignedBytes.MAX_POWER_OF_TWO}, "6e8123"), null, contentValues);
                String str = f11934a;
                com.xiaomi.onetrack.util.p.a(str, ijiami_1011.s.s.s.d(new byte[]{39, 119, Ascii.DC4, 49, 10, 69, 4, 4, 86, 10, Ascii.ETB, 35, Ascii.NAK, 80, 87, 17, 47, 86, 15, 4, 85, 85, 69, 72, 2, 81, 93, 32, Ascii.DC4, 82, 15, 17, 102, 95, 115, 7, Ascii.ETB, 84, 91, 4, 17, 82, 65, 73, Ascii.DC2, 66, 88, 17, 94}, "c59eb7") + insert);
                if (insert != -1) {
                    if (com.xiaomi.onetrack.util.p.f12021a) {
                        com.xiaomi.onetrack.util.p.a(str, ijiami_1011.s.s.s.d(new byte[]{-47, -44, -118, -45, -66, -110, -124, -11, -68, -33, -117, -22, 115, 33, 17, -46, -116, -97, -123, -33, -71, -44, -116, -48, -45, -37, -101, -48, -95, -126, -123, -35, -120, 16}, "7c1642") + c());
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    if (ijiami_1011.s.s.s.d(new byte[]{93, 95, 85, 16, 74, 84, 2, 14, 109, 81, 84, Ascii.DC2, 91, 71, 85}, "210d85").equals(bVar.e())) {
                        aa.a(currentTimeMillis);
                    }
                    com.xiaomi.onetrack.b.n.a(false);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0165, code lost:
    
        r0 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0174, code lost:
    
        if (r4.size() <= 0) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x017a, code lost:
    
        if (r12.isAfterLast() == false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x017c, code lost:
    
        com.xiaomi.onetrack.util.p.a(com.xiaomi.onetrack.c.c.f11934a, ijiami_1011.s.s.s.d(new byte[]{6, 71, 70, com.google.common.base.Ascii.SYN, 88, 67, 65, 12, 65, 113, 81, com.google.common.base.Ascii.DC2, 0, com.google.common.primitives.SignedBytes.MAX_POWER_OF_TWO, 120, 4, 68, 69}, "e24e71"));
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0195, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0198, code lost:
    
        r1 = new com.xiaomi.onetrack.c.h(r15, r0, r4, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x019d, code lost:
    
        r12.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x01a0, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0193, code lost:
    
        if (r12.getInt(r2) <= r24) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0197, code lost:
    
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x01cb, code lost:
    
        if (r12 == null) goto L60;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 12, insn: 0x00c7: MOVE (r10 I:??[OBJECT, ARRAY]) = (r12 I:??[OBJECT, ARRAY]), block:B:66:0x00c7 */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.xiaomi.onetrack.c.h a(int r24) {
        /*
            Method dump skipped, instructions count: 622
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.onetrack.c.c.a(int):com.xiaomi.onetrack.c.h");
    }

    public static String a(byte[] bArr) {
        return new String(com.xiaomi.onetrack.d.a.b(bArr, com.xiaomi.onetrack.d.d.a(com.xiaomi.onetrack.d.c.a(), true).getBytes()));
    }

    public static void a(Context context) {
        if (h == null) {
            synchronized (c.class) {
                try {
                    if (h == null) {
                        h = new c();
                    }
                } finally {
                }
            }
        }
    }

    public synchronized void a(com.xiaomi.onetrack.f.b bVar) {
        b.a(new f(this, bVar));
    }

    public static byte[] a(String str) {
        return com.xiaomi.onetrack.d.a.a(str.getBytes(), com.xiaomi.onetrack.d.d.a(com.xiaomi.onetrack.d.c.a(), true).getBytes());
    }
}
