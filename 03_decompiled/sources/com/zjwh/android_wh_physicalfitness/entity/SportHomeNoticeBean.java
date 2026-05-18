package com.zjwh.android_wh_physicalfitness.entity;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J)\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/SportHomeNoticeBean;", "", "physicalId", "", "content", "", "type", "(ILjava/lang/String;I)V", "getContent", "()Ljava/lang/String;", "setContent", "(Ljava/lang/String;)V", "getPhysicalId", "()I", "setPhysicalId", "(I)V", "getType", "setType", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class SportHomeNoticeBean {

    @Nullable
    private String content;
    private int physicalId;
    private int type;

    public SportHomeNoticeBean(int i, @Nullable String str, int i2) {
        this.physicalId = i;
        this.content = str;
        this.type = i2;
    }

    public static /* synthetic */ SportHomeNoticeBean copy$default(SportHomeNoticeBean sportHomeNoticeBean, int i, String str, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = sportHomeNoticeBean.physicalId;
        }
        if ((i3 & 2) != 0) {
            str = sportHomeNoticeBean.content;
        }
        if ((i3 & 4) != 0) {
            i2 = sportHomeNoticeBean.type;
        }
        return sportHomeNoticeBean.copy(i, str, i2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getPhysicalId() {
        return this.physicalId;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    /* renamed from: component3, reason: from getter */
    public final int getType() {
        return this.type;
    }

    @NotNull
    public final SportHomeNoticeBean copy(int physicalId, @Nullable String content, int type) {
        return new SportHomeNoticeBean(physicalId, content, type);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SportHomeNoticeBean)) {
            return false;
        }
        SportHomeNoticeBean sportHomeNoticeBean = (SportHomeNoticeBean) other;
        return this.physicalId == sportHomeNoticeBean.physicalId && Intrinsics.areEqual(this.content, sportHomeNoticeBean.content) && this.type == sportHomeNoticeBean.type;
    }

    @Nullable
    public final String getContent() {
        return this.content;
    }

    public final int getPhysicalId() {
        return this.physicalId;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.physicalId) * 31;
        String str = this.content;
        return ((hashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.type);
    }

    public final void setContent(@Nullable String str) {
        this.content = str;
    }

    public final void setPhysicalId(int i) {
        this.physicalId = i;
    }

    public final void setType(int i) {
        this.type = i;
    }

    @NotNull
    public String toString() {
        return "SportHomeNoticeBean(physicalId=" + this.physicalId + ", content=" + this.content + ", type=" + this.type + ")";
    }
}
