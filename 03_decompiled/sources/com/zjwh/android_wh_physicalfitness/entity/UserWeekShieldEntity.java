package com.zjwh.android_wh_physicalfitness.entity;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/UserWeekShieldEntity;", "", "id", "", "status", "type", "uid", "(IIII)V", "getId", "()I", "getStatus", "getType", "getUid", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class UserWeekShieldEntity {
    private final int id;
    private final int status;
    private final int type;
    private final int uid;

    public UserWeekShieldEntity(int i, int i2, int i3, int i4) {
        this.id = i;
        this.status = i2;
        this.type = i3;
        this.uid = i4;
    }

    public static /* synthetic */ UserWeekShieldEntity copy$default(UserWeekShieldEntity userWeekShieldEntity, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = userWeekShieldEntity.id;
        }
        if ((i5 & 2) != 0) {
            i2 = userWeekShieldEntity.status;
        }
        if ((i5 & 4) != 0) {
            i3 = userWeekShieldEntity.type;
        }
        if ((i5 & 8) != 0) {
            i4 = userWeekShieldEntity.uid;
        }
        return userWeekShieldEntity.copy(i, i2, i3, i4);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    /* renamed from: component3, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* renamed from: component4, reason: from getter */
    public final int getUid() {
        return this.uid;
    }

    @NotNull
    public final UserWeekShieldEntity copy(int id, int status, int type, int uid) {
        return new UserWeekShieldEntity(id, status, type, uid);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserWeekShieldEntity)) {
            return false;
        }
        UserWeekShieldEntity userWeekShieldEntity = (UserWeekShieldEntity) other;
        return this.id == userWeekShieldEntity.id && this.status == userWeekShieldEntity.status && this.type == userWeekShieldEntity.type && this.uid == userWeekShieldEntity.uid;
    }

    public final int getId() {
        return this.id;
    }

    public final int getStatus() {
        return this.status;
    }

    public final int getType() {
        return this.type;
    }

    public final int getUid() {
        return this.uid;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.id) * 31) + Integer.hashCode(this.status)) * 31) + Integer.hashCode(this.type)) * 31) + Integer.hashCode(this.uid);
    }

    @NotNull
    public String toString() {
        return "UserWeekShieldEntity(id=" + this.id + ", status=" + this.status + ", type=" + this.type + ", uid=" + this.uid + ")";
    }
}
