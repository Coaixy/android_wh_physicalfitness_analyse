package com.kwad.framework.filedownloader;

import android.content.Context;
import android.text.TextUtils;
import com.kwad.framework.filedownloader.a;
import com.kwad.framework.filedownloader.services.c;
import com.yfanads.android.adx.thirdpart.filedownload.event.DownloadServiceConnectChangedEvent;
import java.io.File;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class r {
    private static final Object azE = new Object();
    private static final Object azG = new Object();
    private w azF;
    private volatile v azH;

    public static final class a {
        private static final r azI = new r();
    }

    public static r BF() {
        return a.azI;
    }

    public static boolean BH() {
        return n.Bx().isConnected();
    }

    public static void a(Context context, c.b bVar) {
        if (com.kwad.framework.filedownloader.f.d.aCM) {
            com.kwad.framework.filedownloader.f.d.c(r.class, "init Downloader with params: %s %s", context, bVar);
        }
        if (context == null) {
            throw new IllegalArgumentException("the provided context must not be null!");
        }
        com.kwad.framework.filedownloader.f.c.aX(context.getApplicationContext());
        com.kwad.framework.filedownloader.download.b.BZ().a(bVar);
    }

    public static void aW(Context context) {
        com.kwad.framework.filedownloader.f.c.aX(context.getApplicationContext());
    }

    public static com.kwad.framework.filedownloader.a bT(String str) {
        return new c(str);
    }

    private int co(int i) {
        List<a.InterfaceC0758a> cj = h.Bm().cj(i);
        if (cj.isEmpty()) {
            com.kwad.framework.filedownloader.f.d.d(this, "request pause but not exist %d", Integer.valueOf(i));
            return 0;
        }
        Iterator<a.InterfaceC0758a> it = cj.iterator();
        while (it.hasNext()) {
            it.next().AO().pause();
        }
        return cj.size();
    }

    public final void BG() {
        if (BH()) {
            return;
        }
        n.Bx().aV(com.kwad.framework.filedownloader.f.c.Dw());
    }

    public final w BI() {
        if (this.azF == null) {
            synchronized (azE) {
                try {
                    if (this.azF == null) {
                        this.azF = new ab();
                    }
                } finally {
                }
            }
        }
        return this.azF;
    }

    public final v BJ() {
        if (this.azH == null) {
            synchronized (azG) {
                try {
                    if (this.azH == null) {
                        this.azH = new z();
                        a((e) this.azH);
                    }
                } finally {
                }
            }
        }
        return this.azH;
    }

    public final boolean u(int i, String str) {
        co(i);
        if (!n.Bx().cn(i)) {
            return false;
        }
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        File file = new File(com.kwad.framework.filedownloader.f.f.ck(str));
        if (file.exists()) {
            file.delete();
        }
        File file2 = new File(str);
        if (file2.exists()) {
            file2.delete();
        }
        return true;
    }

    private static void a(e eVar) {
        f.Bk().a(DownloadServiceConnectChangedEvent.ID, eVar);
    }
}
