package com.kwad.components.core.t;

import android.content.Context;
import androidx.annotation.NonNull;
import com.kwad.components.offline.api.core.api.OfflineOnAudioConflictListener;
import com.kwad.sdk.utils.j;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class a {
    private static volatile a akH;
    private com.kwad.sdk.utils.j akD;
    private List<WeakReference<OfflineOnAudioConflictListener>> akE = new ArrayList();
    private boolean akF = false;
    private boolean akG = false;

    private a(@NonNull Context context) {
        init(context);
    }

    public static a aN(@NonNull Context context) {
        if (akH == null) {
            synchronized (a.class) {
                try {
                    if (akH == null) {
                        akH = new a(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return akH;
    }

    private void init(Context context) {
        this.akF = false;
        com.kwad.sdk.utils.j jVar = new com.kwad.sdk.utils.j(context);
        this.akD = jVar;
        jVar.c(new j.a() { // from class: com.kwad.components.core.t.a.1
            @Override // com.kwad.sdk.utils.j.a
            public final void onAudioBeOccupied() {
                Iterator it = a.this.akE.iterator();
                while (it.hasNext()) {
                    WeakReference weakReference = (WeakReference) it.next();
                    if (weakReference == null) {
                        it.remove();
                    } else {
                        OfflineOnAudioConflictListener offlineOnAudioConflictListener = (OfflineOnAudioConflictListener) weakReference.get();
                        if (offlineOnAudioConflictListener != null) {
                            offlineOnAudioConflictListener.onAudioBeOccupied();
                        } else {
                            it.remove();
                        }
                    }
                }
                a.a(a.this, true);
            }

            @Override // com.kwad.sdk.utils.j.a
            public final void onAudioBeReleased() {
                Iterator it = a.this.akE.iterator();
                while (it.hasNext()) {
                    WeakReference weakReference = (WeakReference) it.next();
                    if (weakReference == null) {
                        it.remove();
                    } else {
                        OfflineOnAudioConflictListener offlineOnAudioConflictListener = (OfflineOnAudioConflictListener) weakReference.get();
                        if (offlineOnAudioConflictListener != null) {
                            offlineOnAudioConflictListener.onAudioBeReleased();
                        } else {
                            it.remove();
                        }
                    }
                }
            }
        });
    }

    public final void b(OfflineOnAudioConflictListener offlineOnAudioConflictListener) {
        Iterator<WeakReference<OfflineOnAudioConflictListener>> it = this.akE.iterator();
        while (it.hasNext()) {
            WeakReference<OfflineOnAudioConflictListener> next = it.next();
            if (next == null || next.get() == offlineOnAudioConflictListener) {
                it.remove();
            }
        }
    }

    public final boolean bd(boolean z) {
        com.kwad.sdk.utils.j jVar = this.akD;
        if (jVar == null) {
            return false;
        }
        if (!z && this.akF) {
            return false;
        }
        this.akF = true;
        this.akG = false;
        return jVar.Uk();
    }

    public final boolean wC() {
        return this.akG;
    }

    public final boolean wD() {
        return this.akF;
    }

    public static /* synthetic */ boolean a(a aVar, boolean z) {
        aVar.akG = true;
        return true;
    }

    public final void a(OfflineOnAudioConflictListener offlineOnAudioConflictListener) {
        this.akE.add(new WeakReference<>(offlineOnAudioConflictListener));
    }
}
