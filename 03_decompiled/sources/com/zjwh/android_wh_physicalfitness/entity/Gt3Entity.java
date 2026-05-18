package com.zjwh.android_wh_physicalfitness.entity;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/Gt3Entity;", "", "challenge", "", "gt", "success", "", "(Ljava/lang/String;Ljava/lang/String;I)V", "getChallenge", "()Ljava/lang/String;", "getGt", "getSuccess", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class Gt3Entity {

    @NotNull
    private final String challenge;

    @NotNull
    private final String gt;
    private final int success;

    public Gt3Entity(@NotNull String challenge, @NotNull String gt, int i) {
        Intrinsics.checkNotNullParameter(challenge, "challenge");
        Intrinsics.checkNotNullParameter(gt, "gt");
        this.challenge = challenge;
        this.gt = gt;
        this.success = i;
    }

    public static /* synthetic */ Gt3Entity copy$default(Gt3Entity gt3Entity, String str, String str2, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = gt3Entity.challenge;
        }
        if ((i2 & 2) != 0) {
            str2 = gt3Entity.gt;
        }
        if ((i2 & 4) != 0) {
            i = gt3Entity.success;
        }
        return gt3Entity.copy(str, str2, i);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getChallenge() {
        return this.challenge;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getGt() {
        return this.gt;
    }

    /* renamed from: component3, reason: from getter */
    public final int getSuccess() {
        return this.success;
    }

    @NotNull
    public final Gt3Entity copy(@NotNull String challenge, @NotNull String gt, int success) {
        Intrinsics.checkNotNullParameter(challenge, "challenge");
        Intrinsics.checkNotNullParameter(gt, "gt");
        return new Gt3Entity(challenge, gt, success);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Gt3Entity)) {
            return false;
        }
        Gt3Entity gt3Entity = (Gt3Entity) other;
        return Intrinsics.areEqual(this.challenge, gt3Entity.challenge) && Intrinsics.areEqual(this.gt, gt3Entity.gt) && this.success == gt3Entity.success;
    }

    @NotNull
    public final String getChallenge() {
        return this.challenge;
    }

    @NotNull
    public final String getGt() {
        return this.gt;
    }

    public final int getSuccess() {
        return this.success;
    }

    public int hashCode() {
        return (((this.challenge.hashCode() * 31) + this.gt.hashCode()) * 31) + Integer.hashCode(this.success);
    }

    @NotNull
    public String toString() {
        return "Gt3Entity(challenge=" + this.challenge + ", gt=" + this.gt + ", success=" + this.success + ")";
    }
}
