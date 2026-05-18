package com.kwad.sdk.core.response.b;

import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.bg;
import com.kwad.sdk.utils.br;
import com.kwad.sdk.utils.y;
import java.io.File;
import java.nio.charset.Charset;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class f {
    private static volatile f aWP;
    private String aWQ = Nu();

    private f() {
    }

    public static f Ns() {
        if (aWP == null) {
            synchronized (f.class) {
                try {
                    if (aWP == null) {
                        aWP = new f();
                    }
                } finally {
                }
            }
        }
        return aWP;
    }

    @Nullable
    @WorkerThread
    private static String Nu() {
        try {
            return y.a(new File(bg.ei(((com.kwad.sdk.service.a.f) ServiceProvider.get(com.kwad.sdk.service.a.f.class)).getContext())), Charset.forName("UTF-8"));
        } catch (Exception e) {
            com.kwad.sdk.core.d.c.printStackTraceOnly(e);
            return null;
        }
    }

    @WorkerThread
    private static void fm(String str) {
        try {
            y.a(new File(bg.ei(((com.kwad.sdk.service.a.f) ServiceProvider.get(com.kwad.sdk.service.a.f.class)).getContext())), str, Charset.forName("UTF-8"), false);
        } catch (Exception e) {
            com.kwad.sdk.core.d.c.printStackTraceOnly(e);
        }
    }

    @Nullable
    @WorkerThread
    public final String Nt() {
        return this.aWQ;
    }

    @WorkerThread
    public final void fl(String str) {
        if (br.isEquals(this.aWQ, str)) {
            return;
        }
        this.aWQ = str;
        fm(str);
    }
}
