package com.zjwh.android_wh_physicalfitness.entity.tice;

import android.os.Parcel;
import android.os.Parcelable;
import com.cdo.oaps.ad.OapsKey;
import com.huawei.openalliance.ad.constant.br;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u0000 )2\u00020\u0001:\u0001)B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B1\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u001a\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\bj\n\u0012\u0004\u0012\u00020\t\u0018\u0001`\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\u001d\u0010\u001b\u001a\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\bj\n\u0012\u0004\u0012\u00020\t\u0018\u0001`\nHÆ\u0003J\t\u0010\u001c\u001a\u00020\fHÆ\u0003J;\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u001c\b\u0002\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\bj\n\u0012\u0004\u0012\u00020\t\u0018\u0001`\n2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\b\u0010\u001e\u001a\u00020\fH\u0016J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020\fHÖ\u0001J\t\u0010$\u001a\u00020%HÖ\u0001J\u0018\u0010&\u001a\u00020'2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010(\u001a\u00020\fH\u0016R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R.\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\bj\n\u0012\u0004\u0012\u00020\t\u0018\u0001`\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006*"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/tice/TiCeRoot3;", "Landroid/os/Parcelable;", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "recordDate", "", "itemList", "Ljava/util/ArrayList;", "Lcom/zjwh/android_wh_physicalfitness/entity/tice/TiCeItem3;", "Lkotlin/collections/ArrayList;", "hasFinish", "", "(JLjava/util/ArrayList;I)V", "getHasFinish", "()I", "setHasFinish", "(I)V", "getItemList", "()Ljava/util/ArrayList;", "setItemList", "(Ljava/util/ArrayList;)V", "getRecordDate", "()J", "setRecordDate", "(J)V", "component1", "component2", "component3", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", br.f.z, "CREATOR", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class TiCeRoot3 implements Parcelable {

    /* renamed from: CREATOR, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private int hasFinish;

    @Nullable
    private ArrayList<TiCeItem3> itemList;
    private long recordDate;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001d\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/tice/TiCeRoot3$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/zjwh/android_wh_physicalfitness/entity/tice/TiCeRoot3;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", OapsKey.KEY_SIZE, "", "(I)[Lcom/zjwh/android_wh_physicalfitness/entity/tice/TiCeRoot3;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* renamed from: com.zjwh.android_wh_physicalfitness.entity.tice.TiCeRoot3$CREATOR, reason: from kotlin metadata */
    public static final class Companion implements Parcelable.Creator<TiCeRoot3> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public TiCeRoot3 createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new TiCeRoot3(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public TiCeRoot3[] newArray(int size) {
            return new TiCeRoot3[size];
        }
    }

    public TiCeRoot3(long j, @Nullable ArrayList<TiCeItem3> arrayList, int i) {
        this.recordDate = j;
        this.itemList = arrayList;
        this.hasFinish = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TiCeRoot3 copy$default(TiCeRoot3 tiCeRoot3, long j, ArrayList arrayList, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j = tiCeRoot3.recordDate;
        }
        if ((i2 & 2) != 0) {
            arrayList = tiCeRoot3.itemList;
        }
        if ((i2 & 4) != 0) {
            i = tiCeRoot3.hasFinish;
        }
        return tiCeRoot3.copy(j, arrayList, i);
    }

    /* renamed from: component1, reason: from getter */
    public final long getRecordDate() {
        return this.recordDate;
    }

    @Nullable
    public final ArrayList<TiCeItem3> component2() {
        return this.itemList;
    }

    /* renamed from: component3, reason: from getter */
    public final int getHasFinish() {
        return this.hasFinish;
    }

    @NotNull
    public final TiCeRoot3 copy(long recordDate, @Nullable ArrayList<TiCeItem3> itemList, int hasFinish) {
        return new TiCeRoot3(recordDate, itemList, hasFinish);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TiCeRoot3)) {
            return false;
        }
        TiCeRoot3 tiCeRoot3 = (TiCeRoot3) other;
        return this.recordDate == tiCeRoot3.recordDate && Intrinsics.areEqual(this.itemList, tiCeRoot3.itemList) && this.hasFinish == tiCeRoot3.hasFinish;
    }

    public final int getHasFinish() {
        return this.hasFinish;
    }

    @Nullable
    public final ArrayList<TiCeItem3> getItemList() {
        return this.itemList;
    }

    public final long getRecordDate() {
        return this.recordDate;
    }

    public int hashCode() {
        int hashCode = Long.hashCode(this.recordDate) * 31;
        ArrayList<TiCeItem3> arrayList = this.itemList;
        return ((hashCode + (arrayList == null ? 0 : arrayList.hashCode())) * 31) + Integer.hashCode(this.hasFinish);
    }

    public final void setHasFinish(int i) {
        this.hasFinish = i;
    }

    public final void setItemList(@Nullable ArrayList<TiCeItem3> arrayList) {
        this.itemList = arrayList;
    }

    public final void setRecordDate(long j) {
        this.recordDate = j;
    }

    @NotNull
    public String toString() {
        return "TiCeRoot3(recordDate=" + this.recordDate + ", itemList=" + this.itemList + ", hasFinish=" + this.hasFinish + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeLong(this.recordDate);
        parcel.writeTypedList(this.itemList);
        parcel.writeInt(this.hasFinish);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TiCeRoot3(@NotNull Parcel parcel) {
        this(parcel.readLong(), parcel.createTypedArrayList(TiCeItem3.INSTANCE), parcel.readInt());
        Intrinsics.checkNotNullParameter(parcel, "parcel");
    }
}
