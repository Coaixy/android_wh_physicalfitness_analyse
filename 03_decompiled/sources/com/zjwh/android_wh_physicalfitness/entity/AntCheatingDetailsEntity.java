package com.zjwh.android_wh_physicalfitness.entity;

import com.igexin.push.core.b;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0011\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0006HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0006HÖ\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/AntCheatingDetailsEntity;", "", "list", "", "Lcom/zjwh/android_wh_physicalfitness/entity/CheatingDetailsEntity;", b.X, "", "(Ljava/util/List;Ljava/lang/String;)V", "getConfig", "()Ljava/lang/String;", "getList", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class AntCheatingDetailsEntity {

    @Nullable
    private final String config;

    @Nullable
    private final List<CheatingDetailsEntity> list;

    /* JADX WARN: Multi-variable type inference failed */
    public AntCheatingDetailsEntity() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AntCheatingDetailsEntity copy$default(AntCheatingDetailsEntity antCheatingDetailsEntity, List list, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            list = antCheatingDetailsEntity.list;
        }
        if ((i & 2) != 0) {
            str = antCheatingDetailsEntity.config;
        }
        return antCheatingDetailsEntity.copy(list, str);
    }

    @Nullable
    public final List<CheatingDetailsEntity> component1() {
        return this.list;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getConfig() {
        return this.config;
    }

    @NotNull
    public final AntCheatingDetailsEntity copy(@Nullable List<CheatingDetailsEntity> list, @Nullable String config) {
        return new AntCheatingDetailsEntity(list, config);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AntCheatingDetailsEntity)) {
            return false;
        }
        AntCheatingDetailsEntity antCheatingDetailsEntity = (AntCheatingDetailsEntity) other;
        return Intrinsics.areEqual(this.list, antCheatingDetailsEntity.list) && Intrinsics.areEqual(this.config, antCheatingDetailsEntity.config);
    }

    @Nullable
    public final String getConfig() {
        return this.config;
    }

    @Nullable
    public final List<CheatingDetailsEntity> getList() {
        return this.list;
    }

    public int hashCode() {
        List<CheatingDetailsEntity> list = this.list;
        int hashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.config;
        return hashCode + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AntCheatingDetailsEntity(list=" + this.list + ", config=" + this.config + ")";
    }

    public AntCheatingDetailsEntity(@Nullable List<CheatingDetailsEntity> list, @Nullable String str) {
        this.list = list;
        this.config = str;
    }

    public /* synthetic */ AntCheatingDetailsEntity(List list, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list, (i & 2) != 0 ? null : str);
    }
}
