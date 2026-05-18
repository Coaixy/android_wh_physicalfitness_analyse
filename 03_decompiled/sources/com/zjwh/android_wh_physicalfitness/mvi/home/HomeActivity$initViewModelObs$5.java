package com.zjwh.android_wh_physicalfitness.mvi.home;

import android.view.View;
import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.entity.homepage.HomepageBounceBean;
import com.zjwh.android_wh_physicalfitness.entity.homepage.HomepageBounceWithType;
import com.zjwh.android_wh_physicalfitness.entity.sport.HomeDialogBean;
import com.zjwh.android_wh_physicalfitness.manager.DialogManager;
import com.zjwh.android_wh_physicalfitness.othe.JPushCmdUtils;
import com.zjwh.android_wh_physicalfitness.statistics.EventTrackingManager;
import com.zjwh.android_wh_physicalfitness.statistics.SportTab;
import com.zjwh.android_wh_physicalfitness.statistics.TrackingModelEnum;
import com.zjwh.android_wh_physicalfitness.statistics.UMengHelper;
import com.zjwh.android_wh_physicalfitness.view.dialog.BottomTipDialog;
import com.zjwh.android_wh_physicalfitness.view.dialog.HomePageActivityDialog;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "list", "", "Lcom/zjwh/android_wh_physicalfitness/entity/homepage/HomepageBounceWithType;", "kotlin.jvm.PlatformType", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHomeActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/home/HomeActivity$initViewModelObs$5\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,786:1\n288#2,2:787\n*S KotlinDebug\n*F\n+ 1 HomeActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/home/HomeActivity$initViewModelObs$5\n*L\n661#1:787,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class HomeActivity$initViewModelObs$5 extends Lambda implements Function1<List<? extends HomepageBounceWithType>, Unit> {
    final /* synthetic */ HomeActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeActivity$initViewModelObs$5(HomeActivity homeActivity) {
        super(1);
        this.this$0 = homeActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$1(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$2(HomepageBounceBean bean, HomeActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(bean, "$bean");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        EventTrackingManager.statistics$default(EventTrackingManager.INSTANCE, TrackingModelEnum.DIALOG.getModelId(), SportTab.HOME_DIALOG_CLICK.getModelType() + bean.getBounceId(), null, 4, null);
        UMengHelper.uMengEvent(view.getContext(), UMengHelper.UMengEventId.TANK, "click_" + bean.getBounceId());
        JPushCmdUtils.jumpAppActivity(this$0, bean.getTargetUrl());
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends HomepageBounceWithType> list) {
        invoke2((List<HomepageBounceWithType>) list);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(List<HomepageBounceWithType> list) {
        List list2;
        Object obj;
        List list3;
        BaseDialog create;
        Intrinsics.checkNotNull(list);
        List<HomepageBounceWithType> list4 = list;
        if (!list4.isEmpty()) {
            list2 = this.this$0.mList;
            list2.addAll(list4);
            if (this.this$0.isFinishing()) {
                return;
            }
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    obj = it.next();
                    if (((HomepageBounceWithType) obj).getDialogType() == 1) {
                        break;
                    }
                } else {
                    obj = null;
                    break;
                }
            }
            HomepageBounceWithType homepageBounceWithType = (HomepageBounceWithType) obj;
            if (homepageBounceWithType != null) {
                int size = homepageBounceWithType.getOriginalItem().size();
                for (int i = 0; i < size; i++) {
                    final HomepageBounceBean homepageBounceBean = homepageBounceWithType.getOriginalItem().get(i);
                    try {
                        if (homepageBounceBean.getBounceType() == 0) {
                            BottomTipDialog.Builder cancelText = new BottomTipDialog.Builder(this.this$0).setTitleIcon("✉️").setTitle("学校公告").setMessage(homepageBounceBean.getMainTitle()).setConfirmText(homepageBounceBean.getBtnText()).setCancelText(null);
                            final HomeActivity homeActivity = this.this$0;
                            create = cancelText.setListener(new BottomTipDialog.OnListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.HomeActivity$initViewModelObs$5$dialog$1
                                @Override // com.zjwh.android_wh_physicalfitness.view.dialog.BottomTipDialog.OnListener
                                public void onCancel(@Nullable BaseDialog dialog) {
                                }

                                @Override // com.zjwh.android_wh_physicalfitness.view.dialog.BottomTipDialog.OnListener
                                public void onClose(@Nullable BaseDialog baseDialog) {
                                    BottomTipDialog.OnListener.DefaultImpls.onClose(this, baseDialog);
                                }

                                @Override // com.zjwh.android_wh_physicalfitness.view.dialog.BottomTipDialog.OnListener
                                public void onConfirm(@Nullable BaseDialog dialog) {
                                    EventTrackingManager.statistics$default(EventTrackingManager.INSTANCE, TrackingModelEnum.DIALOG.getModelId(), SportTab.HOME_DIALOG_CLICK.getModelType() + HomepageBounceBean.this.getBounceId(), null, 4, null);
                                    UMengHelper.uMengEvent(homeActivity, UMengHelper.UMengEventId.TANK, "click_" + HomepageBounceBean.this.getBounceId());
                                    JPushCmdUtils.jumpAppActivity(homeActivity, HomepageBounceBean.this.getTargetUrl());
                                }
                            }).create();
                        } else {
                            HomePageActivityDialog.Builder onCancelClickListener = new HomePageActivityDialog.Builder(this.this$0, homepageBounceBean.getBounceType()).setMainTitle(homepageBounceBean.getMainTitle()).setTip(homepageBounceBean.getSubTitle()).setDetail(homepageBounceBean.getBtnText()).setImage(homepageBounceBean.getBounceType() == 0 ? homepageBounceBean.getImgUrl() : homepageBounceBean.getIrregularImgUrl()).setBounceId(homepageBounceBean.getBounceId()).setAdExposingCodes(homepageBounceBean.getAdExposingCodes()).setOnCancelClickListener(new View.OnClickListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.OooO00o
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    HomeActivity$initViewModelObs$5.invoke$lambda$1(view);
                                }
                            });
                            final HomeActivity homeActivity2 = this.this$0;
                            create = onCancelClickListener.setOnDetailClickListener(new View.OnClickListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.OooO0O0
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    HomeActivity$initViewModelObs$5.invoke$lambda$2(HomepageBounceBean.this, homeActivity2, view);
                                }
                            }).create();
                        }
                        DialogManager.INSTANCE.getInstance(this.this$0).addShow(new HomeDialogBean(create, (list.size() - i) + 200));
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
            list3 = this.this$0.mList;
            list3.clear();
        }
    }
}
