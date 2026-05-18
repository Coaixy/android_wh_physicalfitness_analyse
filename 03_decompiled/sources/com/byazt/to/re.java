package com.byazt.to;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import android.util.LruCache;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

@com.byazt.od.st(st = {0, 1, 669, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re {
    public static volatile re ix = null;
    public static int st = 2000;
    public volatile ConcurrentHashMap<String, com.byazt.oq.l> eb;
    public final Object k = new Object();
    public AtomicBoolean re = new AtomicBoolean(false);
    public LruCache<String, com.byazt.oq.ix> mi = new LruCache<String, com.byazt.oq.ix>(st) { // from class: com.byazt.to.re.1
        @Override // android.util.LruCache
        /* renamed from: st, reason: merged with bridge method [inline-methods] */
        public int sizeOf(String str, com.byazt.oq.ix ixVar) {
            return 1;
        }
    };
    public Set<String> l = Collections.synchronizedSet(new HashSet());

    private re() {
    }

    private void k(String str) {
        LruCache<String, com.byazt.oq.ix> lruCache;
        if (TextUtils.isEmpty(str) || (lruCache = this.mi) == null || lruCache.size() <= 0) {
            return;
        }
        synchronized (this.k) {
            this.mi.remove(str);
        }
    }

    public static re st() {
        if (ix == null) {
            synchronized (re.class) {
                try {
                    if (ix == null) {
                        ix = new re();
                    }
                } finally {
                }
            }
        }
        return ix;
    }

    public Set<com.byazt.oq.ix> ix(String str) {
        com.byazt.oq.ix ixVar;
        if (TextUtils.isEmpty(str) || com.byazt.cb.st.st().ix() == null) {
            return null;
        }
        Cursor query = com.byazt.cb.st.st().ix().query("template_diff_new", null, "rit=?", new String[]{str}, null, null, null);
        if (query == null || query.getCount() <= 0) {
            return Collections.emptySet();
        }
        HashSet hashSet = new HashSet();
        try {
            if (query.moveToFirst()) {
                do {
                    String string = query.getString(query.getColumnIndex("id"));
                    if (!TextUtils.isEmpty(string)) {
                        synchronized (this.k) {
                            ixVar = this.mi.get(string);
                        }
                        if (ixVar != null) {
                            hashSet.add(ixVar);
                        } else {
                            String string2 = query.getString(query.getColumnIndex("md5"));
                            String string3 = query.getString(query.getColumnIndex("url"));
                            String string4 = query.getString(query.getColumnIndex("data"));
                            String string5 = query.getString(query.getColumnIndex("version"));
                            com.byazt.oq.ix st2 = new com.byazt.oq.ix().st(str).ix(string).l(string2).k(string3).eb(string4).re(string5).st(Long.valueOf(query.getLong(query.getColumnIndex("update_time"))));
                            hashSet.add(st2);
                            synchronized (this.k) {
                                this.mi.put(string, st2);
                            }
                            this.l.add(string);
                        }
                    }
                } while (query.moveToNext());
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            query.close();
            throw th;
        }
        query.close();
        return hashSet;
    }

    public void l(String str) {
        com.byazt.oq.l lVar;
        try {
            if (this.eb == null || this.eb.isEmpty() || (lVar = this.eb.get(str)) == null) {
                return;
            }
            String st2 = lVar.st();
            if (!TextUtils.isEmpty(st2) && com.byazt.cb.st.st().re() != null) {
                com.byazt.cb.st.st().re().delete(st2, str);
            }
            this.eb.remove(str);
        } catch (Throwable unused) {
        }
    }

    public static String l() {
        return new StringBuilder("CREATE TABLE IF NOT EXISTS template_diff_new (_id INTEGER PRIMARY KEY AUTOINCREMENT,rit TEXT ,id TEXT UNIQUE,md5 TEXT ,url TEXT , data TEXT , version TEXT , update_time TEXT)").toString();
    }

    public com.byazt.oq.ix st(String str) {
        com.byazt.oq.ix ixVar;
        com.byazt.oq.ix st2;
        if (TextUtils.isEmpty(str) || com.byazt.cb.st.st().ix() == null) {
            return null;
        }
        synchronized (this.k) {
            ixVar = this.mi.get(String.valueOf(str));
        }
        if (ixVar != null) {
            return ixVar;
        }
        Cursor query = com.byazt.cb.st.st().ix().query("template_diff_new", null, "id=?", new String[]{str}, null, null, null);
        if (query != null) {
            try {
                if (query.moveToFirst()) {
                    do {
                        String string = query.getString(query.getColumnIndex("rit"));
                        String string2 = query.getString(query.getColumnIndex("id"));
                        String string3 = query.getString(query.getColumnIndex("md5"));
                        String string4 = query.getString(query.getColumnIndex("url"));
                        String string5 = query.getString(query.getColumnIndex("data"));
                        String string6 = query.getString(query.getColumnIndex("version"));
                        st2 = new com.byazt.oq.ix().st(string).ix(string2).l(string3).k(string4).eb(string5).re(string6).st(Long.valueOf(query.getLong(query.getColumnIndex("update_time"))));
                        synchronized (this.k) {
                            this.mi.put(string2, st2);
                        }
                        this.l.add(string2);
                    } while (query.moveToNext());
                    return st2;
                }
            } finally {
                try {
                } finally {
                }
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public List<com.byazt.oq.ix> ix() {
        if (com.byazt.cb.st.st().ix() == null) {
            return null;
        }
        boolean z = this.re.get();
        this.re.set(true);
        ArrayList arrayList = new ArrayList();
        Cursor query = com.byazt.cb.st.st().ix().query("template_diff_new", null, null, null, null, null, null);
        if (query != null) {
            while (query.moveToNext()) {
                try {
                    String string = query.getString(query.getColumnIndex("rit"));
                    String string2 = query.getString(query.getColumnIndex("id"));
                    String string3 = query.getString(query.getColumnIndex("md5"));
                    String string4 = query.getString(query.getColumnIndex("url"));
                    String string5 = query.getString(query.getColumnIndex("data"));
                    String string6 = query.getString(query.getColumnIndex("version"));
                    arrayList.add(new com.byazt.oq.ix().st(string).ix(string2).l(string3).k(string4).eb(string5).re(string6).st(Long.valueOf(query.getLong(query.getColumnIndex("update_time")))));
                    synchronized (this.k) {
                        this.mi.put(string2, arrayList.get(arrayList.size() - 1));
                    }
                    this.l.add(string2);
                    if (!z && com.byazt.cb.st.st().re() != null) {
                        if (this.eb == null) {
                            this.eb = new ConcurrentHashMap<>();
                        }
                        if (string2 != null && !this.eb.contains(string2)) {
                            this.eb.put(string2, new com.byazt.oq.l(string, string2, string3));
                        }
                    }
                } finally {
                    try {
                    } finally {
                    }
                }
            }
        }
        return arrayList;
    }

    public void st(com.byazt.oq.ix ixVar, boolean z) {
        if (ixVar == null || com.byazt.cb.st.st().ix() == null || TextUtils.isEmpty(ixVar.ix())) {
            return;
        }
        Cursor query = com.byazt.cb.st.st().ix().query("template_diff_new", null, "id=?", new String[]{ixVar.ix()}, null, null, null);
        boolean z2 = query != null && query.getCount() > 0;
        if (query != null) {
            try {
                r2 = query.moveToFirst() ? query.getString(query.getColumnIndex("rit")) : null;
                query.close();
            } catch (Throwable unused) {
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("rit", ixVar.st());
        contentValues.put("id", ixVar.ix());
        contentValues.put("md5", ixVar.l());
        contentValues.put("url", ixVar.k());
        contentValues.put("data", ixVar.eb());
        contentValues.put("version", ixVar.re());
        contentValues.put("update_time", ixVar.mi());
        if (z2) {
            com.byazt.cb.st.st().ix().update("template_diff_new", contentValues, "id=?", new String[]{ixVar.ix()});
        } else {
            com.byazt.cb.st.st().ix().insert("template_diff_new", contentValues);
        }
        synchronized (this.k) {
            this.mi.put(ixVar.ix(), ixVar);
        }
        this.l.add(ixVar.ix());
        if (z) {
            return;
        }
        try {
            if (com.byazt.cb.st.st().re() == null) {
                return;
            }
            if (this.eb == null) {
                this.eb = new ConcurrentHashMap<>();
            }
            com.byazt.oq.l lVar = new com.byazt.oq.l(ixVar.st(), ixVar.ix(), ixVar.l());
            this.eb.put(ixVar.ix(), lVar);
            if (r2 != null) {
                com.byazt.cb.st.st().re().delete(r2, lVar.ix());
            }
            com.byazt.cb.st.st().re().update(ixVar.st(), lVar);
        } catch (Throwable unused2) {
        }
    }

    public void st(Set<String> set) {
        if (set == null || set.isEmpty() || com.byazt.cb.st.st().ix() == null) {
            return;
        }
        String[] strArr = (String[]) set.toArray(new String[set.size()]);
        if (strArr.length > 0) {
            for (int i = 0; i < strArr.length; i++) {
                k(strArr[i]);
                com.byazt.cb.st.st().ix().delete("template_diff_new", "id=?", new String[]{strArr[i]});
                l(strArr[i]);
            }
        }
    }
}
