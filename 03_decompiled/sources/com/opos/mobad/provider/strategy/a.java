package com.opos.mobad.provider.strategy;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Bundle;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a extends SQLiteOpenHelper {

    /* renamed from: a, reason: collision with root package name */
    private ReadWriteLock f8611a;

    public a(Context context) {
        super(context, "opos_mobad_app", (SQLiteDatabase.CursorFactory) null, 1);
        this.f8611a = new ReentrantReadWriteLock();
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x007d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.opos.mobad.provider.strategy.AppInfo a() {
        /*
            r14 = this;
            java.lang.String r0 = "close err"
            java.lang.String r1 = "MobConfig"
            java.util.concurrent.locks.ReadWriteLock r2 = r14.f8611a
            java.util.concurrent.locks.Lock r2 = r2.readLock()
            r3 = 0
            r2.lock()     // Catch: java.lang.Throwable -> L61 java.lang.Exception -> L66
            android.database.sqlite.SQLiteDatabase r4 = r14.getWritableDatabase()     // Catch: java.lang.Throwable -> L61 java.lang.Exception -> L66
            java.lang.String r5 = "app"
            java.lang.String r11 = "lmTime desc"
            java.lang.String r12 = "1"
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            android.database.Cursor r4 = r4.query(r5, r6, r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> L61 java.lang.Exception -> L66
            if (r4 == 0) goto L53
            boolean r5 = r4.moveToFirst()     // Catch: java.lang.Throwable -> L4f java.lang.Exception -> L51
            if (r5 != 0) goto L2a
            goto L53
        L2a:
            java.lang.String r5 = "data"
            int r5 = r4.getColumnIndex(r5)     // Catch: java.lang.Throwable -> L4f java.lang.Exception -> L51
            byte[] r5 = r4.getBlob(r5)     // Catch: java.lang.Throwable -> L4f java.lang.Exception -> L51
            java.lang.String r6 = "expTime"
            int r6 = r4.getColumnIndex(r6)     // Catch: java.lang.Throwable -> L4f java.lang.Exception -> L51
            long r6 = r4.getLong(r6)     // Catch: java.lang.Throwable -> L4f java.lang.Exception -> L51
            com.opos.mobad.provider.strategy.AppInfo r8 = new com.opos.mobad.provider.strategy.AppInfo     // Catch: java.lang.Throwable -> L4f java.lang.Exception -> L51
            r8.<init>(r6, r5)     // Catch: java.lang.Throwable -> L4f java.lang.Exception -> L51
            r4.close()     // Catch: java.lang.Exception -> L47
            goto L4b
        L47:
            r3 = move-exception
            com.opos.cmn.an.f.a.b(r1, r0, r3)
        L4b:
            r2.unlock()
            return r8
        L4f:
            r3 = move-exception
            goto L7b
        L51:
            r5 = move-exception
            goto L68
        L53:
            if (r4 == 0) goto L5d
            r4.close()     // Catch: java.lang.Exception -> L59
            goto L5d
        L59:
            r4 = move-exception
            com.opos.cmn.an.f.a.b(r1, r0, r4)
        L5d:
            r2.unlock()
            return r3
        L61:
            r4 = move-exception
            r13 = r4
            r4 = r3
            r3 = r13
            goto L7b
        L66:
            r5 = move-exception
            r4 = r3
        L68:
            java.lang.String r6 = "get app fail"
            com.opos.cmn.an.f.a.b(r1, r6, r5)     // Catch: java.lang.Throwable -> L4f
            if (r4 == 0) goto L77
            r4.close()     // Catch: java.lang.Exception -> L73
            goto L77
        L73:
            r4 = move-exception
            com.opos.cmn.an.f.a.b(r1, r0, r4)
        L77:
            r2.unlock()
            return r3
        L7b:
            if (r4 == 0) goto L85
            r4.close()     // Catch: java.lang.Exception -> L81
            goto L85
        L81:
            r4 = move-exception
            com.opos.cmn.an.f.a.b(r1, r0, r4)
        L85:
            r2.unlock()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.mobad.provider.strategy.a.a():com.opos.mobad.provider.strategy.AppInfo");
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0060, code lost:
    
        r15 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0061, code lost:
    
        com.opos.cmn.an.f.a.b("MobConfig", "close err", r15);
     */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0096 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.os.Bundle b(java.lang.String r15) {
        /*
            r14 = this;
            java.lang.String r0 = "close err"
            java.lang.String r1 = "MobConfig"
            java.util.concurrent.locks.ReadWriteLock r2 = r14.f8611a
            java.util.concurrent.locks.Lock r2 = r2.readLock()
            r3 = 0
            r2.lock()     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L7f
            android.database.sqlite.SQLiteDatabase r4 = r14.getWritableDatabase()     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L7f
            java.lang.String r5 = "pos"
            java.lang.String r7 = "appId=?"
            java.lang.String[] r8 = new java.lang.String[]{r15}     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L7f
            r10 = 0
            r11 = 0
            r6 = 0
            r9 = 0
            android.database.Cursor r15 = r4.query(r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L7f
            if (r15 == 0) goto L6c
            boolean r4 = r15.moveToFirst()     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L6a
            if (r4 != 0) goto L2b
            goto L6c
        L2b:
            java.lang.String r4 = "posId"
            int r4 = r15.getColumnIndex(r4)     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L6a
            java.lang.String r5 = "stgVer"
            int r5 = r15.getColumnIndex(r5)     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L6a
            java.lang.String r6 = "data"
            int r6 = r15.getColumnIndex(r6)     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L6a
            android.os.Bundle r7 = new android.os.Bundle     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L6a
            r7.<init>()     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L6a
        L42:
            java.lang.String r8 = r15.getString(r4)     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L6a
            long r9 = r15.getLong(r5)     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L6a
            byte[] r11 = r15.getBlob(r6)     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L6a
            com.opos.mobad.provider.strategy.PosInfo r12 = new com.opos.mobad.provider.strategy.PosInfo     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L6a
            r12.<init>(r11, r9)     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L6a
            r7.putParcelable(r8, r12)     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L6a
            boolean r8 = r15.moveToNext()     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L6a
            if (r8 != 0) goto L42
            r15.close()     // Catch: java.lang.Exception -> L60
            goto L64
        L60:
            r15 = move-exception
            com.opos.cmn.an.f.a.b(r1, r0, r15)
        L64:
            r2.unlock()
            return r7
        L68:
            r3 = move-exception
            goto L94
        L6a:
            r4 = move-exception
            goto L81
        L6c:
            if (r15 == 0) goto L76
            r15.close()     // Catch: java.lang.Exception -> L72
            goto L76
        L72:
            r15 = move-exception
            com.opos.cmn.an.f.a.b(r1, r0, r15)
        L76:
            r2.unlock()
            return r3
        L7a:
            r15 = move-exception
            r13 = r3
            r3 = r15
            r15 = r13
            goto L94
        L7f:
            r4 = move-exception
            r15 = r3
        L81:
            java.lang.String r5 = "get pos fail"
            com.opos.cmn.an.f.a.b(r1, r5, r4)     // Catch: java.lang.Throwable -> L68
            if (r15 == 0) goto L90
            r15.close()     // Catch: java.lang.Exception -> L8c
            goto L90
        L8c:
            r15 = move-exception
            com.opos.cmn.an.f.a.b(r1, r0, r15)
        L90:
            r2.unlock()
            return r3
        L94:
            if (r15 == 0) goto L9e
            r15.close()     // Catch: java.lang.Exception -> L9a
            goto L9e
        L9a:
            r15 = move-exception
            com.opos.cmn.an.f.a.b(r1, r0, r15)
        L9e:
            r2.unlock()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.mobad.provider.strategy.a.b(java.lang.String):android.os.Bundle");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("create table app(appId varchar primary key,data blob,expTime interger,lmTime interger);");
        sQLiteDatabase.execSQL("create table pos(posId varchar primary key,appId varchar,data blob,stgVer interger)");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r14v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v4, types: [android.database.Cursor] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.opos.mobad.provider.strategy.AppInfo a(java.lang.String r14) {
        /*
            r13 = this;
            java.lang.String r0 = "close err"
            java.lang.String r1 = "MobConfig"
            java.util.concurrent.locks.ReadWriteLock r2 = r13.f8611a
            java.util.concurrent.locks.Lock r2 = r2.readLock()
            r3 = 0
            r2.lock()     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L67
            android.database.sqlite.SQLiteDatabase r4 = r13.getWritableDatabase()     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L67
            java.lang.String r5 = "app"
            java.lang.String r7 = "appId=?"
            java.lang.String[] r8 = new java.lang.String[]{r14}     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L67
            r10 = 0
            r11 = 0
            r6 = 0
            r9 = 0
            android.database.Cursor r14 = r4.query(r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L67
            if (r14 == 0) goto L54
            boolean r4 = r14.moveToFirst()     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L52
            if (r4 != 0) goto L2b
            goto L54
        L2b:
            java.lang.String r4 = "data"
            int r4 = r14.getColumnIndex(r4)     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L52
            byte[] r4 = r14.getBlob(r4)     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L52
            java.lang.String r5 = "expTime"
            int r5 = r14.getColumnIndex(r5)     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L52
            long r5 = r14.getLong(r5)     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L52
            com.opos.mobad.provider.strategy.AppInfo r7 = new com.opos.mobad.provider.strategy.AppInfo     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L52
            r7.<init>(r5, r4)     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L52
            r14.close()     // Catch: java.lang.Exception -> L48
            goto L4c
        L48:
            r14 = move-exception
            com.opos.cmn.an.f.a.b(r1, r0, r14)
        L4c:
            r2.unlock()
            return r7
        L50:
            r3 = move-exception
            goto L7c
        L52:
            r4 = move-exception
            goto L69
        L54:
            if (r14 == 0) goto L5e
            r14.close()     // Catch: java.lang.Exception -> L5a
            goto L5e
        L5a:
            r14 = move-exception
            com.opos.cmn.an.f.a.b(r1, r0, r14)
        L5e:
            r2.unlock()
            return r3
        L62:
            r14 = move-exception
            r12 = r3
            r3 = r14
            r14 = r12
            goto L7c
        L67:
            r4 = move-exception
            r14 = r3
        L69:
            java.lang.String r5 = "get app fail"
            com.opos.cmn.an.f.a.b(r1, r5, r4)     // Catch: java.lang.Throwable -> L50
            if (r14 == 0) goto L78
            r14.close()     // Catch: java.lang.Exception -> L74
            goto L78
        L74:
            r14 = move-exception
            com.opos.cmn.an.f.a.b(r1, r0, r14)
        L78:
            r2.unlock()
            return r3
        L7c:
            if (r14 == 0) goto L86
            r14.close()     // Catch: java.lang.Exception -> L82
            goto L86
        L82:
            r14 = move-exception
            com.opos.cmn.an.f.a.b(r1, r0, r14)
        L86:
            r2.unlock()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.mobad.provider.strategy.a.a(java.lang.String):com.opos.mobad.provider.strategy.AppInfo");
    }

    private void a(String str, long j) {
        try {
            com.opos.cmn.an.f.a.b("MobConfig", "remove " + getWritableDatabase().delete("pos", "appId=? and stgVer!=?", new String[]{str, String.valueOf(j)}));
        } catch (Exception e) {
            com.opos.cmn.an.f.a.b("MobConfig", "remove pos fail", e);
        }
    }

    public void a(String str, Bundle bundle, long j) {
        try {
            try {
                this.f8611a.writeLock().lock();
                getWritableDatabase().beginTransaction();
                for (String str2 : bundle.keySet()) {
                    byte[] byteArray = bundle.getByteArray(str2);
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("appId", str);
                    contentValues.put("posId", str2);
                    contentValues.put("data", byteArray);
                    contentValues.put("stgVer", Long.valueOf(j));
                    getWritableDatabase().replace("pos", null, contentValues);
                }
                getWritableDatabase().setTransactionSuccessful();
            } catch (Throwable th) {
                try {
                    try {
                        getWritableDatabase().endTransaction();
                        a(str, j);
                    } finally {
                    }
                } catch (Exception e) {
                    com.opos.cmn.an.f.a.b("MobConfig", "end err", e);
                }
                throw th;
            }
        } catch (Exception e2) {
            com.opos.cmn.an.f.a.b("MobConfig", "add pos fail", e2);
            try {
                try {
                    getWritableDatabase().endTransaction();
                    a(str, j);
                } catch (Exception e3) {
                    com.opos.cmn.an.f.a.b("MobConfig", "end err", e3);
                }
            } finally {
            }
        }
        try {
            try {
                getWritableDatabase().endTransaction();
                a(str, j);
            } catch (Exception e4) {
                com.opos.cmn.an.f.a.b("MobConfig", "end err", e4);
            }
        } finally {
        }
    }

    public void a(String str, byte[] bArr, long j) {
        Lock writeLock = this.f8611a.writeLock();
        try {
            try {
                writeLock.lock();
                ContentValues contentValues = new ContentValues();
                contentValues.put("appId", str);
                contentValues.put("data", bArr);
                contentValues.put("expTime", Long.valueOf(j));
                contentValues.put("lmTime", Long.valueOf(System.currentTimeMillis()));
                getWritableDatabase().replace("app", null, contentValues);
            } catch (Exception e) {
                com.opos.cmn.an.f.a.b("MobConfig", "add fail", e);
            }
        } finally {
            writeLock.unlock();
        }
    }
}
