package com.zjwh.android_wh_physicalfitness.wearable.api;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/wearable/api/WearableBootstrapConfig;", "", "applicationContext", "Landroid/content/Context;", "debugLogging", "", "(Landroid/content/Context;Z)V", "getApplicationContext", "()Landroid/content/Context;", "getDebugLogging", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "wearable_core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* data */ class WearableBootstrapConfig {

    @NotNull
    private final Context applicationContext;
    private final boolean debugLogging;

    public WearableBootstrapConfig(@NotNull Context applicationContext, boolean z) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        this.applicationContext = applicationContext;
        this.debugLogging = z;
    }

    public static /* synthetic */ WearableBootstrapConfig copy$default(WearableBootstrapConfig wearableBootstrapConfig, Context context, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            context = wearableBootstrapConfig.applicationContext;
        }
        if ((i & 2) != 0) {
            z = wearableBootstrapConfig.debugLogging;
        }
        return wearableBootstrapConfig.copy(context, z);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final Context getApplicationContext() {
        return this.applicationContext;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getDebugLogging() {
        return this.debugLogging;
    }

    @NotNull
    public final WearableBootstrapConfig copy(@NotNull Context applicationContext, boolean debugLogging) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        return new WearableBootstrapConfig(applicationContext, debugLogging);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WearableBootstrapConfig)) {
            return false;
        }
        WearableBootstrapConfig wearableBootstrapConfig = (WearableBootstrapConfig) other;
        return Intrinsics.areEqual(this.applicationContext, wearableBootstrapConfig.applicationContext) && this.debugLogging == wearableBootstrapConfig.debugLogging;
    }

    @NotNull
    public final Context getApplicationContext() {
        return this.applicationContext;
    }

    public final boolean getDebugLogging() {
        return this.debugLogging;
    }

    public int hashCode() {
        return (this.applicationContext.hashCode() * 31) + Boolean.hashCode(this.debugLogging);
    }

    @NotNull
    public String toString() {
        return "WearableBootstrapConfig(applicationContext=" + this.applicationContext + ", debugLogging=" + this.debugLogging + ")";
    }

    public /* synthetic */ WearableBootstrapConfig(Context context, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? false : z);
    }
}
