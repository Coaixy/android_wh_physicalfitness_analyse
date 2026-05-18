package com.zjwh.android_wh_physicalfitness.entity.sport;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005¢\u0006\u0002\u0010\nJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J;\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\u0003HÖ\u0001J\u0006\u0010%\u001a\u00020\u0005J\u0006\u0010&\u001a\u00020\u0005J\t\u0010'\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\t\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u000eR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006("}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/sport/NftPagerBean;", "", "type", "", "target", "", NotificationCompat.CATEGORY_PROGRESS, "", "completed", "numberType", "(ILjava/lang/String;FLjava/lang/String;Ljava/lang/String;)V", "getCompleted", "()Ljava/lang/String;", "setCompleted", "(Ljava/lang/String;)V", "getNumberType", "setNumberType", "getProgress", "()F", "setProgress", "(F)V", "getTarget", "setTarget", "getType", "()I", "setType", "(I)V", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "targetLength", "targetName", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class NftPagerBean {

    @NotNull
    private String completed;

    @NotNull
    private String numberType;
    private float progress;

    @NotNull
    private String target;
    private int type;

    public NftPagerBean() {
        this(0, null, 0.0f, null, null, 31, null);
    }

    public static /* synthetic */ NftPagerBean copy$default(NftPagerBean nftPagerBean, int i, String str, float f, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = nftPagerBean.type;
        }
        if ((i2 & 2) != 0) {
            str = nftPagerBean.target;
        }
        String str4 = str;
        if ((i2 & 4) != 0) {
            f = nftPagerBean.progress;
        }
        float f2 = f;
        if ((i2 & 8) != 0) {
            str2 = nftPagerBean.completed;
        }
        String str5 = str2;
        if ((i2 & 16) != 0) {
            str3 = nftPagerBean.numberType;
        }
        return nftPagerBean.copy(i, str4, f2, str5, str3);
    }

    /* renamed from: component1, reason: from getter */
    public final int getType() {
        return this.type;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getTarget() {
        return this.target;
    }

    /* renamed from: component3, reason: from getter */
    public final float getProgress() {
        return this.progress;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getCompleted() {
        return this.completed;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getNumberType() {
        return this.numberType;
    }

    @NotNull
    public final NftPagerBean copy(int type, @NotNull String target, float progress, @NotNull String completed, @NotNull String numberType) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(completed, "completed");
        Intrinsics.checkNotNullParameter(numberType, "numberType");
        return new NftPagerBean(type, target, progress, completed, numberType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NftPagerBean)) {
            return false;
        }
        NftPagerBean nftPagerBean = (NftPagerBean) other;
        return this.type == nftPagerBean.type && Intrinsics.areEqual(this.target, nftPagerBean.target) && Float.compare(this.progress, nftPagerBean.progress) == 0 && Intrinsics.areEqual(this.completed, nftPagerBean.completed) && Intrinsics.areEqual(this.numberType, nftPagerBean.numberType);
    }

    @NotNull
    public final String getCompleted() {
        return this.completed;
    }

    @NotNull
    public final String getNumberType() {
        return this.numberType;
    }

    public final float getProgress() {
        return this.progress;
    }

    @NotNull
    public final String getTarget() {
        return this.target;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.type) * 31) + this.target.hashCode()) * 31) + Float.hashCode(this.progress)) * 31) + this.completed.hashCode()) * 31) + this.numberType.hashCode();
    }

    public final void setCompleted(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.completed = str;
    }

    public final void setNumberType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.numberType = str;
    }

    public final void setProgress(float f) {
        this.progress = f;
    }

    public final void setTarget(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.target = str;
    }

    public final void setType(int i) {
        this.type = i;
    }

    @NotNull
    public final String targetLength() {
        int i = this.type;
        return i == 1 ? "晨跑目标:" : i == 2 ? "课外锻炼跑目标:" : "学期目标:";
    }

    @NotNull
    public final String targetName() {
        String str;
        String str2;
        StringBuilder sb;
        String str3;
        int i = this.type;
        if (i == 1) {
            str = this.target;
            str2 = this.numberType;
            sb = new StringBuilder();
            str3 = "晨跑目标:";
        } else if (i == 2) {
            str = this.target;
            str2 = this.numberType;
            sb = new StringBuilder();
            str3 = "课外锻炼跑目标:";
        } else {
            str = this.target;
            str2 = this.numberType;
            sb = new StringBuilder();
            str3 = "学期目标:";
        }
        sb.append(str3);
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    @NotNull
    public String toString() {
        return "NftPagerBean(type=" + this.type + ", target=" + this.target + ", progress=" + this.progress + ", completed=" + this.completed + ", numberType=" + this.numberType + ")";
    }

    public NftPagerBean(int i, @NotNull String target, float f, @NotNull String completed, @NotNull String numberType) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(completed, "completed");
        Intrinsics.checkNotNullParameter(numberType, "numberType");
        this.type = i;
        this.target = target;
        this.progress = f;
        this.completed = completed;
        this.numberType = numberType;
    }

    public /* synthetic */ NftPagerBean(int i, String str, float f, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 1 : i, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? 0.0f : f, (i2 & 8) != 0 ? "" : str2, (i2 & 16) == 0 ? str3 : "");
    }
}
