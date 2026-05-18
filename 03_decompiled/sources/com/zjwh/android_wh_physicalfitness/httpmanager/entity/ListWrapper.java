package com.zjwh.android_wh_physicalfitness.httpmanager.entity;

import androidx.exifinterface.media.ExifInterface;
import com.cdo.oaps.ad.OapsKey;
import com.yfanads.android.adx.thirdpart.filedownload.model.FileDownloadModel;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002BM\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0016\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00028\u00000\fj\b\u0012\u0004\u0012\u00028\u0000`\r¢\u0006\u0002\u0010\u000eJ\t\u0010#\u001a\u00020\u0004HÆ\u0003J\t\u0010$\u001a\u00020\u0004HÆ\u0003J\t\u0010%\u001a\u00020\u0007HÆ\u0003J\t\u0010&\u001a\u00020\u0004HÆ\u0003J\t\u0010'\u001a\u00020\u0004HÆ\u0003J\t\u0010(\u001a\u00020\u0004HÆ\u0003J\u0019\u0010)\u001a\u0012\u0012\u0004\u0012\u00028\u00000\fj\b\u0012\u0004\u0012\u00028\u0000`\rHÆ\u0003Je\u0010*\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u00042\u0018\b\u0002\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00028\u00000\fj\b\u0012\u0004\u0012\u00028\u0000`\rHÆ\u0001J\u0013\u0010+\u001a\u00020\u00072\b\u0010,\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010-\u001a\u00020\u0004HÖ\u0001J\t\u0010.\u001a\u00020/HÖ\u0001R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R*\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00028\u00000\fj\b\u0012\u0004\u0012\u00028\u0000`\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\b\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0010\"\u0004\b\u001e\u0010\u0012R\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0010\"\u0004\b \u0010\u0012R\u001a\u0010\n\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0010\"\u0004\b\"\u0010\u0012¨\u00060"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/ListWrapper;", ExifInterface.GPS_DIRECTION_TRUE, "", "curPage", "", "offset", "over", "", "pageCount", OapsKey.KEY_SIZE, FileDownloadModel.TOTAL, "datas", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "(IIZIIILjava/util/ArrayList;)V", "getCurPage", "()I", "setCurPage", "(I)V", "getDatas", "()Ljava/util/ArrayList;", "setDatas", "(Ljava/util/ArrayList;)V", "getOffset", "setOffset", "getOver", "()Z", "setOver", "(Z)V", "getPageCount", "setPageCount", "getSize", "setSize", "getTotal", "setTotal", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "", "httpManager_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class ListWrapper<T> {
    private int curPage;

    @NotNull
    private ArrayList<T> datas;
    private int offset;
    private boolean over;
    private int pageCount;
    private int size;
    private int total;

    public ListWrapper(int i, int i2, boolean z, int i3, int i4, int i5, @NotNull ArrayList<T> datas) {
        Intrinsics.checkNotNullParameter(datas, "datas");
        this.curPage = i;
        this.offset = i2;
        this.over = z;
        this.pageCount = i3;
        this.size = i4;
        this.total = i5;
        this.datas = datas;
    }

    public static /* synthetic */ ListWrapper copy$default(ListWrapper listWrapper, int i, int i2, boolean z, int i3, int i4, int i5, ArrayList arrayList, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i = listWrapper.curPage;
        }
        if ((i6 & 2) != 0) {
            i2 = listWrapper.offset;
        }
        int i7 = i2;
        if ((i6 & 4) != 0) {
            z = listWrapper.over;
        }
        boolean z2 = z;
        if ((i6 & 8) != 0) {
            i3 = listWrapper.pageCount;
        }
        int i8 = i3;
        if ((i6 & 16) != 0) {
            i4 = listWrapper.size;
        }
        int i9 = i4;
        if ((i6 & 32) != 0) {
            i5 = listWrapper.total;
        }
        int i10 = i5;
        if ((i6 & 64) != 0) {
            arrayList = listWrapper.datas;
        }
        return listWrapper.copy(i, i7, z2, i8, i9, i10, arrayList);
    }

    /* renamed from: component1, reason: from getter */
    public final int getCurPage() {
        return this.curPage;
    }

    /* renamed from: component2, reason: from getter */
    public final int getOffset() {
        return this.offset;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getOver() {
        return this.over;
    }

    /* renamed from: component4, reason: from getter */
    public final int getPageCount() {
        return this.pageCount;
    }

    /* renamed from: component5, reason: from getter */
    public final int getSize() {
        return this.size;
    }

    /* renamed from: component6, reason: from getter */
    public final int getTotal() {
        return this.total;
    }

    @NotNull
    public final ArrayList<T> component7() {
        return this.datas;
    }

    @NotNull
    public final ListWrapper<T> copy(int curPage, int offset, boolean over, int pageCount, int size, int total, @NotNull ArrayList<T> datas) {
        Intrinsics.checkNotNullParameter(datas, "datas");
        return new ListWrapper<>(curPage, offset, over, pageCount, size, total, datas);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ListWrapper)) {
            return false;
        }
        ListWrapper listWrapper = (ListWrapper) other;
        return this.curPage == listWrapper.curPage && this.offset == listWrapper.offset && this.over == listWrapper.over && this.pageCount == listWrapper.pageCount && this.size == listWrapper.size && this.total == listWrapper.total && Intrinsics.areEqual(this.datas, listWrapper.datas);
    }

    public final int getCurPage() {
        return this.curPage;
    }

    @NotNull
    public final ArrayList<T> getDatas() {
        return this.datas;
    }

    public final int getOffset() {
        return this.offset;
    }

    public final boolean getOver() {
        return this.over;
    }

    public final int getPageCount() {
        return this.pageCount;
    }

    public final int getSize() {
        return this.size;
    }

    public final int getTotal() {
        return this.total;
    }

    public int hashCode() {
        return (((((((((((Integer.hashCode(this.curPage) * 31) + Integer.hashCode(this.offset)) * 31) + Boolean.hashCode(this.over)) * 31) + Integer.hashCode(this.pageCount)) * 31) + Integer.hashCode(this.size)) * 31) + Integer.hashCode(this.total)) * 31) + this.datas.hashCode();
    }

    public final void setCurPage(int i) {
        this.curPage = i;
    }

    public final void setDatas(@NotNull ArrayList<T> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.datas = arrayList;
    }

    public final void setOffset(int i) {
        this.offset = i;
    }

    public final void setOver(boolean z) {
        this.over = z;
    }

    public final void setPageCount(int i) {
        this.pageCount = i;
    }

    public final void setSize(int i) {
        this.size = i;
    }

    public final void setTotal(int i) {
        this.total = i;
    }

    @NotNull
    public String toString() {
        return "ListWrapper(curPage=" + this.curPage + ", offset=" + this.offset + ", over=" + this.over + ", pageCount=" + this.pageCount + ", size=" + this.size + ", total=" + this.total + ", datas=" + this.datas + ")";
    }
}
