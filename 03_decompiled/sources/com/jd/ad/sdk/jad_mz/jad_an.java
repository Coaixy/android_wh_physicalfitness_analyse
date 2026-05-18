package com.jd.ad.sdk.jad_mz;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import com.jd.ad.sdk.fdt.utils.ANEProxy;
import com.jd.ad.sdk.jad_ly.jad_cp;
import com.jd.ad.sdk.jad_xk.jad_fs;
import com.jd.ad.sdk.logger.Logger;
import java.io.File;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class jad_an extends com.jd.ad.sdk.jad_sf.jad_an {
    public static jad_an jad_dq;
    public int jad_bo;
    public com.jd.ad.sdk.jad_pc.jad_an jad_cp;

    /* renamed from: com.jd.ad.sdk.jad_mz.jad_an$jad_an, reason: collision with other inner class name */
    public class RunnableC0612jad_an implements Runnable {
        public final /* synthetic */ List jad_an;
        public final /* synthetic */ List jad_bo;

        public RunnableC0612jad_an(List list, List list2) {
            this.jad_an = list;
            this.jad_bo = list2;
        }

        @Override // java.lang.Runnable
        public void run() {
            jad_an.jad_an(jad_an.this, this.jad_an);
            jad_an.jad_bo(jad_an.this, this.jad_bo);
        }
    }

    public class jad_bo implements Runnable {
        public final /* synthetic */ List jad_an;
        public final /* synthetic */ List jad_bo;

        public jad_bo(List list, List list2) {
            this.jad_an = list;
            this.jad_bo = list2;
        }

        @Override // java.lang.Runnable
        public void run() {
            jad_an.jad_an(jad_an.this, this.jad_an);
            jad_an.jad_bo(jad_an.this, this.jad_bo);
        }
    }

    public jad_an(Context context, String str, int i) {
        super(context, str, i);
        this.jad_bo = 40;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x005d, code lost:
    
        if (r5.inTransaction() != false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0077, code lost:
    
        r5 = r4.jad_an;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0075, code lost:
    
        if (r5.inTransaction() != false) goto L34;
     */
    /* JADX WARN: Finally extract failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void jad_an(com.jd.ad.sdk.jad_mz.jad_an r4, java.util.List r5) {
        /*
            monitor-enter(r4)
            if (r5 == 0) goto L90
            int r0 = r5.size()     // Catch: java.lang.Throwable -> L21
            if (r0 != 0) goto Lb
            goto L90
        Lb:
            r4.getWritableDatabase()     // Catch: java.lang.Throwable -> L4e
            boolean r0 = r4.jad_bo()     // Catch: java.lang.Throwable -> L4e
            if (r0 != 0) goto L23
            android.database.sqlite.SQLiteDatabase r5 = r4.jad_an     // Catch: java.lang.Throwable -> L21
            if (r5 == 0) goto L90
            boolean r5 = r5.inTransaction()     // Catch: java.lang.Throwable -> L21
            if (r5 == 0) goto L90
            android.database.sqlite.SQLiteDatabase r5 = r4.jad_an     // Catch: java.lang.Throwable -> L21
            goto L79
        L21:
            r5 = move-exception
            goto L8e
        L23:
            android.database.sqlite.SQLiteDatabase r0 = r4.jad_an     // Catch: java.lang.Throwable -> L4e
            r0.beginTransaction()     // Catch: java.lang.Throwable -> L4e
            java.util.Iterator r5 = r5.iterator()     // Catch: java.lang.Throwable -> L4e
        L2c:
            boolean r0 = r5.hasNext()     // Catch: java.lang.Throwable -> L4e
            if (r0 == 0) goto L50
            java.lang.Object r0 = r5.next()     // Catch: java.lang.Throwable -> L4e
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch: java.lang.Throwable -> L4e
            int r0 = r0.intValue()     // Catch: java.lang.Throwable -> L4e
            android.database.sqlite.SQLiteDatabase r1 = r4.jad_an     // Catch: java.lang.Throwable -> L4e
            java.lang.String r2 = "splashVideo"
            java.lang.String r3 = "_id=?"
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch: java.lang.Throwable -> L4e
            java.lang.String[] r0 = new java.lang.String[]{r0}     // Catch: java.lang.Throwable -> L4e
            r1.delete(r2, r3, r0)     // Catch: java.lang.Throwable -> L4e
            goto L2c
        L4e:
            r5 = move-exception
            goto L60
        L50:
            android.database.sqlite.SQLiteDatabase r5 = r4.jad_an     // Catch: java.lang.Throwable -> L4e
            r5.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L4e
            android.database.sqlite.SQLiteDatabase r5 = r4.jad_an     // Catch: java.lang.Throwable -> L21
            if (r5 == 0) goto L90
            boolean r5 = r5.inTransaction()     // Catch: java.lang.Throwable -> L21
            if (r5 == 0) goto L90
            goto L77
        L60:
            java.lang.String r0 = "Exception while clearing video:"
            java.lang.String r5 = r5.getMessage()     // Catch: java.lang.Throwable -> L7d
            java.lang.Object[] r5 = new java.lang.Object[]{r5}     // Catch: java.lang.Throwable -> L7d
            com.jd.ad.sdk.logger.Logger.w(r0, r5)     // Catch: java.lang.Throwable -> L7d
            android.database.sqlite.SQLiteDatabase r5 = r4.jad_an     // Catch: java.lang.Throwable -> L21
            if (r5 == 0) goto L90
            boolean r5 = r5.inTransaction()     // Catch: java.lang.Throwable -> L21
            if (r5 == 0) goto L90
        L77:
            android.database.sqlite.SQLiteDatabase r5 = r4.jad_an     // Catch: java.lang.Throwable -> L21
        L79:
            r5.endTransaction()     // Catch: java.lang.Throwable -> L21
            goto L90
        L7d:
            r5 = move-exception
            android.database.sqlite.SQLiteDatabase r0 = r4.jad_an     // Catch: java.lang.Throwable -> L21
            if (r0 == 0) goto L8d
            boolean r0 = r0.inTransaction()     // Catch: java.lang.Throwable -> L21
            if (r0 == 0) goto L8d
            android.database.sqlite.SQLiteDatabase r0 = r4.jad_an     // Catch: java.lang.Throwable -> L21
            r0.endTransaction()     // Catch: java.lang.Throwable -> L21
        L8d:
            throw r5     // Catch: java.lang.Throwable -> L21
        L8e:
            monitor-exit(r4)
            throw r5
        L90:
            monitor-exit(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jd.ad.sdk.jad_mz.jad_an.jad_an(com.jd.ad.sdk.jad_mz.jad_an, java.util.List):void");
    }

    public static void jad_bo(jad_an jad_anVar, List list) {
        jad_anVar.getClass();
        if (list != null) {
            try {
                if (list.size() == 0) {
                    return;
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    File file = new File((String) it.next());
                    if (!file.exists()) {
                        Logger.d("File does not exist");
                    } else if (file.delete()) {
                        Logger.d("File deleted successfully");
                    } else {
                        Logger.d("Failed to delete the file");
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
                Logger.w("Exception while delete video:", e.getMessage());
            }
        }
    }

    public void jad_cp() {
        try {
            getWritableDatabase();
            if (jad_bo()) {
                this.jad_an.execSQL(String.format("CREATE TABLE IF NOT EXISTS %s (_id INTEGER PRIMARY KEY AUTOINCREMENT,  %s TEXT, %s TEXT, %s TEXT, %s TEXT)", "splashVideo", "appIdPid", "videoUrl", "videoLocalPath", "timeStampInterval"));
            }
        } catch (Exception e) {
            StringBuilder jad_an = com.jd.ad.sdk.jad_bo.jad_bo.jad_an("video render video sql create error:");
            jad_an.append(Log.getStackTraceString(e));
            Logger.d(jad_an.toString());
            com.jd.ad.sdk.jad_wj.jad_an jad_anVar = com.jd.ad.sdk.jad_wj.jad_an.CACHE_DYNAMIC_RENDER_CREATE_TEMPLATE_DB_ERROR;
            jad_fs.jad_an("", jad_anVar.jad_an, jad_anVar.jad_an(e.getMessage()));
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            sQLiteDatabase.execSQL(String.format("CREATE TABLE IF NOT EXISTS %s (_id INTEGER PRIMARY KEY AUTOINCREMENT, %s TEXT,  %s TEXT, %s TEXT, %s TEXT)", "splashVideo", "appIdPid", "videoUrl", "videoLocalPath", "timeStampInterval"));
        } catch (Exception e) {
            StringBuilder jad_an = com.jd.ad.sdk.jad_bo.jad_bo.jad_an("video render template sql create error:");
            jad_an.append(Log.getStackTraceString(e));
            Logger.d(jad_an.toString());
            com.jd.ad.sdk.jad_wj.jad_an jad_anVar = com.jd.ad.sdk.jad_wj.jad_an.CACHE_DYNAMIC_RENDER_CREATE_TEMPLATE_DB_ERROR;
            jad_fs.jad_an("", jad_anVar.jad_an, jad_anVar.jad_an(e.getMessage()));
        }
        this.jad_an = sQLiteDatabase;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS splashVideo");
        onCreate(sQLiteDatabase);
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d8, code lost:
    
        if (r4.isClosed() == false) goto L44;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized java.util.List<com.jd.ad.sdk.jad_ly.jad_cp> jad_bo(java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jd.ad.sdk.jad_mz.jad_an.jad_bo(java.lang.String):java.util.List");
    }

    public static synchronized jad_an jad_an(Context context, String str, int i) {
        jad_an jad_anVar;
        synchronized (jad_an.class) {
            try {
                if (jad_dq == null) {
                    jad_dq = new jad_an(context, str, i);
                }
                jad_anVar = jad_dq;
            } catch (Throwable th) {
                throw th;
            }
        }
        return jad_anVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a0, code lost:
    
        if (r10.isClosed() == false) goto L45;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void jad_an(java.lang.String r10) {
        /*
            Method dump skipped, instructions count: 241
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jd.ad.sdk.jad_mz.jad_an.jad_an(java.lang.String):void");
    }

    public final ContentValues jad_an(jad_cp jad_cpVar) {
        ContentValues contentValues;
        try {
            contentValues = new ContentValues();
        } catch (Exception e) {
            e = e;
            contentValues = null;
        }
        try {
            contentValues.put("appIdPid", jad_cpVar.jad_bo);
            String ja = ANEProxy.ja(jad_cpVar.jad_cp);
            String ja2 = ANEProxy.ja(jad_cpVar.jad_dq);
            contentValues.put("videoUrl", ja);
            contentValues.put("videoLocalPath", ja2);
            contentValues.put("timeStampInterval", jad_cpVar.jad_er);
        } catch (Exception e2) {
            e = e2;
            Logger.w("Exception while add video:", e.getMessage());
            return contentValues;
        }
        return contentValues;
    }
}
