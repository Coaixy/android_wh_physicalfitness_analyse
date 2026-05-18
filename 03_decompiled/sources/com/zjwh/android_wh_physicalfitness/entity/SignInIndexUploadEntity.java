package com.zjwh.android_wh_physicalfitness.entity;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0005J\u001a\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\nJ\u0013\u0010\u000b\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0007\u001a\u0004\b\u0002\u0010\u0005\"\u0004\b\u0006\u0010\u0004¨\u0006\u0011"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/SignInIndexUploadEntity;", "", "isFinished", "", "(Ljava/lang/Boolean;)V", "()Ljava/lang/Boolean;", "setFinished", "Ljava/lang/Boolean;", "component1", "copy", "(Ljava/lang/Boolean;)Lcom/zjwh/android_wh_physicalfitness/entity/SignInIndexUploadEntity;", "equals", "other", "hashCode", "", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class SignInIndexUploadEntity {

    @Nullable
    private Boolean isFinished;

    /* JADX WARN: Multi-variable type inference failed */
    public SignInIndexUploadEntity() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ SignInIndexUploadEntity copy$default(SignInIndexUploadEntity signInIndexUploadEntity, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = signInIndexUploadEntity.isFinished;
        }
        return signInIndexUploadEntity.copy(bool);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final Boolean getIsFinished() {
        return this.isFinished;
    }

    @NotNull
    public final SignInIndexUploadEntity copy(@Nullable Boolean isFinished) {
        return new SignInIndexUploadEntity(isFinished);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SignInIndexUploadEntity) && Intrinsics.areEqual(this.isFinished, ((SignInIndexUploadEntity) other).isFinished);
    }

    public int hashCode() {
        Boolean bool = this.isFinished;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    @Nullable
    public final Boolean isFinished() {
        return this.isFinished;
    }

    public final void setFinished(@Nullable Boolean bool) {
        this.isFinished = bool;
    }

    @NotNull
    public String toString() {
        return "SignInIndexUploadEntity(isFinished=" + this.isFinished + ")";
    }

    public SignInIndexUploadEntity(@Nullable Boolean bool) {
        this.isFinished = bool;
    }

    public /* synthetic */ SignInIndexUploadEntity(Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? Boolean.FALSE : bool);
    }
}
