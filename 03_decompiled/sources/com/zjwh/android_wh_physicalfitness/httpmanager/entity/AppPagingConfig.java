package com.zjwh.android_wh_physicalfitness.httpmanager.entity;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J;\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/AppPagingConfig;", "", "pageSize", "", "initialLoadSize", "prefetchDistance", "maxSize", "enablePlaceholders", "", "(IIIIZ)V", "getEnablePlaceholders", "()Z", "getInitialLoadSize", "()I", "getMaxSize", "getPageSize", "getPrefetchDistance", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "", "httpManager_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class AppPagingConfig {
    private final boolean enablePlaceholders;
    private final int initialLoadSize;
    private final int maxSize;
    private final int pageSize;
    private final int prefetchDistance;

    public AppPagingConfig() {
        this(0, 0, 0, 0, false, 31, null);
    }

    public static /* synthetic */ AppPagingConfig copy$default(AppPagingConfig appPagingConfig, int i, int i2, int i3, int i4, boolean z, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = appPagingConfig.pageSize;
        }
        if ((i5 & 2) != 0) {
            i2 = appPagingConfig.initialLoadSize;
        }
        int i6 = i2;
        if ((i5 & 4) != 0) {
            i3 = appPagingConfig.prefetchDistance;
        }
        int i7 = i3;
        if ((i5 & 8) != 0) {
            i4 = appPagingConfig.maxSize;
        }
        int i8 = i4;
        if ((i5 & 16) != 0) {
            z = appPagingConfig.enablePlaceholders;
        }
        return appPagingConfig.copy(i, i6, i7, i8, z);
    }

    /* renamed from: component1, reason: from getter */
    public final int getPageSize() {
        return this.pageSize;
    }

    /* renamed from: component2, reason: from getter */
    public final int getInitialLoadSize() {
        return this.initialLoadSize;
    }

    /* renamed from: component3, reason: from getter */
    public final int getPrefetchDistance() {
        return this.prefetchDistance;
    }

    /* renamed from: component4, reason: from getter */
    public final int getMaxSize() {
        return this.maxSize;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getEnablePlaceholders() {
        return this.enablePlaceholders;
    }

    @NotNull
    public final AppPagingConfig copy(int pageSize, int initialLoadSize, int prefetchDistance, int maxSize, boolean enablePlaceholders) {
        return new AppPagingConfig(pageSize, initialLoadSize, prefetchDistance, maxSize, enablePlaceholders);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppPagingConfig)) {
            return false;
        }
        AppPagingConfig appPagingConfig = (AppPagingConfig) other;
        return this.pageSize == appPagingConfig.pageSize && this.initialLoadSize == appPagingConfig.initialLoadSize && this.prefetchDistance == appPagingConfig.prefetchDistance && this.maxSize == appPagingConfig.maxSize && this.enablePlaceholders == appPagingConfig.enablePlaceholders;
    }

    public final boolean getEnablePlaceholders() {
        return this.enablePlaceholders;
    }

    public final int getInitialLoadSize() {
        return this.initialLoadSize;
    }

    public final int getMaxSize() {
        return this.maxSize;
    }

    public final int getPageSize() {
        return this.pageSize;
    }

    public final int getPrefetchDistance() {
        return this.prefetchDistance;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.pageSize) * 31) + Integer.hashCode(this.initialLoadSize)) * 31) + Integer.hashCode(this.prefetchDistance)) * 31) + Integer.hashCode(this.maxSize)) * 31) + Boolean.hashCode(this.enablePlaceholders);
    }

    @NotNull
    public String toString() {
        return "AppPagingConfig(pageSize=" + this.pageSize + ", initialLoadSize=" + this.initialLoadSize + ", prefetchDistance=" + this.prefetchDistance + ", maxSize=" + this.maxSize + ", enablePlaceholders=" + this.enablePlaceholders + ")";
    }

    public AppPagingConfig(int i, int i2, int i3, int i4, boolean z) {
        this.pageSize = i;
        this.initialLoadSize = i2;
        this.prefetchDistance = i3;
        this.maxSize = i4;
        this.enablePlaceholders = z;
    }

    public /* synthetic */ AppPagingConfig(int i, int i2, int i3, int i4, boolean z, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? 20 : i, (i5 & 2) == 0 ? i2 : 20, (i5 & 4) != 0 ? 1 : i3, (i5 & 8) != 0 ? Integer.MAX_VALUE : i4, (i5 & 16) != 0 ? false : z);
    }
}
