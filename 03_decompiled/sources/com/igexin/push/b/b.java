package com.igexin.push.b;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.igexin.push.core.e;
import com.igexin.push.core.e.f;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class b extends SQLiteOpenHelper {

    /* renamed from: a, reason: collision with root package name */
    private static final String f6019a = "DownDBHelper";
    private static final String b = "pushsdk.db";
    private static final int c = 7;
    private static final String d = "create table if not exists config (id integer primary key,value text)";
    private static final String e = "create table if not exists runtime (id integer primary key,value text)";
    private static final String f = "create table if not exists ral (id integer primary key,data text,type integer,time integer,send_times integer)";
    private static final String g = "create table if not exists message (id integer primary key autoincrement,messageid text,taskid text,appid text,info text,msgextra blob,key text,status integer,createtime integer,expect_redisplay_time integer, redisplay_freq integer,redisplay_duration integer ,redisplay_num integer,notify_status integer ) ";
    private static final String h = "create table if not exists bidata (id integer primary key,data text,type integer,time integer)";
    private static final String i = "drop table if exists config";
    private static final String j = "drop table if exists runtime";
    private static final String k = "drop table if exists ral";
    private static final String l = "drop table if exists ca";
    private static final String m = "drop table if exists bi";
    private static final String n = "drop table if exists message";
    private static final String o = "drop table if exists st";
    private static final String p = "drop table if exists bidata";
    private SQLiteDatabase q;

    public b(Context context) {
        super(context, "pushsdk.db", (SQLiteDatabase.CursorFactory) null, 7);
        this.q = null;
    }

    private static String b(String str, String str2) {
        return "delete from " + str + " where " + str2;
    }

    public final int a(String str, String str2) {
        int i2;
        SQLiteDatabase writableDatabase = getWritableDatabase();
        this.q = writableDatabase;
        writableDatabase.beginTransaction();
        int i3 = 0;
        try {
            try {
                i2 = this.q.delete(str, str2, null);
            } finally {
                b(this.q);
            }
        } catch (Exception e2) {
            e = e2;
        }
        try {
            com.igexin.c.a.c.a.a("DownDBHelper|del " + i2 + " msg", new Object[0]);
            this.q.setTransactionSuccessful();
        } catch (Exception e3) {
            e = e3;
            i3 = i2;
            com.igexin.c.a.c.a.a(e);
            b(this.q);
            i2 = i3;
            return i2;
        }
        return i2;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.beginTransaction();
        try {
            sQLiteDatabase.execSQL(d);
            sQLiteDatabase.execSQL(e);
            sQLiteDatabase.execSQL(g);
            sQLiteDatabase.execSQL(f);
            sQLiteDatabase.execSQL(h);
            sQLiteDatabase.setTransactionSuccessful();
        } catch (Exception unused) {
        } finally {
            b(sQLiteDatabase);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
        onUpgrade(sQLiteDatabase, i3, i2);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
        f.a().b = true;
        f.d(sQLiteDatabase);
        byte[] a2 = f.a(sQLiteDatabase, 1);
        if (a2 != null) {
            try {
                String str = new String(a2);
                e.z = str.equals(com.igexin.push.core.b.m) ? 0L : Long.parseLong(str);
            } catch (Exception e2) {
                com.igexin.c.a.c.a.a(e2);
            }
            com.igexin.c.a.c.a.a(f.f6153a + "|db version changed, save session = " + e.z, new Object[0]);
        }
        byte[] a3 = f.a(sQLiteDatabase, 20);
        if (a3 != null) {
            String str2 = new String(a3);
            if (str2.equals(com.igexin.push.core.b.m)) {
                str2 = null;
            }
            e.B = str2;
            e.A = str2;
            com.igexin.c.a.c.a.a(f.f6153a + "|db version changed, save cid = " + str2, new Object[0]);
        }
        String b2 = f.b(sQLiteDatabase, 3);
        if (!TextUtils.isEmpty(b2)) {
            if (b2.equals(com.igexin.push.core.b.m)) {
                b2 = null;
            }
            e.L = b2;
        }
        String str3 = e.L;
        String b3 = f.b(sQLiteDatabase, 2);
        if (!TextUtils.isEmpty(b3)) {
            if (b3.equals(com.igexin.push.core.b.m)) {
                b3 = null;
            }
            e.H = b3;
        }
        String b4 = f.b(sQLiteDatabase, 46);
        if (!TextUtils.isEmpty(b4)) {
            if (b4.equals(com.igexin.push.core.b.m)) {
                b4 = null;
            }
            e.I = b4;
        }
        String b5 = f.b(sQLiteDatabase, 48);
        if (!TextUtils.isEmpty(b5)) {
            if (b5.equals(com.igexin.push.core.b.m)) {
                b5 = null;
            }
            e.K = b5;
        }
        String b6 = f.b(sQLiteDatabase, 51);
        if (!TextUtils.isEmpty(b6) && b6.length() != 13) {
            e.C = b6.equals(com.igexin.push.core.b.m) ? null : b6;
        }
        com.igexin.push.core.e.c.a().d(sQLiteDatabase);
        try {
            sQLiteDatabase.execSQL(i);
        } catch (Exception e3) {
            com.igexin.c.a.c.a.a(e3);
        }
        try {
            sQLiteDatabase.execSQL(j);
        } catch (Exception e4) {
            com.igexin.c.a.c.a.a(e4);
        }
        try {
            sQLiteDatabase.execSQL(n);
        } catch (Exception e5) {
            com.igexin.c.a.c.a.a(e5);
        }
        try {
            sQLiteDatabase.execSQL(k);
        } catch (Exception e6) {
            com.igexin.c.a.c.a.a(e6);
        }
        try {
            sQLiteDatabase.execSQL(l);
        } catch (Exception e7) {
            com.igexin.c.a.c.a.a(e7);
        }
        try {
            sQLiteDatabase.execSQL(m);
        } catch (Exception e8) {
            com.igexin.c.a.c.a.a(e8);
        }
        try {
            sQLiteDatabase.execSQL(o);
        } catch (Exception e9) {
            com.igexin.c.a.c.a.a(e9);
        }
        try {
            sQLiteDatabase.execSQL(p);
        } catch (Exception e10) {
            com.igexin.c.a.c.a.a(e10);
        }
        onCreate(sQLiteDatabase);
    }

    private b(Context context, String str, int i2) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, i2);
        this.q = null;
    }

    private static void b(SQLiteDatabase sQLiteDatabase) {
        try {
            sQLiteDatabase.endTransaction();
        } catch (Throwable th) {
            com.igexin.c.a.c.a.a(th);
        }
    }

    public final long a(String str, ContentValues contentValues) {
        long j2;
        SQLiteDatabase writableDatabase = getWritableDatabase();
        this.q = writableDatabase;
        writableDatabase.beginTransaction();
        try {
            try {
                j2 = this.q.insert(str, null, contentValues);
                try {
                    this.q.setTransactionSuccessful();
                } catch (Exception unused) {
                }
            } finally {
                b(this.q);
            }
        } catch (Exception unused2) {
            j2 = -1;
        }
        return j2;
    }

    private Cursor a(String str, String[] strArr) {
        SQLiteDatabase readableDatabase = getReadableDatabase();
        this.q = readableDatabase;
        try {
            return readableDatabase.rawQuery(str, strArr);
        } catch (Exception e2) {
            com.igexin.c.a.c.a.a(e2);
            return null;
        }
    }

    public final Cursor a(String str, String[] strArr, String str2) {
        try {
            SQLiteDatabase readableDatabase = getReadableDatabase();
            this.q = readableDatabase;
            return readableDatabase.query(str, strArr, str2, null, null, null, null);
        } catch (Throwable th) {
            com.igexin.c.a.c.a.a(th);
            return null;
        }
    }

    public final Cursor a(String str, String[] strArr, String[] strArr2, String[] strArr3, String str2) {
        Cursor cursor;
        SQLiteDatabase readableDatabase = getReadableDatabase();
        this.q = readableDatabase;
        readableDatabase.beginTransaction();
        try {
            try {
                if (strArr == null) {
                    cursor = this.q.query(str, strArr3, null, null, null, null, str2);
                } else if (strArr.length != 1) {
                    cursor = this.q.query(str, strArr3, a(strArr, strArr2, strArr.length), null, null, null, str2);
                } else if (strArr2.length == 1) {
                    cursor = this.q.query(str, strArr3, strArr[0] + "= ?", strArr2, null, null, str2);
                } else {
                    cursor = this.q.query(str, strArr3, a(strArr, strArr2, strArr2.length), null, null, null, str2);
                }
                try {
                    this.q.setTransactionSuccessful();
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
                cursor = null;
            }
            b(this.q);
            return cursor;
        } catch (Throwable th) {
            b(this.q);
            throw th;
        }
    }

    private static String a(String[] strArr, String[] strArr2, int i2) {
        StringBuilder sb = new StringBuilder(PPSLabelView.Code);
        if (strArr.length == 1) {
            for (int i3 = 0; i3 < i2; i3++) {
                sb.append(strArr[0]);
                sb.append(" = '");
                sb.append(strArr2[i3]);
                sb.append("'");
                if (i3 < i2 - 1) {
                    sb.append(" or ");
                }
            }
        } else {
            for (int i4 = 0; i4 < i2; i4++) {
                sb.append(strArr[i4]);
                sb.append(" = '");
                sb.append(strArr2[i4]);
                sb.append("'");
                if (i4 < i2 - 1) {
                    sb.append(" and ");
                }
            }
        }
        return sb.toString();
    }

    private static void a(SQLiteDatabase sQLiteDatabase) {
        if (sQLiteDatabase != null) {
            try {
                if (sQLiteDatabase.isOpen()) {
                    sQLiteDatabase.close();
                }
            } catch (Exception unused) {
                com.igexin.c.a.c.a.a(f6019a, "closecurrentDatabase fail");
            }
        }
    }

    public final void a(String str, ContentValues contentValues, String[] strArr, String[] strArr2) {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        this.q = writableDatabase;
        writableDatabase.beginTransaction();
        try {
            try {
                this.q.update(str, contentValues, strArr[0] + "='" + strArr2[0] + "'", null);
                this.q.setTransactionSuccessful();
            } catch (Exception unused) {
                com.igexin.c.a.c.a.a(f6019a, str + "_Update Error!");
            }
        } finally {
            b(this.q);
        }
    }

    private void a(String str, String str2, ContentValues contentValues) {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        this.q = writableDatabase;
        try {
            writableDatabase.replace(str, str2, contentValues);
        } catch (Exception e2) {
            com.igexin.c.a.c.a.a(e2);
        }
    }

    public final void a(String str, String[] strArr, String[] strArr2) {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        this.q = writableDatabase;
        writableDatabase.beginTransaction();
        try {
            try {
                if (strArr2.length == 1) {
                    com.igexin.c.a.c.a.a("DownDBHelper|del " + str + " cnt = " + this.q.delete(str, strArr[0] + " = ?", strArr2), new Object[0]);
                } else {
                    this.q.execSQL(b(str, a(strArr, strArr2, strArr2.length)));
                }
                this.q.setTransactionSuccessful();
            } catch (Exception unused) {
                com.igexin.c.a.c.a.a(f6019a, str + "_Delete Error!");
            }
            b(this.q);
        } catch (Throwable th) {
            b(this.q);
            throw th;
        }
    }

    private boolean a(String str) {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        this.q = writableDatabase;
        writableDatabase.beginTransaction();
        try {
            try {
                this.q.execSQL(str);
                this.q.setTransactionSuccessful();
                b(this.q);
                return true;
            } catch (Exception e2) {
                com.igexin.c.a.c.a.a(e2);
                b(this.q);
                return false;
            }
        } catch (Throwable th) {
            b(this.q);
            throw th;
        }
    }
}
