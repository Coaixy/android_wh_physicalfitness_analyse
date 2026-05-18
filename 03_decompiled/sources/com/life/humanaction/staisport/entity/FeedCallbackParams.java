package com.life.humanaction.staisport.entity;

import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\"\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\b\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J%\u0010\u0018\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\bHÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003JM\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052$\b\u0002\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\b2\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R-\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\f¨\u0006 "}, d2 = {"Lcom/life/humanaction/staisport/entity/FeedCallbackParams;", "", "feedCode", "", "feedMsg", "", "objectInfoArray", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "resSound", "(ILjava/lang/String;Ljava/util/HashMap;I)V", "getFeedCode", "()I", "setFeedCode", "(I)V", "getFeedMsg", "()Ljava/lang/String;", "setFeedMsg", "(Ljava/lang/String;)V", "getObjectInfoArray", "()Ljava/util/HashMap;", "getResSound", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final /* data */ class FeedCallbackParams {
    private int feedCode;

    @NotNull
    private String feedMsg;

    @NotNull
    private final HashMap<Integer, Integer> objectInfoArray;
    private final int resSound;

    public FeedCallbackParams(int i, @NotNull String feedMsg, @NotNull HashMap<Integer, Integer> objectInfoArray, int i2) {
        Intrinsics.checkNotNullParameter(feedMsg, "feedMsg");
        Intrinsics.checkNotNullParameter(objectInfoArray, "objectInfoArray");
        this.feedCode = i;
        this.feedMsg = feedMsg;
        this.objectInfoArray = objectInfoArray;
        this.resSound = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FeedCallbackParams copy$default(FeedCallbackParams feedCallbackParams, int i, String str, HashMap hashMap, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = feedCallbackParams.feedCode;
        }
        if ((i3 & 2) != 0) {
            str = feedCallbackParams.feedMsg;
        }
        if ((i3 & 4) != 0) {
            hashMap = feedCallbackParams.objectInfoArray;
        }
        if ((i3 & 8) != 0) {
            i2 = feedCallbackParams.resSound;
        }
        return feedCallbackParams.copy(i, str, hashMap, i2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getFeedCode() {
        return this.feedCode;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getFeedMsg() {
        return this.feedMsg;
    }

    @NotNull
    public final HashMap<Integer, Integer> component3() {
        return this.objectInfoArray;
    }

    /* renamed from: component4, reason: from getter */
    public final int getResSound() {
        return this.resSound;
    }

    @NotNull
    public final FeedCallbackParams copy(int feedCode, @NotNull String feedMsg, @NotNull HashMap<Integer, Integer> objectInfoArray, int resSound) {
        Intrinsics.checkNotNullParameter(feedMsg, "feedMsg");
        Intrinsics.checkNotNullParameter(objectInfoArray, "objectInfoArray");
        return new FeedCallbackParams(feedCode, feedMsg, objectInfoArray, resSound);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeedCallbackParams)) {
            return false;
        }
        FeedCallbackParams feedCallbackParams = (FeedCallbackParams) other;
        return this.feedCode == feedCallbackParams.feedCode && Intrinsics.areEqual(this.feedMsg, feedCallbackParams.feedMsg) && Intrinsics.areEqual(this.objectInfoArray, feedCallbackParams.objectInfoArray) && this.resSound == feedCallbackParams.resSound;
    }

    public final int getFeedCode() {
        return this.feedCode;
    }

    @NotNull
    public final String getFeedMsg() {
        return this.feedMsg;
    }

    @NotNull
    public final HashMap<Integer, Integer> getObjectInfoArray() {
        return this.objectInfoArray;
    }

    public final int getResSound() {
        return this.resSound;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.feedCode) * 31) + this.feedMsg.hashCode()) * 31) + this.objectInfoArray.hashCode()) * 31) + Integer.hashCode(this.resSound);
    }

    public final void setFeedCode(int i) {
        this.feedCode = i;
    }

    public final void setFeedMsg(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.feedMsg = str;
    }

    @NotNull
    public String toString() {
        return "FeedCallbackParams(feedCode=" + this.feedCode + ", feedMsg=" + this.feedMsg + ", objectInfoArray=" + this.objectInfoArray + ", resSound=" + this.resSound + ')';
    }

    public /* synthetic */ FeedCallbackParams(int i, String str, HashMap hashMap, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i, str, hashMap, i2);
    }
}
