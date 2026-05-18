package com.amap.api.col.p0003nsl;

import android.view.VelocityTracker;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class gc {

    /* renamed from: a, reason: collision with root package name */
    static final c f2636a = new b();

    public static class a implements c {
        @Override // com.amap.api.col.3nsl.gc.c
        public final float a(VelocityTracker velocityTracker, int i) {
            return velocityTracker.getXVelocity();
        }

        @Override // com.amap.api.col.3nsl.gc.c
        public final float b(VelocityTracker velocityTracker, int i) {
            return velocityTracker.getYVelocity();
        }
    }

    public static class b implements c {
        private static float c(VelocityTracker velocityTracker, int i) {
            return velocityTracker.getXVelocity(i);
        }

        private static float d(VelocityTracker velocityTracker, int i) {
            return velocityTracker.getYVelocity(i);
        }

        @Override // com.amap.api.col.3nsl.gc.c
        public final float a(VelocityTracker velocityTracker, int i) {
            return c(velocityTracker, i);
        }

        @Override // com.amap.api.col.3nsl.gc.c
        public final float b(VelocityTracker velocityTracker, int i) {
            return d(velocityTracker, i);
        }
    }

    public interface c {
        float a(VelocityTracker velocityTracker, int i);

        float b(VelocityTracker velocityTracker, int i);
    }

    public static float a(VelocityTracker velocityTracker, int i) {
        return f2636a.a(velocityTracker, i);
    }

    public static float b(VelocityTracker velocityTracker, int i) {
        return f2636a.b(velocityTracker, i);
    }
}
