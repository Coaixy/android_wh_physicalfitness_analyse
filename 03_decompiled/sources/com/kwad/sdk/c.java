package com.kwad.sdk;

import android.content.Context;
import androidx.annotation.NonNull;
import com.kwad.framework.filedownloader.f.c;
import com.kwad.framework.filedownloader.r;
import com.kwad.framework.filedownloader.services.c;
import com.kwad.sdk.DownloadTask;
import com.kwad.sdk.k;
import com.kwad.sdk.utils.an;
import com.kwad.sdk.utils.au;
import com.kwad.sdk.utils.bg;
import com.kwad.sdk.utils.y;
import java.io.File;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c {
    private com.kwad.sdk.a aFa;
    private d aFc;
    private Context mContext;
    private final Map<Integer, DownloadTask> Bc = new ConcurrentHashMap();
    private final Map<String, Integer> aEZ = new ConcurrentHashMap();
    private boolean aFb = false;

    public static final class a {
        private static final c aFf = new c();
    }

    public static boolean EA() {
        try {
            Class.forName("com.kwad.sdk.api.proxy.app.BaseFragmentActivity.RequestInstallPermissionActivity");
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    private void EB() {
        k.a aVar;
        try {
            aVar = new k.a(true);
        } catch (Throwable th) {
            th.printStackTrace();
            aVar = null;
        }
        if (aVar != null) {
            com.kwad.framework.filedownloader.download.b.BZ().b(new c.b().cP(Integer.MAX_VALUE).a(aVar));
            this.aFb = true;
        }
    }

    private static void EC() {
        k.a aVar;
        try {
            aVar = new k.a(false);
        } catch (Throwable th) {
            th.printStackTrace();
            aVar = null;
        }
        if (aVar != null) {
            com.kwad.framework.filedownloader.download.b.BZ().b(new c.b().cP(Integer.MAX_VALUE).a(aVar));
        }
    }

    public static c Ex() {
        return a.aFf;
    }

    public static void cJ(String str) {
        if (str == null) {
            return;
        }
        y.delete(com.kwad.framework.filedownloader.f.f.ck(str));
        y.delete(str);
    }

    private void db(int i) {
        DownloadTask downloadTask = this.Bc.get(Integer.valueOf(i));
        if (downloadTask != null) {
            downloadTask.clearListener();
        }
    }

    private void h(@NonNull DownloadTask downloadTask) {
        this.Bc.remove(Integer.valueOf(downloadTask.getId()));
        this.aEZ.remove(downloadTask.getUrl());
    }

    public final boolean ED() {
        Iterator<Map.Entry<Integer, DownloadTask>> it = this.Bc.entrySet().iterator();
        while (true) {
            boolean z = false;
            while (it.hasNext()) {
                DownloadTask value = it.next().getValue();
                if (value != null) {
                    int status = value.getStatus();
                    if (status != -2 && status != 1 && status != 2 && status != 3 && status != 5 && status != 6 && status != 10 && status != 11 && Math.abs(value.getStatusUpdateTime() - System.currentTimeMillis()) > com.igexin.push.config.c.l) {
                        z = true;
                    }
                }
            }
            return z;
        }
    }

    public final File Ey() {
        return bg.ee(this.mContext);
    }

    public final d Ez() {
        if (this.aFc == null) {
            this.aFc = new com.kwad.sdk.core.download.b.a();
        }
        return this.aFc;
    }

    public final int a(@NonNull DownloadTask.DownloadRequest downloadRequest, com.kwad.sdk.a aVar) {
        DownloadTask downloadTask = new DownloadTask(downloadRequest);
        if (downloadRequest.getDownloadUrl().contains("downali.game.uc.cn")) {
            EB();
        } else if (this.aFb) {
            EC();
        }
        if (this.Bc.get(Integer.valueOf(downloadTask.getId())) != null) {
            a(downloadTask.getId(), downloadRequest);
            db(downloadTask.getId());
        } else {
            this.Bc.put(Integer.valueOf(downloadTask.getId()), downloadTask);
            this.aEZ.put(downloadTask.getUrl(), Integer.valueOf(downloadTask.getId()));
            downloadTask.submit();
        }
        a(downloadTask.getId(), null, this.aFa);
        return downloadTask.getId();
    }

    public final void cancel(int i) {
        DownloadTask downloadTask = this.Bc.get(Integer.valueOf(i));
        if (downloadTask != null) {
            downloadTask.cancel();
            h(downloadTask);
        }
    }

    public final DownloadTask da(int i) {
        return this.Bc.get(Integer.valueOf(i));
    }

    public final void dc(int i) {
        DownloadTask da = da(i);
        if (da == null) {
            return;
        }
        if (!da.isUserPause()) {
            pause(i);
        } else {
            da.downloadType = 2;
            resume(i);
        }
    }

    public final void g(DownloadTask downloadTask) {
        final String md5 = an.md5(downloadTask.getUrl());
        au.a(downloadTask.getTargetFilePath(), new au.a() { // from class: com.kwad.sdk.c.2
            @Override // com.kwad.sdk.utils.au.a
            public final void d(Throwable th) {
                com.kwad.sdk.core.download.b.Lt().g(md5, th);
            }

            @Override // com.kwad.sdk.utils.au.a
            public final void qp() {
                com.kwad.sdk.core.download.b.Lt().eB(md5);
            }
        });
    }

    public final Context getContext() {
        return this.mContext;
    }

    public final void init(@NonNull Context context) {
        this.mContext = context;
        r.a(context, new c.b().cP(Integer.MAX_VALUE).a(new c.a() { // from class: com.kwad.sdk.c.1
            @Override // com.kwad.framework.filedownloader.services.c.a
            public final c.b Cf() {
                try {
                    k.a aVar = new k.a(false);
                    aVar.bV("");
                    return aVar;
                } catch (Throwable unused) {
                    return null;
                }
            }
        }));
    }

    public final void pause(int i) {
        DownloadTask downloadTask = this.Bc.get(Integer.valueOf(i));
        if (downloadTask != null) {
            downloadTask.userPause();
        }
    }

    public final void resume(int i) {
        a(i, (DownloadTask.DownloadRequest) null);
    }

    private void a(int i, com.kwad.sdk.a... aVarArr) {
        DownloadTask downloadTask = this.Bc.get(Integer.valueOf(i));
        if (downloadTask != null) {
            for (int i2 = 0; i2 < 2; i2++) {
                com.kwad.sdk.a aVar = aVarArr[i2];
                if (aVar != null) {
                    aVar.setId(i);
                    downloadTask.addListener(aVar);
                }
            }
        }
    }

    public final void a(com.kwad.sdk.a aVar) {
        this.aFa = aVar;
    }

    private void a(int i, DownloadTask.DownloadRequest downloadRequest) {
        DownloadTask downloadTask = this.Bc.get(Integer.valueOf(i));
        if (downloadTask != null) {
            downloadTask.resume(downloadRequest);
        }
    }
}
