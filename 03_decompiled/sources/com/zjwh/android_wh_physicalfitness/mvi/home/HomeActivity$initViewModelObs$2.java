package com.zjwh.android_wh_physicalfitness.mvi.home;

import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.entity.database.SportRecord;
import com.zjwh.android_wh_physicalfitness.entity.sport.HomeDialogBean;
import com.zjwh.android_wh_physicalfitness.manager.DialogManager;
import com.zjwh.android_wh_physicalfitness.mvi.run.OutdoorRunActivity;
import com.zjwh.android_wh_physicalfitness.mvi.run.RunEndActivity;
import com.zjwh.android_wh_physicalfitness.mvi.run.RunFreeActivity;
import com.zjwh.android_wh_physicalfitness.mvi.run.RunRandomActivity;
import com.zjwh.android_wh_physicalfitness.mvi.run.RunSequenceActivity;
import com.zjwh.android_wh_physicalfitness.utils.DbUtils;
import com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u000122\u0010\u0002\u001a.\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005 \u0006*\u0016\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "data", "Lkotlin/Triple;", "Lcom/zjwh/android_wh_physicalfitness/entity/database/SportRecord;", "", "kotlin.jvm.PlatformType", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class HomeActivity$initViewModelObs$2 extends Lambda implements Function1<Triple<? extends SportRecord, ? extends Boolean, ? extends Boolean>, Unit> {
    final /* synthetic */ HomeActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeActivity$initViewModelObs$2(HomeActivity homeActivity) {
        super(1);
        this.this$0 = homeActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Triple<? extends SportRecord, ? extends Boolean, ? extends Boolean> triple) {
        invoke2((Triple<? extends SportRecord, Boolean, Boolean>) triple);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(final Triple<? extends SportRecord, Boolean, Boolean> triple) {
        SportRecord first = triple.getFirst();
        final HomeActivity homeActivity = this.this$0;
        final SportRecord sportRecord = first;
        DialogManager.INSTANCE.getInstance(homeActivity).addShow(new HomeDialogBean(((MessageDialog.Builder) ((MessageDialog.Builder) new MessageDialog.Builder(homeActivity).setCancelable(false)).setCanceledOnTouchOutside(false)).setTitle(R.string.tip_run).setMessage(R.string.home_dialog_running).setConfirm(homeActivity.getString(R.string.txt_continue)).setCancel(R.string.give_up).setListener(new MessageDialog.OnListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.HomeActivity$initViewModelObs$2$1$dialog$1
            @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
            public void onCancel(@Nullable BaseDialog dialog) {
                HomeViewModel viewModel;
                HomeViewModel viewModel2;
                viewModel = homeActivity.getViewModel();
                viewModel.checkUserInfoComplete();
                viewModel2 = homeActivity.getViewModel();
                viewModel2.clearSportCache();
                DbUtils.removeSportRecord(sportRecord.getTimestamp());
            }

            @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
            public void onConfirm(@Nullable BaseDialog dialog) {
                if (triple.getSecond().booleanValue()) {
                    RunFreeActivity.INSTANCE.start(homeActivity, 0);
                    return;
                }
                if (sportRecord.getSportType() != 1) {
                    if (sportRecord.getSportType() == 6) {
                        OutdoorRunActivity.INSTANCE.start(homeActivity);
                    }
                } else if (triple.getThird().booleanValue()) {
                    RunSequenceActivity.INSTANCE.start(homeActivity, sportRecord.getSelDistance(), sportRecord.getSelMinRunTime());
                } else if (triple.getFirst().getPolicy() == 2) {
                    RunEndActivity.INSTANCE.start(homeActivity, sportRecord.getSelDistance(), sportRecord.getSelMinRunTime());
                } else {
                    RunRandomActivity.INSTANCE.start(homeActivity, sportRecord.getSelDistance(), sportRecord.getSelMinRunTime());
                }
            }
        }).create(), 400));
    }
}
