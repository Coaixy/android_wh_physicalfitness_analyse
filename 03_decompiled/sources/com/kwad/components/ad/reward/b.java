package com.kwad.components.ad.reward;

import android.os.Looper;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.by;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b {
    private final Set<com.kwad.components.ad.reward.e.l> rC;

    public static class a {
        private static final b rE = new b(0);
    }

    public /* synthetic */ b(byte b) {
        this();
    }

    public static b gr() {
        return a.rE;
    }

    private void gs() {
        if (this.rC.size() == 0) {
            return;
        }
        Iterator<com.kwad.components.ad.reward.e.l> it = this.rC.iterator();
        while (it.hasNext()) {
            it.next().onRewardVerify();
        }
    }

    private static boolean isMainThread() {
        return Looper.getMainLooper() == Looper.myLooper();
    }

    public final void a(com.kwad.components.ad.reward.e.l lVar) {
        if (lVar != null) {
            this.rC.add(lVar);
        }
    }

    public final void b(com.kwad.components.ad.reward.e.l lVar) {
        this.rC.remove(lVar);
    }

    public final void notifyRewardVerify() {
        if (isMainThread()) {
            gs();
        } else {
            by.runOnUiThread(new bi() { // from class: com.kwad.components.ad.reward.b.1
                @Override // com.kwad.sdk.utils.bi
                public final void doTask() {
                    b.this.notifyRewardVerify();
                }
            });
        }
    }

    private b() {
        this.rC = new HashSet();
    }
}
