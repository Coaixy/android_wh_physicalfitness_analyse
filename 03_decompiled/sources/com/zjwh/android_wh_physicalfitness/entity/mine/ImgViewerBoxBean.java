package com.zjwh.android_wh_physicalfitness.entity.mine;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J%\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/mine/ImgViewerBoxBean;", "", "selectedComponentsId", "", "list", "", "Lcom/zjwh/android_wh_physicalfitness/entity/mine/SelectedComponentsBean;", "(ILjava/util/List;)V", "getList", "()Ljava/util/List;", "getSelectedComponentsId", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class ImgViewerBoxBean {

    @Nullable
    private final List<SelectedComponentsBean> list;
    private final int selectedComponentsId;

    public ImgViewerBoxBean(int i, @Nullable List<SelectedComponentsBean> list) {
        this.selectedComponentsId = i;
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ImgViewerBoxBean copy$default(ImgViewerBoxBean imgViewerBoxBean, int i, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = imgViewerBoxBean.selectedComponentsId;
        }
        if ((i2 & 2) != 0) {
            list = imgViewerBoxBean.list;
        }
        return imgViewerBoxBean.copy(i, list);
    }

    /* renamed from: component1, reason: from getter */
    public final int getSelectedComponentsId() {
        return this.selectedComponentsId;
    }

    @Nullable
    public final List<SelectedComponentsBean> component2() {
        return this.list;
    }

    @NotNull
    public final ImgViewerBoxBean copy(int selectedComponentsId, @Nullable List<SelectedComponentsBean> list) {
        return new ImgViewerBoxBean(selectedComponentsId, list);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImgViewerBoxBean)) {
            return false;
        }
        ImgViewerBoxBean imgViewerBoxBean = (ImgViewerBoxBean) other;
        return this.selectedComponentsId == imgViewerBoxBean.selectedComponentsId && Intrinsics.areEqual(this.list, imgViewerBoxBean.list);
    }

    @Nullable
    public final List<SelectedComponentsBean> getList() {
        return this.list;
    }

    public final int getSelectedComponentsId() {
        return this.selectedComponentsId;
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.selectedComponentsId) * 31;
        List<SelectedComponentsBean> list = this.list;
        return hashCode + (list == null ? 0 : list.hashCode());
    }

    @NotNull
    public String toString() {
        return "ImgViewerBoxBean(selectedComponentsId=" + this.selectedComponentsId + ", list=" + this.list + ")";
    }

    public /* synthetic */ ImgViewerBoxBean(int i, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? new ArrayList() : list);
    }
}
