package com.zjwh.android_wh_physicalfitness.entity.exam;

import com.cdo.oaps.ad.OapsKey;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J;\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000e¨\u0006\u001e"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/exam/ExamHistoryListBean;", "", "id", "", "name", "", "date", "", OapsKey.KEY_POINT, "status", "(ILjava/lang/String;JII)V", "getDate", "()J", "getId", "()I", "getName", "()Ljava/lang/String;", "getPoint", "getStatus", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class ExamHistoryListBean {
    private final long date;
    private final int id;

    @NotNull
    private final String name;
    private final int point;
    private final int status;

    public ExamHistoryListBean(int i, @NotNull String name, long j, int i2, int i3) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.id = i;
        this.name = name;
        this.date = j;
        this.point = i2;
        this.status = i3;
    }

    public static /* synthetic */ ExamHistoryListBean copy$default(ExamHistoryListBean examHistoryListBean, int i, String str, long j, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = examHistoryListBean.id;
        }
        if ((i4 & 2) != 0) {
            str = examHistoryListBean.name;
        }
        String str2 = str;
        if ((i4 & 4) != 0) {
            j = examHistoryListBean.date;
        }
        long j2 = j;
        if ((i4 & 8) != 0) {
            i2 = examHistoryListBean.point;
        }
        int i5 = i2;
        if ((i4 & 16) != 0) {
            i3 = examHistoryListBean.status;
        }
        return examHistoryListBean.copy(i, str2, j2, i5, i3);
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

    /* renamed from: component3, reason: from getter */
    public final long getDate() {
        return this.date;
    }

    /* renamed from: component4, reason: from getter */
    public final int getPoint() {
        return this.point;
    }

    /* renamed from: component5, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    @NotNull
    public final ExamHistoryListBean copy(int id, @NotNull String name, long date, int point, int status) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new ExamHistoryListBean(id, name, date, point, status);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExamHistoryListBean)) {
            return false;
        }
        ExamHistoryListBean examHistoryListBean = (ExamHistoryListBean) other;
        return this.id == examHistoryListBean.id && Intrinsics.areEqual(this.name, examHistoryListBean.name) && this.date == examHistoryListBean.date && this.point == examHistoryListBean.point && this.status == examHistoryListBean.status;
    }

    public final long getDate() {
        return this.date;
    }

    public final int getId() {
        return this.id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final int getPoint() {
        return this.point;
    }

    public final int getStatus() {
        return this.status;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.id) * 31) + this.name.hashCode()) * 31) + Long.hashCode(this.date)) * 31) + Integer.hashCode(this.point)) * 31) + Integer.hashCode(this.status);
    }

    @NotNull
    public String toString() {
        return "ExamHistoryListBean(id=" + this.id + ", name=" + this.name + ", date=" + this.date + ", point=" + this.point + ", status=" + this.status + ")";
    }
}
