package com.yfanads.android.db.dao;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.yfanads.android.YFAdsManager;
import com.yfanads.android.core.f;
import com.yfanads.android.libs.thirdpart.gson.Gson;
import com.yfanads.android.model.EventData;
import com.yfanads.android.utils.YFUtil;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final c f12531a = new c(YFAdsManager.getInstance().getContext());

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public static final b f12532a = new b();
    }

    public final int a() {
        SQLiteDatabase readableDatabase = this.f12531a.getReadableDatabase();
        try {
            Cursor rawQuery = readableDatabase.rawQuery("select count (*) from fc_event", null);
            if (rawQuery != null) {
                try {
                    if (rawQuery.moveToFirst()) {
                        int i = rawQuery.getInt(0);
                        rawQuery.close();
                        readableDatabase.close();
                        return i;
                    }
                } finally {
                }
            }
            if (rawQuery != null) {
                rawQuery.close();
            }
            readableDatabase.close();
            return -1;
        } catch (Throwable th) {
            if (readableDatabase != null) {
                try {
                    readableDatabase.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public final ArrayList a(int i) {
        ArrayList arrayList = new ArrayList();
        String str = "select * from fc_event Limit " + i + " Offset 0";
        try {
            SQLiteDatabase readableDatabase = this.f12531a.getReadableDatabase();
            try {
                Cursor rawQuery = readableDatabase.rawQuery(str, null);
                while (rawQuery.moveToNext()) {
                    try {
                        EventData eventData = new EventData();
                        eventData.id = rawQuery.getInt(rawQuery.getColumnIndex("id"));
                        eventData.eId = rawQuery.getString(rawQuery.getColumnIndex("eID"));
                        eventData.eType = rawQuery.getInt(rawQuery.getColumnIndex("eType"));
                        String string = rawQuery.getString(rawQuery.getColumnIndex("param2"));
                        if (!TextUtils.isEmpty(string)) {
                            eventData.t = YFUtil.toLong(string, 0L);
                        } else {
                            eventData.t = rawQuery.getInt(rawQuery.getColumnIndex("t"));
                        }
                        eventData.tCost = rawQuery.getInt(rawQuery.getColumnIndex("tCost"));
                        eventData.aType = rawQuery.getInt(rawQuery.getColumnIndex("aType"));
                        eventData.adId = rawQuery.getString(rawQuery.getColumnIndex("adID"));
                        eventData.sId = rawQuery.getString(rawQuery.getColumnIndex("sID"));
                        eventData.gId = rawQuery.getString(rawQuery.getColumnIndex("gID"));
                        eventData.rId = rawQuery.getString(rawQuery.getColumnIndex("rID"));
                        eventData.abId = rawQuery.getString(rawQuery.getColumnIndex("abID"));
                        eventData.lId = rawQuery.getString(rawQuery.getColumnIndex("lID"));
                        eventData.adnId = rawQuery.getInt(rawQuery.getColumnIndex("adnID"));
                        eventData.adnAdId = rawQuery.getString(rawQuery.getColumnIndex("adnAdID"));
                        eventData.adnAppId = rawQuery.getString(rawQuery.getColumnIndex("adnAppID"));
                        eventData.isBid = rawQuery.getInt(rawQuery.getColumnIndex("isBid"));
                        eventData.ecpm = rawQuery.getInt(rawQuery.getColumnIndex("ecpm"));
                        eventData.cd = rawQuery.getString(rawQuery.getColumnIndex("param1"));
                        eventData.sdkVer = rawQuery.getString(rawQuery.getColumnIndex("param4"));
                        eventData.msg = rawQuery.getString(rawQuery.getColumnIndex("param5"));
                        String string2 = rawQuery.getString(rawQuery.getColumnIndex("param3"));
                        if (!TextUtils.isEmpty(string2)) {
                            try {
                                eventData.od = (Map) new Gson().fromJson(string2, new com.yfanads.android.db.dao.a().getType());
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                        arrayList.add(eventData);
                    } finally {
                    }
                }
                rawQuery.close();
                readableDatabase.close();
                return arrayList;
            } finally {
            }
        } catch (Exception e2) {
            f.a(e2, new StringBuilder("FCDao getAllData "));
            return arrayList;
        }
    }

    public final synchronized boolean a(EventData eventData) {
        try {
            SQLiteDatabase writableDatabase = this.f12531a.getWritableDatabase();
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put("eID", eventData.eId);
                contentValues.put("eType", Integer.valueOf(eventData.eType));
                contentValues.put("param2", eventData.t + "");
                contentValues.put("tCost", Integer.valueOf(eventData.tCost));
                contentValues.put("aType", Integer.valueOf(eventData.aType));
                contentValues.put("adID", eventData.adId);
                contentValues.put("lID", eventData.lId);
                contentValues.put("sID", eventData.sId);
                contentValues.put("abID", eventData.abId);
                contentValues.put("gID", eventData.gId);
                contentValues.put("rID", eventData.rId);
                contentValues.put("adnID", Integer.valueOf(eventData.adnId));
                contentValues.put("adnAdID", eventData.adnAdId);
                contentValues.put("adnAppID", eventData.adnAppId);
                contentValues.put("isBid", Integer.valueOf(eventData.isBid));
                contentValues.put("ecpm", Long.valueOf(eventData.ecpm));
                contentValues.put("param1", eventData.cd);
                contentValues.put("param4", eventData.sdkVer);
                contentValues.put("param3", eventData.extData);
                contentValues.put("param5", eventData.msg);
                writableDatabase.insert("fc_event", null, contentValues);
                writableDatabase.close();
            } catch (Throwable th) {
                if (writableDatabase != null) {
                    try {
                        writableDatabase.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (Exception e) {
            f.a(e, new StringBuilder("FCDao insertData "));
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00ae, code lost:
    
        if (r3 != null) goto L40;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b7 A[Catch: all -> 0x000f, TRY_ENTER, TryCatch #4 {, blocks: (B:3:0x0001, B:5:0x0008, B:9:0x0012, B:10:0x001a, B:12:0x0020, B:14:0x0031, B:24:0x007a, B:29:0x0088, B:30:0x00b0, B:41:0x00b7, B:43:0x00bc, B:44:0x00bf, B:36:0x00ab), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00bc A[Catch: all -> 0x000f, TryCatch #4 {, blocks: (B:3:0x0001, B:5:0x0008, B:9:0x0012, B:10:0x001a, B:12:0x0020, B:14:0x0031, B:24:0x007a, B:29:0x0088, B:30:0x00b0, B:41:0x00b7, B:43:0x00bc, B:44:0x00bf, B:36:0x00ab), top: B:2:0x0001 }] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v5, types: [android.database.sqlite.SQLiteClosable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized int a(java.util.List<com.yfanads.android.model.EventData> r7) {
        /*
            r6 = this;
            monitor-enter(r6)
            boolean r0 = com.yfanads.android.utils.YFListUtils.isEmpty(r7)     // Catch: java.lang.Throwable -> Lf
            r1 = -1
            if (r0 == 0) goto L12
            java.lang.String r7 = "FCDao delete data from database, but data empty."
            com.yfanads.android.utils.YFLog.debug(r7)     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r6)
            return r1
        Lf:
            r7 = move-exception
            goto Lc0
        L12:
            int r0 = r7.size()     // Catch: java.lang.Throwable -> Lf
            java.lang.String[] r0 = new java.lang.String[r0]     // Catch: java.lang.Throwable -> Lf
            r2 = 0
            r3 = r2
        L1a:
            int r4 = r7.size()     // Catch: java.lang.Throwable -> Lf
            if (r3 >= r4) goto L31
            java.lang.Object r4 = r7.get(r3)     // Catch: java.lang.Throwable -> Lf
            com.yfanads.android.model.EventData r4 = (com.yfanads.android.model.EventData) r4     // Catch: java.lang.Throwable -> Lf
            int r4 = r4.id     // Catch: java.lang.Throwable -> Lf
            java.lang.String r4 = java.lang.String.valueOf(r4)     // Catch: java.lang.Throwable -> Lf
            r0[r3] = r4     // Catch: java.lang.Throwable -> Lf
            int r3 = r3 + 1
            goto L1a
        L31:
            java.lang.String r7 = ", "
            java.lang.String r7 = android.text.TextUtils.join(r7, r0)     // Catch: java.lang.Throwable -> Lf
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lf
            java.lang.String r3 = "FCDao eventIds  deleteIds "
            r0.<init>(r3)     // Catch: java.lang.Throwable -> Lf
            r0.append(r7)     // Catch: java.lang.Throwable -> Lf
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> Lf
            com.yfanads.android.utils.YFLog.debug(r0)     // Catch: java.lang.Throwable -> Lf
            r0 = 0
            com.yfanads.android.db.dao.c r3 = r6.f12531a     // Catch: java.lang.Throwable -> L8c java.lang.Exception -> L8f
            android.database.sqlite.SQLiteDatabase r3 = r3.getWritableDatabase()     // Catch: java.lang.Throwable -> L8c java.lang.Exception -> L8f
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L82 java.lang.Exception -> L84
            r4.<init>()     // Catch: java.lang.Throwable -> L82 java.lang.Exception -> L84
            java.lang.String r5 = "delete from fc_event where id in ("
            r4.append(r5)     // Catch: java.lang.Throwable -> L82 java.lang.Exception -> L84
            r4.append(r7)     // Catch: java.lang.Throwable -> L82 java.lang.Exception -> L84
            java.lang.String r7 = ")"
            r4.append(r7)     // Catch: java.lang.Throwable -> L82 java.lang.Exception -> L84
            java.lang.String r7 = r4.toString()     // Catch: java.lang.Throwable -> L82 java.lang.Exception -> L84
            r3.execSQL(r7)     // Catch: java.lang.Throwable -> L82 java.lang.Exception -> L84
            java.lang.String r7 = "select count (*) from fc_event"
            android.database.Cursor r0 = r3.rawQuery(r7, r0)     // Catch: java.lang.Throwable -> L82 java.lang.Exception -> L84
            if (r0 == 0) goto L86
            boolean r7 = r0.moveToFirst()     // Catch: java.lang.Throwable -> L82 java.lang.Exception -> L84
            if (r7 == 0) goto L86
            int r7 = r0.getInt(r2)     // Catch: java.lang.Throwable -> L82 java.lang.Exception -> L84
            r0.close()     // Catch: java.lang.Throwable -> Lf
            r3.close()     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r6)
            return r7
        L82:
            r7 = move-exception
            goto Lb5
        L84:
            r7 = move-exception
            goto L91
        L86:
            if (r0 == 0) goto Lb0
            r0.close()     // Catch: java.lang.Throwable -> Lf
            goto Lb0
        L8c:
            r7 = move-exception
            r3 = r0
            goto Lb5
        L8f:
            r7 = move-exception
            r3 = r0
        L91:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L82
            r2.<init>()     // Catch: java.lang.Throwable -> L82
            java.lang.String r4 = "FCDaodeleteAndQueryData "
            r2.append(r4)     // Catch: java.lang.Throwable -> L82
            java.lang.String r7 = r7.getMessage()     // Catch: java.lang.Throwable -> L82
            r2.append(r7)     // Catch: java.lang.Throwable -> L82
            java.lang.String r7 = r2.toString()     // Catch: java.lang.Throwable -> L82
            com.yfanads.android.utils.YFLog.error(r7)     // Catch: java.lang.Throwable -> L82
            if (r0 == 0) goto Lae
            r0.close()     // Catch: java.lang.Throwable -> Lf
        Lae:
            if (r3 == 0) goto Lb3
        Lb0:
            r3.close()     // Catch: java.lang.Throwable -> Lf
        Lb3:
            monitor-exit(r6)
            return r1
        Lb5:
            if (r0 == 0) goto Lba
            r0.close()     // Catch: java.lang.Throwable -> Lf
        Lba:
            if (r3 == 0) goto Lbf
            r3.close()     // Catch: java.lang.Throwable -> Lf
        Lbf:
            throw r7     // Catch: java.lang.Throwable -> Lf
        Lc0:
            monitor-exit(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yfanads.android.db.dao.b.a(java.util.List):int");
    }
}
