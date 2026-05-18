package com.opos.cmn.func.dl.base.a.a;

import com.opos.cmn.func.dl.base.exception.DlException;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class e implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public volatile boolean f7437a;
    Map<Integer, RandomAccessFile> b = new ConcurrentHashMap();
    BlockingQueue<a> c = new ArrayBlockingQueue(200);
    private d d;

    public e(d dVar) {
        this.d = dVar;
    }

    public final int a() {
        return this.c.size();
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x0112, code lost:
    
        if (r2 == null) goto L59;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.cmn.func.dl.base.a.a.e.run():void");
    }

    public final void a(int i) {
        try {
            com.opos.cmn.func.dl.base.i.a.a(this.b.remove(Integer.valueOf(i)));
        } catch (Throwable unused) {
        }
    }

    public final void a(a aVar) {
        int i = aVar.b;
        if (this.b.get(Integer.valueOf(i)) == null) {
            com.opos.cmn.func.dl.base.a.c a2 = this.d.a(i);
            if (a2 == null || a2.b.a() != 3) {
                return;
            }
            try {
                File file = a2.f7440a.j;
                if (!com.opos.cmn.an.e.b.a.a(file)) {
                    com.opos.cmn.func.dl.base.i.a.a(file);
                }
                this.b.put(Integer.valueOf(i), new RandomAccessFile(file, "rw"));
            } catch (Exception e) {
                boolean a3 = com.opos.cmn.func.dl.base.i.a.a(this.d.c);
                com.opos.cmn.an.f.a.d("BlockWriteRunnbale", "create tempFile failed!hasStorage=".concat(String.valueOf(a3)), e);
                throw new DlException(a3 ? 1000 : 1008, e);
            }
        }
        try {
            this.c.put(aVar);
        } catch (InterruptedException e2) {
            com.opos.cmn.an.f.a.c("BlockWriteRunnbale", "addBuffer interrupt!", e2);
        }
    }
}
