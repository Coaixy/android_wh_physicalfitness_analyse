package com.zjwh.android_wh_physicalfitness.entity.eventbus;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/eventbus/MainTabChangeEvt;", "", "mainModuleId", "", "currentType", "(II)V", "getCurrentType", "()I", "setCurrentType", "(I)V", "getMainModuleId", "setMainModuleId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class MainTabChangeEvt {
    private int currentType;
    private int mainModuleId;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public MainTabChangeEvt() {
        /*
            r3 = this;
            r0 = 3
            r1 = 0
            r2 = 0
            r3.<init>(r2, r2, r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.entity.eventbus.MainTabChangeEvt.<init>():void");
    }

    public static /* synthetic */ MainTabChangeEvt copy$default(MainTabChangeEvt mainTabChangeEvt, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = mainTabChangeEvt.mainModuleId;
        }
        if ((i3 & 2) != 0) {
            i2 = mainTabChangeEvt.currentType;
        }
        return mainTabChangeEvt.copy(i, i2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getMainModuleId() {
        return this.mainModuleId;
    }

    /* renamed from: component2, reason: from getter */
    public final int getCurrentType() {
        return this.currentType;
    }

    @NotNull
    public final MainTabChangeEvt copy(int mainModuleId, int currentType) {
        return new MainTabChangeEvt(mainModuleId, currentType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MainTabChangeEvt)) {
            return false;
        }
        MainTabChangeEvt mainTabChangeEvt = (MainTabChangeEvt) other;
        return this.mainModuleId == mainTabChangeEvt.mainModuleId && this.currentType == mainTabChangeEvt.currentType;
    }

    public final int getCurrentType() {
        return this.currentType;
    }

    public final int getMainModuleId() {
        return this.mainModuleId;
    }

    public int hashCode() {
        return (Integer.hashCode(this.mainModuleId) * 31) + Integer.hashCode(this.currentType);
    }

    public final void setCurrentType(int i) {
        this.currentType = i;
    }

    public final void setMainModuleId(int i) {
        this.mainModuleId = i;
    }

    @NotNull
    public String toString() {
        return "MainTabChangeEvt(mainModuleId=" + this.mainModuleId + ", currentType=" + this.currentType + ")";
    }

    public MainTabChangeEvt(int i, int i2) {
        this.mainModuleId = i;
        this.currentType = i2;
    }

    public /* synthetic */ MainTabChangeEvt(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2);
    }
}
