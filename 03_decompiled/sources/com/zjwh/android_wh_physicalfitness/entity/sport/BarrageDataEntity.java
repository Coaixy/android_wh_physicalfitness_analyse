package com.zjwh.android_wh_physicalfitness.entity.sport;

import com.opos.acs.st.STManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0010J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\fHÆ\u0003J\u0010\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0006HÆ\u0003J\t\u0010&\u001a\u00020\u0006HÆ\u0003J\t\u0010'\u001a\u00020\u0006HÆ\u0003J\t\u0010(\u001a\u00020\u0006HÆ\u0003J\t\u0010)\u001a\u00020\u0006HÆ\u0003J\t\u0010*\u001a\u00020\fHÆ\u0003J\t\u0010+\u001a\u00020\u0006HÆ\u0003J~\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010-J\u0013\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u00020\fHÖ\u0001J\t\u00102\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\n\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\r\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0012R\u0011\u0010\u000e\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001e¨\u00063"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/sport/BarrageDataEntity;", "", "barrageId", "", STManager.KEY_CATEGORY_ID, "content", "", "textColor", "startColor", "endColor", "angle", "status", "", "remarks", "used", "initialization", "(JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ILjava/lang/Long;)V", "getAngle", "()Ljava/lang/String;", "getBarrageId", "()J", "getCategoryId", "getContent", "getEndColor", "getInitialization", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getRemarks", "getStartColor", "getStatus", "()I", "getTextColor", "getUsed", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ILjava/lang/Long;)Lcom/zjwh/android_wh_physicalfitness/entity/sport/BarrageDataEntity;", "equals", "", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class BarrageDataEntity {

    @NotNull
    private final String angle;
    private final long barrageId;
    private final long categoryId;

    @NotNull
    private final String content;

    @NotNull
    private final String endColor;

    @Nullable
    private final Long initialization;

    @NotNull
    private final String remarks;

    @NotNull
    private final String startColor;
    private final int status;

    @NotNull
    private final String textColor;
    private final int used;

    public BarrageDataEntity(long j, long j2, @NotNull String content, @NotNull String textColor, @NotNull String startColor, @NotNull String endColor, @NotNull String angle, int i, @NotNull String remarks, int i2, @Nullable Long l) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(textColor, "textColor");
        Intrinsics.checkNotNullParameter(startColor, "startColor");
        Intrinsics.checkNotNullParameter(endColor, "endColor");
        Intrinsics.checkNotNullParameter(angle, "angle");
        Intrinsics.checkNotNullParameter(remarks, "remarks");
        this.barrageId = j;
        this.categoryId = j2;
        this.content = content;
        this.textColor = textColor;
        this.startColor = startColor;
        this.endColor = endColor;
        this.angle = angle;
        this.status = i;
        this.remarks = remarks;
        this.used = i2;
        this.initialization = l;
    }

    /* renamed from: component1, reason: from getter */
    public final long getBarrageId() {
        return this.barrageId;
    }

    /* renamed from: component10, reason: from getter */
    public final int getUsed() {
        return this.used;
    }

    @Nullable
    /* renamed from: component11, reason: from getter */
    public final Long getInitialization() {
        return this.initialization;
    }

    /* renamed from: component2, reason: from getter */
    public final long getCategoryId() {
        return this.categoryId;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getTextColor() {
        return this.textColor;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getStartColor() {
        return this.startColor;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getEndColor() {
        return this.endColor;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final String getAngle() {
        return this.angle;
    }

    /* renamed from: component8, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    @NotNull
    /* renamed from: component9, reason: from getter */
    public final String getRemarks() {
        return this.remarks;
    }

    @NotNull
    public final BarrageDataEntity copy(long barrageId, long categoryId, @NotNull String content, @NotNull String textColor, @NotNull String startColor, @NotNull String endColor, @NotNull String angle, int status, @NotNull String remarks, int used, @Nullable Long initialization) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(textColor, "textColor");
        Intrinsics.checkNotNullParameter(startColor, "startColor");
        Intrinsics.checkNotNullParameter(endColor, "endColor");
        Intrinsics.checkNotNullParameter(angle, "angle");
        Intrinsics.checkNotNullParameter(remarks, "remarks");
        return new BarrageDataEntity(barrageId, categoryId, content, textColor, startColor, endColor, angle, status, remarks, used, initialization);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BarrageDataEntity)) {
            return false;
        }
        BarrageDataEntity barrageDataEntity = (BarrageDataEntity) other;
        return this.barrageId == barrageDataEntity.barrageId && this.categoryId == barrageDataEntity.categoryId && Intrinsics.areEqual(this.content, barrageDataEntity.content) && Intrinsics.areEqual(this.textColor, barrageDataEntity.textColor) && Intrinsics.areEqual(this.startColor, barrageDataEntity.startColor) && Intrinsics.areEqual(this.endColor, barrageDataEntity.endColor) && Intrinsics.areEqual(this.angle, barrageDataEntity.angle) && this.status == barrageDataEntity.status && Intrinsics.areEqual(this.remarks, barrageDataEntity.remarks) && this.used == barrageDataEntity.used && Intrinsics.areEqual(this.initialization, barrageDataEntity.initialization);
    }

    @NotNull
    public final String getAngle() {
        return this.angle;
    }

    public final long getBarrageId() {
        return this.barrageId;
    }

    public final long getCategoryId() {
        return this.categoryId;
    }

    @NotNull
    public final String getContent() {
        return this.content;
    }

    @NotNull
    public final String getEndColor() {
        return this.endColor;
    }

    @Nullable
    public final Long getInitialization() {
        return this.initialization;
    }

    @NotNull
    public final String getRemarks() {
        return this.remarks;
    }

    @NotNull
    public final String getStartColor() {
        return this.startColor;
    }

    public final int getStatus() {
        return this.status;
    }

    @NotNull
    public final String getTextColor() {
        return this.textColor;
    }

    public final int getUsed() {
        return this.used;
    }

    public int hashCode() {
        int hashCode = ((((((((((((((((((Long.hashCode(this.barrageId) * 31) + Long.hashCode(this.categoryId)) * 31) + this.content.hashCode()) * 31) + this.textColor.hashCode()) * 31) + this.startColor.hashCode()) * 31) + this.endColor.hashCode()) * 31) + this.angle.hashCode()) * 31) + Integer.hashCode(this.status)) * 31) + this.remarks.hashCode()) * 31) + Integer.hashCode(this.used)) * 31;
        Long l = this.initialization;
        return hashCode + (l == null ? 0 : l.hashCode());
    }

    @NotNull
    public String toString() {
        return "BarrageDataEntity(barrageId=" + this.barrageId + ", categoryId=" + this.categoryId + ", content=" + this.content + ", textColor=" + this.textColor + ", startColor=" + this.startColor + ", endColor=" + this.endColor + ", angle=" + this.angle + ", status=" + this.status + ", remarks=" + this.remarks + ", used=" + this.used + ", initialization=" + this.initialization + ")";
    }
}
