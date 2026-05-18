package com.zjwh.android_wh_physicalfitness.mvi.run;

import android.view.View;
import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.view.dialog.ShareDialog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "view", "Landroid/view/View;", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunHistoryDetailActivity$showNewShareDialog$1 extends Lambda implements Function1<View, Unit> {
    final /* synthetic */ ShareDialog.Builder $builder;
    final /* synthetic */ RunHistoryDetailActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RunHistoryDetailActivity$showNewShareDialog$1(ShareDialog.Builder builder, RunHistoryDetailActivity runHistoryDetailActivity) {
        super(1);
        this.$builder = builder;
        this.this$0 = runHistoryDetailActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(View view) {
        invoke2(view);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@Nullable View view) {
        int i;
        ShareDialog.Builder builder = this.$builder;
        i = this.this$0.mCurrentTemplateType;
        builder.setPosterView(view, i);
        this.$builder.show();
    }
}
