package com.kwad.components.ad.reward.monitor;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public enum LivePlayMonitorType {
    AD_LIVE_IMPL_LOAD_ERROR(1),
    LIVE_PLAY_MODULE_RELEASE_INNER_EXCEPTION(9);

    private int type;

    LivePlayMonitorType(int i) {
        this.type = i;
    }

    public final int getValue() {
        return this.type;
    }
}
