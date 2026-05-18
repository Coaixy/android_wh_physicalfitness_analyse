package com.zjwh.android_wh_physicalfitness.entity.tice;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J1\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/tice/PhysicalCurrentModel;", "", "id", "", "name", "", "score", "Lcom/zjwh/android_wh_physicalfitness/entity/tice/UserGradeDetailsBean;", "status", "(ILjava/lang/String;Lcom/zjwh/android_wh_physicalfitness/entity/tice/UserGradeDetailsBean;I)V", "getId", "()I", "getName", "()Ljava/lang/String;", "getScore", "()Lcom/zjwh/android_wh_physicalfitness/entity/tice/UserGradeDetailsBean;", "getStatus", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class PhysicalCurrentModel {
    private final int id;

    @NotNull
    private final String name;

    @NotNull
    private final UserGradeDetailsBean score;
    private final int status;

    public PhysicalCurrentModel(int i, @NotNull String name, @NotNull UserGradeDetailsBean score, int i2) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(score, "score");
        this.id = i;
        this.name = name;
        this.score = score;
        this.status = i2;
    }

    public static /* synthetic */ PhysicalCurrentModel copy$default(PhysicalCurrentModel physicalCurrentModel, int i, String str, UserGradeDetailsBean userGradeDetailsBean, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = physicalCurrentModel.id;
        }
        if ((i3 & 2) != 0) {
            str = physicalCurrentModel.name;
        }
        if ((i3 & 4) != 0) {
            userGradeDetailsBean = physicalCurrentModel.score;
        }
        if ((i3 & 8) != 0) {
            i2 = physicalCurrentModel.status;
        }
        return physicalCurrentModel.copy(i, str, userGradeDetailsBean, i2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final UserGradeDetailsBean getScore() {
        return this.score;
    }

    /* renamed from: component4, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    @NotNull
    public final PhysicalCurrentModel copy(int id, @NotNull String name, @NotNull UserGradeDetailsBean score, int status) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(score, "score");
        return new PhysicalCurrentModel(id, name, score, status);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhysicalCurrentModel)) {
            return false;
        }
        PhysicalCurrentModel physicalCurrentModel = (PhysicalCurrentModel) other;
        return this.id == physicalCurrentModel.id && Intrinsics.areEqual(this.name, physicalCurrentModel.name) && Intrinsics.areEqual(this.score, physicalCurrentModel.score) && this.status == physicalCurrentModel.status;
    }

    public final int getId() {
        return this.id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final UserGradeDetailsBean getScore() {
        return this.score;
    }

    public final int getStatus() {
        return this.status;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.id) * 31) + this.name.hashCode()) * 31) + this.score.hashCode()) * 31) + Integer.hashCode(this.status);
    }

    @NotNull
    public String toString() {
        return "PhysicalCurrentModel(id=" + this.id + ", name=" + this.name + ", score=" + this.score + ", status=" + this.status + ")";
    }

    public /* synthetic */ PhysicalCurrentModel(int i, String str, UserGradeDetailsBean userGradeDetailsBean, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, userGradeDetailsBean, (i3 & 8) != 0 ? 0 : i2);
    }
}
