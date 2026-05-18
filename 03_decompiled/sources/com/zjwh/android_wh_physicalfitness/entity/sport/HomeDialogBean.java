package com.zjwh.android_wh_physicalfitness.entity.sport;

import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001a2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u001aB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0011\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0000H\u0096\u0002J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0010\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/sport/HomeDialogBean;", "", "dialog", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;", "level", "", "(Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;I)V", "getDialog", "()Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;", "setDialog", "(Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;)V", "getLevel", "()I", "setLevel", "(I)V", "compareTo", "other", "component1", "component2", "copy", "equals", "", "", "hashCode", "toString", "", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class HomeDialogBean implements Comparable<HomeDialogBean> {
    public static final int LEVEL_ACTIVITY = 200;
    public static final int LEVEL_BOUNCE = 100;
    public static final int LEVEL_SECRET = 500;
    public static final int LEVEL_SPORT = 400;
    public static final int LEVEL_VERSION = 300;

    @NotNull
    private BaseDialog dialog;
    private int level;

    public HomeDialogBean(@NotNull BaseDialog dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        this.dialog = dialog;
        this.level = i;
    }

    public static /* synthetic */ HomeDialogBean copy$default(HomeDialogBean homeDialogBean, BaseDialog baseDialog, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            baseDialog = homeDialogBean.dialog;
        }
        if ((i2 & 2) != 0) {
            i = homeDialogBean.level;
        }
        return homeDialogBean.copy(baseDialog, i);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final BaseDialog getDialog() {
        return this.dialog;
    }

    /* renamed from: component2, reason: from getter */
    public final int getLevel() {
        return this.level;
    }

    @NotNull
    public final HomeDialogBean copy(@NotNull BaseDialog dialog, int level) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        return new HomeDialogBean(dialog, level);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HomeDialogBean)) {
            return false;
        }
        HomeDialogBean homeDialogBean = (HomeDialogBean) other;
        return Intrinsics.areEqual(this.dialog, homeDialogBean.dialog) && this.level == homeDialogBean.level;
    }

    @NotNull
    public final BaseDialog getDialog() {
        return this.dialog;
    }

    public final int getLevel() {
        return this.level;
    }

    public int hashCode() {
        return (this.dialog.hashCode() * 31) + Integer.hashCode(this.level);
    }

    public final void setDialog(@NotNull BaseDialog baseDialog) {
        Intrinsics.checkNotNullParameter(baseDialog, "<set-?>");
        this.dialog = baseDialog;
    }

    public final void setLevel(int i) {
        this.level = i;
    }

    @NotNull
    public String toString() {
        return "HomeDialogBean(dialog=" + this.dialog + ", level=" + this.level + ")";
    }

    @Override // java.lang.Comparable
    public int compareTo(@NotNull HomeDialogBean other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other.level - this.level;
    }
}
