package com.zjwh.android_wh_physicalfitness.mvi.home;

import com.cdo.oaps.ad.Launcher;
import com.igexin.push.g.q;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.entity.database.SportRecordV2;
import com.zjwh.android_wh_physicalfitness.entity.sport.HomeDialogBean;
import com.zjwh.android_wh_physicalfitness.manager.DialogManager;
import com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunActivityKt;
import com.zjwh.android_wh_physicalfitness.utils.DbUtils;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", q.f, "", "kotlin.jvm.PlatformType", Launcher.Method.INVOKE_CALLBACK, "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class HomeActivity$initViewModelObs$4 extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ HomeActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeActivity$initViewModelObs$4(HomeActivity homeActivity) {
        super(1);
        this.this$0 = homeActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke2(bool);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Boolean bool) {
        Intrinsics.checkNotNull(bool);
        if (bool.booleanValue()) {
            MessageDialog.Builder cancel = ((MessageDialog.Builder) ((MessageDialog.Builder) new MessageDialog.Builder(this.this$0).setCancelable(false)).setCanceledOnTouchOutside(false)).setTitle("继续锻炼").setMessage("意外退出导致锻炼终止").setConfirm("继续锻炼").setCancel((CharSequence) null);
            final HomeActivity homeActivity = this.this$0;
            DialogManager.INSTANCE.getInstance(this.this$0).addShow(new HomeDialogBean(cancel.setListener(new MessageDialog.OnListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.HomeActivity$initViewModelObs$4$dialog$1
                @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
                public void onCancel(@Nullable BaseDialog baseDialog) {
                    MessageDialog.OnListener.DefaultImpls.onCancel(this, baseDialog);
                }

                @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
                public void onConfirm(@Nullable BaseDialog dialog) {
                    SportRecordV2 abnormalSportRecordV2 = DbUtils.getAbnormalSportRecordV2(5, 0, UserManager.getInstance().getUId());
                    if (abnormalSportRecordV2 == null) {
                        ToastUtil.INSTANCE.show("数据异常，请重新开始锻炼");
                        return;
                    }
                    ExerciseRunActivityKt.startExerciseRunActivity(HomeActivity.this, Long.valueOf(abnormalSportRecordV2.getCreateTime()));
                    if (dialog != null) {
                        dialog.dismiss();
                    }
                }
            }).create(), 400));
        }
    }
}
