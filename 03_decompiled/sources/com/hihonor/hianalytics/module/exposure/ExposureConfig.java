package com.hihonor.hianalytics.module.exposure;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class ExposureConfig {

    /* renamed from: a, reason: collision with root package name */
    private float f5148a;
    private boolean b;
    private long c;
    private long d;

    public ExposureConfig(float f, boolean z, long j) {
        this(f, z, j, 500L);
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof ExposureConfig)) {
            return false;
        }
        ExposureConfig exposureConfig = (ExposureConfig) obj;
        return this.f5148a == exposureConfig.f5148a && this.b == exposureConfig.b && this.c == exposureConfig.c && this.d == exposureConfig.d;
    }

    public long getDelayCheckMillis() {
        return this.d;
    }

    public float getRatio() {
        return this.f5148a;
    }

    public long getStayMillis() {
        return this.c;
    }

    public int hashCode() {
        int floatToIntBits = (((Float.floatToIntBits(this.f5148a) + 527) * 31) + (this.b ? 1231 : 1237)) * 31;
        long j = this.c;
        int i = (floatToIntBits + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.d;
        return i + ((int) (j2 ^ (j2 >>> 32)));
    }

    public boolean isRepeat() {
        return this.b;
    }

    public void setDelayCheckMillis(long j) {
        this.d = j;
    }

    public void setRatio(float f) {
        this.f5148a = f;
    }

    public void setRepeat(boolean z) {
        this.b = z;
    }

    public void setStayMillis(long j) {
        this.c = j;
    }

    @NonNull
    public String toString() {
        return "ExposureConfig#" + hashCode() + "{ratio=" + this.f5148a + ",isRepeat=" + this.b + ",stayMillis=" + this.c + ",delayCheckMillis=" + this.d + '}';
    }

    public ExposureConfig(float f, boolean z, long j, long j2) {
        this.f5148a = f;
        this.b = z;
        this.c = j;
        this.d = j2;
    }
}
