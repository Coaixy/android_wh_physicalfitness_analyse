package com.zjwh.android_wh_physicalfitness.entity.homepage;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/homepage/HomeRemind;", "", "classChooseRemind", "Lcom/zjwh/android_wh_physicalfitness/entity/homepage/ClassChooseRemind;", "(Lcom/zjwh/android_wh_physicalfitness/entity/homepage/ClassChooseRemind;)V", "getClassChooseRemind", "()Lcom/zjwh/android_wh_physicalfitness/entity/homepage/ClassChooseRemind;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class HomeRemind {

    @Nullable
    private final ClassChooseRemind classChooseRemind;

    public HomeRemind(@Nullable ClassChooseRemind classChooseRemind) {
        this.classChooseRemind = classChooseRemind;
    }

    public static /* synthetic */ HomeRemind copy$default(HomeRemind homeRemind, ClassChooseRemind classChooseRemind, int i, Object obj) {
        if ((i & 1) != 0) {
            classChooseRemind = homeRemind.classChooseRemind;
        }
        return homeRemind.copy(classChooseRemind);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final ClassChooseRemind getClassChooseRemind() {
        return this.classChooseRemind;
    }

    @NotNull
    public final HomeRemind copy(@Nullable ClassChooseRemind classChooseRemind) {
        return new HomeRemind(classChooseRemind);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof HomeRemind) && Intrinsics.areEqual(this.classChooseRemind, ((HomeRemind) other).classChooseRemind);
    }

    @Nullable
    public final ClassChooseRemind getClassChooseRemind() {
        return this.classChooseRemind;
    }

    public int hashCode() {
        ClassChooseRemind classChooseRemind = this.classChooseRemind;
        if (classChooseRemind == null) {
            return 0;
        }
        return classChooseRemind.hashCode();
    }

    @NotNull
    public String toString() {
        return "HomeRemind(classChooseRemind=" + this.classChooseRemind + ")";
    }
}
