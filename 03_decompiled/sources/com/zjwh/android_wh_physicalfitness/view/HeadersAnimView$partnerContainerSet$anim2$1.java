package com.zjwh.android_wh_physicalfitness.view;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.view.ViewGroupKt;
import com.cdo.oaps.ad.Launcher;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHeadersAnimView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeadersAnimView.kt\ncom/zjwh/android_wh_physicalfitness/view/HeadersAnimView$partnerContainerSet$anim2$1\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,180:1\n1324#2,3:181\n*S KotlinDebug\n*F\n+ 1 HeadersAnimView.kt\ncom/zjwh/android_wh_physicalfitness/view/HeadersAnimView$partnerContainerSet$anim2$1\n*L\n139#1:181,3\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class HeadersAnimView$partnerContainerSet$anim2$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Function0<ImageView> $anim3;
    final /* synthetic */ View $child0;
    final /* synthetic */ HeadersAnimView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public HeadersAnimView$partnerContainerSet$anim2$1(HeadersAnimView headersAnimView, View view, Function0<? extends ImageView> function0) {
        super(0);
        this.this$0 = headersAnimView;
        this.$child0 = view;
        this.$anim3 = function0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$3$lambda$2(HeadersAnimView this$0, View child0, Function0 anim3, ValueAnimator it) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(child0, "$child0");
        Intrinsics.checkNotNullParameter(anim3, "$anim3");
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int intValue = ((Integer) animatedValue).intValue();
        int i3 = 0;
        for (View view : ViewGroupKt.getChildren(this$0)) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            View view2 = view;
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            i2 = this$0.marginLeftValue;
            ((FrameLayout.LayoutParams) layoutParams).setMargins((i3 * i2) - intValue, 0, 0, 0);
            view2.setLayoutParams(view2.getLayoutParams());
            i3 = i4;
        }
        if (it.getAnimatedFraction() == 1.0f) {
            this$0.removeView(child0);
            int childCount = this$0.getChildCount();
            i = this$0.capacity;
            if (childCount < i) {
                anim3.invoke();
            }
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        int i;
        i = this.this$0.marginLeftValue;
        ValueAnimator ofInt = ValueAnimator.ofInt(i);
        final HeadersAnimView headersAnimView = this.this$0;
        final View view = this.$child0;
        final Function0<ImageView> function0 = this.$anim3;
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.zjwh.android_wh_physicalfitness.view.OooO00o
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                HeadersAnimView$partnerContainerSet$anim2$1.invoke$lambda$3$lambda$2(HeadersAnimView.this, view, function0, valueAnimator);
            }
        });
        ofInt.start();
    }
}
