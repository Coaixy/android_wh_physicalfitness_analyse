package com.opos.cmn.func.dl.base.d;

import android.content.Context;
import com.opos.cmn.func.dl.base.DownloadRequest;
import com.opos.cmn.func.dl.base.DownloadResponse;
import com.opos.cmn.func.dl.base.d.a;
import com.opos.cmn.func.dl.base.exception.DlException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b {
    public Context b;
    com.opos.cmn.func.dl.base.f.a c;

    /* renamed from: a, reason: collision with root package name */
    List<DownloadRequest> f7456a = new CopyOnWriteArrayList();
    public C0866b d = new C0866b();

    public class a extends com.opos.cmn.func.dl.base.a {
        public a() {
        }

        @Override // com.opos.cmn.func.dl.base.a, com.opos.cmn.func.dl.base.c
        public final void a(DownloadRequest downloadRequest, DownloadResponse downloadResponse, DlException dlException) {
            if (downloadRequest.g) {
                int a2 = dlException.a();
                if (a2 == 1003 || a2 == 1013) {
                    com.opos.cmn.an.f.a.a("RetryManager", "add retry request:" + downloadRequest.toString());
                    for (int i = 0; i < b.this.f7456a.size(); i++) {
                        try {
                            if (downloadRequest.d > b.this.f7456a.get(i).d) {
                                b.this.f7456a.add(i, downloadRequest);
                                return;
                            }
                        } catch (Throwable unused) {
                            return;
                        }
                    }
                    b.this.f7456a.add(downloadRequest);
                }
            }
        }

        @Override // com.opos.cmn.func.dl.base.a, com.opos.cmn.func.dl.base.c
        public final void d(DownloadRequest downloadRequest, DownloadResponse downloadResponse) {
            b.this.a(downloadRequest);
        }
    }

    /* renamed from: com.opos.cmn.func.dl.base.d.b$b, reason: collision with other inner class name */
    public class C0866b implements a.c {
        public C0866b() {
        }

        @Override // com.opos.cmn.func.dl.base.d.a.c
        public final synchronized void a() {
            com.opos.cmn.an.f.a.a("RetryManager", "-----onMoblieAvailable !");
            try {
                Iterator it = new ArrayList(b.this.f7456a).iterator();
                while (it.hasNext()) {
                    b.this.c.a((DownloadRequest) it.next(), false);
                }
            } catch (Throwable unused) {
            }
        }

        @Override // com.opos.cmn.func.dl.base.d.a.c
        public final synchronized void b() {
            com.opos.cmn.an.f.a.a("RetryManager", "-----onWifiAvailable!");
            try {
                Iterator it = new ArrayList(b.this.f7456a).iterator();
                while (it.hasNext()) {
                    b.this.c.a((DownloadRequest) it.next(), false);
                }
            } catch (Throwable unused) {
            }
        }

        @Override // com.opos.cmn.func.dl.base.d.a.c
        public final synchronized void c() {
            com.opos.cmn.an.f.a.a("RetryManager", "-----onUnavailable");
        }
    }

    public b(Context context, com.opos.cmn.func.dl.base.f.a aVar) {
        this.b = context;
        this.c = aVar;
        aVar.c.a(new a());
        com.opos.cmn.func.dl.base.d.a.a(context).a(this.d);
    }

    public final void a(DownloadRequest downloadRequest) {
        try {
            this.f7456a.remove(downloadRequest);
        } catch (Throwable unused) {
        }
    }
}
