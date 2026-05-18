package com.byazt.gt;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.gt.l;
import com.byazt.hd.ax;
import com.byazt.juy.g;
import com.byazt.kwm.lg;
import com.byazt.yon.DownloadInfo;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONArray;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_AUDIO_FIRSTSEG_CONNECT_TIME, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class eb extends l.st implements g {
    public static volatile SQLiteDatabase ix;
    public mi eb;
    public mi k;
    public mi l;
    public volatile boolean re;
    public ix st;

    public eb() {
        this(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dm() {
        if (ix == null) {
            synchronized (eb.class) {
                try {
                    if (ix == null) {
                        try {
                            ix = st.st().getWritableDatabase();
                            this.l = new mi(ix, "downloader", com.byazt.oqj.l.st, com.byazt.oqj.l.ix);
                            this.k = new mi(ix, "downloadChunk", com.byazt.oqj.l.l, com.byazt.oqj.l.k);
                            this.eb = new mi(ix, "segments", com.byazt.oqj.l.eb, com.byazt.oqj.l.re);
                        } catch (Throwable th) {
                            ax.st(th);
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    private void lg() {
        ix.beginTransaction();
    }

    private void m() {
        try {
            if (ix == null || !ix.inTransaction()) {
                return;
            }
            ix.endTransaction();
        } catch (Throwable th) {
            ax.st(th);
        }
    }

    private void update(final int i, final ContentValues contentValues) {
        dm();
        if (ix == null) {
            return;
        }
        com.byazt.juy.l.l(new Runnable() { // from class: com.byazt.gt.eb.3
            @Override // java.lang.Runnable
            public void run() {
                eb.this.st(i, contentValues);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void v() {
        try {
            lg();
            ix.delete("downloader", null, null);
            ix.delete("downloadChunk", null, null);
            ix.setTransactionSuccessful();
        } catch (Throwable th) {
            try {
                ax.st(th);
            } finally {
                m();
            }
        }
    }

    @Override // com.byazt.gt.l, com.byazt.juy.m
    public boolean eb() {
        return false;
    }

    @Override // com.byazt.gt.l, com.byazt.juy.m
    public List<DownloadInfo> ix() {
        return null;
    }

    @Override // com.byazt.gt.l, com.byazt.juy.m
    public List<DownloadInfo> k(String str) {
        return null;
    }

    @Override // com.byazt.gt.l, com.byazt.juy.m
    public List<DownloadInfo> l(String str) {
        return null;
    }

    @Override // com.byazt.gt.l, com.byazt.juy.m
    public DownloadInfo mi(int i) {
        return null;
    }

    @Override // com.byazt.gt.l, com.byazt.juy.m
    public boolean re(final int i) {
        com.byazt.juy.l.l(new Runnable() { // from class: com.byazt.gt.eb.11
            @Override // java.lang.Runnable
            public void run() {
                eb.this.eb(i);
                eb.this.k(i);
                eb.this.t(i);
            }
        });
        return true;
    }

    @Override // com.byazt.juy.m
    public Map<Long, lg> sl(int i) {
        Cursor cursor;
        dm();
        if (ix != null) {
            try {
                cursor = ix.rawQuery(String.format("SELECT * FROM %s WHERE %s = ?", "segments", "_id"), new String[]{Integer.toString(i)});
            } catch (Throwable th) {
                th = th;
                cursor = null;
            }
            try {
                if (cursor.moveToNext()) {
                    int columnIndex = cursor.getColumnIndex("info");
                    String string = columnIndex >= 0 ? cursor.getString(columnIndex) : null;
                    HashMap hashMap = new HashMap();
                    JSONArray jSONArray = new JSONArray(string);
                    for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                        lg lgVar = new lg(jSONArray.getJSONObject(i2));
                        hashMap.put(Long.valueOf(lgVar.l()), lgVar);
                    }
                    com.byazt.eox.re.st(cursor);
                    return hashMap;
                }
                com.byazt.eox.re.st(cursor);
            } catch (Throwable th2) {
                th = th2;
                try {
                    ax.st(th);
                    com.byazt.eox.re.st(cursor);
                    return null;
                } catch (Throwable th3) {
                    com.byazt.eox.re.st(cursor);
                    throw th3;
                }
            }
        }
        return null;
    }

    @Override // com.byazt.gt.l, com.byazt.juy.m
    public void st(int i, List<com.byazt.yon.ix> list) {
    }

    @Override // com.byazt.juy.m
    public void t(int i) {
        dm();
        if (ix == null) {
            return;
        }
        try {
            st(i, this.eb.ix());
        } catch (Throwable th) {
            ax.st(th);
        }
    }

    public eb(boolean z) {
        this.st = null;
        if (z) {
            this.re = false;
            st();
        }
    }

    @Override // com.byazt.gt.l, com.byazt.juy.m
    public boolean eb(int i) {
        mi miVar;
        dm();
        if (ix != null && (miVar = this.l) != null) {
            try {
                st(i, miVar.ix());
                return true;
            } catch (Throwable th) {
                ax.st(th);
            }
        }
        return false;
    }

    @Override // com.byazt.gt.l, com.byazt.juy.m
    public List<DownloadInfo> ix(String str) {
        return null;
    }

    @Override // com.byazt.gt.l, com.byazt.juy.m
    public DownloadInfo lg(int i) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) 1);
        update(i, contentValues);
        return null;
    }

    @Override // com.byazt.gt.l, com.byazt.juy.m
    public void ix(DownloadInfo downloadInfo) {
    }

    @Override // com.byazt.gt.l, com.byazt.juy.m
    public void k(final int i) {
        dm();
        if (ix == null || this.k == null) {
            return;
        }
        com.byazt.juy.l.l(new Runnable() { // from class: com.byazt.gt.eb.4
            @Override // java.lang.Runnable
            public void run() {
                try {
                    eb.this.st(i, eb.this.k.ix());
                } catch (Throwable th) {
                    ax.st(th);
                }
            }
        });
    }

    @Override // com.byazt.gt.l, com.byazt.juy.m
    public List<com.byazt.yon.ix> l(int i) {
        ArrayList arrayList = new ArrayList();
        dm();
        if (ix != null) {
            Cursor cursor = null;
            try {
                cursor = ix.rawQuery(String.format("SELECT * FROM %s WHERE %s = ?", "downloadChunk", "_id"), new String[]{Integer.toString(i)});
                while (cursor.moveToNext()) {
                    arrayList.add(new com.byazt.yon.ix(cursor));
                }
                com.byazt.eox.re.st(cursor);
            } catch (Throwable th) {
                try {
                    ax.st(th);
                    com.byazt.eox.re.st(cursor);
                } catch (Throwable th2) {
                    com.byazt.eox.re.st(cursor);
                    throw th2;
                }
            }
        }
        return arrayList;
    }

    @Override // com.byazt.gt.l, com.byazt.juy.m
    public DownloadInfo m(int i) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) (-7));
        update(i, contentValues);
        return null;
    }

    @Override // com.byazt.gt.l, com.byazt.juy.m
    public DownloadInfo ix(int i) {
        Cursor cursor;
        dm();
        if (ix != null) {
            try {
                cursor = ix.rawQuery(String.format("SELECT * FROM %s WHERE %s = ?", "downloader", "_id"), new String[]{Integer.toString(i)});
            } catch (Throwable th) {
                th = th;
                cursor = null;
            }
            try {
                if (cursor.moveToNext()) {
                    DownloadInfo downloadInfo = new DownloadInfo(cursor);
                    com.byazt.eox.re.st(cursor);
                    return downloadInfo;
                }
                com.byazt.eox.re.st(cursor);
            } catch (Throwable th2) {
                th = th2;
                try {
                    ax.st(th);
                    com.byazt.eox.re.st(cursor);
                    return null;
                } catch (Throwable th3) {
                    com.byazt.eox.re.st(cursor);
                    throw th3;
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void k(DownloadInfo downloadInfo) {
        if (downloadInfo == null) {
            return;
        }
        try {
            if (!st(downloadInfo.getId())) {
                l(downloadInfo);
                return;
            }
            mi miVar = this.l;
            if (miVar == null) {
                return;
            }
            try {
                ix(downloadInfo, miVar.l());
            } catch (Throwable th) {
                ax.st(th);
            }
        } catch (Throwable th2) {
            ax.st(th2);
        }
    }

    @Override // com.byazt.gt.l
    public DownloadInfo eb(int i, long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) (-4));
        contentValues.put("curBytes", Long.valueOf(j));
        update(i, contentValues);
        return null;
    }

    @Override // com.byazt.gt.l, com.byazt.juy.m
    public DownloadInfo dm(int i) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) 5);
        contentValues.put("isFirstDownload", (Integer) 0);
        update(i, contentValues);
        return null;
    }

    @Override // com.byazt.juy.m
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public ArrayList<lg> ax(int i) {
        Map<Long, lg> sl = sl(i);
        if (sl == null || sl.isEmpty()) {
            return null;
        }
        return new ArrayList<>(sl.values());
    }

    @Override // com.byazt.gt.l
    public void st() {
        st(new SparseArray<>(), new SparseArray<>(), (k) null);
    }

    private void l(final DownloadInfo downloadInfo) {
        dm();
        if (ix == null || this.l == null) {
            return;
        }
        com.byazt.juy.l.l(new Runnable() { // from class: com.byazt.gt.eb.9
            @Override // java.lang.Runnable
            public void run() {
                try {
                    eb ebVar = eb.this;
                    ebVar.st(downloadInfo, ebVar.l.st());
                } catch (Throwable th) {
                    ax.st(th);
                }
            }
        });
    }

    @Override // com.byazt.gt.l, com.byazt.juy.m
    public void ix(com.byazt.yon.ix ixVar) {
        st(ixVar);
    }

    @Override // com.byazt.juy.g
    public void st(final SparseArray<DownloadInfo> sparseArray, final SparseArray<List<com.byazt.yon.ix>> sparseArray2, final k kVar) {
        try {
            Runnable runnable = new Runnable() { // from class: com.byazt.gt.eb.1
                /* JADX WARN: Code restructure failed: missing block: B:140:0x027d, code lost:
                
                    if (r0 == null) goto L86;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:146:0x0286, code lost:
                
                    if (r0 == null) goto L86;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:185:0x0341, code lost:
                
                    if (r0 == null) goto L170;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:186:0x0343, code lost:
                
                    r0.st();
                    r18.k.re = true;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:187:0x034b, code lost:
                
                    r18.k.st(r2, r3);
                 */
                /* JADX WARN: Code restructure failed: missing block: B:188:0x035d, code lost:
                
                    throw r0;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:194:0x035a, code lost:
                
                    if (r0 == null) goto L170;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:89:0x01a9, code lost:
                
                    if (r0 != null) goto L85;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:90:0x01ab, code lost:
                
                    r0.st();
                    r18.k.re = true;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:91:0x01b3, code lost:
                
                    r18.k.st(r2, r3);
                 */
                /* JADX WARN: Code restructure failed: missing block: B:92:0x01bc, code lost:
                
                    return;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:98:0x01c2, code lost:
                
                    if (r0 == null) goto L86;
                 */
                /* JADX WARN: Removed duplicated region for block: B:34:0x00dd A[SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:47:0x00cd A[SYNTHETIC] */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public void run() {
                    /*
                        Method dump skipped, instructions count: 888
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.byazt.gt.eb.AnonymousClass1.run():void");
                }
            };
            ExecutorService f = com.byazt.juy.l.f();
            if (f != null) {
                f.execute(runnable);
            }
        } catch (Throwable th) {
            ax.st(th);
        }
    }

    private void ix(DownloadInfo downloadInfo, SQLiteStatement sQLiteStatement) {
        if (downloadInfo == null || sQLiteStatement == null) {
            return;
        }
        try {
            synchronized (sQLiteStatement) {
                downloadInfo.bindValue(sQLiteStatement);
                sQLiteStatement.bindLong(downloadInfo.getBindValueCount() + 1, downloadInfo.getId());
                sQLiteStatement.execute();
            }
        } catch (Throwable th) {
            ax.st(th);
        }
    }

    @Override // com.byazt.gt.l, com.byazt.juy.m
    public DownloadInfo k(int i, long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) (-2));
        contentValues.put("curBytes", Long.valueOf(j));
        update(i, contentValues);
        return null;
    }

    @Override // com.byazt.gt.l, com.byazt.juy.m
    public void l() {
        dm();
        if (ix == null) {
            return;
        }
        com.byazt.juy.l.l(new Runnable() { // from class: com.byazt.gt.eb.2
            @Override // java.lang.Runnable
            public void run() {
                eb.this.v();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(List<DownloadInfo> list) {
        if (list == null) {
            return;
        }
        try {
            for (DownloadInfo downloadInfo : list) {
                if (downloadInfo != null && downloadInfo.isSavePathRedirected()) {
                    com.byazt.eox.re.ix(downloadInfo);
                }
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.byazt.gt.l, com.byazt.juy.m
    public boolean k() {
        return this.re;
    }

    @Override // com.byazt.gt.l, com.byazt.juy.m
    public DownloadInfo l(int i, long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) (-3));
        contentValues.put("curBytes", Long.valueOf(j));
        contentValues.put("isFirstDownload", (Integer) 0);
        contentValues.put("isFirstSuccess", (Integer) 0);
        update(i, contentValues);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(List<DownloadInfo> list, List<Integer> list2, SparseArray<DownloadInfo> sparseArray, SparseArray<DownloadInfo> sparseArray2, SparseArray<List<com.byazt.yon.ix>> sparseArray3) {
        int size = sparseArray.size();
        if (size < 0 || ix == null) {
            return;
        }
        synchronized (ix) {
            try {
                lg();
                if (!list.isEmpty()) {
                    if (com.byazt.ytr.st.l().st("clear_invalid_task_error")) {
                        String[] strArr = new String[list.size()];
                        for (int i = 0; i < list.size(); i++) {
                            strArr[i] = String.valueOf(list.get(i));
                        }
                        String str = "CAST(_id AS TEXT) IN (" + new String(new char[list.size() - 1]).replace("\u0000", "?,") + "?)";
                        ix.delete("downloader", str, strArr);
                        ix.delete("downloadChunk", str, strArr);
                    } else {
                        String join = TextUtils.join(", ", list2);
                        ix.delete("downloader", "_id IN (?)", new String[]{join});
                        ix.delete("downloadChunk", "_id IN (?)", new String[]{join});
                    }
                }
                for (int i2 = 0; i2 < size; i2++) {
                    int keyAt = sparseArray.keyAt(i2);
                    DownloadInfo downloadInfo = sparseArray.get(keyAt);
                    ix.delete("downloader", "_id = ?", new String[]{String.valueOf(keyAt)});
                    ix.insert("downloader", null, downloadInfo.toContentValues());
                    if (downloadInfo.getChunkCount() > 1) {
                        List<com.byazt.yon.ix> l = l(keyAt);
                        if (l.size() > 0) {
                            ix.delete("downloadChunk", "_id = ?", new String[]{String.valueOf(keyAt)});
                            for (com.byazt.yon.ix ixVar : l) {
                                ixVar.ix(downloadInfo.getId());
                                ix.insert("downloadChunk", null, ixVar.st());
                            }
                        }
                    }
                }
                if (sparseArray2 != null && sparseArray3 != null) {
                    int size2 = sparseArray2.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        int id = sparseArray2.valueAt(i3).getId();
                        List<com.byazt.yon.ix> st = com.byazt.eox.re.st(l(id));
                        if (st != null && st.size() > 0) {
                            sparseArray3.put(id, st);
                        }
                    }
                }
                ix.setTransactionSuccessful();
            } finally {
                try {
                } finally {
                }
            }
        }
    }

    @Override // com.byazt.gt.l, com.byazt.juy.m
    public DownloadInfo ix(int i, long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) (-1));
        contentValues.put("curBytes", Long.valueOf(j));
        if (j > 0) {
            contentValues.put("isFirstDownload", (Integer) 0);
        }
        update(i, contentValues);
        return null;
    }

    @Override // com.byazt.gt.l, com.byazt.juy.m
    public void ix(int i, List<com.byazt.yon.ix> list) {
        try {
            k(i);
            if (list != null) {
                for (com.byazt.yon.ix ixVar : list) {
                    if (ixVar != null) {
                        st(ixVar);
                        if (ixVar.re()) {
                            Iterator<com.byazt.yon.ix> it = ixVar.mi().iterator();
                            while (it.hasNext()) {
                                st(it.next());
                            }
                        }
                    }
                }
            }
        } catch (Throwable th) {
            ax.st(th);
        }
    }

    @Override // com.byazt.gt.l
    public boolean st(int i) {
        try {
            return ix(i) != null;
        } catch (Throwable th) {
            ax.st(th);
            return false;
        }
    }

    @Override // com.byazt.gt.l, com.byazt.juy.m
    public List<DownloadInfo> st(String str) {
        dm();
        ArrayList arrayList = new ArrayList();
        if (ix != null) {
            Cursor cursor = null;
            try {
                cursor = ix.rawQuery(String.format("SELECT * FROM %s WHERE %s = ?", "downloader", "url"), new String[]{str});
                if (cursor.moveToNext()) {
                    arrayList.add(new DownloadInfo(cursor));
                }
                com.byazt.eox.re.st(cursor);
            } catch (Throwable th) {
                try {
                    ax.st(th);
                    com.byazt.eox.re.st(cursor);
                } catch (Throwable th2) {
                    com.byazt.eox.re.st(cursor);
                    throw th2;
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(int i, SQLiteStatement sQLiteStatement) {
        if (sQLiteStatement == null) {
            return;
        }
        try {
            synchronized (sQLiteStatement) {
                sQLiteStatement.bindLong(1, i);
                sQLiteStatement.execute();
            }
        } catch (Throwable th) {
            ax.st(th);
        }
    }

    @Override // com.byazt.gt.l, com.byazt.juy.m
    public void st(final com.byazt.yon.ix ixVar) {
        dm();
        if (ix == null || this.k == null) {
            return;
        }
        com.byazt.juy.l.l(new Runnable() { // from class: com.byazt.gt.eb.5
            @Override // java.lang.Runnable
            public void run() {
                try {
                    eb.this.st(ixVar, eb.this.k.st());
                } catch (Throwable th) {
                    ax.st(th);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(DownloadInfo downloadInfo, SQLiteStatement sQLiteStatement) {
        if (downloadInfo == null || sQLiteStatement == null) {
            return;
        }
        try {
            synchronized (sQLiteStatement) {
                downloadInfo.bindValue(sQLiteStatement);
                sQLiteStatement.executeInsert();
            }
        } catch (Throwable th) {
            ax.st(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(com.byazt.yon.ix ixVar, SQLiteStatement sQLiteStatement) {
        if (ixVar == null || sQLiteStatement == null) {
            return;
        }
        try {
            synchronized (sQLiteStatement) {
                ixVar.st(sQLiteStatement);
                sQLiteStatement.executeInsert();
            }
        } catch (Throwable th) {
            ax.st(th);
        }
    }

    @Override // com.byazt.gt.l, com.byazt.juy.m
    public void st(final int i, final int i2, final long j) {
        dm();
        if (i == 0 || i2 < 0 || j < 0 || ix == null || this.k == null) {
            return;
        }
        com.byazt.juy.l.l(new Runnable() { // from class: com.byazt.gt.eb.6
            @Override // java.lang.Runnable
            public void run() {
                try {
                    eb.this.st(i, i2, j, eb.this.k.l());
                } catch (Throwable th) {
                    ax.st(th);
                }
            }
        });
    }

    @Override // com.byazt.gt.l, com.byazt.juy.m
    public void st(final int i, final int i2, final int i3, final long j) {
        dm();
        if (i == 0 || i2 < 0 || i3 < 0 || j < 0 || ix == null || this.k == null) {
            return;
        }
        com.byazt.juy.l.l(new Runnable() { // from class: com.byazt.gt.eb.7
            @Override // java.lang.Runnable
            public void run() {
                try {
                    eb.this.st(i, i2, i3, j, eb.this.k.l());
                } catch (Throwable th) {
                    ax.st(th);
                }
            }
        });
    }

    @Override // com.byazt.gt.l, com.byazt.juy.m
    public void st(final int i, final int i2, final int i3, final int i4) {
        dm();
        if (i == 0 || i3 < 0 || i4 == i2 || i4 < 0 || ix == null || this.k == null) {
            return;
        }
        com.byazt.juy.l.l(new Runnable() { // from class: com.byazt.gt.eb.8
            @Override // java.lang.Runnable
            public void run() {
                try {
                    eb.this.st(i, i2, i3, i4, eb.this.k.l());
                } catch (Throwable th) {
                    ax.st(th);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(int i, int i2, int i3, int i4, SQLiteStatement sQLiteStatement) {
        try {
            synchronized (sQLiteStatement) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("chunkIndex", Integer.valueOf(i4));
                ix.update("downloadChunk", contentValues, "_id = ? AND chunkIndex = ? AND hostChunkIndex = ?", new String[]{Integer.toString(i), Integer.toString(i2), Integer.toString(i3)});
            }
        } catch (Throwable th) {
            ax.st(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(int i, int i2, long j, SQLiteStatement sQLiteStatement) {
        try {
            synchronized (sQLiteStatement) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("curOffset", Long.valueOf(j));
                ix.update("downloadChunk", contentValues, "_id = ? AND chunkIndex = ?", new String[]{Integer.toString(i), Integer.toString(i2)});
            }
        } catch (Throwable th) {
            ax.st(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(int i, int i2, int i3, long j, SQLiteStatement sQLiteStatement) {
        try {
            synchronized (sQLiteStatement) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("curOffset", Long.valueOf(j));
                ix.update("downloadChunk", contentValues, "_id = ? AND chunkIndex = ? AND hostChunkIndex = ?", new String[]{Integer.toString(i), Integer.toString(i2), Integer.toString(i3)});
            }
        } catch (Throwable th) {
            ax.st(th);
        }
    }

    @Override // com.byazt.gt.l, com.byazt.juy.m
    public DownloadInfo st(int i, int i2) {
        dm();
        if (ix == null) {
            return null;
        }
        int i3 = 10;
        while (ix.isDbLockedByCurrentThread() && i3 - 1 >= 0) {
            try {
                try {
                    Thread.sleep(5L);
                } catch (Throwable th) {
                    ax.st(th);
                }
            } catch (Throwable th2) {
                ax.st(th2);
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("chunkCount", Integer.valueOf(i2));
        ix.update("downloader", contentValues, "_id = ? ", new String[]{Integer.toString(i)});
        return null;
    }

    @Override // com.byazt.gt.l, com.byazt.juy.m
    public boolean st(final DownloadInfo downloadInfo) {
        dm();
        if (downloadInfo == null || ix == null) {
            return false;
        }
        com.byazt.juy.l.l(new Runnable() { // from class: com.byazt.gt.eb.10
            @Override // java.lang.Runnable
            public void run() {
                eb.this.k(downloadInfo);
            }
        });
        return true;
    }

    @Override // com.byazt.gt.l, com.byazt.juy.m
    public DownloadInfo st(int i, long j, String str, String str2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) 3);
        contentValues.put("totalBytes", Long.valueOf(j));
        contentValues.put("eTag", str);
        if (!TextUtils.isEmpty(str2)) {
            contentValues.put("name", str2);
        }
        update(i, contentValues);
        return null;
    }

    @Override // com.byazt.gt.l, com.byazt.juy.m
    public DownloadInfo st(int i, long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) 4);
        contentValues.put("curBytes", Long.valueOf(j));
        update(i, contentValues);
        return null;
    }

    @Override // com.byazt.juy.m
    public boolean st(int i, Map<Long, lg> map) {
        long currentTimeMillis = System.currentTimeMillis();
        dm();
        if (ix == null) {
            return false;
        }
        JSONArray jSONArray = new JSONArray();
        try {
            for (Long l : map.keySet()) {
                l.longValue();
                jSONArray.put(map.get(l).v());
            }
        } catch (Throwable th) {
            ax.st(th);
        }
        SQLiteStatement k = this.eb.k();
        synchronized (k) {
            k.clearBindings();
            k.bindLong(1, i);
            k.bindString(2, jSONArray.toString());
            k.execute();
        }
        com.byazt.vej.st.ix("SqlDownloadCache", "updateSegments cost=" + com.byazt.eox.re.l(currentTimeMillis));
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(int i, ContentValues contentValues) {
        int i2 = 10;
        while (ix.isDbLockedByCurrentThread() && i2 - 1 >= 0) {
            try {
                try {
                    Thread.sleep(5L);
                } catch (Throwable th) {
                    ax.st(th);
                }
            } catch (Throwable th2) {
                ax.st(th2);
                return;
            }
        }
        try {
            ix.update("downloader", contentValues, "_id = ? ", new String[]{String.valueOf(i)});
        } catch (Throwable th3) {
            ax.st(th3);
        }
    }

    @Override // com.byazt.gt.l
    public void st(ix ixVar) {
        this.st = ixVar;
    }

    public void st(SparseArray<DownloadInfo> sparseArray, SparseArray<List<com.byazt.yon.ix>> sparseArray2) {
        try {
            HashMap st = com.byazt.eox.re.st(sparseArray);
            HashMap st2 = com.byazt.eox.re.st(sparseArray2);
            ix ixVar = this.st;
            if (ixVar != null) {
                ixVar.st(st, st2);
            }
        } catch (Throwable unused) {
        }
    }
}
