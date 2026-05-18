package com.zjwh.android_wh_physicalfitness.mvi.me.reduction;

import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityReductionDetailBinding;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ReductionDetailActivity$btnActionWithDraw$1$1$onConfirm$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ ActivityReductionDetailBinding $binding;
    final /* synthetic */ ReductionDetailActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReductionDetailActivity$btnActionWithDraw$1$1$onConfirm$1(ActivityReductionDetailBinding activityReductionDetailBinding, ReductionDetailActivity reductionDetailActivity) {
        super(0);
        this.$binding = activityReductionDetailBinding;
        this.this$0 = reductionDetailActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(Function0 setNewContent) {
        Intrinsics.checkNotNullParameter(setNewContent, "$setNewContent");
        setNewContent.invoke();
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        final ReductionDetailActivity reductionDetailActivity = this.this$0;
        final Function0<Unit> function0 = new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.reduction.ReductionDetailActivity$btnActionWithDraw$1$1$onConfirm$1$setNewContent$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ActivityReductionDetailBinding inflate = ActivityReductionDetailBinding.inflate(ReductionDetailActivity.this.getLayoutInflater());
                ReductionDetailActivity reductionDetailActivity2 = ReductionDetailActivity.this;
                reductionDetailActivity2.setContentView(inflate.getRoot());
                Intrinsics.checkNotNull(inflate);
                reductionDetailActivity2.refreshLayout(inflate);
                inflate.getRoot().setAlpha(0.0f);
                inflate.getRoot().animate().alpha(1.0f).setDuration(200L).start();
            }
        };
        this.$binding.getRoot().animate().alpha(0.0f).setDuration(200L).withEndAction(new Runnable() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.reduction.OooOO0O
            @Override // java.lang.Runnable
            public final void run() {
                ReductionDetailActivity$btnActionWithDraw$1$1$onConfirm$1.invoke$lambda$0(Function0.this);
            }
        }).start();
    }
}
