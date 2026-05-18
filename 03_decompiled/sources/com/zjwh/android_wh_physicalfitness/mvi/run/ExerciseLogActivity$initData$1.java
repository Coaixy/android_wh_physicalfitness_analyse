package com.zjwh.android_wh_physicalfitness.mvi.run;

import android.widget.TextView;
import com.cdo.oaps.ad.Launcher;
import com.hjq.bar.TitleBar;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExerciseLogActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExerciseLogActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/run/ExerciseLogActivity$initData$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,271:1\n256#2,2:272\n*S KotlinDebug\n*F\n+ 1 ExerciseLogActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/run/ExerciseLogActivity$initData$1\n*L\n155#1:272,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ExerciseLogActivity$initData$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ ExerciseLogActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExerciseLogActivity$initData$1(ExerciseLogActivity exerciseLogActivity) {
        super(0);
        this.this$0 = exerciseLogActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        this.this$0.changeTab(1);
        TitleBar titleBar = this.this$0.getTitleBar();
        TextView rightView = titleBar != null ? titleBar.getRightView() : null;
        if (rightView == null) {
            return;
        }
        rightView.setVisibility(8);
    }
}
