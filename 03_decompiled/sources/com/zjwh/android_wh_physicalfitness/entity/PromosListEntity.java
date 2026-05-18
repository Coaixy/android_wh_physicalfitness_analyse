package com.zjwh.android_wh_physicalfitness.entity;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0002\u0010\bJ\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/PromosListEntity;", "", "actsList", "", "Lcom/zjwh/android_wh_physicalfitness/entity/PromosEntity;", "contactId", "", "rzzzid", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getActsList", "()Ljava/util/List;", "getContactId", "()Ljava/lang/String;", "getRzzzid", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class PromosListEntity {

    @NotNull
    private final List<PromosEntity> actsList;

    @NotNull
    private final String contactId;

    @NotNull
    private final String rzzzid;

    public PromosListEntity(@NotNull List<PromosEntity> actsList, @NotNull String contactId, @NotNull String rzzzid) {
        Intrinsics.checkNotNullParameter(actsList, "actsList");
        Intrinsics.checkNotNullParameter(contactId, "contactId");
        Intrinsics.checkNotNullParameter(rzzzid, "rzzzid");
        this.actsList = actsList;
        this.contactId = contactId;
        this.rzzzid = rzzzid;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PromosListEntity copy$default(PromosListEntity promosListEntity, List list, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = promosListEntity.actsList;
        }
        if ((i & 2) != 0) {
            str = promosListEntity.contactId;
        }
        if ((i & 4) != 0) {
            str2 = promosListEntity.rzzzid;
        }
        return promosListEntity.copy(list, str, str2);
    }

    @NotNull
    public final List<PromosEntity> component1() {
        return this.actsList;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getContactId() {
        return this.contactId;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getRzzzid() {
        return this.rzzzid;
    }

    @NotNull
    public final PromosListEntity copy(@NotNull List<PromosEntity> actsList, @NotNull String contactId, @NotNull String rzzzid) {
        Intrinsics.checkNotNullParameter(actsList, "actsList");
        Intrinsics.checkNotNullParameter(contactId, "contactId");
        Intrinsics.checkNotNullParameter(rzzzid, "rzzzid");
        return new PromosListEntity(actsList, contactId, rzzzid);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PromosListEntity)) {
            return false;
        }
        PromosListEntity promosListEntity = (PromosListEntity) other;
        return Intrinsics.areEqual(this.actsList, promosListEntity.actsList) && Intrinsics.areEqual(this.contactId, promosListEntity.contactId) && Intrinsics.areEqual(this.rzzzid, promosListEntity.rzzzid);
    }

    @NotNull
    public final List<PromosEntity> getActsList() {
        return this.actsList;
    }

    @NotNull
    public final String getContactId() {
        return this.contactId;
    }

    @NotNull
    public final String getRzzzid() {
        return this.rzzzid;
    }

    public int hashCode() {
        return (((this.actsList.hashCode() * 31) + this.contactId.hashCode()) * 31) + this.rzzzid.hashCode();
    }

    @NotNull
    public String toString() {
        return "PromosListEntity(actsList=" + this.actsList + ", contactId=" + this.contactId + ", rzzzid=" + this.rzzzid + ")";
    }
}
