package com.byazt.kk;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.AbstractCursor;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.ul.eb;
import java.util.List;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 99, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {

    @SuppressLint({"StaticFieldLeak"})
    public static volatile st l;
    public Context ix;
    public ix st;

    @com.byazt.od.st(st = {0, 1, 99, 230})
    /* renamed from: com.byazt.kk.st$st, reason: collision with other inner class name */
    public class C0202st extends AbstractCursor {
        private C0202st() {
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

    private st(Context context) {
        try {
            this.ix = context.getApplicationContext();
            if (this.st == null) {
                this.st = new ix();
            }
        } catch (Throwable unused) {
        }
    }

    private Context getContext() {
        return this.ix;
    }

    public static st st(Context context) {
        if (l == null) {
            synchronized (st.class) {
                try {
                    if (l == null) {
                        l = new st(context);
                    }
                } finally {
                }
            }
        }
        return l;
    }

    @com.byazt.od.st(st = {0, 1, 99, 100})
    public class ix {
        public ix() {
        }

        private boolean ix(eb ebVar) {
            SQLiteDatabase st = st(ebVar);
            return st != null && st.inTransaction();
        }

        private SQLiteDatabase st(eb ebVar) {
            boolean ix;
            try {
                SQLiteDatabase st = ebVar.ix().st(ebVar.getContext());
                if (st == null || !st.isOpen()) {
                    return null;
                }
                st.setLockingEnabled(false);
                return st;
            } finally {
                if (!ix) {
                }
            }
        }

        public int delete(eb ebVar, String str, String str2, String[] strArr) {
            try {
                SQLiteDatabase st = st(ebVar);
                if (st != null) {
                    return st.delete(str, str2, strArr);
                }
                return 0;
            } catch (Exception e) {
                ax.st(e);
                if (ix(ebVar)) {
                    throw e;
                }
                return 0;
            }
        }

        public long insert(eb ebVar, String str, String str2, ContentValues contentValues) {
            try {
                SQLiteDatabase st = st(ebVar);
                if (st != null) {
                    return st.insert(str, str2, contentValues);
                }
                return -1L;
            } catch (Exception e) {
                ax.st(e);
                if (ix(ebVar)) {
                    throw e;
                }
                return -1L;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Cursor query(eb ebVar, String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
            Object[] objArr = 0;
            try {
                SQLiteDatabase st = st(ebVar);
                return st != null ? st.query(str, strArr, str2, strArr2, str3, str4, str5) : null;
            } catch (Throwable th) {
                ax.st(th);
                C0202st c0202st = new C0202st();
                if (ix(ebVar)) {
                    throw th;
                }
                return c0202st;
            }
        }

        public int update(eb ebVar, String str, ContentValues contentValues, String str2, String[] strArr) {
            try {
                SQLiteDatabase st = st(ebVar);
                if (st != null) {
                    return st.update(str, contentValues, str2, strArr);
                }
                return 0;
            } catch (Exception e) {
                ax.st(e);
                if (ix(ebVar)) {
                    throw e;
                }
                return 0;
            }
        }

        public synchronized void insert(eb ebVar, String str, String str2, List<com.byazt.ul.ix> list) {
            JSONObject mi;
            SQLiteDatabase sQLiteDatabase = null;
            try {
                try {
                    sQLiteDatabase = st(ebVar);
                    if (sQLiteDatabase != null) {
                        sQLiteDatabase.beginTransaction();
                        ContentValues contentValues = new ContentValues();
                        for (int i = 0; i < list.size(); i++) {
                            com.byazt.ul.ix ixVar = list.get(i);
                            if (ixVar != null && (mi = ixVar.mi()) != null) {
                                contentValues.put("id", ixVar.l());
                                String ix = ebVar.k().ix(mi.toString());
                                if (!TextUtils.isEmpty(ix)) {
                                    contentValues.put("value", ix);
                                    contentValues.put("gen_time", Long.valueOf(System.currentTimeMillis()));
                                    contentValues.put("retry", (Integer) 0);
                                    contentValues.put("encrypt", (Integer) 1);
                                    sQLiteDatabase.insert(str, str2, contentValues);
                                }
                                contentValues.clear();
                            }
                        }
                        sQLiteDatabase.setTransactionSuccessful();
                        com.byazt.bw.l.st("DBHelper", str + " insert list size=" + list.size(), ebVar);
                    }
                    if (sQLiteDatabase != null) {
                        sQLiteDatabase.endTransaction();
                    }
                } catch (Exception e) {
                    com.byazt.bw.l.st("DBHelper", str + " insert list error=" + list.size(), ebVar);
                    ax.st(e);
                    if (ix(ebVar)) {
                        throw e;
                    }
                    if (sQLiteDatabase != null) {
                        sQLiteDatabase.endTransaction();
                    }
                }
            } catch (Throwable th) {
                if (sQLiteDatabase != null) {
                    sQLiteDatabase.endTransaction();
                }
                throw th;
            }
        }

        public void st(eb ebVar, String str) throws SQLException {
            try {
                SQLiteDatabase st = st(ebVar);
                if (st != null) {
                    st.execSQL(str);
                }
            } catch (Throwable th) {
                if (ix(ebVar)) {
                    throw th;
                }
            }
        }
    }

    public ix st() {
        return this.st;
    }
}
