package com.zjwh.android_wh_physicalfitness.mvi.register;

import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.config.Constant;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityBindAccountBinding;
import com.zjwh.android_wh_physicalfitness.view.dialog.ActionItemDialog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class BindAccountActivity$onClick$1$4 extends Lambda implements Function0<Unit> {
    final /* synthetic */ BindAccountActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BindAccountActivity$onClick$1$4(BindAccountActivity bindAccountActivity) {
        super(0);
        this.this$0 = bindAccountActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(BindAccountActivity this$0, int i) {
        ActivityBindAccountBinding binding;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        binding = this$0.getBinding();
        binding.tvSex.setText("男");
        this$0.mSex = Constant.getMale();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$1(BindAccountActivity this$0, int i) {
        ActivityBindAccountBinding binding;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        binding = this$0.getBinding();
        binding.tvSex.setText("女");
        this$0.mSex = Constant.getFemale();
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        int i;
        int i2;
        ActionItemDialog canceledOnTouchOutside = new ActionItemDialog(this.this$0).builder().setTitle("请选择您的性别, 开启校园交友").setCancelable(true).setCanceledOnTouchOutside(true);
        i = this.this$0.mSex;
        ActionItemDialog.SheetItemColor sheetItemColor = i == Constant.getMale() ? ActionItemDialog.SheetItemColor.Green : ActionItemDialog.SheetItemColor.Black;
        final BindAccountActivity bindAccountActivity = this.this$0;
        ActionItemDialog addSheetItem = canceledOnTouchOutside.addSheetItem("男", sheetItemColor, new ActionItemDialog.OnSheetItemClickListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.register.OooO00o
            @Override // com.zjwh.android_wh_physicalfitness.view.dialog.ActionItemDialog.OnSheetItemClickListener
            public final void onClick(int i3) {
                BindAccountActivity$onClick$1$4.invoke$lambda$0(BindAccountActivity.this, i3);
            }
        });
        i2 = this.this$0.mSex;
        ActionItemDialog.SheetItemColor sheetItemColor2 = i2 == Constant.getFemale() ? ActionItemDialog.SheetItemColor.Green : ActionItemDialog.SheetItemColor.Black;
        final BindAccountActivity bindAccountActivity2 = this.this$0;
        addSheetItem.addSheetItem("女", sheetItemColor2, new ActionItemDialog.OnSheetItemClickListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.register.OooO0O0
            @Override // com.zjwh.android_wh_physicalfitness.view.dialog.ActionItemDialog.OnSheetItemClickListener
            public final void onClick(int i3) {
                BindAccountActivity$onClick$1$4.invoke$lambda$1(BindAccountActivity.this, i3);
            }
        }).show();
    }
}
