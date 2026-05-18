package com.zjwh.android_wh_physicalfitness.entity.mine;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010\u0006J\t\u0010\f\u001a\u00020\u0004HÆ\u0003J\u0010\u0010\r\u001a\u0004\u0018\u00018\u0000HÆ\u0003¢\u0006\u0002\u0010\nJ*\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00018\u0000HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0005\u001a\u0004\u0018\u00018\u0000¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/mine/EventSimple;", ExifInterface.GPS_DIRECTION_TRUE, "", "eventCode", "", "eventDate", "(ILjava/lang/Object;)V", "getEventCode", "()I", "getEventDate", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "component2", "copy", "(ILjava/lang/Object;)Lcom/zjwh/android_wh_physicalfitness/entity/mine/EventSimple;", "equals", "", "other", "hashCode", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class EventSimple<T> {
    private final int eventCode;

    @Nullable
    private final T eventDate;

    public EventSimple(int i, @Nullable T t) {
        this.eventCode = i;
        this.eventDate = t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EventSimple copy$default(EventSimple eventSimple, int i, Object obj, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            i = eventSimple.eventCode;
        }
        if ((i2 & 2) != 0) {
            obj = eventSimple.eventDate;
        }
        return eventSimple.copy(i, obj);
    }

    /* renamed from: component1, reason: from getter */
    public final int getEventCode() {
        return this.eventCode;
    }

    @Nullable
    public final T component2() {
        return this.eventDate;
    }

    @NotNull
    public final EventSimple<T> copy(int eventCode, @Nullable T eventDate) {
        return new EventSimple<>(eventCode, eventDate);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EventSimple)) {
            return false;
        }
        EventSimple eventSimple = (EventSimple) other;
        return this.eventCode == eventSimple.eventCode && Intrinsics.areEqual(this.eventDate, eventSimple.eventDate);
    }

    public final int getEventCode() {
        return this.eventCode;
    }

    @Nullable
    public final T getEventDate() {
        return this.eventDate;
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.eventCode) * 31;
        T t = this.eventDate;
        return hashCode + (t == null ? 0 : t.hashCode());
    }

    @NotNull
    public String toString() {
        return "EventSimple(eventCode=" + this.eventCode + ", eventDate=" + this.eventDate + ")";
    }

    public /* synthetic */ EventSimple(int i, Object obj, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? null : obj);
    }
}
