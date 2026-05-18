package com.byazt.v;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.byazt.id.lg;
import com.byazt.id.mi;
import com.byazt.t.k;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;

@com.byazt.od.st(st = {0, 1, 98, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l extends com.byazt.v.st {
    public volatile float dm;
    public final ReentrantReadWriteLock.WriteLock eb;
    public final LinkedHashMap<String, File> ix = new LinkedHashMap<>(0, 0.75f, true);
    public final ReentrantReadWriteLock.ReadLock k;
    public final ReentrantReadWriteLock l;
    public final ix lg;
    public final Runnable m;
    public volatile long mi;
    public final Set<st> re;
    public final File st;
    public final Handler v;

    @com.byazt.od.st(st = {0, 1, 98, 877})
    public static final class ix {
        public final Map<String, Integer> st;

        private ix() {
            this.st = new HashMap();
        }

        public synchronized void ix(String str) {
            Integer num;
            if (!TextUtils.isEmpty(str) && (num = this.st.get(str)) != null) {
                if (num.intValue() == 1) {
                    this.st.remove(str);
                    return;
                }
                this.st.put(str, Integer.valueOf(num.intValue() - 1));
            }
        }

        public synchronized boolean l(String str) {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            return this.st.containsKey(str);
        }

        public synchronized void st(String str) {
            if (!TextUtils.isEmpty(str)) {
                Integer num = this.st.get(str);
                if (num == null) {
                    this.st.put(str, 1);
                    return;
                }
                this.st.put(str, Integer.valueOf(num.intValue() + 1));
            }
        }
    }

    public interface st {
        void st(String str);

        void st(Set<String> set);
    }

    public l(File file) throws IOException {
        String str;
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.l = reentrantReadWriteLock;
        this.k = reentrantReadWriteLock.readLock();
        this.eb = reentrantReadWriteLock.writeLock();
        this.re = Collections.newSetFromMap(new ConcurrentHashMap());
        this.mi = 104857600L;
        this.dm = 0.5f;
        this.lg = new ix();
        this.m = new Runnable() { // from class: com.byazt.v.l.1
            @Override // java.lang.Runnable
            public void run() {
                mi.ix(new lg("cleanupCmd", 1) { // from class: com.byazt.v.l.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        l lVar = l.this;
                        lVar.ix(lVar.mi);
                    }
                });
            }
        };
        this.v = new Handler(Looper.getMainLooper());
        if (file != null && file.exists() && file.isDirectory() && file.canRead() && file.canWrite()) {
            this.st = file;
            mi.ix(new lg("DiskLruCache", 5) { // from class: com.byazt.v.l.2
                @Override // java.lang.Runnable
                public void run() {
                    l.this.ix();
                }
            });
            return;
        }
        if (file == null) {
            str = " dir null";
        } else {
            str = "exists: " + file.exists() + ", isDirectory: " + file.isDirectory() + ", canRead: " + file.canRead() + ", canWrite: " + file.canWrite();
        }
        throw new IOException("dir error!  ".concat(String.valueOf(str)));
    }

    private void l() {
        this.v.removeCallbacks(this.m);
        this.v.postDelayed(this.m, 10000L);
    }

    @Override // com.byazt.v.st
    public File k(String str) {
        if (!this.k.tryLock()) {
            return null;
        }
        File file = this.ix.get(str);
        this.k.unlock();
        return file;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix() {
        this.eb.lock();
        try {
            File[] listFiles = this.st.listFiles();
            if (listFiles != null && listFiles.length > 0) {
                final HashMap hashMap = new HashMap(listFiles.length);
                ArrayList arrayList = new ArrayList(listFiles.length);
                for (File file : listFiles) {
                    if (file.isFile()) {
                        arrayList.add(file);
                        hashMap.put(file, Long.valueOf(file.lastModified()));
                    }
                }
                Collections.sort(arrayList, new Comparator<File>() { // from class: com.byazt.v.l.3
                    @Override // java.util.Comparator
                    /* renamed from: st, reason: merged with bridge method [inline-methods] */
                    public int compare(File file2, File file3) {
                        long longValue = ((Long) hashMap.get(file2)).longValue() - ((Long) hashMap.get(file3)).longValue();
                        if (longValue < 0) {
                            return -1;
                        }
                        return longValue > 0 ? 1 : 0;
                    }
                });
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    File file2 = (File) it.next();
                    this.ix.put(st(file2), file2);
                }
            }
            this.eb.unlock();
            l();
        } catch (Throwable th) {
            this.eb.unlock();
            throw th;
        }
    }

    @Override // com.byazt.v.st
    public File l(String str) {
        this.k.lock();
        File file = this.ix.get(str);
        this.k.unlock();
        if (file != null) {
            return file;
        }
        File file2 = new File(this.st, str);
        this.eb.lock();
        this.ix.put(str, file2);
        this.eb.unlock();
        Iterator<st> it = this.re.iterator();
        while (it.hasNext()) {
            it.next().st(str);
        }
        l();
        return file2;
    }

    public void st(st stVar) {
        if (stVar != null) {
            this.re.add(stVar);
        }
    }

    public void st(long j) {
        this.mi = j;
        l();
    }

    public void st() {
        com.byazt.t.l.st().ix();
        Context context = k.getContext();
        if (context != null) {
            com.byazt.f.l.st(context).st(0);
        }
        this.v.removeCallbacks(this.m);
        mi.ix(new lg("clear", 1) { // from class: com.byazt.v.l.4
            @Override // java.lang.Runnable
            public void run() {
                l.this.ix(0L);
            }
        });
    }

    @Override // com.byazt.v.st
    public void st(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.lg.st(str);
    }

    private String st(File file) {
        return file.getName();
    }

    @Override // com.byazt.v.st
    public void ix(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.lg.ix(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e5 A[LOOP:3: B:39:0x00df->B:41:0x00e5, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void ix(long r13) {
        /*
            Method dump skipped, instructions count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.v.l.ix(long):void");
    }
}
