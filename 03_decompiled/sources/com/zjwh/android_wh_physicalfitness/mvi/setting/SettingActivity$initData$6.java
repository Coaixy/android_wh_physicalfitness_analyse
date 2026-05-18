package com.zjwh.android_wh_physicalfitness.mvi.setting;

import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.dialog.ActionItemDialog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class SettingActivity$initData$6 extends Lambda implements Function0<Unit> {
    final /* synthetic */ SettingActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingActivity$initData$6(SettingActivity settingActivity) {
        super(0);
        this.this$0 = settingActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(SettingActivity this$0, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.loginOut();
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ActionItemDialog canceledOnTouchOutside = new ActionItemDialog(this.this$0).builder().setTitle(R.string.msg_logout).setCancelable(true).setCanceledOnTouchOutside(true);
        String string = this.this$0.getString(R.string.logout);
        ActionItemDialog.SheetItemColor sheetItemColor = ActionItemDialog.SheetItemColor.Red;
        final SettingActivity settingActivity = this.this$0;
        canceledOnTouchOutside.addSheetItem(string, sheetItemColor, new ActionItemDialog.OnSheetItemClickListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.setting.OooO0O0
            @Override // com.zjwh.android_wh_physicalfitness.view.dialog.ActionItemDialog.OnSheetItemClickListener
            public final void onClick(int i) {
                SettingActivity$initData$6.invoke$lambda$0(SettingActivity.this, i);
            }
        }).show();
    }
}
