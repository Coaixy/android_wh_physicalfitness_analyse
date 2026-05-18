package com.zjwh.android_wh_physicalfitness.mvi.home;

import com.cdo.oaps.ad.Launcher;
import com.igexin.push.g.q;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.entity.sport.HomeDialogBean;
import com.zjwh.android_wh_physicalfitness.manager.DialogManager;
import com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012&\u0010\u0002\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004 \u0005*\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", q.f, "Lkotlin/Pair;", "", "kotlin.jvm.PlatformType", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class HomeActivity$initViewModelObs$1 extends Lambda implements Function1<Pair<? extends Integer, ? extends Integer>, Unit> {
    final /* synthetic */ HomeActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeActivity$initViewModelObs$1(HomeActivity homeActivity) {
        super(1);
        this.this$0 = homeActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Pair<? extends Integer, ? extends Integer> pair) {
        invoke2((Pair<Integer, Integer>) pair);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Pair<Integer, Integer> pair) {
        MessageDialog.Builder cancelViewVis = ((MessageDialog.Builder) ((MessageDialog.Builder) new MessageDialog.Builder(this.this$0).setCancelable(false)).setCanceledOnTouchOutside(false)).setTitle(pair.getFirst().intValue()).setMessage(pair.getSecond().intValue()).setConfirm(R.string.sure).setCancelViewVis(false);
        final HomeActivity homeActivity = this.this$0;
        DialogManager.INSTANCE.getInstance(this.this$0).addShow(new HomeDialogBean(cancelViewVis.setListener(new MessageDialog.OnListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.HomeActivity$initViewModelObs$1$dialog$1
            @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
            public void onCancel(@Nullable BaseDialog baseDialog) {
                MessageDialog.OnListener.DefaultImpls.onCancel(this, baseDialog);
            }

            @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
            public void onConfirm(@Nullable BaseDialog dialog) {
                HomeViewModel viewModel;
                viewModel = HomeActivity.this.getViewModel();
                viewModel.checkUserInfoComplete();
            }
        }).create(), 400));
    }
}
