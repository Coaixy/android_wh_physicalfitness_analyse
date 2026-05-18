package com.opos.cmn.func.dl;

import android.content.Context;
import com.opos.cmn.func.dl.base.DownloadConfig;
import com.opos.cmn.func.dl.base.DownloadRequest;
import com.opos.cmn.func.dl.base.c;
import com.opos.cmn.func.dl.base.d;
import com.opos.cmn.func.dl.base.e;
import com.opos.cmn.func.dl.service.DownloadRemoteManager;
import com.opos.cmn.func.dl.service.DownloadService;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a implements d {

    /* renamed from: a, reason: collision with root package name */
    private d f7426a;

    public a(Context context) {
        this(context, null);
    }

    @Override // com.opos.cmn.func.dl.base.d
    public final void a(DownloadConfig downloadConfig) {
        this.f7426a.a(downloadConfig);
    }

    @Override // com.opos.cmn.func.dl.base.d
    public final void b(DownloadRequest downloadRequest) {
        this.f7426a.b(downloadRequest);
    }

    @Override // com.opos.cmn.func.dl.base.d
    public final void c(DownloadRequest downloadRequest) {
        this.f7426a.c(downloadRequest);
    }

    @Override // com.opos.cmn.func.dl.base.d
    public final void d(DownloadRequest downloadRequest) {
        this.f7426a.d(downloadRequest);
    }

    public a(Context context, Class cls) {
        d dVar;
        if (context == null) {
            com.opos.cmn.an.f.a.d("DownloadManager", "Context should not be null!");
            return;
        }
        try {
            if (cls != null) {
                try {
                    if (DownloadService.class.isAssignableFrom(cls)) {
                        this.f7426a = new DownloadRemoteManager(context.getApplicationContext(), cls);
                    }
                } catch (NoClassDefFoundError unused) {
                    com.opos.cmn.an.f.a.d("DownloadManager", "library service not include!");
                    if (this.f7426a == null) {
                        this.f7426a = new e(context);
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    com.opos.cmn.an.f.a.d("DownloadManager", "create DownloadRemoteManager error", th);
                    if (dVar == null) {
                        return;
                    }
                    return;
                }
            }
            if (this.f7426a == null) {
                this.f7426a = new e(context);
            }
        } finally {
            if (this.f7426a == null) {
                this.f7426a = new e(context);
            }
        }
    }

    @Override // com.opos.cmn.func.dl.base.d
    public final void a(DownloadRequest downloadRequest) {
        this.f7426a.a(downloadRequest);
    }

    @Override // com.opos.cmn.func.dl.base.d
    public final void b(c cVar) {
        this.f7426a.b(cVar);
    }

    @Override // com.opos.cmn.func.dl.base.d
    public final void a(c cVar) {
        this.f7426a.a(cVar);
    }
}
