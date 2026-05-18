package com.kwad.components.core.proxy.launchdialog;

import androidx.lifecycle.Lifecycle;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class d {
    private final Lifecycle.Event aiC;
    private final long aiD = System.currentTimeMillis();

    public d(Lifecycle.Event event) {
        this.aiC = event;
    }

    public final String toString() {
        return "LifecycleStamp{mEvent=" + this.aiC + ", mEventTimestamp=" + this.aiD + '}';
    }

    public final Lifecycle.Event vG() {
        return this.aiC;
    }

    public final long vH() {
        return this.aiD;
    }
}
