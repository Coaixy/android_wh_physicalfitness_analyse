package com.kwad.components.core.widget.a;

import android.os.Message;
import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.kwad.sdk.utils.ar;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.by;
import com.kwad.sdk.utils.cb;
import com.kwad.sdk.utils.cc;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class a implements com.kwad.sdk.core.j.a, cc.a {
    private Set<com.kwad.sdk.core.j.c> avW;
    private final int avX;
    private final View mRootView;
    private final AtomicBoolean avV = new AtomicBoolean(false);
    protected final cc bV = new cc(this);

    public a(@NonNull View view, int i) {
        this.mRootView = view;
        this.avX = i;
    }

    private void Ac() {
        if (this.avV.getAndSet(false)) {
            br(false);
        }
    }

    private void br(boolean z) {
        Set<com.kwad.sdk.core.j.c> set = this.avW;
        if (set == null) {
            return;
        }
        for (com.kwad.sdk.core.j.c cVar : set) {
            if (cVar != null) {
                if (z) {
                    cVar.bt();
                } else {
                    cVar.bu();
                }
            }
        }
    }

    private void kp() {
        if (this.avV.getAndSet(true)) {
            return;
        }
        br(true);
    }

    public final void Aa() {
        zY();
        this.bV.removeCallbacksAndMessages(null);
    }

    public final boolean Ab() {
        return cb.a(this.mRootView, this.avX, false);
    }

    @Override // com.kwad.sdk.core.j.a
    @MainThread
    public final boolean Ad() {
        return this.avV.get();
    }

    public void a(Message message) {
        if (message.what == 666) {
            zY();
            this.bV.sendEmptyMessageDelayed(TTAdConstant.STYLE_SIZE_RADIO_2_3, 500L);
        }
    }

    public abstract boolean af();

    @Override // com.kwad.sdk.core.j.a
    @MainThread
    public final void b(com.kwad.sdk.core.j.c cVar) {
        Set<com.kwad.sdk.core.j.c> set;
        ar.checkUiThread();
        if (cVar == null || (set = this.avW) == null) {
            return;
        }
        set.remove(cVar);
    }

    @Override // com.kwad.sdk.core.j.a
    @CallSuper
    public void release() {
        Aa();
        Set<com.kwad.sdk.core.j.c> set = this.avW;
        if (set != null) {
            set.clear();
        }
    }

    public final void zY() {
        if (af()) {
            kp();
        } else {
            Ac();
        }
    }

    public final void zZ() {
        this.bV.removeMessages(TTAdConstant.STYLE_SIZE_RADIO_2_3);
        this.bV.sendEmptyMessage(TTAdConstant.STYLE_SIZE_RADIO_2_3);
    }

    @Override // com.kwad.sdk.core.j.a
    @MainThread
    public final void a(final com.kwad.sdk.core.j.c cVar) {
        ar.checkUiThread();
        if (cVar == null) {
            return;
        }
        by.postOnUiThread(new bi() { // from class: com.kwad.components.core.widget.a.a.1
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                if (a.this.af()) {
                    cVar.bt();
                } else {
                    cVar.bu();
                }
            }
        });
        if (this.avW == null) {
            this.avW = new HashSet();
        }
        this.avW.add(cVar);
    }
}
