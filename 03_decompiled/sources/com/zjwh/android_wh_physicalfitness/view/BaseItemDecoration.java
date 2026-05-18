package com.zjwh.android_wh_physicalfitness.view;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.ColorInt;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.tencent.smtt.sdk.TbsListener;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 12\u00020\u0001:\u000201B\u000f\b\u0012\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004BK\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0003\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0002\u0010\u000eJ \u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0006H\u0002J\u0018\u0010 \u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0018\u0010!\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J(\u0010\"\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010'\u001a\u00020(H\u0016J \u0010)\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010'\u001a\u00020(H\u0016J0\u0010*\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010#\u001a\u00020$2\u0006\u0010,\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\u0006H\u0002J0\u0010.\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010#\u001a\u00020$2\u0006\u0010,\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\u0006H\u0002J(\u0010/\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020\u00062\u0006\u0010#\u001a\u00020$2\u0006\u0010,\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\u0006H\u0002R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\n\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010¨\u00062"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/BaseItemDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "builder", "Lcom/zjwh/android_wh_physicalfitness/view/BaseItemDecoration$Builder;", "(Lcom/zjwh/android_wh_physicalfitness/view/BaseItemDecoration$Builder;)V", "mSpace", "", "mEdgeSpace", "mDividerColor", "mHeaderCount", "mFooterCount", "mIncludeFirst", "", "mIncludeLast", "(IIIIIZZ)V", "getMEdgeSpace", "()I", "getMFooterCount", "getMHeaderCount", "getMIncludeFirst", "()Z", "getMIncludeLast", "mPaint", "Landroid/graphics/Paint;", "getMSpace", "drawGrid", "", "c", "Landroid/graphics/Canvas;", "parent", "Landroidx/recyclerview/widget/RecyclerView;", "spanCount", "drawHorizontal", "drawVertical", "getItemOffsets", "outRect", "Landroid/graphics/Rect;", "view", "Landroid/view/View;", CommonConstant.ReqAccessTokenParam.STATE_LABEL, "Landroidx/recyclerview/widget/RecyclerView$State;", "onDrawOver", "setGrid", "orientation", "childPosition", "itemCount", "setGridOffset", "setLinearOffset", "Builder", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class BaseItemDecoration extends RecyclerView.ItemDecoration {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final int mEdgeSpace;
    private final int mFooterCount;
    private final int mHeaderCount;
    private final boolean mIncludeFirst;
    private final boolean mIncludeLast;

    @NotNull
    private Paint mPaint;
    private final int mSpace;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u001e\u001a\u00020\u001fJ\u000e\u0010\r\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0004J\u000e\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u0004R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001e\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0006R\u001a\u0010\u000f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R\u001a\u0010\u001b\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\b¨\u0006 "}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/BaseItemDecoration$Builder;", "", "()V", "dividerColor", "", "getDividerColor", "()I", "setDividerColor", "(I)V", "edgeSpace", "getEdgeSpace", "setEdgeSpace", "<set-?>", "footerCount", "getFooterCount", "headerCount", "getHeaderCount", "setHeaderCount", "includeFirst", "", "getIncludeFirst", "()Z", "setIncludeFirst", "(Z)V", "includeLast", "getIncludeLast", "setIncludeLast", "space", "getSpace", "setSpace", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/zjwh/android_wh_physicalfitness/view/BaseItemDecoration;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBaseItemDecoration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseItemDecoration.kt\ncom/zjwh/android_wh_physicalfitness/view/BaseItemDecoration$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,382:1\n1#2:383\n*E\n"})
    public static final class Builder {

        @ColorInt
        private int dividerColor;
        private int edgeSpace;
        private int footerCount;
        private int headerCount;
        private boolean includeFirst = true;
        private boolean includeLast = true;
        private int space;

        @NotNull
        public final BaseItemDecoration build() {
            return new BaseItemDecoration(this, (DefaultConstructorMarker) null);
        }

        @NotNull
        public final Builder footerCount(int footerCount) {
            this.footerCount = footerCount;
            return this;
        }

        public final int getDividerColor() {
            return this.dividerColor;
        }

        public final int getEdgeSpace() {
            return this.edgeSpace;
        }

        public final int getFooterCount() {
            return this.footerCount;
        }

        public final int getHeaderCount() {
            return this.headerCount;
        }

        public final boolean getIncludeFirst() {
            return this.includeFirst;
        }

        public final boolean getIncludeLast() {
            return this.includeLast;
        }

        public final int getSpace() {
            return this.space;
        }

        public final void setDividerColor(int i) {
            this.dividerColor = i;
        }

        public final void setEdgeSpace(int i) {
            this.edgeSpace = i;
        }

        public final void setHeaderCount(int i) {
            this.headerCount = i;
        }

        public final void setIncludeFirst(boolean z) {
            this.includeFirst = z;
        }

        public final void setIncludeLast(boolean z) {
            this.includeLast = z;
        }

        public final void setSpace(int i) {
            this.space = i;
        }

        @NotNull
        public final Builder space(int space) {
            this.space = space;
            return this;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J%\u0010\u0003\u001a\u00020\u00042\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\tH\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\n"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/BaseItemDecoration$Companion;", "", "()V", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/zjwh/android_wh_physicalfitness/view/BaseItemDecoration;", "block", "Lkotlin/Function1;", "Lcom/zjwh/android_wh_physicalfitness/view/BaseItemDecoration$Builder;", "", "Lkotlin/ExtensionFunctionType;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final BaseItemDecoration build(@NotNull Function1<? super Builder, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            Builder builder = new Builder();
            block.invoke(builder);
            return builder.build();
        }

        private Companion() {
        }
    }

    @JvmOverloads
    public BaseItemDecoration(int i) {
        this(i, 0, 0, 0, 0, false, false, 126, null);
    }

    private final void drawGrid(Canvas c, RecyclerView parent, int spanCount) {
        int childCount = parent.getChildCount();
        int i = (childCount / spanCount) - (childCount % spanCount == 0 ? 1 : 0);
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = parent.getChildAt(i2);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
            RecyclerView.LayoutParams layoutParams2 = (RecyclerView.LayoutParams) layoutParams;
            if (i2 / spanCount < i) {
                c.drawRect(childAt.getLeft() + childAt.getPaddingLeft(), childAt.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin + Math.round(childAt.getTranslationY()), childAt.getRight() - childAt.getPaddingRight(), this.mSpace + r7, this.mPaint);
            }
            if (i2 % spanCount < spanCount - 1) {
                int top2 = childAt.getTop() + childAt.getPaddingTop();
                int bottom = childAt.getBottom() - childAt.getPaddingBottom();
                c.drawRect(childAt.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin + Math.round(childAt.getTranslationX()), top2, this.mSpace + r9, bottom, this.mPaint);
            }
        }
    }

    private final void drawHorizontal(Canvas c, RecyclerView parent) {
        int paddingTop = parent.getPaddingTop();
        int height = parent.getHeight() - parent.getPaddingBottom();
        int childCount = parent.getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (!this.mIncludeFirst && i == 0) {
                return;
            }
            if (!this.mIncludeLast && i == childCount - 1) {
                return;
            }
            View childAt = parent.getChildAt(i);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
            c.drawRect(childAt.getRight() + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) layoutParams)).rightMargin + Math.round(childAt.getTranslationX()), paddingTop, this.mSpace + r6, height, this.mPaint);
        }
    }

    private final void drawVertical(Canvas c, RecyclerView parent) {
        int paddingLeft = parent.getPaddingLeft();
        int width = parent.getWidth() - parent.getPaddingRight();
        int childCount = parent.getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (!this.mIncludeFirst && i == 0) {
                return;
            }
            if (!this.mIncludeLast && i == childCount - 1) {
                return;
            }
            View childAt = parent.getChildAt(i);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
            c.drawRect(paddingLeft, childAt.getBottom() + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) layoutParams)).bottomMargin + Math.round(childAt.getTranslationY()), width, this.mSpace + r6, this.mPaint);
        }
    }

    private final void setGrid(int orientation, int spanCount, Rect outRect, int childPosition, int itemCount) {
        float f;
        float f2;
        float f3;
        float f4;
        int i = this.mSpace;
        int i2 = spanCount - 1;
        int i3 = this.mEdgeSpace;
        float f5 = ((i * i2) + (i3 * 2)) / spanCount;
        int i4 = childPosition % spanCount;
        int i5 = childPosition / spanCount;
        if (orientation == 1) {
            f3 = i;
            f = childPosition < spanCount ? i3 : 0.0f;
            int i6 = itemCount % spanCount;
            if ((i6 != 0 && ((int) Math.ceil(itemCount / spanCount)) == i5) || (i6 == 0 && ((int) Math.ceil(itemCount / spanCount)) == i5 + 1)) {
                f3 = this.mEdgeSpace;
            }
            if (spanCount == 1) {
                f4 = this.mEdgeSpace;
                f2 = f4;
            } else {
                int i7 = this.mEdgeSpace;
                f4 = ((i4 * ((f5 - i7) - i7)) / i2) + i7;
                f2 = f5 - f4;
            }
        } else {
            float f6 = i;
            f = childPosition < spanCount ? i3 : 0.0f;
            int i8 = itemCount % spanCount;
            f2 = ((i8 == 0 || ((int) Math.ceil(((double) itemCount) / ((double) spanCount))) != i5) && !(i8 == 0 && ((int) Math.ceil(((double) itemCount) / ((double) spanCount))) == i5 + 1)) ? f6 : this.mEdgeSpace;
            if (spanCount == 1) {
                f3 = this.mEdgeSpace;
                f4 = f;
                f = f3;
            } else {
                int i9 = this.mEdgeSpace;
                float f7 = ((i4 * ((f5 - i9) - i9)) / i2) + i9;
                f3 = f5 - f7;
                float f8 = f;
                f = f7;
                f4 = f8;
            }
        }
        outRect.set((int) f4, (int) f, (int) f2, (int) f3);
    }

    private final void setGridOffset(int orientation, int spanCount, Rect outRect, int childPosition, int itemCount) {
        float f;
        float f2;
        float f3;
        int i = this.mSpace;
        int i2 = spanCount - 1;
        int i3 = this.mEdgeSpace;
        float f4 = ((i * i2) + (i3 * 2)) / spanCount;
        int i4 = childPosition % spanCount;
        int i5 = childPosition / spanCount;
        float f5 = 0.0f;
        if (orientation == 1) {
            float f6 = i;
            if (i3 == 0) {
                float f7 = (i4 * f4) / i2;
                float f8 = f4 - f7;
                if (((int) Math.ceil(itemCount / spanCount)) == i5 + 1) {
                    f = f8;
                    f2 = 0.0f;
                    f5 = f7;
                    f3 = 0.0f;
                } else {
                    f5 = f7;
                    f3 = 0.0f;
                    f2 = f6;
                    f = f8;
                }
            } else {
                if (childPosition < spanCount) {
                    if (this.mIncludeFirst) {
                        f5 = i3;
                    }
                } else if (((int) Math.ceil(itemCount / spanCount)) == i5 + 1 && this.mIncludeLast) {
                    f6 = this.mEdgeSpace;
                }
                int i6 = this.mEdgeSpace;
                float f9 = ((i4 * ((f4 - i6) - i6)) / i2) + i6;
                float f10 = f4 - f9;
                f2 = f6;
                f = f10;
                f3 = f5;
                f5 = f9;
            }
        } else {
            f = i;
            if (i3 == 0) {
                f3 = (i4 * f4) / i2;
                f2 = f4 - f3;
                if (((int) Math.ceil(itemCount / spanCount)) == i5 + 1) {
                    f = 0.0f;
                }
            } else {
                if (childPosition < spanCount) {
                    if (this.mIncludeFirst) {
                        f5 = i3;
                    }
                } else if (((int) Math.ceil(itemCount / spanCount)) == i5 + 1 && this.mIncludeLast) {
                    f = this.mEdgeSpace;
                }
                int i7 = this.mEdgeSpace;
                float f11 = ((i4 * ((f4 - i7) - i7)) / i2) + i7;
                f2 = f4 - f11;
                f3 = f11;
            }
        }
        outRect.set((int) f5, (int) f3, (int) f, (int) f2);
    }

    private final void setLinearOffset(int orientation, Rect outRect, int childPosition, int itemCount) {
        if (orientation == 0) {
            if (childPosition == 0) {
                if (itemCount == 1) {
                    outRect.set(this.mIncludeFirst ? this.mEdgeSpace : 0, 0, this.mIncludeLast ? this.mEdgeSpace : 0, 0);
                    return;
                } else {
                    outRect.set(this.mIncludeFirst ? this.mEdgeSpace : 0, 0, this.mSpace, 0);
                    return;
                }
            }
            if (childPosition == itemCount - 1) {
                outRect.set(0, 0, this.mIncludeLast ? this.mEdgeSpace : 0, 0);
                return;
            } else {
                outRect.set(0, 0, this.mSpace, 0);
                return;
            }
        }
        if (childPosition == 0) {
            if (itemCount == 1) {
                outRect.set(0, this.mIncludeFirst ? this.mEdgeSpace : 0, 0, this.mIncludeLast ? this.mEdgeSpace : 0);
                return;
            } else {
                outRect.set(0, this.mIncludeFirst ? this.mEdgeSpace : 0, 0, this.mSpace);
                return;
            }
        }
        if (childPosition == itemCount - 1) {
            outRect.set(0, 0, 0, this.mIncludeLast ? this.mEdgeSpace : 0);
        } else {
            outRect.set(0, 0, 0, this.mSpace);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        RecyclerView.LayoutManager layoutManager = parent.getLayoutManager();
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        RecyclerView.Adapter adapter = parent.getAdapter();
        Intrinsics.checkNotNull(adapter);
        int itemCount = adapter.getItemCount();
        if (layoutManager != null) {
            if (layoutManager instanceof GridLayoutManager) {
                if (childAdapterPosition >= this.mHeaderCount) {
                    GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
                    setGridOffset(gridLayoutManager.getOrientation(), gridLayoutManager.getSpanCount(), outRect, childAdapterPosition - this.mHeaderCount, itemCount);
                    return;
                }
                return;
            }
            if (layoutManager instanceof LinearLayoutManager) {
                setLinearOffset(((LinearLayoutManager) layoutManager).getOrientation(), outRect, childAdapterPosition, itemCount);
            } else if (layoutManager instanceof StaggeredGridLayoutManager) {
                setLinearOffset(1, outRect, childAdapterPosition, itemCount);
            }
        }
    }

    public final int getMEdgeSpace() {
        return this.mEdgeSpace;
    }

    public final int getMFooterCount() {
        return this.mFooterCount;
    }

    public final int getMHeaderCount() {
        return this.mHeaderCount;
    }

    public final boolean getMIncludeFirst() {
        return this.mIncludeFirst;
    }

    public final boolean getMIncludeLast() {
        return this.mIncludeLast;
    }

    public final int getMSpace() {
        return this.mSpace;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDrawOver(@NotNull Canvas c, @NotNull RecyclerView parent, @NotNull RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        RecyclerView.LayoutManager layoutManager = parent.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            drawGrid(c, parent, ((GridLayoutManager) layoutManager).getSpanCount());
        } else if (layoutManager instanceof LinearLayoutManager) {
            if (((LinearLayoutManager) layoutManager).getOrientation() == 1) {
                drawVertical(c, parent);
            } else {
                drawHorizontal(c, parent);
            }
        }
    }

    @JvmOverloads
    public BaseItemDecoration(int i, int i2) {
        this(i, i2, 0, 0, 0, false, false, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY, null);
    }

    @JvmOverloads
    public BaseItemDecoration(int i, int i2, @ColorInt int i3) {
        this(i, i2, i3, 0, 0, false, false, 120, null);
    }

    @JvmOverloads
    public BaseItemDecoration(int i, int i2, @ColorInt int i3, int i4) {
        this(i, i2, i3, i4, 0, false, false, 112, null);
    }

    @JvmOverloads
    public BaseItemDecoration(int i, int i2, @ColorInt int i3, int i4, int i5) {
        this(i, i2, i3, i4, i5, false, false, 96, null);
    }

    @JvmOverloads
    public BaseItemDecoration(int i, int i2, @ColorInt int i3, int i4, int i5, boolean z) {
        this(i, i2, i3, i4, i5, z, false, 64, null);
    }

    public /* synthetic */ BaseItemDecoration(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public /* synthetic */ BaseItemDecoration(int i, int i2, int i3, int i4, int i5, boolean z, boolean z2, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i6 & 2) != 0 ? 0 : i2, (i6 & 4) != 0 ? 0 : i3, (i6 & 8) != 0 ? 0 : i4, (i6 & 16) == 0 ? i5 : 0, (i6 & 32) != 0 ? true : z, (i6 & 64) == 0 ? z2 : true);
    }

    @JvmOverloads
    public BaseItemDecoration(int i, int i2, @ColorInt int i3, int i4, int i5, boolean z, boolean z2) {
        this.mSpace = i;
        this.mEdgeSpace = i2;
        this.mHeaderCount = i4;
        this.mFooterCount = i5;
        this.mIncludeFirst = z;
        this.mIncludeLast = z2;
        Paint paint = new Paint(1);
        this.mPaint = paint;
        paint.setColor(i3);
        this.mPaint.setStyle(Paint.Style.FILL);
    }

    private BaseItemDecoration(Builder builder) {
        this(builder.getSpace(), builder.getEdgeSpace(), builder.getDividerColor(), builder.getHeaderCount(), builder.getFooterCount(), builder.getIncludeFirst(), builder.getIncludeLast());
    }
}
