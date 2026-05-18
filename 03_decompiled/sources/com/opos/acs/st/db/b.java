package com.opos.acs.st.db;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.opos.acs.st.STManager;
import com.opos.acs.st.entity.d;
import com.opos.acs.st.utils.ErrorContants;
import com.opos.acs.st.utils.e;
import com.opos.acs.st.utils.f;
import com.opos.acs.st.utils.k;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private static final ReentrantReadWriteLock f7183a = new ReentrantReadWriteLock();
    private static final ReentrantReadWriteLock b = new ReentrantReadWriteLock();

    public static int a(Context context, String str, long j) {
        ReentrantReadWriteLock.WriteLock writeLock;
        int i = -1;
        if (context == null && j <= 0 && k.a(str)) {
            return -1;
        }
        String str2 = "EVENT_ID in (" + str + ") AND EVENT_TIME < " + j;
        try {
            SQLiteDatabase a2 = a.a(context);
            try {
                ReentrantReadWriteLock reentrantReadWriteLock = f7183a;
                reentrantReadWriteLock.writeLock().lock();
                i = a2.delete("t_acs_st_db_cache", str2, null);
                writeLock = reentrantReadWriteLock.writeLock();
            } catch (Exception unused) {
                writeLock = f7183a.writeLock();
            } catch (Throwable th) {
                f7183a.writeLock().unlock();
                throw th;
            }
            writeLock.unlock();
        } catch (Exception e) {
            f.c("STDBUtils", "DeleteStatItemEntityByEventTime", e);
        }
        return i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003b, code lost:
    
        if (r4 != null) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003d, code lost:
    
        a(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0057, code lost:
    
        if (r4 == null) goto L35;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005c  */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.opos.acs.st.entity.c b(android.content.Context r4, java.lang.String r5) {
        /*
            r0 = 0
            if (r4 == 0) goto L60
            if (r5 == 0) goto L60
            java.lang.String r1 = "select * from t_stat_batch_entity where BATCH_ID = ? "
            java.lang.String[] r5 = new java.lang.String[]{r5}
            android.database.sqlite.SQLiteDatabase r4 = com.opos.acs.st.db.a.a(r4)     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L4e
            java.util.concurrent.locks.ReentrantReadWriteLock r2 = com.opos.acs.st.db.b.b     // Catch: java.lang.Throwable -> L41
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r3 = r2.readLock()     // Catch: java.lang.Throwable -> L41
            r3.lock()     // Catch: java.lang.Throwable -> L41
            android.database.Cursor r4 = r4.rawQuery(r1, r5)     // Catch: java.lang.Throwable -> L41
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r5 = r2.readLock()     // Catch: java.lang.Throwable -> L36 java.lang.Exception -> L39
            r5.unlock()     // Catch: java.lang.Throwable -> L36 java.lang.Exception -> L39
            if (r4 == 0) goto L3b
            int r5 = r4.getCount()     // Catch: java.lang.Throwable -> L36 java.lang.Exception -> L39
            if (r5 <= 0) goto L3b
            boolean r5 = r4.moveToFirst()     // Catch: java.lang.Throwable -> L36 java.lang.Exception -> L39
            if (r5 == 0) goto L3b
            com.opos.acs.st.entity.c r0 = b(r4)     // Catch: java.lang.Throwable -> L36 java.lang.Exception -> L39
            goto L3b
        L36:
            r5 = move-exception
            r0 = r4
            goto L5a
        L39:
            r5 = move-exception
            goto L50
        L3b:
            if (r4 == 0) goto L60
        L3d:
            a(r4)
            goto L60
        L41:
            r4 = move-exception
            java.util.concurrent.locks.ReentrantReadWriteLock r5 = com.opos.acs.st.db.b.b     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L4e
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r5 = r5.readLock()     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L4e
            r5.unlock()     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L4e
            throw r4     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L4e
        L4c:
            r5 = move-exception
            goto L5a
        L4e:
            r5 = move-exception
            r4 = r0
        L50:
            java.lang.String r1 = "STDBUtils"
            java.lang.String r2 = "queryStatBatchEntity"
            com.opos.acs.st.utils.f.c(r1, r2, r5)     // Catch: java.lang.Throwable -> L36
            if (r4 == 0) goto L60
            goto L3d
        L5a:
            if (r0 == 0) goto L5f
            a(r0)
        L5f:
            throw r5
        L60:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.acs.st.db.b.b(android.content.Context, java.lang.String):com.opos.acs.st.entity.c");
    }

    private static ContentValues c(Context context, d dVar) {
        if (dVar.j == 1) {
            JSONObject jSONObject = dVar.k;
            if (jSONObject != null) {
                dVar.e = jSONObject.toString();
            }
            JSONObject jSONObject2 = dVar.l;
            if (jSONObject2 != null) {
                dVar.f = jSONObject2.toString();
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("EVENT_ID", dVar.b);
        contentValues.put("ACS_ID", dVar.c);
        contentValues.put("URL", dVar.d);
        contentValues.put("BATCH_ID", dVar.h);
        contentValues.put("EVENT_TIME", Long.valueOf(dVar.i));
        contentValues.put("HEAD_JSON_STRING", e.a(context, dVar.e, ErrorContants.LOCAL_EN_ERROR));
        contentValues.put("BODY_JSON_STRING", e.a(context, dVar.f, ErrorContants.LOCAL_EN_ERROR));
        contentValues.put("EVENT_JSON_STRING", e.a(context, dVar.g, ErrorContants.LOCAL_EN_ERROR));
        contentValues.put("UPLOAD_TYPE", Integer.valueOf(dVar.j));
        return contentValues;
    }

    private static ContentValues a(com.opos.acs.st.entity.c cVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("BATCH_ID", cVar.b);
        contentValues.put("ACS_POS_IDS", cVar.c);
        contentValues.put("EFFECTIVE_TAG", Integer.valueOf(cVar.d));
        return contentValues;
    }

    private static com.opos.acs.st.entity.c b(Cursor cursor) {
        com.opos.acs.st.entity.c cVar = new com.opos.acs.st.entity.c();
        cVar.f7186a = cursor.getInt(cursor.getColumnIndex(STManager.REGION_OF_ID));
        cVar.b = cursor.getString(cursor.getColumnIndex("BATCH_ID"));
        cVar.c = cursor.getString(cursor.getColumnIndex("ACS_POS_IDS"));
        cVar.d = cursor.getInt(cursor.getColumnIndex("EFFECTIVE_TAG"));
        return cVar;
    }

    private static d a(Context context, Cursor cursor) {
        d dVar = new d();
        dVar.f7187a = cursor.getInt(cursor.getColumnIndex(STManager.REGION_OF_ID));
        dVar.b = cursor.getString(cursor.getColumnIndex("EVENT_ID"));
        dVar.c = cursor.getString(cursor.getColumnIndex("ACS_ID"));
        dVar.d = cursor.getString(cursor.getColumnIndex("URL"));
        dVar.h = cursor.getString(cursor.getColumnIndex("BATCH_ID"));
        dVar.i = cursor.getLong(cursor.getColumnIndex("EVENT_TIME"));
        dVar.e = e.b(context, cursor.getString(cursor.getColumnIndex("HEAD_JSON_STRING")), ErrorContants.LOCAL_DE_ERROR);
        dVar.f = e.b(context, cursor.getString(cursor.getColumnIndex("BODY_JSON_STRING")), ErrorContants.LOCAL_DE_ERROR);
        dVar.g = e.b(context, cursor.getString(cursor.getColumnIndex("EVENT_JSON_STRING")), ErrorContants.LOCAL_DE_ERROR);
        int i = cursor.getInt(cursor.getColumnIndex("UPLOAD_TYPE"));
        dVar.j = i;
        if (i == 1) {
            try {
                dVar.k = new JSONObject(dVar.e);
                dVar.l = new JSONObject(dVar.f);
            } catch (JSONException unused) {
                f.c("STDBUtils", "getStatItemEntityFromCursor error!");
            }
        }
        return dVar;
    }

    public static boolean b(Context context, com.opos.acs.st.entity.c cVar) {
        boolean z = false;
        if (context != null && cVar != null) {
            String[] strArr = {String.valueOf(cVar.f7186a)};
            ContentValues a2 = a(cVar);
            try {
                SQLiteDatabase a3 = a.a(context);
                try {
                    ReentrantReadWriteLock reentrantReadWriteLock = b;
                    reentrantReadWriteLock.writeLock().lock();
                    a3.update("t_stat_batch_entity", a2, "ID = ? ", strArr);
                    z = true;
                    reentrantReadWriteLock.writeLock().unlock();
                } catch (Throwable th) {
                    b.writeLock().unlock();
                    throw th;
                }
            } catch (Exception e) {
                f.c("STDBUtils", "updateStatBatchEntity", e);
            }
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x003f, code lost:
    
        if (r4 != null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0041, code lost:
    
        a(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005b, code lost:
    
        if (r4 == null) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.opos.acs.st.entity.d a(android.content.Context r3, java.lang.String r4, java.lang.String r5, java.lang.String r6) {
        /*
            r0 = 0
            if (r3 == 0) goto L64
            if (r4 == 0) goto L64
            if (r5 == 0) goto L64
            if (r6 == 0) goto L64
            java.lang.String r1 = "select * from t_acs_st_db_cache where EVENT_ID = ? and URL = ? and ACS_ID = ? "
            java.lang.String[] r4 = new java.lang.String[]{r4, r6, r5}
            android.database.sqlite.SQLiteDatabase r5 = com.opos.acs.st.db.a.a(r3)     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L52
            java.util.concurrent.locks.ReentrantReadWriteLock r6 = com.opos.acs.st.db.b.f7183a     // Catch: java.lang.Throwable -> L45
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r2 = r6.readLock()     // Catch: java.lang.Throwable -> L45
            r2.lock()     // Catch: java.lang.Throwable -> L45
            android.database.Cursor r4 = r5.rawQuery(r1, r4)     // Catch: java.lang.Throwable -> L45
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r5 = r6.readLock()     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3d
            r5.unlock()     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3d
            if (r4 == 0) goto L3f
            int r5 = r4.getCount()     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3d
            if (r5 <= 0) goto L3f
            boolean r5 = r4.moveToFirst()     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3d
            if (r5 == 0) goto L3f
            com.opos.acs.st.entity.d r0 = a(r3, r4)     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3d
            goto L3f
        L3a:
            r3 = move-exception
            r0 = r4
            goto L5e
        L3d:
            r3 = move-exception
            goto L54
        L3f:
            if (r4 == 0) goto L64
        L41:
            a(r4)
            goto L64
        L45:
            r3 = move-exception
            java.util.concurrent.locks.ReentrantReadWriteLock r4 = com.opos.acs.st.db.b.f7183a     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L52
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r4 = r4.readLock()     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L52
            r4.unlock()     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L52
            throw r3     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L52
        L50:
            r3 = move-exception
            goto L5e
        L52:
            r3 = move-exception
            r4 = r0
        L54:
            java.lang.String r5 = "STDBUtils"
            java.lang.String r6 = "queryStatItemEntity"
            com.opos.acs.st.utils.f.c(r5, r6, r3)     // Catch: java.lang.Throwable -> L3a
            if (r4 == 0) goto L64
            goto L41
        L5e:
            if (r0 == 0) goto L63
            a(r0)
        L63:
            throw r3
        L64:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.acs.st.db.b.a(android.content.Context, java.lang.String, java.lang.String, java.lang.String):com.opos.acs.st.entity.d");
    }

    public static boolean b(Context context, d dVar) {
        boolean z = false;
        if (context != null && dVar != null) {
            String[] strArr = {String.valueOf(dVar.f7187a)};
            ContentValues c = c(context, dVar);
            try {
                SQLiteDatabase a2 = a.a(context);
                try {
                    ReentrantReadWriteLock reentrantReadWriteLock = f7183a;
                    reentrantReadWriteLock.writeLock().lock();
                    a2.update("t_acs_st_db_cache", c, "ID = ? ", strArr);
                    z = true;
                    reentrantReadWriteLock.writeLock().unlock();
                } catch (Throwable th) {
                    f7183a.writeLock().unlock();
                    throw th;
                }
            } catch (Exception e) {
                f.c("STDBUtils", "updateStatItemEntity", e);
            }
        }
        return z;
    }

    public static Integer a(Context context, String str) {
        String str2 = "select count(*) from t_acs_st_db_cache where EVENT_ID = '" + str + "'";
        Cursor cursor = null;
        try {
            try {
                SQLiteDatabase a2 = a.a(context);
                ReentrantReadWriteLock reentrantReadWriteLock = f7183a;
                reentrantReadWriteLock.writeLock().lock();
                cursor = a2.rawQuery(str2, null);
                cursor.moveToFirst();
                Integer valueOf = Integer.valueOf(cursor.getInt(0));
                reentrantReadWriteLock.writeLock().unlock();
                a(cursor);
                return valueOf;
            } catch (Exception e) {
                f.c("STDBUtils", "queryAllStatItemEntityCount", e);
                f7183a.writeLock().unlock();
                a(cursor);
                return 0;
            }
        } catch (Throwable th) {
            f7183a.writeLock().unlock();
            a(cursor);
            throw th;
        }
    }

    private static String a(List<String> list) {
        StringBuilder sb = new StringBuilder();
        if (list != null) {
            sb.append("(");
            for (int i = 0; i < list.size(); i++) {
                sb.append(list.get(i));
                if (i != list.size() - 1) {
                    sb.append(",");
                }
            }
            sb.append(")");
        }
        return sb.toString();
    }

    private static String a(Integer[] numArr) {
        StringBuilder sb = new StringBuilder();
        if (numArr != null) {
            sb.append("(");
            for (int i = 0; i < numArr.length; i++) {
                sb.append(numArr[i]);
                if (i != numArr.length - 1) {
                    sb.append(",");
                }
            }
            sb.append(")");
        }
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0078  */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v5, types: [android.database.Cursor] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List<java.lang.String> a(android.content.Context r5) {
        /*
            r0 = 0
            if (r5 == 0) goto L7c
            java.lang.String r1 = "select distinct URL from t_acs_st_db_cache"
            android.database.sqlite.SQLiteDatabase r5 = com.opos.acs.st.db.a.a(r5)     // Catch: java.lang.Throwable -> L5f java.lang.Exception -> L64
            java.util.concurrent.locks.ReentrantReadWriteLock r2 = com.opos.acs.st.db.b.f7183a     // Catch: java.lang.Throwable -> L54
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r3 = r2.readLock()     // Catch: java.lang.Throwable -> L54
            r3.lock()     // Catch: java.lang.Throwable -> L54
            android.database.Cursor r5 = r5.rawQuery(r1, r0)     // Catch: java.lang.Throwable -> L54
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r1 = r2.readLock()     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L49
            r1.unlock()     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L49
            if (r5 == 0) goto L4e
            int r1 = r5.getCount()     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L49
            if (r1 <= 0) goto L4e
            boolean r1 = r5.moveToFirst()     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L49
            if (r1 == 0) goto L4e
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L49
            r1.<init>()     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L49
        L30:
            java.lang.String r0 = "URL"
            int r0 = r5.getColumnIndex(r0)     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L47
            java.lang.String r0 = r5.getString(r0)     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L47
            r1.add(r0)     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L47
            boolean r0 = r5.moveToNext()     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L47
            if (r0 != 0) goto L30
            r0 = r1
            goto L4e
        L45:
            r0 = move-exception
            goto L76
        L47:
            r0 = move-exception
            goto L68
        L49:
            r1 = move-exception
            r4 = r1
            r1 = r0
            r0 = r4
            goto L68
        L4e:
            if (r5 == 0) goto L7c
            a(r5)
            goto L7c
        L54:
            r5 = move-exception
            java.util.concurrent.locks.ReentrantReadWriteLock r1 = com.opos.acs.st.db.b.f7183a     // Catch: java.lang.Throwable -> L5f java.lang.Exception -> L64
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r1 = r1.readLock()     // Catch: java.lang.Throwable -> L5f java.lang.Exception -> L64
            r1.unlock()     // Catch: java.lang.Throwable -> L5f java.lang.Exception -> L64
            throw r5     // Catch: java.lang.Throwable -> L5f java.lang.Exception -> L64
        L5f:
            r5 = move-exception
            r4 = r0
            r0 = r5
            r5 = r4
            goto L76
        L64:
            r5 = move-exception
            r1 = r0
            r0 = r5
            r5 = r1
        L68:
            java.lang.String r2 = "STDBUtils"
            java.lang.String r3 = "queryAllStatItemEntity"
            com.opos.acs.st.utils.f.c(r2, r3, r0)     // Catch: java.lang.Throwable -> L45
            if (r5 == 0) goto L74
            a(r5)
        L74:
            r0 = r1
            goto L7c
        L76:
            if (r5 == 0) goto L7b
            a(r5)
        L7b:
            throw r0
        L7c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.acs.st.db.b.a(android.content.Context):java.util.List");
    }

    public static List<d> a(Context context, String str, String str2) {
        ArrayList arrayList;
        SQLiteDatabase a2;
        Cursor cursor = null;
        r0 = null;
        r0 = null;
        ArrayList arrayList2 = null;
        Cursor cursor2 = null;
        if (context == null || str == null || str2 == null) {
            return null;
        }
        String[] strArr = {str, str2};
        try {
            try {
                a2 = a.a(context);
            } catch (Throwable th) {
                th = th;
            }
            try {
                ReentrantReadWriteLock reentrantReadWriteLock = f7183a;
                reentrantReadWriteLock.readLock().lock();
                Cursor rawQuery = a2.rawQuery("select * from t_acs_st_db_cache where EVENT_ID = ? AND URL = ? ", strArr);
                try {
                    try {
                        reentrantReadWriteLock.readLock().unlock();
                        if (rawQuery != null && rawQuery.getCount() > 0 && rawQuery.moveToFirst()) {
                            arrayList = new ArrayList();
                            do {
                                try {
                                    arrayList.add(a(context, rawQuery));
                                } catch (Exception e) {
                                    e = e;
                                    cursor = rawQuery;
                                    f.c("STDBUtils", "queryAllStatItemEntity", e);
                                    if (cursor != null) {
                                        a(cursor);
                                    }
                                    return arrayList;
                                }
                            } while (rawQuery.moveToNext());
                            arrayList2 = arrayList;
                        }
                        if (rawQuery == null) {
                            return arrayList2;
                        }
                        a(rawQuery);
                        return arrayList2;
                    } catch (Exception e2) {
                        e = e2;
                        arrayList = null;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursor2 = rawQuery;
                    if (cursor2 != null) {
                        a(cursor2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                f7183a.readLock().unlock();
                throw th3;
            }
        } catch (Exception e3) {
            e = e3;
            arrayList = null;
        }
    }

    private static void a(Cursor cursor) {
        if (cursor == null || cursor.isClosed()) {
            return;
        }
        cursor.close();
    }

    public static boolean a(Context context, com.opos.acs.st.entity.c cVar) {
        if (context != null && cVar != null) {
            ContentValues a2 = a(cVar);
            try {
                SQLiteDatabase a3 = a.a(context);
                try {
                    ReentrantReadWriteLock reentrantReadWriteLock = b;
                    reentrantReadWriteLock.writeLock().lock();
                    r0 = -1 != a3.insert("t_stat_batch_entity", null, a2);
                    reentrantReadWriteLock.writeLock().unlock();
                } catch (Throwable th) {
                    b.writeLock().unlock();
                    throw th;
                }
            } catch (Exception e) {
                f.c("STDBUtils", "insertStatBatchEntity", e);
            }
        }
        return r0;
    }

    public static boolean a(Context context, d dVar) {
        if (context != null && dVar != null) {
            ContentValues c = c(context, dVar);
            try {
                SQLiteDatabase a2 = a.a(context);
                try {
                    ReentrantReadWriteLock reentrantReadWriteLock = f7183a;
                    reentrantReadWriteLock.writeLock().lock();
                    r0 = -1 != a2.insert("t_acs_st_db_cache", null, c);
                    reentrantReadWriteLock.writeLock().unlock();
                } catch (Throwable th) {
                    f7183a.writeLock().unlock();
                    throw th;
                }
            } catch (Exception e) {
                f.c("STDBUtils", "insertStatItemEntity", e);
            }
        }
        return r0;
    }

    public static boolean a(Context context, List<String> list) {
        String str;
        ReentrantReadWriteLock.WriteLock writeLock;
        boolean z = false;
        if (context != null) {
            if (list == null || list.size() == 0) {
                str = "delete from t_stat_batch_entity";
            } else {
                str = "delete from t_stat_batch_entity where BATCH_ID in " + a(list);
            }
            try {
                SQLiteDatabase a2 = a.a(context);
                try {
                    try {
                        ReentrantReadWriteLock reentrantReadWriteLock = b;
                        reentrantReadWriteLock.writeLock().lock();
                        a2.execSQL(str);
                        z = true;
                        writeLock = reentrantReadWriteLock.writeLock();
                    } catch (Exception unused) {
                        writeLock = b.writeLock();
                    }
                    writeLock.unlock();
                } catch (Throwable th) {
                    b.writeLock().unlock();
                    throw th;
                }
            } catch (Exception e) {
                f.c("STDBUtils", "deleteStatBatchEntitysByBatchIds", e);
            }
        }
        return z;
    }

    public static boolean a(Context context, Integer[] numArr) {
        String str;
        ReentrantReadWriteLock.WriteLock writeLock;
        boolean z = false;
        if (context != null) {
            if (numArr == null || numArr.length == 0) {
                str = "delete from t_acs_st_db_cache";
            } else {
                str = "delete from t_acs_st_db_cache where ID in " + a(numArr);
            }
            try {
                SQLiteDatabase a2 = a.a(context);
                try {
                    try {
                        ReentrantReadWriteLock reentrantReadWriteLock = f7183a;
                        reentrantReadWriteLock.writeLock().lock();
                        a2.execSQL(str);
                        z = true;
                        writeLock = reentrantReadWriteLock.writeLock();
                    } catch (Exception unused) {
                        writeLock = f7183a.writeLock();
                    }
                    writeLock.unlock();
                } catch (Throwable th) {
                    f7183a.writeLock().unlock();
                    throw th;
                }
            } catch (Exception e) {
                f.c("STDBUtils", "deleteStatItemEntityByIds", e);
            }
        }
        return z;
    }
}
