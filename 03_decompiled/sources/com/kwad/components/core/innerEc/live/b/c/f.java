package com.kwad.components.core.innerEc.live.b.c;

import com.kwad.sdk.R;
import com.kwad.sdk.widget.swipe.HorizontalSwipeLayout;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class f extends com.kwad.components.core.innerEc.live.b.a.a {
    private HorizontalSwipeLayout VG;
    private final HorizontalSwipeLayout.a VH = new HorizontalSwipeLayout.a() { // from class: com.kwad.components.core.innerEc.live.b.c.f.1
        @Override // com.kwad.sdk.widget.swipe.HorizontalSwipeLayout.a
        public final void sg() {
            if (f.this.TC.Ut != null) {
                f.this.TC.Ut.rx();
            }
        }

        @Override // com.kwad.sdk.widget.swipe.HorizontalSwipeLayout.a
        public final void sh() {
            if (f.this.TC.Ut != null) {
                f.this.TC.Ut.ry();
            }
        }
    };

    @Override // com.kwad.components.core.innerEc.live.b.a.a, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        this.VG.a(this.VH);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.VG = (HorizontalSwipeLayout) findViewById(R.id.ksad_live_horizontal_swipe_layout);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onDestroy() {
        super.onDestroy();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.VG.b(this.VH);
    }
}
