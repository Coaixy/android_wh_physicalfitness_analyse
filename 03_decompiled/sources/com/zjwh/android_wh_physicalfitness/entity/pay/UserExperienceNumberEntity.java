package com.zjwh.android_wh_physicalfitness.entity.pay;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0010\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J&\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\rJ\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\t\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/pay/UserExperienceNumberEntity;", "", "experienceCardNumber", "", "giveCardNumber", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "getExperienceCardNumber", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getGiveCardNumber", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/zjwh/android_wh_physicalfitness/entity/pay/UserExperienceNumberEntity;", "equals", "", "other", "hashCode", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class UserExperienceNumberEntity {

    @Nullable
    private final Integer experienceCardNumber;

    @Nullable
    private final Integer giveCardNumber;

    /* JADX WARN: Multi-variable type inference failed */
    public UserExperienceNumberEntity() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ UserExperienceNumberEntity copy$default(UserExperienceNumberEntity userExperienceNumberEntity, Integer num, Integer num2, int i, Object obj) {
        if ((i & 1) != 0) {
            num = userExperienceNumberEntity.experienceCardNumber;
        }
        if ((i & 2) != 0) {
            num2 = userExperienceNumberEntity.giveCardNumber;
        }
        return userExperienceNumberEntity.copy(num, num2);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final Integer getExperienceCardNumber() {
        return this.experienceCardNumber;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final Integer getGiveCardNumber() {
        return this.giveCardNumber;
    }

    @NotNull
    public final UserExperienceNumberEntity copy(@Nullable Integer experienceCardNumber, @Nullable Integer giveCardNumber) {
        return new UserExperienceNumberEntity(experienceCardNumber, giveCardNumber);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserExperienceNumberEntity)) {
            return false;
        }
        UserExperienceNumberEntity userExperienceNumberEntity = (UserExperienceNumberEntity) other;
        return Intrinsics.areEqual(this.experienceCardNumber, userExperienceNumberEntity.experienceCardNumber) && Intrinsics.areEqual(this.giveCardNumber, userExperienceNumberEntity.giveCardNumber);
    }

    @Nullable
    public final Integer getExperienceCardNumber() {
        return this.experienceCardNumber;
    }

    @Nullable
    public final Integer getGiveCardNumber() {
        return this.giveCardNumber;
    }

    public int hashCode() {
        Integer num = this.experienceCardNumber;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.giveCardNumber;
        return hashCode + (num2 != null ? num2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "UserExperienceNumberEntity(experienceCardNumber=" + this.experienceCardNumber + ", giveCardNumber=" + this.giveCardNumber + ")";
    }

    public UserExperienceNumberEntity(@Nullable Integer num, @Nullable Integer num2) {
        this.experienceCardNumber = num;
        this.giveCardNumber = num2;
    }

    public /* synthetic */ UserExperienceNumberEntity(Integer num, Integer num2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0 : num, (i & 2) != 0 ? 0 : num2);
    }
}
