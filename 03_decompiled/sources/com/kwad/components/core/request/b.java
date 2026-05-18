package com.kwad.components.core.request;

import com.kwad.sdk.service.ServiceProvider;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b {
    private final List<a> aiZ;

    public interface a {
        void vR();
    }

    /* renamed from: com.kwad.components.core.request.b$b, reason: collision with other inner class name */
    public static class C0735b {
        private static final b aja = new b(0);
    }

    public /* synthetic */ b(byte b) {
        this();
    }

    public static b vP() {
        return C0735b.aja;
    }

    public final void a(a aVar) {
        this.aiZ.add(aVar);
    }

    public final void b(a aVar) {
        this.aiZ.remove(aVar);
    }

    public final void vQ() {
        for (a aVar : this.aiZ) {
            if (aVar != null) {
                try {
                    aVar.vR();
                } catch (Throwable th) {
                    ServiceProvider.reportSdkCaughtException(th);
                }
            }
        }
    }

    private b() {
        this.aiZ = new CopyOnWriteArrayList();
    }
}
