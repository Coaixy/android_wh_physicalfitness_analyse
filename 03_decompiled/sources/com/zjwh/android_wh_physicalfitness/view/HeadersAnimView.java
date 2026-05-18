package com.zjwh.android_wh_physicalfitness.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.view.ViewGroupKt;
import androidx.lifecycle.LifecycleOwner;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.net.glide.GlideExtKt;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.view.HeadersAnimView;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.xutils.common.util.LogUtil;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0012\u001a\u00020\u0000H\u0002J\u0006\u0010\u0013\u001a\u00020\u0014J\b\u0010\u0015\u001a\u00020\u0014H\u0002J\u000e\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\tJ0\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00192\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u001bJ\u000e\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\tJ\u000e\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\tR\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/HeadersAnimView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "addHeaderInToContainer", "Lkotlin/Function1;", "", "Landroid/widget/ImageView;", "capacity", "currentHeaderIndex", "headerUrl", "", "", "marginLeftValue", "viewPadding", "clearAllAnim", "clearHeaderUrl", "", "partnerContainerSet", "setCapacity", "setData", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "addDefault", "", "isStartAnim", "setMarginLeftValue", "setViewPadding", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHeadersAnimView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeadersAnimView.kt\ncom/zjwh/android_wh_physicalfitness/view/HeadersAnimView\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,180:1\n1313#2,2:181\n*S KotlinDebug\n*F\n+ 1 HeadersAnimView.kt\ncom/zjwh/android_wh_physicalfitness/view/HeadersAnimView\n*L\n167#1:181,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class HeadersAnimView extends FrameLayout {

    @NotNull
    private final Function1<Integer, ImageView> addHeaderInToContainer;
    private int capacity;
    private int currentHeaderIndex;
    private List<Object> headerUrl;
    private int marginLeftValue;
    private int viewPadding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeadersAnimView(@NotNull final Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.currentHeaderIndex = -1;
        this.marginLeftValue = AppExtendKt.getDp(20);
        this.capacity = 6;
        this.viewPadding = AppExtendKt.getDp(2);
        this.addHeaderInToContainer = new Function1<Integer, ImageView>() { // from class: com.zjwh.android_wh_physicalfitness.view.HeadersAnimView$addHeaderInToContainer$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ ImageView invoke(Integer num) {
                return invoke(num.intValue());
            }

            @NotNull
            public final ImageView invoke(int i) {
                int i2;
                int i3;
                int i4;
                int i5;
                int i6;
                int i7;
                int i8;
                List list;
                List list2;
                int i9;
                int i10;
                List list3;
                ImageView imageView = new ImageView(context);
                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                imageView.setBackgroundResource(R.drawable.res_shape_avatar);
                this.addView(imageView);
                imageView.getLayoutParams().width = this.getHeight();
                imageView.getLayoutParams().height = this.getHeight();
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                i2 = this.marginLeftValue;
                int i11 = i * i2;
                int i12 = 0;
                ((FrameLayout.LayoutParams) layoutParams).setMargins(i11, 0, 0, 0);
                imageView.setLayoutParams(imageView.getLayoutParams());
                i3 = this.viewPadding;
                i4 = this.viewPadding;
                i5 = this.viewPadding;
                i6 = this.viewPadding;
                imageView.setPadding(i3, i4, i5, i6);
                HeadersAnimView headersAnimView = this;
                i7 = headersAnimView.currentHeaderIndex;
                headersAnimView.currentHeaderIndex = i7 + 1;
                i8 = this.currentHeaderIndex;
                list = this.headerUrl;
                List list4 = null;
                if (list == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("headerUrl");
                    list = null;
                }
                if (i8 >= list.size()) {
                    this.currentHeaderIndex = 0;
                }
                list2 = this.headerUrl;
                if (list2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("headerUrl");
                    list2 = null;
                }
                i9 = this.currentHeaderIndex;
                if (i9 >= 0) {
                    i10 = this.currentHeaderIndex;
                    list3 = this.headerUrl;
                    if (list3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("headerUrl");
                    } else {
                        list4 = list3;
                    }
                    if (i10 < list4.size()) {
                        i12 = this.currentHeaderIndex;
                    }
                }
                GlideExtKt.loadEngine(imageView, list2.get(i12)).isCircleCrop().load();
                return imageView;
            }
        };
    }

    private final HeadersAnimView clearAllAnim() {
        try {
            Iterator<View> it = ViewGroupKt.getChildren(this).iterator();
            while (it.hasNext()) {
                try {
                    it.next().clearAnimation();
                } catch (Exception e) {
                    e.printStackTrace();
                    LogUtil.e(Unit.INSTANCE.toString());
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            LogUtil.e(Unit.INSTANCE.toString());
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void partnerContainerSet() {
        clearAllAnim();
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        final HeadersAnimView$partnerContainerSet$anim2$1 headersAnimView$partnerContainerSet$anim2$1 = new HeadersAnimView$partnerContainerSet$anim2$1(this, childAt, new Function0<ImageView>() { // from class: com.zjwh.android_wh_physicalfitness.view.HeadersAnimView$partnerContainerSet$anim3$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ImageView invoke() {
                Function1 function1;
                function1 = HeadersAnimView.this.addHeaderInToContainer;
                ImageView imageView = (ImageView) function1.invoke(Integer.valueOf(HeadersAnimView.this.getChildCount()));
                imageView.setScaleX(0.0f);
                imageView.setScaleY(0.0f);
                imageView.animate().scaleY(1.0f).scaleX(1.0f).setDuration(500L).withLayer().start();
                return imageView;
            }
        });
        childAt.animate().scaleY(0.0f).scaleX(0.0f).setDuration(500L).withEndAction(new Runnable() { // from class: et
            @Override // java.lang.Runnable
            public final void run() {
                HeadersAnimView.partnerContainerSet$lambda$1(Function0.this);
            }
        }).withLayer().start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void partnerContainerSet$lambda$1(Function0 anim2) {
        Intrinsics.checkNotNullParameter(anim2, "$anim2");
        anim2.invoke();
    }

    public static /* synthetic */ void setData$default(HeadersAnimView headersAnimView, LifecycleOwner lifecycleOwner, List list, boolean z, boolean z2, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        if ((i & 8) != 0) {
            z2 = true;
        }
        headersAnimView.setData(lifecycleOwner, list, z, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setData$lambda$0(List headerUrl, boolean z, HeadersAnimView this$0) {
        Intrinsics.checkNotNullParameter(headerUrl, "$headerUrl");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Integer[] numArr = {Integer.valueOf(R.drawable.res_header1), Integer.valueOf(R.drawable.res_header2), Integer.valueOf(R.drawable.res_header3), Integer.valueOf(R.drawable.res_header4), Integer.valueOf(R.drawable.res_header5), Integer.valueOf(R.drawable.res_header6), Integer.valueOf(R.drawable.res_header7), Integer.valueOf(R.drawable.res_header8), Integer.valueOf(R.drawable.res_header9), Integer.valueOf(R.drawable.res_header10)};
        for (int i = 0; i < 10; i++) {
            Integer num = numArr[i];
            num.intValue();
            if (headerUrl.size() >= 20 || !z) {
                break;
            }
            headerUrl.add(num);
        }
        this$0.headerUrl = headerUrl;
        this$0.removeAllViews();
        int i2 = this$0.capacity;
        for (int i3 = 0; i3 < i2; i3++) {
            this$0.addHeaderInToContainer.invoke(Integer.valueOf(i3));
        }
    }

    public final void clearHeaderUrl() {
        List<Object> list = this.headerUrl;
        if (list != null) {
            if (list == null) {
                Intrinsics.throwUninitializedPropertyAccessException("headerUrl");
                list = null;
            }
            list.clear();
        }
    }

    public final void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public final void setData(@NotNull LifecycleOwner lifecycleOwner, @NotNull final List<Object> headerUrl, final boolean addDefault, boolean isStartAnim) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(headerUrl, "headerUrl");
        post(new Runnable() { // from class: dt
            @Override // java.lang.Runnable
            public final void run() {
                HeadersAnimView.setData$lambda$0(headerUrl, addDefault, this);
            }
        });
        if (isStartAnim) {
            try {
                AppExtendKt.collectEx(FlowKt.flow(new HeadersAnimView$setData$2(null)), lifecycleOwner, new Function1<Integer, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.HeadersAnimView$setData$3
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                        invoke(num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(int i) {
                        HeadersAnimView.this.partnerContainerSet();
                    }
                });
            } catch (Exception e) {
                e.printStackTrace();
                LogUtil.e(Unit.INSTANCE.toString());
            }
        }
    }

    public final void setMarginLeftValue(int marginLeftValue) {
        this.marginLeftValue = marginLeftValue;
    }

    public final void setViewPadding(int viewPadding) {
        this.viewPadding = viewPadding;
    }
}
