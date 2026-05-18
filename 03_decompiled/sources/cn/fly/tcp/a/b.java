package cn.fly.tcp.a;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import cn.fly.commons.n;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private a f1311a;

    public b(Context context) {
        this.f1311a = new a(context.getApplicationContext());
    }

    public void a(String str, long j) {
        try {
            SQLiteDatabase writableDatabase = this.f1311a.getWritableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put("workId", str);
            contentValues.put("expireTime", Long.valueOf(j));
            writableDatabase.replace(a.f1310a, null, contentValues);
            writableDatabase.close();
        } catch (Throwable th) {
            c.a().a(th);
        }
    }

    public void b(String str) {
        try {
            SQLiteDatabase writableDatabase = this.f1311a.getWritableDatabase();
            SQLiteDatabase.class.getDeclaredMethod(n.a("007d6cg?daDcjhhdc"), String.class, Object[].class).invoke(writableDatabase, "delete from " + a.f1310a + " where workId = ?", new String[]{str});
            writableDatabase.close();
        } catch (Throwable th) {
            c.a().a(th);
        }
    }

    public long a(String str) {
        try {
            SQLiteDatabase readableDatabase = this.f1311a.getReadableDatabase();
            Cursor cursor = (Cursor) SQLiteDatabase.class.getMethod(n.a("008ZbhTb?dehhbe3dMbhca"), String.class, String[].class).invoke(readableDatabase, "select expireTime from " + a.f1310a + " where workId = ?", new String[]{str});
            if (cursor.moveToFirst()) {
                return cursor.getLong(cursor.getColumnIndex("expireTime"));
            }
            cursor.close();
            readableDatabase.close();
            return 0L;
        } catch (Throwable th) {
            c.a().a(th);
            return 0L;
        }
    }

    public void a() {
        try {
            SQLiteDatabase writableDatabase = this.f1311a.getWritableDatabase();
            String str = "delete from " + a.f1310a + " where expireTime < ?";
            SQLiteDatabase.class.getDeclaredMethod(n.a("007dUcgSda%cjhhdc"), String.class, Object[].class).invoke(writableDatabase, str, new String[]{System.currentTimeMillis() + ""});
            writableDatabase.close();
        } catch (Throwable th) {
            c.a().a(th);
        }
    }
}
