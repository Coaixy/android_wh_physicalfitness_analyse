package com.byazt.f;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.id.m;
import com.byazt.pw.BaseConstants;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.TimeUnit;
import tv.danmaku.ijk.media.player.misc.IMediaFormat;

@com.byazt.od.st(st = {0, 1, 107, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l {
    public static volatile l ix;
    public volatile SQLiteStatement eb;
    public final Executor k;
    public final k l;
    public final SparseArray<Map<String, st>> st;

    private l(Context context) {
        SparseArray<Map<String, st>> sparseArray = new SparseArray<>(2);
        this.st = sparseArray;
        this.k = new com.byazt.yo.k(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new m(5, "video_proxy_db"));
        this.l = new k(context.getApplicationContext());
        sparseArray.put(0, new ConcurrentHashMap());
        sparseArray.put(1, new ConcurrentHashMap());
    }

    public void delete(final String str, final int i) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Map<String, st> map = this.st.get(i);
        if (map != null) {
            map.remove(str);
        }
        this.k.execute(new Runnable() { // from class: com.byazt.f.l.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    l.this.l.getWritableDatabase().delete("video_http_header_t", "key=? AND flag=?", new String[]{str, String.valueOf(i)});
                } catch (Throwable unused) {
                }
            }
        });
    }

    public void insert(final st stVar) {
        if (stVar != null) {
            Map<String, st> map = this.st.get(stVar.k);
            if (map != null) {
                map.put(stVar.st, stVar);
            }
            this.k.execute(new Runnable() { // from class: com.byazt.f.l.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (l.this.eb == null) {
                            l lVar = l.this;
                            lVar.eb = lVar.l.getWritableDatabase().compileStatement("INSERT INTO video_http_header_t (key,mime,contentLength,flag,extra) VALUES(?,?,?,?,?)");
                        } else {
                            l.this.eb.clearBindings();
                        }
                        l.this.eb.bindString(1, stVar.st);
                        l.this.eb.bindString(2, stVar.ix);
                        l.this.eb.bindLong(3, stVar.l);
                        l.this.eb.bindLong(4, stVar.k);
                        l.this.eb.bindString(5, stVar.eb);
                        l.this.eb.executeInsert();
                    } catch (Throwable unused) {
                    }
                }
            });
        }
    }

    public st query(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Map<String, st> map = this.st.get(i);
        st stVar = map == null ? null : map.get(str);
        if (stVar != null) {
            return stVar;
        }
        try {
            Cursor query = this.l.getReadableDatabase().query("video_http_header_t", null, "key=? AND flag=?", new String[]{str, String.valueOf(i)}, null, null, null, "1");
            if (query != null) {
                if (query.getCount() > 0 && query.moveToNext()) {
                    stVar = new st(query.getString(query.getColumnIndex("key")), query.getString(query.getColumnIndex(IMediaFormat.KEY_MIME)), query.getInt(query.getColumnIndex("contentLength")), i, query.getString(query.getColumnIndex(BaseConstants.EVENT_LABEL_EXTRA)));
                }
                query.close();
            }
            if (stVar != null && map != null) {
                map.put(str, stVar);
            }
            return stVar;
        } catch (Throwable unused) {
            return null;
        }
    }

    private String ix(int i) {
        if (i <= 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder(i << 1);
        sb.append("?");
        for (int i2 = 1; i2 < i; i2++) {
            sb.append(",?");
        }
        return sb.toString();
    }

    public static l st(Context context) {
        if (ix == null) {
            synchronized (l.class) {
                try {
                    if (ix == null) {
                        ix = new l(context);
                    }
                } finally {
                }
            }
        }
        return ix;
    }

    public void st(Collection<String> collection, int i) {
        if (collection == null || collection.isEmpty()) {
            return;
        }
        int size = collection.size() + 1;
        String[] strArr = new String[size];
        Map<String, st> map = this.st.get(i);
        int i2 = -1;
        for (String str : collection) {
            if (map != null) {
                map.remove(str);
            }
            i2++;
            strArr[i2] = str;
        }
        strArr[i2 + 1] = String.valueOf(i);
        try {
            this.l.getWritableDatabase().delete("video_http_header_t", "key IN(" + ix(size) + ") AND flag=?", strArr);
        } catch (Throwable unused) {
        }
    }

    public void st(final int i) {
        Map<String, st> map = this.st.get(i);
        if (map != null) {
            map.clear();
        }
        this.k.execute(new Runnable() { // from class: com.byazt.f.l.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    l.this.l.getWritableDatabase().delete("video_http_header_t", "flag=?", new String[]{String.valueOf(i)});
                } catch (Throwable unused) {
                }
            }
        });
    }
}
