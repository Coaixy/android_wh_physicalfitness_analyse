package com.getui.gtc.b;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private static C0395a f4654a;

    /* renamed from: com.getui.gtc.b.a$a, reason: collision with other inner class name */
    public static class C0395a extends SQLiteOpenHelper {
        public C0395a(Context context) {
            super(context, "gtc.db", (SQLiteDatabase.CursorFactory) null, 5);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x007f, code lost:
    
        if (r0 != 0) goto L24;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x005f: MOVE (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:42:0x005f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String a(android.content.Context r10) {
        /*
            java.lang.String r0 = "gtc.db"
            java.io.File r0 = r10.getDatabasePath(r0)
            boolean r0 = r0.exists()
            r1 = 0
            if (r0 != 0) goto Le
            return r1
        Le:
            com.getui.gtc.b.a$a r0 = com.getui.gtc.b.a.f4654a
            if (r0 != 0) goto L19
            com.getui.gtc.b.a$a r0 = new com.getui.gtc.b.a$a
            r0.<init>(r10)
            com.getui.gtc.b.a.f4654a = r0
        L19:
            com.getui.gtc.b.a$a r0 = com.getui.gtc.b.a.f4654a     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L74
            android.database.sqlite.SQLiteDatabase r0 = r0.getReadableDatabase()     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L74
            java.lang.String r3 = "i"
            java.lang.String r2 = "b"
            java.lang.String[] r4 = new java.lang.String[]{r2}     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L6e
            java.lang.String r5 = "a=?"
            java.lang.String r2 = "100"
            java.lang.String[] r6 = new java.lang.String[]{r2}     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L6e
            r8 = 0
            r9 = 0
            r7 = 0
            r2 = r0
            android.database.Cursor r2 = r2.query(r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L6e
            if (r2 == 0) goto L63
            boolean r3 = r2.moveToNext()     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            if (r3 == 0) goto L63
            r3 = 0
            byte[] r3 = r2.getBlob(r3)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            if (r3 == 0) goto L63
            java.lang.String r4 = new java.lang.String     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            java.lang.String r10 = r10.getPackageName()     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            java.lang.String r10 = com.getui.gtc.i.a.a.a(r10)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            byte[] r10 = com.getui.gtc.i.a.b.a(r3, r10)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            r4.<init>(r10)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            r2.close()
            r0.close()
            return r4
        L5e:
            r10 = move-exception
            r1 = r2
            goto L83
        L61:
            r10 = move-exception
            goto L77
        L63:
            if (r2 == 0) goto L68
            r2.close()
        L68:
            r0.close()
            goto L82
        L6c:
            r10 = move-exception
            goto L83
        L6e:
            r10 = move-exception
            r2 = r1
            goto L77
        L71:
            r10 = move-exception
            r0 = r1
            goto L83
        L74:
            r10 = move-exception
            r0 = r1
            r2 = r0
        L77:
            com.getui.gtc.i.c.a.b(r10)     // Catch: java.lang.Throwable -> L5e
            if (r2 == 0) goto L7f
            r2.close()
        L7f:
            if (r0 == 0) goto L82
            goto L68
        L82:
            return r1
        L83:
            if (r1 == 0) goto L88
            r1.close()
        L88:
            if (r0 == 0) goto L8d
            r0.close()
        L8d:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.getui.gtc.b.a.a(android.content.Context):java.lang.String");
    }
}
