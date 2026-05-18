package com.byazt.sk;

import android.content.ContentValues;
import android.content.Context;
import android.database.AbstractCursor;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.hv.z;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, 1481, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k {
    public static final Object ix = new Object();
    public final String k;
    public final Context l;
    public SQLiteDatabase st = null;

    @com.byazt.od.st(st = {0, 1, 1481, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_SAVED_HOST_TIME})
    public class st extends AbstractCursor {
        private st() {
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public String[] getColumnNames() {
            return new String[0];
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public int getCount() {
            return 0;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public double getDouble(int i) {
            return 0.0d;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public float getFloat(int i) {
            return 0.0f;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public int getInt(int i) {
            return 0;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public long getLong(int i) {
            return 0L;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public short getShort(int i) {
            return (short) 0;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public String getString(int i) {
            return null;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public boolean isNull(int i) {
            return true;
        }
    }

    public k(Context context, String str) {
        this.l = context;
        this.k = str;
    }

    private boolean re() {
        SQLiteDatabase sQLiteDatabase = this.st;
        return sQLiteDatabase != null && sQLiteDatabase.inTransaction();
    }

    public int delete(String str, String str2, String[] strArr) {
        try {
            st();
            return this.st.delete(str, str2, strArr);
        } catch (Exception e) {
            ax.st(e);
            if (re()) {
                throw e;
            }
            return 0;
        }
    }

    public void eb() {
        st();
        SQLiteDatabase sQLiteDatabase = this.st;
        if (sQLiteDatabase == null) {
            return;
        }
        sQLiteDatabase.endTransaction();
    }

    public long insert(String str, String str2, ContentValues contentValues) {
        try {
            st();
            return this.st.insert(str, str2, contentValues);
        } catch (Exception e) {
            ax.st(e);
            if (re()) {
                throw e;
            }
            return -1L;
        }
    }

    public SQLiteDatabase ix() {
        return this.st;
    }

    public void k() {
        st();
        SQLiteDatabase sQLiteDatabase = this.st;
        if (sQLiteDatabase == null) {
            return;
        }
        sQLiteDatabase.setTransactionSuccessful();
    }

    public void l() {
        st();
        SQLiteDatabase sQLiteDatabase = this.st;
        if (sQLiteDatabase == null) {
            return;
        }
        sQLiteDatabase.beginTransaction();
    }

    public Cursor query(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
        try {
            st();
            return this.st.query(str, strArr, str2, strArr2, str3, str4, str5);
        } catch (Throwable th) {
            st stVar = new st();
            if (re()) {
                throw th;
            }
            return stVar;
        }
    }

    public void st() {
        SQLiteOpenHelper stVar;
        try {
            SQLiteDatabase sQLiteDatabase = this.st;
            if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
                return;
            }
            synchronized (ix) {
                try {
                    SQLiteDatabase sQLiteDatabase2 = this.st;
                    if (sQLiteDatabase2 != null) {
                        if (!sQLiteDatabase2.isOpen()) {
                        }
                    }
                    if (TextUtils.equals(this.k, "ttopensdk.db")) {
                        stVar = new com.byazt.vx.ix(this.l, z.k >= 7100 ? 13 : 12);
                    } else {
                        stVar = TextUtils.equals(this.k, "ttopensdk2.db") ? new com.byazt.vx.st(this.l) : null;
                    }
                    if (stVar != null) {
                        this.st = stVar.getWritableDatabase();
                    }
                } finally {
                }
            }
        } catch (Throwable th) {
            ax.st(th);
            if (re()) {
                throw th;
            }
        }
    }

    public int update(String str, ContentValues contentValues, String str2, String[] strArr) {
        try {
            st();
            return this.st.update(str, contentValues, str2, strArr);
        } catch (Exception e) {
            ax.st(e);
            if (re()) {
                throw e;
            }
            return 0;
        }
    }

    public void st(String str) throws SQLException {
        try {
            st();
            this.st.execSQL(str);
        } catch (Throwable th) {
            if (re()) {
                throw th;
            }
        }
    }
}
