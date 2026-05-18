package com.kwad.components.ad.reward;

import android.os.Looper;
import androidx.annotation.Nullable;
import com.kwad.components.core.playable.PlayableSource;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.by;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {

    /* renamed from: rx, reason: collision with root package name */
    private final Set<com.kwad.components.ad.reward.e.j> f6460rx;

    /* renamed from: com.kwad.components.ad.reward.a$a, reason: collision with other inner class name */
    public static class C0665a {
        private static final a rB = new a(0);
    }

    public /* synthetic */ a(byte b) {
        this();
    }

    public static a gn() {
        return C0665a.rB;
    }

    private void gp() {
        if (this.f6460rx.size() == 0) {
            return;
        }
        Iterator<com.kwad.components.ad.reward.e.j> it = this.f6460rx.iterator();
        while (it.hasNext()) {
            it.next().dm();
        }
    }

    private static boolean isMainThread() {
        return Looper.getMainLooper() == Looper.myLooper();
    }

    public final void b(com.kwad.components.ad.reward.e.j jVar) {
        this.f6460rx.remove(jVar);
    }

    public final void c(final PlayableSource playableSource, @Nullable final com.kwad.components.ad.reward.e.n nVar) {
        if (isMainThread()) {
            b(playableSource, nVar);
        } else {
            by.runOnUiThread(new bi() { // from class: com.kwad.components.ad.reward.a.1
                @Override // com.kwad.sdk.utils.bi
                public final void doTask() {
                    a.this.b(playableSource, nVar);
                }
            });
        }
    }

    public final void go() {
        if (isMainThread()) {
            gp();
        } else {
            by.runOnUiThread(new bi() { // from class: com.kwad.components.ad.reward.a.2
                @Override // com.kwad.sdk.utils.bi
                public final void doTask() {
                    a.this.go();
                }
            });
        }
    }

    private a() {
        this.f6460rx = new HashSet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(PlayableSource playableSource, @Nullable com.kwad.components.ad.reward.e.n nVar) {
        if (this.f6460rx.size() == 0) {
            return;
        }
        Iterator<com.kwad.components.ad.reward.e.j> it = this.f6460rx.iterator();
        while (it.hasNext()) {
            it.next().a(playableSource, nVar);
        }
    }

    public final void a(com.kwad.components.ad.reward.e.j jVar) {
        if (jVar != null) {
            this.f6460rx.add(jVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(PlayableSource playableSource) {
        if (this.f6460rx.size() == 0) {
            return;
        }
        Iterator<com.kwad.components.ad.reward.e.j> it = this.f6460rx.iterator();
        while (it.hasNext()) {
            it.next().dn();
        }
    }

    public final void a(PlayableSource playableSource) {
        c(playableSource, null);
    }

    public final void b(final PlayableSource playableSource) {
        if (isMainThread()) {
            c(playableSource);
        } else {
            by.runOnUiThread(new bi() { // from class: com.kwad.components.ad.reward.a.3
                @Override // com.kwad.sdk.utils.bi
                public final void doTask() {
                    a.this.c(playableSource);
                }
            });
        }
    }
}
