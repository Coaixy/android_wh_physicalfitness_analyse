package com.miui.zeus.landingpage.sdk;

import com.miui.zeus.mimo.sdk.C1261r;
import com.miui.zeus.mimo.sdk.n;
import com.miui.zeus.mimo.sdk.p8;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public Set<DownloadListener> f6534a;
    public final C1261r b;
    public final C0829b c;

    /* renamed from: com.miui.zeus.landingpage.sdk.b$b, reason: collision with other inner class name */
    public static class C0829b implements n {
        @Override // com.miui.zeus.mimo.sdk.n
        public void onCancelDownload(String str) {
            Iterator it = b.a().f6534a.iterator();
            while (it.hasNext()) {
                ((DownloadListener) it.next()).onCancelDownload(str);
            }
        }

        @Override // com.miui.zeus.mimo.sdk.n
        public void onDownloadFailed(String str, int i) {
            Iterator it = b.a().f6534a.iterator();
            while (it.hasNext()) {
                ((DownloadListener) it.next()).onDownloadFailed(str, i);
            }
        }

        @Override // com.miui.zeus.mimo.sdk.n
        public void onDownloadFinished(String str) {
            Iterator it = b.a().f6534a.iterator();
            while (it.hasNext()) {
                ((DownloadListener) it.next()).onDownloadFinished(str);
            }
        }

        @Override // com.miui.zeus.mimo.sdk.n
        public void onDownloadPaused(String str) {
            Iterator it = b.a().f6534a.iterator();
            while (it.hasNext()) {
                ((DownloadListener) it.next()).onDownloadPaused(str);
            }
        }

        @Override // com.miui.zeus.mimo.sdk.n
        public void onDownloadProgressUpdated(String str, int i) {
            Iterator it = b.a().f6534a.iterator();
            while (it.hasNext()) {
                ((DownloadListener) it.next()).onDownloadProgressUpdated(str, i);
            }
        }

        @Override // com.miui.zeus.mimo.sdk.n
        public void onDownloadStarted(String str) {
            Iterator it = b.a().f6534a.iterator();
            while (it.hasNext()) {
                ((DownloadListener) it.next()).onDownloadStarted(str);
            }
        }

        @Override // com.miui.zeus.mimo.sdk.n
        public void onExistDownload(String str) {
            Iterator it = b.a().f6534a.iterator();
            while (it.hasNext()) {
                ((DownloadListener) it.next()).onOtherOperation(str, 0, -2);
            }
        }

        @Override // com.miui.zeus.mimo.sdk.n
        public void onInstallFailed(String str, int i) {
            Iterator it = b.a().f6534a.iterator();
            while (it.hasNext()) {
                ((DownloadListener) it.next()).onInstallFailed(str, i);
            }
        }

        @Override // com.miui.zeus.mimo.sdk.n
        public void onInstallStart(String str) {
            Iterator it = b.a().f6534a.iterator();
            while (it.hasNext()) {
                ((DownloadListener) it.next()).onInstallStart(str);
            }
        }

        @Override // com.miui.zeus.mimo.sdk.n
        public void onInstallSuccess(String str) {
            Iterator it = b.a().f6534a.iterator();
            while (it.hasNext()) {
                ((DownloadListener) it.next()).onInstallSuccess(str);
            }
        }
    }

    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        public static final b f6535a = new b();
    }

    public b() {
        this.f6534a = new CopyOnWriteArraySet();
        this.c = new C0829b();
        this.b = new C1261r(p8.a());
    }

    public static b a() {
        return c.f6535a;
    }

    public void b(DownloadListener downloadListener) {
        this.f6534a.remove(downloadListener);
        if (this.f6534a.isEmpty()) {
            this.b.a();
        }
    }

    public void a(DownloadListener downloadListener) {
        if (this.f6534a.isEmpty()) {
            this.b.a("", this.c);
        }
        this.f6534a.add(downloadListener);
    }
}
