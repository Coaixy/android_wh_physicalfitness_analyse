package com.zjwh.android_wh_physicalfitness.mvi.me;

import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.entity.database.UserInfo;
import com.zjwh.android_wh_physicalfitness.mvi.me.FaceActivity;
import com.zjwh.android_wh_physicalfitness.utils.DataStoreUtils;
import com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class PersonalInfoActivity$onOnclick$1$11 extends Lambda implements Function0<Unit> {
    final /* synthetic */ PersonalInfoActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PersonalInfoActivity$onOnclick$1$11(PersonalInfoActivity personalInfoActivity) {
        super(0);
        this.this$0 = personalInfoActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        UserInfo userInfo;
        if (!((Boolean) DataStoreUtils.INSTANCE.getSyncData("faceShow", Boolean.FALSE)).booleanValue()) {
            MessageDialog.Builder autoDismiss = new MessageDialog.Builder(this.this$0).setMessage("为了便捷安全地使用运动世界校园的AI智慧体育设备，我们需要收集您的人脸数据进行身份验证").setTitle("提示").setCancel("取消").setConfirm("确定").setAutoDismiss(true);
            final PersonalInfoActivity personalInfoActivity = this.this$0;
            autoDismiss.setListener(new MessageDialog.OnListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.PersonalInfoActivity$onOnclick$1$11.1
                @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
                public void onCancel(@Nullable BaseDialog baseDialog) {
                    MessageDialog.OnListener.DefaultImpls.onCancel(this, baseDialog);
                }

                @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
                public void onConfirm(@Nullable BaseDialog dialog) {
                    UserInfo userInfo2;
                    DataStoreUtils.INSTANCE.putSyncData("faceShow", Boolean.TRUE);
                    FaceActivity.Companion companion = FaceActivity.INSTANCE;
                    PersonalInfoActivity personalInfoActivity2 = PersonalInfoActivity.this;
                    userInfo2 = personalInfoActivity2.user;
                    String name = userInfo2 != null ? userInfo2.getName() : null;
                    if (name == null) {
                        name = "";
                    }
                    companion.start(personalInfoActivity2, name, "", -1);
                }
            }).show();
            return;
        }
        FaceActivity.Companion companion = FaceActivity.INSTANCE;
        PersonalInfoActivity personalInfoActivity2 = this.this$0;
        userInfo = personalInfoActivity2.user;
        String name = userInfo != null ? userInfo.getName() : null;
        if (name == null) {
            name = "";
        }
        companion.start(personalInfoActivity2, name, "", -1);
    }
}
