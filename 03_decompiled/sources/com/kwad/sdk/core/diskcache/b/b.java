package com.kwad.sdk.core.diskcache.b;

import androidx.annotation.NonNull;
import com.kwad.sdk.core.diskcache.a.a;
import com.kwad.sdk.core.network.a.a;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.i;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b {
    public static void a(@NonNull final com.kwad.sdk.core.diskcache.a.a aVar, @NonNull final String str, @NonNull final String str2) {
        i.execute(new bi() { // from class: com.kwad.sdk.core.diskcache.b.b.1
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                OutputStream outputStream = null;
                try {
                    a.C0782a em = com.kwad.sdk.core.diskcache.a.a.this.em(str2);
                    if (em != null) {
                        outputStream = em.ei(0);
                        if (b.a(str, outputStream, new a.C0792a())) {
                            em.commit();
                        } else {
                            em.abort();
                        }
                        com.kwad.sdk.core.diskcache.a.a.this.flush();
                    }
                    com.kwad.sdk.crash.utils.b.closeQuietly(outputStream);
                } catch (IOException unused) {
                    com.kwad.sdk.crash.utils.b.closeQuietly(outputStream);
                } catch (Throwable th) {
                    com.kwad.sdk.crash.utils.b.closeQuietly(outputStream);
                    throw th;
                }
            }
        });
    }

    public static File a(@NonNull com.kwad.sdk.core.diskcache.a.a aVar, @NonNull String str) {
        a.c cVar;
        a.c cVar2 = null;
        try {
            cVar = aVar.el(str);
            if (cVar != null) {
                try {
                    File el = cVar.el(0);
                    com.kwad.sdk.crash.utils.b.closeQuietly(cVar);
                    return el;
                } catch (IOException unused) {
                } catch (Throwable th) {
                    th = th;
                    cVar2 = cVar;
                    com.kwad.sdk.crash.utils.b.closeQuietly(cVar2);
                    throw th;
                }
            }
        } catch (IOException unused2) {
            cVar = null;
        } catch (Throwable th2) {
            th = th2;
        }
        com.kwad.sdk.crash.utils.b.closeQuietly(cVar);
        return null;
    }

    public static boolean a(@NonNull com.kwad.sdk.core.diskcache.a.a aVar, @NonNull String str, @NonNull String str2, a.C0792a c0792a) {
        boolean z = false;
        OutputStream outputStream = null;
        try {
            try {
                a.C0782a em = aVar.em(str2);
                if (em != null) {
                    outputStream = em.ei(0);
                    if (a(str, outputStream, c0792a)) {
                        em.commit();
                        z = true;
                    } else {
                        em.abort();
                    }
                    aVar.flush();
                }
            } catch (IOException e) {
                c0792a.msg = e.getMessage();
            }
            com.kwad.sdk.crash.utils.b.closeQuietly(outputStream);
            return z;
        } catch (Throwable th) {
            com.kwad.sdk.crash.utils.b.closeQuietly(outputStream);
            throw th;
        }
    }

    public static boolean a(String str, OutputStream outputStream, a.C0792a c0792a) {
        return com.kwad.sdk.core.network.a.a.a(str, outputStream, c0792a, -1L, true, null);
    }
}
