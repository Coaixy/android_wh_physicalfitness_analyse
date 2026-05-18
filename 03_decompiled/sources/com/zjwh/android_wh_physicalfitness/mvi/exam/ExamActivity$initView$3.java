package com.zjwh.android_wh_physicalfitness.mvi.exam;

import androidx.fragment.app.FragmentManager;
import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.mvi.exam.viewmode.ExamViewModel;
import com.zjwh.android_wh_physicalfitness.view.dialog.ExamUploadDialog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "result", "", "kotlin.jvm.PlatformType", Launcher.Method.INVOKE_CALLBACK, "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ExamActivity$initView$3 extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ ExamActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExamActivity$initView$3(ExamActivity examActivity) {
        super(1);
        this.this$0 = examActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke2(bool);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Boolean bool) {
        ExamViewModel viewModel;
        ExamUploadDialog uploadDialog;
        Intrinsics.checkNotNull(bool);
        if (!bool.booleanValue()) {
            this.this$0.showUploadFailDialog();
            return;
        }
        viewModel = this.this$0.getViewModel();
        ExamUploadDialog.ExamUploadDialogParam examUploadDialogParam = viewModel.getExamUploadDialogParam(true);
        ExamActivity examActivity = this.this$0;
        uploadDialog = examActivity.getUploadDialog();
        FragmentManager supportFragmentManager = examActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        uploadDialog.showDialog(supportFragmentManager, examUploadDialogParam);
    }
}
