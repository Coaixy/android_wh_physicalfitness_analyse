package com.kwad.sdk.api.loader;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.kwad.sdk.api.loader.a;
import com.kwad.sdk.api.loader.h;
import com.umeng.analytics.pro.bm;
import java.io.File;
import java.util.Objects;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final class s {

    public static abstract class a<T> implements c<T> {
        c<T> aHS;

        public a(c<T> cVar) {
            this.aHS = cVar;
        }
    }

    public static class b implements f<a.C0772a> {
        @Override // com.kwad.sdk.api.loader.s.f
        public final void a(final ab abVar, final c<a.C0772a> cVar) {
            try {
                new com.kwad.sdk.api.loader.h(abVar).a(new h.a() { // from class: com.kwad.sdk.api.loader.s.b.1
                    @Override // com.kwad.sdk.api.loader.h.a
                    @WorkerThread
                    public final void a(a.b bVar) {
                        Objects.toString(bVar);
                        if (bVar.isLegal()) {
                            cVar.m(bVar.aGT);
                        } else {
                            new RuntimeException("UpdateData is illegal");
                        }
                        try {
                            com.kwad.sdk.api.loader.f.bm(abVar.getContext()).cancel();
                        } catch (Throwable unused) {
                        }
                    }
                });
            } catch (Exception unused) {
            }
        }
    }

    public interface c<T> {
        void m(T t);
    }

    public static class d implements f<a.C0772a> {
        f<a.C0772a> aHW;

        public d(f<a.C0772a> fVar) {
            this.aHW = fVar;
        }

        @Override // com.kwad.sdk.api.loader.s.f
        public final void a(final ab abVar, final c<a.C0772a> cVar) {
            this.aHW.a(abVar, new a<a.C0772a>(cVar) { // from class: com.kwad.sdk.api.loader.s.d.1
                /* JADX INFO: Access modifiers changed from: private */
                @Override // com.kwad.sdk.api.loader.s.c
                @WorkerThread
                /* renamed from: c, reason: merged with bridge method [inline-methods] */
                public void m(@NonNull a.C0772a c0772a) {
                    long currentTimeMillis = System.currentTimeMillis();
                    File file = null;
                    try {
                        l.a(c0772a);
                        file = j.v(abVar.getContext(), c0772a.sdkVersion);
                        k.c(c0772a.aGR, file);
                        l.a(c0772a, System.currentTimeMillis() - currentTimeMillis);
                        c0772a.aGS = file;
                        cVar.m(c0772a);
                    } catch (Throwable th) {
                        l.a(c0772a, System.currentTimeMillis() - currentTimeMillis, Log.getStackTraceString(th));
                        j.j(file);
                    }
                }
            });
        }
    }

    public static class e implements f<Boolean> {
        f<a.C0772a> aHW;

        public e(f<a.C0772a> fVar) {
            this.aHW = fVar;
        }

        @Override // com.kwad.sdk.api.loader.s.f
        public final void a(final ab abVar, final c<Boolean> cVar) {
            this.aHW.a(abVar, new c<a.C0772a>() { // from class: com.kwad.sdk.api.loader.s.e.1
                private void a(a.C0772a c0772a, int i, Throwable th) {
                    j.j(c0772a.aGS);
                    l.b(c0772a, i, Log.getStackTraceString(th));
                }

                /* JADX INFO: Access modifiers changed from: private */
                @Override // com.kwad.sdk.api.loader.s.c
                /* renamed from: c, reason: merged with bridge method [inline-methods] */
                public void m(@NonNull a.C0772a c0772a) {
                    long currentTimeMillis = System.currentTimeMillis();
                    try {
                        l.b(c0772a);
                        if (!com.kwad.sdk.api.loader.d.a(abVar.getContext(), AnonymousClass1.class.getClassLoader(), c0772a.aGS.getPath(), c0772a.sdkVersion)) {
                            a(c0772a, 1, new RuntimeException("Apk pre install fail"));
                            return;
                        }
                        i.t(abVar.getContext(), c0772a.sdkVersion);
                        j.j(c0772a.aGS);
                        l.b(c0772a, System.currentTimeMillis() - currentTimeMillis);
                        cVar.m(Boolean.TRUE);
                    } catch (Throwable th) {
                        a(c0772a, 2, th);
                    }
                }
            });
        }
    }

    public interface f<T> {
        void a(ab abVar, c<T> cVar);
    }

    public static class g implements f<a.C0772a> {
        f<a.C0772a> aHW;

        public g(f<a.C0772a> fVar) {
            this.aHW = fVar;
        }

        @Override // com.kwad.sdk.api.loader.s.f
        public final void a(ab abVar, final c<a.C0772a> cVar) {
            this.aHW.a(abVar, new a<a.C0772a>(cVar) { // from class: com.kwad.sdk.api.loader.s.g.1
                private void a(a.C0772a c0772a, int i, Throwable th) {
                    j.j(c0772a.aGS);
                    l.a(c0772a, i, th.getMessage());
                }

                /* JADX INFO: Access modifiers changed from: private */
                @Override // com.kwad.sdk.api.loader.s.c
                /* renamed from: c, reason: merged with bridge method [inline-methods] */
                public void m(@NonNull a.C0772a c0772a) {
                    try {
                        File file = c0772a.aGS;
                        if (!x.k(file)) {
                            a(c0772a, 1, new RuntimeException("Security checkFileValid fail"));
                        } else if (x.a(file, c0772a.md5)) {
                            cVar.m(c0772a);
                        } else {
                            a(c0772a, 2, new RuntimeException("Security checkMd5 fail"));
                        }
                    } catch (Throwable th) {
                        a(c0772a, 3, th);
                    }
                }
            });
        }
    }

    public static class h implements f<a.C0772a> {
        f<a.C0772a> aHW;

        public h(f<a.C0772a> fVar) {
            this.aHW = fVar;
        }

        @Override // com.kwad.sdk.api.loader.s.f
        public final void a(final ab abVar, final c<a.C0772a> cVar) {
            this.aHW.a(abVar, new c<a.C0772a>() { // from class: com.kwad.sdk.api.loader.s.h.1
                /* JADX INFO: Access modifiers changed from: private */
                @Override // com.kwad.sdk.api.loader.s.c
                /* renamed from: c, reason: merged with bridge method [inline-methods] */
                public void m(a.C0772a c0772a) {
                    String bn = i.bn(abVar.getContext());
                    if (TextUtils.isEmpty(bn)) {
                        bn = com.kwad.sdk.api.c.Hq().getSDKVersion();
                    }
                    String str = c0772a.sdkVersion;
                    com.kwad.sdk.api.loader.b.a(abVar.getContext(), bm.aY, c0772a.interval);
                    com.kwad.sdk.api.loader.b.a(abVar.getContext(), "lastUpdateTime", System.currentTimeMillis());
                    if (c0772a.Hx()) {
                        aa.bu(abVar.getContext());
                        new RuntimeException("DynamicType == -1, curVersion: " + bn);
                        return;
                    }
                    if (i.M(c0772a.sdkVersion, bn) && c0772a.Hw()) {
                        cVar.m(c0772a);
                        return;
                    }
                    new RuntimeException("No new sdkVersion. remote sdkVersion:" + c0772a.sdkVersion + " currentDynamicVersion:" + bn + " dynamicType:" + c0772a.aGQ);
                }
            });
        }
    }

    public static f<Boolean> HG() {
        return new e(new g(new d(new h(new b()))));
    }
}
