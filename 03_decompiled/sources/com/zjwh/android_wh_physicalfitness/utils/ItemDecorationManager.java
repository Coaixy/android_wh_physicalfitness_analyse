package com.zjwh.android_wh_physicalfitness.utils;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.huawei.hms.ads.jsb.constant.Constant;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J(\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0014H\u0002R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/ItemDecorationManager;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", Constant.MAP_KEY_TOP, "", TtmlNode.LEFT, "right", "bottom", "(IIII)V", "getBottom", "()I", "getLeft", "getRight", "getTop", "getItemOffsets", "", "outRect", "Landroid/graphics/Rect;", "view", "Landroid/view/View;", "parent", "Landroidx/recyclerview/widget/RecyclerView;", CommonConstant.ReqAccessTokenParam.STATE_LABEL, "Landroidx/recyclerview/widget/RecyclerView$State;", "getSpanCount", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ItemDecorationManager extends RecyclerView.ItemDecoration {
    private final int bottom;
    private final int left;
    private final int right;
    private final int top;

    public ItemDecorationManager(int i, int i2, int i3, int i4) {
        this.top = i;
        this.left = i2;
        this.right = i3;
        this.bottom = i4;
    }

    private final int getSpanCount(RecyclerView parent) {
        RecyclerView.LayoutManager layoutManager = parent.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            return ((GridLayoutManager) layoutManager).getSpanCount();
        }
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            return ((StaggeredGridLayoutManager) layoutManager).getSpanCount();
        }
        return -1;
    }

    public final int getBottom() {
        return this.bottom;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        RecyclerView.LayoutManager layoutManager = parent.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            int spanCount = ((GridLayoutManager) layoutManager).getSpanCount();
            int childAdapterPosition = parent.getChildAdapterPosition(view);
            if (childAdapterPosition < spanCount) {
                outRect.top = this.top;
            }
            outRect.bottom = this.bottom;
            int i = this.right;
            int i2 = i / spanCount;
            int i3 = childAdapterPosition % spanCount;
            int i4 = this.left;
            outRect.left = i4;
            if (i3 == spanCount - 1) {
                outRect.right = i;
                outRect.left = i4 - (i2 * i3);
                return;
            } else {
                if (i3 == 0) {
                    outRect.right += i2;
                    return;
                }
                int i5 = i3 * i2;
                outRect.left = i4 - i5;
                outRect.right = outRect.right + i2 + i5;
                return;
            }
        }
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
            int spanCount2 = ((StaggeredGridLayoutManager) layoutManager).getSpanCount();
            int spanIndex = ((StaggeredGridLayoutManager.LayoutParams) layoutParams).getSpanIndex();
            if (parent.getChildLayoutPosition(view) < spanCount2) {
                outRect.top = this.top;
            }
            outRect.bottom = this.bottom;
            int i6 = spanIndex % spanCount2;
            if (i6 == 0) {
                outRect.left = this.left;
                outRect.right = this.right / 2;
                return;
            } else if (i6 == spanCount2 - 1) {
                outRect.left = this.left / 2;
                outRect.right = this.right;
                return;
            } else {
                outRect.left = this.left / 2;
                outRect.right = this.right / 2;
                return;
            }
        }
        if (layoutManager instanceof LinearLayoutManager) {
            if (((LinearLayoutManager) layoutManager).getOrientation() != 0) {
                outRect.left = this.left;
                outRect.right = this.right;
                int childAdapterPosition2 = parent.getChildAdapterPosition(view);
                outRect.top = this.top;
                if (childAdapterPosition2 == state.getItemCount() - 1) {
                    outRect.bottom = this.bottom;
                    return;
                }
                return;
            }
            outRect.top = this.top;
            outRect.bottom = this.bottom;
            int childAdapterPosition3 = parent.getChildAdapterPosition(view);
            if (childAdapterPosition3 == 0) {
                outRect.left = this.left;
            } else {
                outRect.left = this.left / 2;
            }
            if (childAdapterPosition3 == state.getItemCount() - 1) {
                outRect.right = this.right;
            } else {
                outRect.right = this.right / 2;
            }
        }
    }

    public final int getLeft() {
        return this.left;
    }

    public final int getRight() {
        return this.right;
    }

    public final int getTop() {
        return this.top;
    }
}
