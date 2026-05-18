package com.opos.cmn.func.dl.base.a;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.opos.cmn.func.dl.base.DownloadRequest;
import com.opos.cmn.func.dl.base.a.a.f;
import com.opos.cmn.func.dl.base.e;
import com.opos.cmn.func.dl.base.exception.DlException;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class c implements d, Comparable<c> {
    private static final String d = "c";

    /* renamed from: a, reason: collision with root package name */
    public b f7440a;
    public com.opos.cmn.func.dl.base.g.a b;
    public f c;
    private Context e;
    private com.opos.cmn.func.dl.base.e.b f;
    private e g;
    private com.opos.cmn.func.dl.base.f.a h;
    private com.opos.cmn.func.dl.base.b.d i;
    private com.opos.cmn.func.dl.base.a.b.a j;
    private List<com.opos.cmn.func.dl.base.e.c> k;
    private com.opos.cmn.func.dl.base.a.a l;
    private CountDownLatch m;
    private Lock n = new ReentrantLock();
    private AtomicLong o = new AtomicLong(0);
    private List<com.opos.cmn.func.dl.base.a.a.c> p = new ArrayList();
    private long q;

    public class a implements f {
        public a() {
        }

        @Override // com.opos.cmn.func.dl.base.a.a.f
        public final void a() {
            File a2 = c.this.f7440a.a();
            if (!com.opos.cmn.an.e.b.a.a(c.this.f7440a.j, a2)) {
                com.opos.cmn.an.f.a.c(c.d, "Rename failed");
                throw new DlException(1004);
            }
            if (!com.opos.cmn.func.dl.base.i.a.a(c.this.f7440a.k, a2)) {
                long length = a2.length();
                long j = c.this.f7440a.k;
                com.opos.cmn.an.f.a.c(c.d, "Length check Failed!Server=" + j + ",local=" + length);
                throw new DlException(1010, String.valueOf(j), String.valueOf(length));
            }
            if (com.opos.cmn.func.dl.base.i.a.a(c.this.f7440a.d, a2)) {
                c.this.b.h();
                c.this.d();
                return;
            }
            String a3 = com.opos.cmn.an.b.c.a(a2);
            String str = c.this.f7440a.d;
            com.opos.cmn.an.f.a.c(c.d, "MD5 check Failed!Server=" + str + ",local=" + a3);
            throw new DlException(1005, String.valueOf(str), String.valueOf(a3));
        }

        @Override // com.opos.cmn.func.dl.base.a.a.f
        public final void b(com.opos.cmn.func.dl.base.a.a.a aVar) {
            int i = aVar.f7433a;
            if (c.this.k != null && i < c.this.k.size()) {
                ((com.opos.cmn.func.dl.base.e.c) c.this.k.get(i)).d += aVar.c;
                com.opos.cmn.func.dl.base.e.b g = c.this.g();
                g.e.a(g.d);
            }
            long a2 = c.this.j.a(c.this.f7440a.k, c.this.f7440a.l, c.this.q, c.this.f7440a.s.get(), c.this.g.b(), c.this.g.c(), c.this.g.d());
            if (a2 > 0) {
                c.this.b.a(a2);
            }
        }

        @Override // com.opos.cmn.func.dl.base.a.a.f
        public final void a(com.opos.cmn.func.dl.base.a.a.a aVar) {
            c.this.h.a().a(aVar);
        }

        @Override // com.opos.cmn.func.dl.base.a.a.f
        public final void a(com.opos.cmn.func.dl.base.e.c cVar) {
            com.opos.cmn.an.f.a.a(c.d, "url: " + c.this.f7440a.e + " finish a read thread! ThreadInfo=" + cVar.toString() + ",use time:" + (SystemClock.uptimeMillis() - c.this.q));
        }

        @Override // com.opos.cmn.func.dl.base.a.a.f
        public final void a(DlException dlException) {
            c.this.a(dlException);
        }
    }

    public c(DownloadRequest downloadRequest, com.opos.cmn.func.dl.base.f.a aVar) {
        this.h = aVar;
        e eVar = aVar.c;
        this.g = eVar;
        this.e = eVar.e();
        this.i = this.g.f();
        this.j = new com.opos.cmn.func.dl.base.a.b.b();
        this.c = new a();
        b bVar = new b(downloadRequest, this.g);
        this.f7440a = bVar;
        this.b = new com.opos.cmn.func.dl.base.g.a(bVar, this.h.d);
        this.l = new com.opos.cmn.func.dl.base.a.a(this.f7440a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.lang.Comparable
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public int compareTo(c cVar) {
        try {
            return cVar.f7440a.b - this.f7440a.b >= 0 ? 1 : -1;
        } catch (Exception unused) {
            return 1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x00e6 A[Catch: all -> 0x0069, Exception -> 0x006c, DlException -> 0x006f, TryCatch #3 {DlException -> 0x006f, Exception -> 0x006c, blocks: (B:3:0x0009, B:5:0x0022, B:8:0x002d, B:10:0x0041, B:12:0x004f, B:15:0x005a, B:17:0x0063, B:18:0x0072, B:20:0x0081, B:22:0x011a, B:23:0x0121, B:25:0x0127, B:27:0x0133, B:29:0x0147, B:32:0x0153, B:33:0x015e, B:35:0x0164, B:40:0x0178, B:46:0x0192, B:48:0x019b, B:49:0x0087, B:51:0x008f, B:52:0x0094, B:54:0x009c, B:55:0x00a1, B:63:0x00c6, B:66:0x00d1, B:69:0x00da, B:70:0x00dd, B:72:0x00e6, B:74:0x00ec, B:76:0x00f3, B:78:0x00fa, B:82:0x010c), top: B:2:0x0009, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x010c A[Catch: all -> 0x0069, Exception -> 0x006c, DlException -> 0x006f, TryCatch #3 {DlException -> 0x006f, Exception -> 0x006c, blocks: (B:3:0x0009, B:5:0x0022, B:8:0x002d, B:10:0x0041, B:12:0x004f, B:15:0x005a, B:17:0x0063, B:18:0x0072, B:20:0x0081, B:22:0x011a, B:23:0x0121, B:25:0x0127, B:27:0x0133, B:29:0x0147, B:32:0x0153, B:33:0x015e, B:35:0x0164, B:40:0x0178, B:46:0x0192, B:48:0x019b, B:49:0x0087, B:51:0x008f, B:52:0x0094, B:54:0x009c, B:55:0x00a1, B:63:0x00c6, B:66:0x00d1, B:69:0x00da, B:70:0x00dd, B:72:0x00e6, B:74:0x00ec, B:76:0x00f3, B:78:0x00fa, B:82:0x010c), top: B:2:0x0009, outer: #2 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void run() {
        /*
            Method dump skipped, instructions count: 446
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.cmn.func.dl.base.a.c.run():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        CountDownLatch countDownLatch = this.m;
        if (countDownLatch != null) {
            countDownLatch.countDown();
            this.m = null;
        }
    }

    private void e() {
        Iterator<com.opos.cmn.func.dl.base.a.a.c> it = this.p.iterator();
        while (it.hasNext()) {
            it.next().f7435a = true;
        }
        this.p.clear();
    }

    private void f() {
        this.i.b().remove(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized com.opos.cmn.func.dl.base.e.b g() {
        try {
            if (this.f == null) {
                this.f = new com.opos.cmn.func.dl.base.e.b(this.f7440a);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f;
    }

    public final void a() {
        this.b.f();
        d();
        e();
        f();
    }

    public final void b() {
        this.b.g();
        d();
        e();
        f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(DlException dlException) {
        com.opos.cmn.an.f.a.a(d, "dealError", (Throwable) dlException);
        this.b.a(dlException);
        com.opos.cmn.func.dl.base.exception.b.a(this.e).a(this.f7440a.e, dlException.a(), dlException.b(), dlException.c(), this.g);
        d();
    }

    public final void a(boolean z) {
        if (this.b.c()) {
            try {
                com.opos.cmn.func.dl.base.a.a aVar = this.l;
                String str = aVar.f7431a.e;
                if (TextUtils.isEmpty(str) || !str.matches("(https?|ftp|file)://[-A-Za-z0-9+&@#/%?=~_|!:,.;]+[-A-Za-z0-9+&@#/%=~_|]")) {
                    throw new DlException(1007);
                }
                if (!com.opos.cmn.an.h.c.a.d(aVar.b)) {
                    throw new DlException(1003);
                }
                aVar.a(z);
                if (this.b.d()) {
                    this.i.b().execute(this);
                }
            } catch (DlException e) {
                a(e);
            }
        }
    }
}
