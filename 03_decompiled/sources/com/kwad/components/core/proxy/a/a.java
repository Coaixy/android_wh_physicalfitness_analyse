package com.kwad.components.core.proxy.a;

import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.kwad.components.core.proxy.PageCreateStage;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.by;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {
    private String aiK;
    private long aiL;
    private long aiM;
    private long aiN;
    private boolean aiO;

    @Nullable
    private c aiP;

    public a(@Nullable c cVar) {
        this.aiP = cVar;
    }

    public final void O(long j) {
        this.aiL = j;
        this.aiM = SystemClock.uptimeMillis();
    }

    public final void be(String str) {
        this.aiK = str;
    }

    public final void report() {
        b bVar = new b();
        bVar.aiK = this.aiK;
        long j = this.aiL;
        bVar.aiS = j != 0 ? this.aiM - j : 0L;
        long j2 = this.aiM;
        bVar.aiT = j2 != 0 ? this.aiN - j2 : 0L;
        bVar.aiR = j != 0 ? this.aiN - j : 0L;
        com.kwad.components.core.p.a.vK().a(bVar);
        com.kwad.sdk.core.d.c.d("PageMonitor", bVar.toString());
    }

    public final void vJ() {
        if (this.aiO) {
            return;
        }
        this.aiO = true;
        by.runOnUiThread(new bi() { // from class: com.kwad.components.core.proxy.a.a.1
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                a.this.aiN = SystemClock.uptimeMillis();
                a.this.report();
            }
        });
    }

    public final void a(PageCreateStage pageCreateStage) {
        c cVar = this.aiP;
        if (cVar != null) {
            cVar.onCreateStageChange(pageCreateStage);
        }
    }
}
