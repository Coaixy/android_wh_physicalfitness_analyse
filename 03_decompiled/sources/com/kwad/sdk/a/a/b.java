package com.kwad.sdk.a.a;

import android.content.Context;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.au;
import com.kwad.sdk.utils.bg;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.i;
import com.kwad.sdk.utils.y;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.util.Stack;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b {
    private static volatile b aGl;
    private Stack<AdTemplate> aGj = new Stack<>();
    private File aGk;
    private boolean mHasInit;

    public interface a {
        void Hg();

        void hF();
    }

    private b() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized File Hc() {
        try {
            File file = this.aGk;
            if (file != null) {
                return file;
            }
            String eh = bg.eh(ServiceProvider.getContext());
            File file2 = new File(eh);
            if (!file2.exists()) {
                file2.mkdir();
            }
            File file3 = new File(eh + File.separator + "uninstall_ad");
            this.aGk = file3;
            if (!file3.exists()) {
                try {
                    this.aGk.createNewFile();
                } catch (Exception e) {
                    com.kwad.sdk.core.d.c.printStackTraceOnly(e);
                    com.kwad.components.core.d.a.reportSdkCaughtException(e);
                }
            }
            return this.aGk;
        } catch (Throwable th) {
            throw th;
        }
    }

    private static boolean Hd() {
        return com.kwad.sdk.core.config.e.JB() == 0;
    }

    public static b He() {
        if (aGl == null) {
            synchronized (b.class) {
                try {
                    if (aGl == null) {
                        aGl = new b();
                    }
                } finally {
                }
            }
        }
        return aGl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.io.Closeable] */
    public synchronized void bk(AdTemplate adTemplate) {
        Throwable th;
        ObjectOutputStream objectOutputStream;
        Exception e;
        ?? it = this.aGj.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (com.kwad.sdk.core.response.b.e.eW((AdTemplate) it.next()) == com.kwad.sdk.core.response.b.e.eW(adTemplate)) {
                it.remove();
                z = true;
            }
        }
        if (!z) {
            return;
        }
        try {
            try {
                objectOutputStream = new ObjectOutputStream(new FileOutputStream(this.aGk));
                try {
                    objectOutputStream.writeObject(this.aGj);
                    com.kwad.sdk.crash.utils.b.closeQuietly(objectOutputStream);
                } catch (Exception e2) {
                    e = e2;
                    com.kwad.sdk.core.d.c.d("InstallTipsDataManager", " removeApkDownloadedData e" + e);
                    com.kwad.sdk.crash.utils.b.closeQuietly(objectOutputStream);
                }
            } catch (Throwable th2) {
                th = th2;
                com.kwad.sdk.crash.utils.b.closeQuietly((Closeable) it);
                throw th;
            }
        } catch (Exception e3) {
            objectOutputStream = null;
            e = e3;
        } catch (Throwable th3) {
            it = 0;
            th = th3;
            com.kwad.sdk.crash.utils.b.closeQuietly((Closeable) it);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.AbstractCollection, java.util.Stack<com.kwad.sdk.core.response.model.AdTemplate>] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.io.Closeable] */
    public synchronized void bl(AdTemplate adTemplate) {
        Throwable th;
        ObjectOutputStream objectOutputStream;
        Exception e;
        ?? r0 = this.aGj;
        r0.add(adTemplate);
        try {
            try {
                objectOutputStream = new ObjectOutputStream(new FileOutputStream(Hc()));
                try {
                    objectOutputStream.writeObject(this.aGj);
                    com.kwad.sdk.crash.utils.b.closeQuietly(objectOutputStream);
                } catch (Exception e2) {
                    e = e2;
                    com.kwad.sdk.core.d.c.printStackTraceOnly(e);
                    com.kwad.components.core.d.a.reportSdkCaughtException(e);
                    com.kwad.sdk.crash.utils.b.closeQuietly(objectOutputStream);
                }
            } catch (Throwable th2) {
                th = th2;
                com.kwad.sdk.crash.utils.b.closeQuietly((Closeable) r0);
                throw th;
            }
        } catch (Exception e3) {
            objectOutputStream = null;
            e = e3;
        } catch (Throwable th3) {
            r0 = 0;
            th = th3;
            com.kwad.sdk.crash.utils.b.closeQuietly((Closeable) r0);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static File bo(AdTemplate adTemplate) {
        File file = new File(com.kwad.sdk.core.download.a.J(com.kwad.sdk.core.response.b.e.eM(adTemplate)));
        if (y.Q(file)) {
            return file;
        }
        return null;
    }

    public final synchronized AdTemplate Hf() {
        AdTemplate adTemplate;
        Stack stack = (Stack) this.aGj.clone();
        while (true) {
            if (stack.isEmpty()) {
                adTemplate = null;
                break;
            }
            adTemplate = (AdTemplate) stack.pop();
            if (adTemplate != null) {
                String str = com.kwad.sdk.core.response.b.e.eM(adTemplate).adBaseInfo.appPackageName;
                Context context = ServiceProvider.getContext();
                File bo = bo(adTemplate);
                if (bo != null && bo.exists() && bo.lastModified() + 604800000 > System.currentTimeMillis() && !au.aw(context, str)) {
                    break;
                }
            }
        }
        return adTemplate;
    }

    public final void bm(final AdTemplate adTemplate) {
        if (Hd() || adTemplate == null) {
            return;
        }
        i.execute(new bi() { // from class: com.kwad.sdk.a.a.b.2
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                b.this.bl(adTemplate);
            }
        });
    }

    public final void bn(final AdTemplate adTemplate) {
        if (Hd() || adTemplate == null) {
            return;
        }
        i.execute(new bi() { // from class: com.kwad.sdk.a.a.b.3
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                b.this.bk(adTemplate);
            }
        });
    }

    public static /* synthetic */ boolean a(b bVar) {
        return Hd();
    }

    public final synchronized void a(final a aVar) {
        if (this.mHasInit) {
            return;
        }
        this.mHasInit = true;
        i.execute(new bi() { // from class: com.kwad.sdk.a.a.b.1
            /* JADX WARN: Not initialized variable reg: 4, insn: 0x00a3: MOVE (r3 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:84:0x00a3 */
            /* JADX WARN: Removed duplicated region for block: B:57:0x0124 A[Catch: all -> 0x00c8, TryCatch #5 {all -> 0x00c8, blocks: (B:3:0x0002, B:7:0x000b, B:10:0x0012, B:48:0x00c4, B:54:0x00fc, B:55:0x0120, B:57:0x0124, B:71:0x0128, B:72:0x012b, B:66:0x0119, B:68:0x011d, B:85:0x012c, B:86:0x012f, B:80:0x00e5), top: B:2:0x0002 }] */
            /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
            @Override // com.kwad.sdk.utils.bi
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void doTask() {
                /*
                    Method dump skipped, instructions count: 308
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.kwad.sdk.a.a.b.AnonymousClass1.doTask():void");
            }
        });
    }
}
