package com.kwad.sdk.core.report;

import android.content.Context;
import com.kwad.sdk.core.network.f;
import com.kwad.sdk.core.report.e;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.aq;
import com.kwad.sdk.utils.bt;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class u<T extends e, R extends com.kwad.sdk.core.network.f> implements Runnable {
    private static AtomicLong aVV = new AtomicLong(-1);
    protected final l<T> aUg;
    protected final b<T, R> aVW;
    protected final AtomicInteger aVX;
    protected final Context mContext;

    public interface a {
        void Nh();
    }

    public u(Context context, l<T> lVar, b<T, R> bVar, AtomicInteger atomicInteger) {
        this.mContext = context;
        this.aUg = lVar;
        this.aVW = bVar;
        this.aVX = atomicInteger;
    }

    public final void Ng() {
        long Wz = bt.Wz();
        if (Wz >= aVV.get() * 2) {
            try {
                List<T> eu = this.aUg.eu(200);
                if (eu.isEmpty()) {
                    return;
                }
                this.aVW.a(eu, new AtomicBoolean(false), new a() { // from class: com.kwad.sdk.core.report.u.1
                    @Override // com.kwad.sdk.core.report.u.a
                    public final void Nh() {
                        u.this.Ng();
                    }
                });
            } catch (OutOfMemoryError e) {
                aVV.set(Wz);
                ((com.kwad.sdk.service.a.e) ServiceProvider.get(com.kwad.sdk.service.a.e.class)).gatherException(e);
            } catch (Throwable th) {
                ((com.kwad.sdk.service.a.e) ServiceProvider.get(com.kwad.sdk.service.a.e.class)).gatherException(th);
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.aVX.get() > 0 || !aq.isNetworkConnected(this.mContext)) {
            return;
        }
        Ng();
    }
}
