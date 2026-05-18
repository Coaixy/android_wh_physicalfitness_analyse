package com.byazt.bo;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import android.util.LruCache;
import com.byazt.hv.jf;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

@com.byazt.od.st(st = {0, 1, 481, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l {
    public static volatile l ix = null;
    public static int st = 20;
    public volatile ConcurrentHashMap<String, com.byazt.oq.l> eb;
    public final Object l = new Object();
    public final LruCache<String, st> k = new LruCache<String, st>(st) { // from class: com.byazt.bo.l.1
        @Override // android.util.LruCache
        /* renamed from: st, reason: merged with bridge method [inline-methods] */
        public int sizeOf(String str, st stVar) {
            return 1;
        }
    };
    public AtomicBoolean re = new AtomicBoolean(false);

    private l() {
    }

    private void l(String str) {
        if (!TextUtils.isEmpty(str) && this.k.size() > 0) {
            synchronized (this.l) {
                this.k.remove(str);
            }
        }
    }

    public static l st() {
        if (ix == null) {
            synchronized (l.class) {
                try {
                    if (ix == null) {
                        ix = new l();
                    }
                } finally {
                }
            }
        }
        return ix;
    }

    /* JADX WARN: Code restructure failed: missing block: B:3:0x00df, code lost:
    
        if (r2 != null) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.List<com.byazt.bo.st> ix() {
        /*
            r11 = this;
            java.util.concurrent.atomic.AtomicBoolean r0 = r11.re
            boolean r0 = r0.get()
            java.util.concurrent.atomic.AtomicBoolean r1 = r11.re
            r2 = 1
            r1.set(r2)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            android.content.Context r2 = com.byazt.hv.jf.getContext()
            java.lang.String r3 = "ugen_template"
            r8 = 0
            r9 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            android.database.Cursor r2 = com.byazt.ma.st.query(r2, r3, r4, r5, r6, r7, r8, r9)
            if (r2 == 0) goto Ldf
            boolean r3 = r2.moveToFirst()     // Catch: java.lang.Throwable -> L5f
            if (r3 == 0) goto Ldf
        L29:
            java.lang.String r3 = "id"
            int r3 = r2.getColumnIndex(r3)     // Catch: java.lang.Throwable -> L5f
            java.lang.String r4 = "md5"
            int r4 = r2.getColumnIndex(r4)     // Catch: java.lang.Throwable -> L5f
            java.lang.String r5 = "url"
            int r5 = r2.getColumnIndex(r5)     // Catch: java.lang.Throwable -> L5f
            java.lang.String r6 = "data"
            int r6 = r2.getColumnIndex(r6)     // Catch: java.lang.Throwable -> L5f
            java.lang.String r7 = "update_time"
            int r7 = r2.getColumnIndex(r7)     // Catch: java.lang.Throwable -> L5f
            r8 = -1
            if (r3 == r8) goto Lc8
            if (r4 == r8) goto Lc8
            if (r5 == r8) goto Lc8
            if (r7 == r8) goto Lc8
            if (r6 == r8) goto Lc8
            java.lang.String r9 = "rit"
            int r9 = r2.getColumnIndex(r9)     // Catch: java.lang.Throwable -> L5f
            if (r9 == r8) goto L61
            java.lang.String r8 = r2.getString(r9)     // Catch: java.lang.Throwable -> L5f
            goto L62
        L5f:
            r0 = move-exception
            goto Lcf
        L61:
            r8 = 0
        L62:
            java.lang.String r3 = r2.getString(r3)     // Catch: java.lang.Throwable -> L5f
            java.lang.String r4 = r2.getString(r4)     // Catch: java.lang.Throwable -> L5f
            java.lang.String r5 = r2.getString(r5)     // Catch: java.lang.Throwable -> L5f
            java.lang.String r6 = r2.getString(r6)     // Catch: java.lang.Throwable -> L5f
            long r9 = r2.getLong(r7)     // Catch: java.lang.Throwable -> L5f
            java.lang.Long r7 = java.lang.Long.valueOf(r9)     // Catch: java.lang.Throwable -> L5f
            com.byazt.bo.st r9 = new com.byazt.bo.st     // Catch: java.lang.Throwable -> L5f
            r9.<init>()     // Catch: java.lang.Throwable -> L5f
            com.byazt.bo.st r9 = r9.st(r3)     // Catch: java.lang.Throwable -> L5f
            com.byazt.bo.st r9 = r9.ix(r4)     // Catch: java.lang.Throwable -> L5f
            com.byazt.bo.st r5 = r9.l(r5)     // Catch: java.lang.Throwable -> L5f
            com.byazt.bo.st r5 = r5.k(r6)     // Catch: java.lang.Throwable -> L5f
            com.byazt.bo.st r5 = r5.eb(r8)     // Catch: java.lang.Throwable -> L5f
            com.byazt.bo.st r5 = r5.st(r7)     // Catch: java.lang.Throwable -> L5f
            r1.add(r5)     // Catch: java.lang.Throwable -> L5f
            java.lang.Object r6 = r11.l     // Catch: java.lang.Throwable -> L5f
            monitor-enter(r6)     // Catch: java.lang.Throwable -> L5f
            android.util.LruCache<java.lang.String, com.byazt.bo.st> r7 = r11.k     // Catch: java.lang.Throwable -> Lc5
            r7.put(r3, r5)     // Catch: java.lang.Throwable -> Lc5
            monitor-exit(r6)     // Catch: java.lang.Throwable -> Lc5
            if (r0 != 0) goto Lc8
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.byazt.oq.l> r5 = r11.eb     // Catch: java.lang.Throwable -> L5f
            if (r5 != 0) goto Lb0
            java.util.concurrent.ConcurrentHashMap r5 = new java.util.concurrent.ConcurrentHashMap     // Catch: java.lang.Throwable -> L5f
            r5.<init>()     // Catch: java.lang.Throwable -> L5f
            r11.eb = r5     // Catch: java.lang.Throwable -> L5f
        Lb0:
            if (r3 == 0) goto Lc8
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.byazt.oq.l> r5 = r11.eb     // Catch: java.lang.Throwable -> L5f
            boolean r5 = r5.contains(r3)     // Catch: java.lang.Throwable -> L5f
            if (r5 != 0) goto Lc8
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.byazt.oq.l> r5 = r11.eb     // Catch: java.lang.Throwable -> L5f
            com.byazt.oq.l r6 = new com.byazt.oq.l     // Catch: java.lang.Throwable -> L5f
            r6.<init>(r8, r3, r4)     // Catch: java.lang.Throwable -> L5f
            r5.put(r3, r6)     // Catch: java.lang.Throwable -> L5f
            goto Lc8
        Lc5:
            r0 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> Lc5
            throw r0     // Catch: java.lang.Throwable -> L5f
        Lc8:
            boolean r3 = r2.moveToNext()     // Catch: java.lang.Throwable -> L5f
            if (r3 != 0) goto L29
            goto Ldf
        Lcf:
            java.lang.String r3 = "UGTmplDbHelper"
            java.lang.String r4 = "getUgenTemplate error"
            com.byazt.hd.ax.l(r3, r4, r0)     // Catch: java.lang.Throwable -> Lda
        Ld6:
            r2.close()
            goto Le2
        Lda:
            r0 = move-exception
            r2.close()
            throw r0
        Ldf:
            if (r2 == 0) goto Le2
            goto Ld6
        Le2:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.bo.l.ix():java.util.List");
    }

    public static String l() {
        return new StringBuilder("CREATE TABLE IF NOT EXISTS ugen_template (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,md5 TEXT ,url TEXT , data TEXT , rit TEXT , update_time TEXT)").toString();
    }

    public st st(String str, String str2) {
        st stVar;
        st st2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        synchronized (this.l) {
            stVar = this.k.get(str);
        }
        if (stVar != null) {
            if (TextUtils.equals(str2, stVar.ix())) {
                return stVar;
            }
            l(str2);
            return null;
        }
        Cursor query = com.byazt.ma.st.query(jf.getContext(), "ugen_template", null, "id=? AND md5=?", new String[]{str, str2}, null, null, null);
        if (query == null) {
            return null;
        }
        try {
            if (query.moveToFirst()) {
                do {
                    int columnIndex = query.getColumnIndex("id");
                    int columnIndex2 = query.getColumnIndex("md5");
                    int columnIndex3 = query.getColumnIndex("url");
                    int columnIndex4 = query.getColumnIndex("data");
                    int columnIndex5 = query.getColumnIndex("update_time");
                    if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1 && columnIndex5 != -1 && columnIndex4 != -1) {
                        int columnIndex6 = query.getColumnIndex("rit");
                        String string = query.getString(columnIndex);
                        String string2 = query.getString(columnIndex2);
                        String string3 = query.getString(columnIndex3);
                        String string4 = query.getString(columnIndex4);
                        st2 = new st().st(string).ix(string2).k(string4).l(string3).eb(columnIndex6 != -1 ? query.getString(columnIndex6) : null).st(Long.valueOf(query.getLong(columnIndex5)));
                        synchronized (this.l) {
                            this.k.put(string, st2);
                        }
                    }
                    return null;
                } while (query.moveToNext());
                return st2;
            }
        } finally {
            try {
                return null;
            } finally {
            }
        }
        return null;
    }

    public void ix(String str) {
        com.byazt.oq.l lVar;
        try {
            if (this.eb == null || this.eb.isEmpty() || (lVar = this.eb.get(str)) == null) {
                return;
            }
            String st2 = lVar.st();
            if (!TextUtils.isEmpty(st2)) {
                com.byazt.eb.ix.st().delete(st2, str, true);
            }
            this.eb.remove(str);
        } catch (Throwable unused) {
        }
    }

    public void st(st stVar, boolean z) {
        if (stVar == null || TextUtils.isEmpty(stVar.st())) {
            return;
        }
        Cursor query = com.byazt.ma.st.query(jf.getContext(), "ugen_template", null, "id=?", new String[]{stVar.st()}, null, null, null);
        boolean z2 = query != null && query.getCount() > 0;
        if (z2) {
            try {
                r3 = query.moveToFirst() ? query.getString(query.getColumnIndex("rit")) : null;
                query.close();
            } catch (Throwable unused) {
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", stVar.st());
        contentValues.put("md5", stVar.ix());
        contentValues.put("url", stVar.l());
        contentValues.put("data", stVar.eb());
        contentValues.put("rit", stVar.re());
        contentValues.put("update_time", stVar.k());
        if (z2) {
            com.byazt.ma.st.update(jf.getContext(), "ugen_template", contentValues, "id=?", new String[]{stVar.st()});
        } else {
            com.byazt.ma.st.insert(jf.getContext(), "ugen_template", contentValues);
        }
        synchronized (this.l) {
            this.k.put(stVar.st(), stVar);
        }
        if (z) {
            return;
        }
        try {
            if (this.eb == null) {
                this.eb = new ConcurrentHashMap<>();
            }
            com.byazt.oq.l lVar = new com.byazt.oq.l(stVar.re(), stVar.st(), stVar.ix());
            this.eb.put(stVar.st(), lVar);
            if (r3 != null) {
                com.byazt.eb.ix.st().delete(r3, lVar.ix(), true);
            }
            com.byazt.eb.ix.st().update(stVar.re(), lVar, true);
        } catch (Throwable unused2) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x00cb, code lost:
    
        if (r1 != null) goto L48;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.Set<com.byazt.bo.st> st(java.lang.String r10) {
        /*
            r9 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r10)
            if (r0 == 0) goto L8
            r10 = 0
            return r10
        L8:
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            android.content.Context r1 = com.byazt.hv.jf.getContext()
            java.lang.String r2 = "ugen_template"
            java.lang.String r4 = "rit=?"
            java.lang.String[] r5 = new java.lang.String[]{r10}
            r7 = 0
            r8 = 0
            r3 = 0
            r6 = 0
            android.database.Cursor r1 = com.byazt.ma.st.query(r1, r2, r3, r4, r5, r6, r7, r8)
            if (r1 == 0) goto Lcb
            boolean r2 = r1.moveToFirst()     // Catch: java.lang.Throwable -> L4e
            if (r2 == 0) goto Lcb
        L29:
            java.lang.String r2 = "id"
            int r2 = r1.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L4e
            r3 = -1
            if (r2 == r3) goto Lb4
            java.lang.String r2 = r1.getString(r2)     // Catch: java.lang.Throwable -> L4e
            boolean r4 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> L4e
            if (r4 != 0) goto Lb4
            java.lang.Object r4 = r9.l     // Catch: java.lang.Throwable -> L4e
            monitor-enter(r4)     // Catch: java.lang.Throwable -> L4e
            android.util.LruCache<java.lang.String, com.byazt.bo.st> r5 = r9.k     // Catch: java.lang.Throwable -> Lb1
            java.lang.Object r5 = r5.get(r2)     // Catch: java.lang.Throwable -> Lb1
            com.byazt.bo.st r5 = (com.byazt.bo.st) r5     // Catch: java.lang.Throwable -> Lb1
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lb1
            if (r5 == 0) goto L50
            r0.add(r5)     // Catch: java.lang.Throwable -> L4e
            goto Lb4
        L4e:
            r10 = move-exception
            goto Lbb
        L50:
            com.byazt.bo.st r4 = new com.byazt.bo.st     // Catch: java.lang.Throwable -> L4e
            r4.<init>()     // Catch: java.lang.Throwable -> L4e
            java.lang.String r5 = "data"
            int r5 = r1.getColumnIndex(r5)     // Catch: java.lang.Throwable -> L4e
            if (r5 == r3) goto Lb4
            java.lang.String r5 = r1.getString(r5)     // Catch: java.lang.Throwable -> L4e
            boolean r6 = android.text.TextUtils.isEmpty(r5)     // Catch: java.lang.Throwable -> L4e
            if (r6 != 0) goto Lb4
            r4.k(r5)     // Catch: java.lang.Throwable -> L4e
            r4.st(r2)     // Catch: java.lang.Throwable -> L4e
            r4.eb(r10)     // Catch: java.lang.Throwable -> L4e
            java.lang.String r5 = "md5"
            int r5 = r1.getColumnIndex(r5)     // Catch: java.lang.Throwable -> L4e
            java.lang.String r6 = "url"
            int r6 = r1.getColumnIndex(r6)     // Catch: java.lang.Throwable -> L4e
            java.lang.String r7 = "update_time"
            int r7 = r1.getColumnIndex(r7)     // Catch: java.lang.Throwable -> L4e
            if (r5 == r3) goto L8b
            java.lang.String r5 = r1.getString(r5)     // Catch: java.lang.Throwable -> L4e
            r4.ix(r5)     // Catch: java.lang.Throwable -> L4e
        L8b:
            if (r6 == r3) goto L94
            java.lang.String r5 = r1.getString(r6)     // Catch: java.lang.Throwable -> L4e
            r4.l(r5)     // Catch: java.lang.Throwable -> L4e
        L94:
            if (r7 == r3) goto La1
            long r5 = r1.getLong(r7)     // Catch: java.lang.Throwable -> L4e
            java.lang.Long r3 = java.lang.Long.valueOf(r5)     // Catch: java.lang.Throwable -> L4e
            r4.st(r3)     // Catch: java.lang.Throwable -> L4e
        La1:
            r0.add(r4)     // Catch: java.lang.Throwable -> L4e
            java.lang.Object r3 = r9.l     // Catch: java.lang.Throwable -> L4e
            monitor-enter(r3)     // Catch: java.lang.Throwable -> L4e
            android.util.LruCache<java.lang.String, com.byazt.bo.st> r5 = r9.k     // Catch: java.lang.Throwable -> Lae
            r5.put(r2, r4)     // Catch: java.lang.Throwable -> Lae
            monitor-exit(r3)     // Catch: java.lang.Throwable -> Lae
            goto Lb4
        Lae:
            r10 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> Lae
            throw r10     // Catch: java.lang.Throwable -> L4e
        Lb1:
            r10 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lb1
            throw r10     // Catch: java.lang.Throwable -> L4e
        Lb4:
            boolean r2 = r1.moveToNext()     // Catch: java.lang.Throwable -> L4e
            if (r2 != 0) goto L29
            goto Lcb
        Lbb:
            java.lang.String r2 = "UGTmplDbHelper"
            java.lang.String r3 = "getUgenTemplateFormRit error"
            com.byazt.hd.ax.l(r2, r3, r10)     // Catch: java.lang.Throwable -> Lc6
        Lc2:
            r1.close()
            goto Lce
        Lc6:
            r10 = move-exception
            r1.close()
            throw r10
        Lcb:
            if (r1 == 0) goto Lce
            goto Lc2
        Lce:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.bo.l.st(java.lang.String):java.util.Set");
    }

    public void st(Set<String> set) {
        if (set == null || set.isEmpty()) {
            return;
        }
        String[] strArr = (String[]) set.toArray(new String[set.size()]);
        if (strArr.length > 0) {
            for (int i = 0; i < strArr.length; i++) {
                l(strArr[i]);
                com.byazt.ma.st.delete(jf.getContext(), "ugen_template", "id=?", new String[]{strArr[i]});
                ix(strArr[i]);
            }
        }
    }
}
