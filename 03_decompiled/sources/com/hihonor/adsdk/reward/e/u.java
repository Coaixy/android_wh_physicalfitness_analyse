package com.hihonor.adsdk.reward.e;

import android.content.Context;
import android.view.View;
import com.hihonor.adsdk.common.video.AdVideoSize;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class u extends b {
    public u(View view, Context context) {
        super(view, context);
    }

    @Override // com.hihonor.adsdk.reward.e.b
    public void v() {
        this.I.setVideoViewSize(new AdVideoSize(this.Q, this.R), 1, this.Q);
    }
}
