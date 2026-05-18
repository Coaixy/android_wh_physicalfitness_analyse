package com.kwad.components.ad.splashscreen.e;

import android.os.Message;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.kwad.sdk.core.config.e;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class d extends com.kwad.components.core.widget.a.c {
    public d(@NonNull View view, int i) {
        super(view, i);
    }

    @Override // com.kwad.components.core.widget.a.a, com.kwad.sdk.utils.cc.a
    public final void a(Message message) {
        long KG = e.KG();
        if (message.what == 666) {
            zY();
            this.bV.sendEmptyMessageDelayed(TTAdConstant.STYLE_SIZE_RADIO_2_3, KG);
        }
    }

    @Override // com.kwad.components.core.widget.a.c, com.kwad.components.core.widget.a.a
    public final boolean af() {
        com.kwad.sdk.core.c.b.LQ();
        if (!com.kwad.sdk.core.c.b.isEnable()) {
            return super.af();
        }
        com.kwad.sdk.core.c.b.LQ();
        return com.kwad.sdk.core.c.b.isAppOnForeground() && super.af();
    }
}
