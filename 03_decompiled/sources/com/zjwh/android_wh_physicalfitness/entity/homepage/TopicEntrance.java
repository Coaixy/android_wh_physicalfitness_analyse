package com.zjwh.android_wh_physicalfitness.entity.homepage;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J1\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/homepage/TopicEntrance;", "", "topicEntranceId", "", "topicEntranceImgUrl", "", "topicDescription", "topicEntranceJumpUrl", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTopicDescription", "()Ljava/lang/String;", "getTopicEntranceId", "()I", "getTopicEntranceImgUrl", "getTopicEntranceJumpUrl", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class TopicEntrance {

    @NotNull
    private final String topicDescription;
    private final int topicEntranceId;

    @NotNull
    private final String topicEntranceImgUrl;

    @NotNull
    private final String topicEntranceJumpUrl;

    public TopicEntrance(int i, @NotNull String topicEntranceImgUrl, @NotNull String topicDescription, @NotNull String topicEntranceJumpUrl) {
        Intrinsics.checkNotNullParameter(topicEntranceImgUrl, "topicEntranceImgUrl");
        Intrinsics.checkNotNullParameter(topicDescription, "topicDescription");
        Intrinsics.checkNotNullParameter(topicEntranceJumpUrl, "topicEntranceJumpUrl");
        this.topicEntranceId = i;
        this.topicEntranceImgUrl = topicEntranceImgUrl;
        this.topicDescription = topicDescription;
        this.topicEntranceJumpUrl = topicEntranceJumpUrl;
    }

    public static /* synthetic */ TopicEntrance copy$default(TopicEntrance topicEntrance, int i, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = topicEntrance.topicEntranceId;
        }
        if ((i2 & 2) != 0) {
            str = topicEntrance.topicEntranceImgUrl;
        }
        if ((i2 & 4) != 0) {
            str2 = topicEntrance.topicDescription;
        }
        if ((i2 & 8) != 0) {
            str3 = topicEntrance.topicEntranceJumpUrl;
        }
        return topicEntrance.copy(i, str, str2, str3);
    }

    /* renamed from: component1, reason: from getter */
    public final int getTopicEntranceId() {
        return this.topicEntranceId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getTopicEntranceImgUrl() {
        return this.topicEntranceImgUrl;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getTopicDescription() {
        return this.topicDescription;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getTopicEntranceJumpUrl() {
        return this.topicEntranceJumpUrl;
    }

    @NotNull
    public final TopicEntrance copy(int topicEntranceId, @NotNull String topicEntranceImgUrl, @NotNull String topicDescription, @NotNull String topicEntranceJumpUrl) {
        Intrinsics.checkNotNullParameter(topicEntranceImgUrl, "topicEntranceImgUrl");
        Intrinsics.checkNotNullParameter(topicDescription, "topicDescription");
        Intrinsics.checkNotNullParameter(topicEntranceJumpUrl, "topicEntranceJumpUrl");
        return new TopicEntrance(topicEntranceId, topicEntranceImgUrl, topicDescription, topicEntranceJumpUrl);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TopicEntrance)) {
            return false;
        }
        TopicEntrance topicEntrance = (TopicEntrance) other;
        return this.topicEntranceId == topicEntrance.topicEntranceId && Intrinsics.areEqual(this.topicEntranceImgUrl, topicEntrance.topicEntranceImgUrl) && Intrinsics.areEqual(this.topicDescription, topicEntrance.topicDescription) && Intrinsics.areEqual(this.topicEntranceJumpUrl, topicEntrance.topicEntranceJumpUrl);
    }

    @NotNull
    public final String getTopicDescription() {
        return this.topicDescription;
    }

    public final int getTopicEntranceId() {
        return this.topicEntranceId;
    }

    @NotNull
    public final String getTopicEntranceImgUrl() {
        return this.topicEntranceImgUrl;
    }

    @NotNull
    public final String getTopicEntranceJumpUrl() {
        return this.topicEntranceJumpUrl;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.topicEntranceId) * 31) + this.topicEntranceImgUrl.hashCode()) * 31) + this.topicDescription.hashCode()) * 31) + this.topicEntranceJumpUrl.hashCode();
    }

    @NotNull
    public String toString() {
        return "TopicEntrance(topicEntranceId=" + this.topicEntranceId + ", topicEntranceImgUrl=" + this.topicEntranceImgUrl + ", topicDescription=" + this.topicDescription + ", topicEntranceJumpUrl=" + this.topicEntranceJumpUrl + ")";
    }
}
