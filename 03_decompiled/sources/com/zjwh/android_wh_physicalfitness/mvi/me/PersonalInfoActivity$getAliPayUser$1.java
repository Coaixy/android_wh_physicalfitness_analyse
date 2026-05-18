package com.zjwh.android_wh_physicalfitness.mvi.me;

import android.content.Intent;
import android.net.Uri;
import com.cdo.oaps.ad.Launcher;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.config.MyKey;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.SPUtils;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPersonalInfoActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersonalInfoActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/PersonalInfoActivity$getAliPayUser$1\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n+ 3 AppExtend.kt\ncom/zjwh/android_wh_physicalfitness/utils/AppExtendKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,680:1\n29#2:681\n325#3,4:682\n329#3,11:687\n340#3,2:699\n13309#4:686\n13310#4:698\n*S KotlinDebug\n*F\n+ 1 PersonalInfoActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/PersonalInfoActivity$getAliPayUser$1\n*L\n150#1:681\n167#1:682,4\n167#1:687,11\n167#1:699,2\n167#1:686\n167#1:698\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class PersonalInfoActivity$getAliPayUser$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ boolean $isAuthentication;
    final /* synthetic */ PersonalInfoActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PersonalInfoActivity$getAliPayUser$1(boolean z, PersonalInfoActivity personalInfoActivity) {
        super(0);
        this.$isAuthentication = z;
        this.this$0 = personalInfoActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        if (!this.$isAuthentication) {
            if (!AppExtendKt.isAlipayInstalled()) {
                new MessageDialog.Builder(this.this$0).setTitle("提示").setMessage("您的手机暂未安装支付宝APP").setConfirm("我知道了").setCancel((CharSequence) null).setListener(new MessageDialog.OnListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.PersonalInfoActivity$getAliPayUser$1.2
                    @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
                    public native void onCancel(@Nullable BaseDialog baseDialog);

                    @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
                    public native void onConfirm(@Nullable BaseDialog dialog);
                }).show();
                return;
            } else {
                PersonalInfoActivity personalInfoActivity = this.this$0;
                personalInfoActivity.startActivity(new Intent(personalInfoActivity, (Class<?>) CardActivity.class));
                return;
            }
        }
        if (!AppExtendKt.isAlipayInstalled()) {
            new MessageDialog.Builder(this.this$0).setTitle("提示").setMessage("您的手机暂未安装支付宝APP").setConfirm("我知道了").setCancel((CharSequence) null).setListener(new MessageDialog.OnListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.PersonalInfoActivity$getAliPayUser$1.1
                @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
                public native void onCancel(@Nullable BaseDialog baseDialog);

                @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
                public native void onConfirm(@Nullable BaseDialog dialog);
            }).show();
            return;
        }
        Object param = SPUtils.getParam(MyKey.HTTP_TOKEN, "");
        Intrinsics.checkNotNull(param, "null cannot be cast to non-null type kotlin.String");
        this.this$0.startActivity(new Intent(CommonConstant.ACTION.HWID_SCHEME_URL, Uri.parse("alipays://platformapi/startapp?appId=2021006124621482&page=pages/index/index&query=token%3D" + ((String) param) + "%26type%3Dreal_name%26uid%3D" + UserManager.getInstance().getUId())));
    }
}
