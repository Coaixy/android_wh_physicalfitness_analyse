package com.kwad.components.core.proxy.launchdialog;

import androidx.lifecycle.Lifecycle;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public interface g {

    public static class a implements g {
        private long aiJ;

        public a(long j) {
            this.aiJ = j;
        }

        public final boolean N(long j) {
            return this.aiJ > 0 && System.currentTimeMillis() - j >= this.aiJ;
        }

        public final String toString() {
            return "DurationMoreThanItem{mDuration=" + this.aiJ + '}';
        }
    }

    public static class b implements g {
        private Lifecycle.Event aiC;

        public b(Lifecycle.Event event) {
            this.aiC = event;
        }

        public final boolean b(Lifecycle.Event event) {
            return this.aiC.equals(event);
        }

        public final String toString() {
            return "PageEventItem{mEvent=" + this.aiC + '}';
        }
    }
}
