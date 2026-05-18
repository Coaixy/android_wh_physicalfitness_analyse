package com.kwad.sdk.core.video.videoview;

import android.content.Context;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class b extends RelativeLayout {

    @NonNull
    protected final c aYK;
    private Runnable alW;

    public b(Context context, @NonNull c cVar) {
        super(context);
        this.aYK = cVar;
    }

    public abstract void onPlayStateChanged(int i);

    public void q(int i, int i2) {
    }

    public abstract void reset();

    public abstract void xj();

    public final void xp() {
        xq();
        if (this.alW == null) {
            this.alW = new Runnable() { // from class: com.kwad.sdk.core.video.videoview.b.1
                @Override // java.lang.Runnable
                public final void run() {
                    b.this.xj();
                    if (b.this.alW != null) {
                        b bVar = b.this;
                        bVar.postDelayed(bVar.alW, 1000L);
                    }
                }
            };
        }
        post(this.alW);
    }

    public final void xq() {
        Runnable runnable = this.alW;
        if (runnable != null) {
            removeCallbacks(runnable);
            this.alW = null;
        }
    }
}
