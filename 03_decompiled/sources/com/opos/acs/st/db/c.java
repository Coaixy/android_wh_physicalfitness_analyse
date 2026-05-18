package com.opos.acs.st.db;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.opos.acs.st.STManager;
import com.opos.acs.st.utils.ErrorContants;
import com.opos.acs.st.utils.e;
import com.opos.acs.st.utils.f;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private static ReentrantReadWriteLock f7184a = new ReentrantReadWriteLock();

    public static int a(Context context) {
        Cursor cursor = null;
        try {
            try {
                SQLiteDatabase a2 = a.a(context);
                f7184a.readLock().lock();
                cursor = a2.rawQuery("select count(*) from t_biz_entity", null);
                cursor.moveToFirst();
                int i = cursor.getInt(0);
                f7184a.readLock().unlock();
                if (!cursor.isClosed()) {
                    cursor.close();
                }
                return i;
            } catch (Exception e) {
                f.c("StBizUtils", "queryCount", e);
                f7184a.readLock().unlock();
                if (cursor != null && !cursor.isClosed()) {
                    cursor.close();
                }
                return 0;
            }
        } catch (Throwable th) {
            f7184a.readLock().unlock();
            if (cursor != null && !cursor.isClosed()) {
                cursor.close();
            }
            throw th;
        }
    }

    public static void b(Context context, com.opos.acs.st.entity.b bVar) {
        if (context == null || bVar == null) {
            return;
        }
        try {
            try {
                bVar.d = System.currentTimeMillis();
                String[] strArr = {String.valueOf(bVar.f7185a)};
                ContentValues d = d(context, bVar);
                SQLiteDatabase a2 = a.a(context);
                f7184a.writeLock().lock();
                a2.update("t_biz_entity", d, "ID = ? ", strArr);
            } catch (Exception e) {
                f.c("StBizUtils", "update StBizEntity failed", e);
            }
        } finally {
            f7184a.writeLock().unlock();
        }
    }

    public static void c(Context context, com.opos.acs.st.entity.b bVar) {
        try {
            if (context == null) {
                return;
            }
            try {
                SQLiteDatabase a2 = a.a(context);
                String[] strArr = {String.valueOf(bVar.f7185a)};
                f7184a.writeLock().lock();
                a2.delete("t_biz_entity", "ID = ? ", strArr);
                f.a("StBizUtils", "delete business data from db!");
            } catch (Exception e) {
                f.c("StBizUtils", "delete business failed", e);
            }
        } finally {
            f7184a.writeLock().unlock();
        }
    }

    public static ContentValues d(Context context, com.opos.acs.st.entity.b bVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("BIZ_DATA", e.a(context, bVar.b, ErrorContants.LOCAL_BIZ_EN_ERROR));
        contentValues.put("EVENT_TIME", Long.valueOf(bVar.c));
        contentValues.put("UPDATE_TIME", Long.valueOf(bVar.d));
        return contentValues;
    }

    private static com.opos.acs.st.entity.b a(Context context, Cursor cursor) {
        com.opos.acs.st.entity.b bVar = new com.opos.acs.st.entity.b();
        bVar.f7185a = cursor.getInt(cursor.getColumnIndex(STManager.REGION_OF_ID));
        bVar.b = e.b(context, cursor.getString(cursor.getColumnIndex("BIZ_DATA")), ErrorContants.LOCAL_BIZ_DE_ERROR);
        bVar.c = cursor.getLong(cursor.getColumnIndex("EVENT_TIME"));
        bVar.d = cursor.getLong(cursor.getColumnIndex("UPDATE_TIME"));
        return bVar;
    }

    public static List<com.opos.acs.st.entity.b> a(Context context, long j, int i) {
        ArrayList arrayList;
        Cursor cursor = null;
        r0 = null;
        r0 = null;
        ArrayList arrayList2 = null;
        cursor = null;
        if (context == null) {
            return null;
        }
        try {
            try {
                SQLiteDatabase a2 = a.a(context);
                f7184a.readLock().lock();
                Cursor query = a2.query("t_biz_entity", null, "EVENT_TIME>?", new String[]{String.valueOf(j)}, null, null, "UPDATE_TIME", String.valueOf(i));
                if (query != null) {
                    try {
                        try {
                            if (query.getCount() > 0 && query.moveToFirst()) {
                                arrayList = new ArrayList();
                                do {
                                    try {
                                        arrayList.add(a(context, query));
                                    } catch (Exception e) {
                                        e = e;
                                        cursor = query;
                                        f.c("StBizUtils", "query all StBizEntity", e);
                                        f7184a.readLock().unlock();
                                        if (cursor != null && !cursor.isClosed()) {
                                            cursor.close();
                                        }
                                        return arrayList;
                                    }
                                } while (query.moveToNext());
                                arrayList2 = arrayList;
                            }
                        } catch (Throwable th) {
                            th = th;
                            cursor = query;
                            f7184a.readLock().unlock();
                            if (cursor != null && !cursor.isClosed()) {
                                cursor.close();
                            }
                            throw th;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        arrayList = null;
                    }
                }
                f7184a.readLock().unlock();
                if (query == null || query.isClosed()) {
                    return arrayList2;
                }
                query.close();
                return arrayList2;
            } catch (Exception e3) {
                e = e3;
                arrayList = null;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static void a(Context context, long j) {
        if (context != null || j > 0) {
            try {
                try {
                    f7184a.writeLock().lock();
                    a.a(context).delete("t_biz_entity", "EVENT_TIME < " + j, null);
                    f.a("StBizUtils", "delete expired data from db!");
                } catch (Exception e) {
                    f.c("StBizUtils", "delete expired failed", e);
                }
            } finally {
                f7184a.writeLock().unlock();
            }
        }
    }

    public static void a(Context context, com.opos.acs.st.entity.b bVar) {
        if (context == null) {
            return;
        }
        try {
            try {
                ContentValues d = d(context, bVar);
                SQLiteDatabase a2 = a.a(context);
                f7184a.writeLock().lock();
                a2.insert("t_biz_entity", null, d);
                f.a("StBizUtils", "saved business data to db!");
            } catch (Exception e) {
                f.c("StBizUtils", "insert StBizEntity failed", e);
            }
        } finally {
            f7184a.writeLock().unlock();
        }
    }
}
