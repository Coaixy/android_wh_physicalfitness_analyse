package com.zjwh.android_wh_physicalfitness.entity.survey;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/survey/WinnerListItem;", "", "id", "", "nickname", "", "prize", "(ILjava/lang/String;Ljava/lang/String;)V", "getId", "()I", "getNickname", "()Ljava/lang/String;", "getPrize", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class WinnerListItem {

    @SerializedName("id")
    private final int id;

    @SerializedName("nickname")
    @NotNull
    private final String nickname;

    @SerializedName("prize")
    @NotNull
    private final String prize;

    public WinnerListItem() {
        this(0, null, null, 7, null);
    }

    public static /* synthetic */ WinnerListItem copy$default(WinnerListItem winnerListItem, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = winnerListItem.id;
        }
        if ((i2 & 2) != 0) {
            str = winnerListItem.nickname;
        }
        if ((i2 & 4) != 0) {
            str2 = winnerListItem.prize;
        }
        return winnerListItem.copy(i, str, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getNickname() {
        return this.nickname;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getPrize() {
        return this.prize;
    }

    @NotNull
    public final WinnerListItem copy(int id, @NotNull String nickname, @NotNull String prize) {
        Intrinsics.checkNotNullParameter(nickname, "nickname");
        Intrinsics.checkNotNullParameter(prize, "prize");
        return new WinnerListItem(id, nickname, prize);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WinnerListItem)) {
            return false;
        }
        WinnerListItem winnerListItem = (WinnerListItem) other;
        return this.id == winnerListItem.id && Intrinsics.areEqual(this.nickname, winnerListItem.nickname) && Intrinsics.areEqual(this.prize, winnerListItem.prize);
    }

    public final int getId() {
        return this.id;
    }

    @NotNull
    public final String getNickname() {
        return this.nickname;
    }

    @NotNull
    public final String getPrize() {
        return this.prize;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.id) * 31) + this.nickname.hashCode()) * 31) + this.prize.hashCode();
    }

    @NotNull
    public String toString() {
        return "WinnerListItem(id=" + this.id + ", nickname=" + this.nickname + ", prize=" + this.prize + ")";
    }

    public WinnerListItem(int i, @NotNull String nickname, @NotNull String prize) {
        Intrinsics.checkNotNullParameter(nickname, "nickname");
        Intrinsics.checkNotNullParameter(prize, "prize");
        this.id = i;
        this.nickname = nickname;
        this.prize = prize;
    }

    public /* synthetic */ WinnerListItem(int i, String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2);
    }
}
