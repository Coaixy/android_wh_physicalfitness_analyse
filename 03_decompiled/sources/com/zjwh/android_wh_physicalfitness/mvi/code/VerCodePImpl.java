package com.zjwh.android_wh_physicalfitness.mvi.code;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import androidx.collection.ArrayMap;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.geetest.captcha.GTCaptcha4Config;
import com.huawei.hms.ads.jsb.constant.Constant;
import com.umeng.analytics.MobclickAgent;
import com.zjwh.android_wh_physicalfitness.application.MyApplication;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.mvi.code.VerCodeContract;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import com.zjwh.android_wh_physicalfitness.utils.GsonUtil;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import com.zjwh.android_wh_physicalfitness.utils.geetst.GeeTestHelper;
import com.zjwh.android_wh_physicalfitness.utils.geetst.Gt4ApiHelper;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000 \u00192\u00020\u00012\u00020\u0002:\u0001\u0019B\u0017\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\f\u001a\u00020\rH\u0016J\u001c\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\b\u0010\u0012\u001a\u00020\rH\u0016J\b\u0010\u0013\u001a\u00020\rH\u0016J \u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u001e\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u0010R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/code/VerCodePImpl;", "Lcom/zjwh/android_wh_physicalfitness/mvi/code/VerCodeContract$IPresenter;", "Landroidx/lifecycle/ViewModel;", "weakReference", "Landroid/content/Context;", "view", "Lcom/zjwh/android_wh_physicalfitness/mvi/code/VerCodeContract$IView;", "(Landroid/content/Context;Lcom/zjwh/android_wh_physicalfitness/mvi/code/VerCodeContract$IView;)V", "geeTestHelper", "Lcom/zjwh/android_wh_physicalfitness/utils/geetst/GeeTestHelper;", "mContext", "mView", "dismissGt3", "", "getGeeTestRequestMap", "", "", Constant.MAP_KEY_UUID, "onConfigurationChanged", "onDestroy", "requestVerCode", "context", "phoneNum", "type", "", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class VerCodePImpl extends ViewModel implements VerCodeContract.IPresenter {
    public static final int VerCodeBindPhone = 6;
    public static final int VerCodeDeleteUser = 5;
    public static final int VerCodeRegister = 1;
    public static final int VerCodeResetPsw = 2;
    public static final int VerCodeSwitchDevice = 4;
    public static final int VerCodeUpdatePhone = 3;

    @Nullable
    private GeeTestHelper geeTestHelper;

    @SuppressLint({"StaticFieldLeak"})
    @Nullable
    private Context mContext;

    @NotNull
    private final VerCodeContract.IView mView;

    public VerCodePImpl(@Nullable Context context, @NotNull VerCodeContract.IView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.mView = view;
        this.mContext = (Context) new WeakReference(context).get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, String> getGeeTestRequestMap(String uuid) {
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put(Constant.MAP_KEY_UUID, uuid);
        arrayMap.put("osType", "0");
        return arrayMap;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.code.VerCodeContract.IPresenter
    public void dismissGt3() {
        GeeTestHelper geeTestHelper = this.geeTestHelper;
        if (geeTestHelper != null) {
            geeTestHelper.destroy();
        }
        this.geeTestHelper = null;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.code.VerCodeContract.IPresenter
    public void onConfigurationChanged() {
        GeeTestHelper geeTestHelper;
        Activity scanForActivity = Utils.scanForActivity(this.mContext);
        if (scanForActivity == null || (geeTestHelper = this.geeTestHelper) == null) {
            return;
        }
        Configuration configuration = scanForActivity.getResources().getConfiguration();
        Intrinsics.checkNotNullExpressionValue(configuration, "getConfiguration(...)");
        geeTestHelper.onConfigurationChanged(configuration);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.IBasePresenter
    public void onDestroy() {
        dismissGt3();
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.code.VerCodeContract.IPresenter
    public void requestVerCode(@NotNull Context context, @NotNull final String phoneNum, final int type) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(phoneNum, "phoneNum");
        final String uuid = Utils.getUUID();
        Activity scanForActivity = Utils.scanForActivity(context);
        if (scanForActivity == null) {
            scanForActivity = Utils.scanForActivity(this.mContext);
        }
        if (scanForActivity == null || scanForActivity.isFinishing()) {
            this.mView.onCodeFailed("当前界面不可用，请重试");
            return;
        }
        try {
            GeeTestHelper geeTestHelper = this.geeTestHelper;
            if (geeTestHelper != null) {
                geeTestHelper.destroy();
            }
            GeeTestHelper geeTestHelper2 = new GeeTestHelper(scanForActivity);
            this.geeTestHelper = geeTestHelper2;
            Intrinsics.checkNotNull(geeTestHelper2);
            GeeTestHelper.Scenario scenario = GeeTestHelper.Scenario.REGISTER;
            GeeTestHelper.preload$default(geeTestHelper2, scenario, (GTCaptcha4Config) null, 2, (Object) null);
            GeeTestHelper geeTestHelper3 = this.geeTestHelper;
            Intrinsics.checkNotNull(geeTestHelper3);
            GeeTestHelper.verifyForResult$default(geeTestHelper3, scenario, new Function1<GeeTestHelper.GeeTestUiResult, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.code.VerCodePImpl$requestVerCode$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(GeeTestHelper.GeeTestUiResult geeTestUiResult) {
                    invoke2(geeTestUiResult);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull GeeTestHelper.GeeTestUiResult uiResult) {
                    VerCodeContract.IView iView;
                    Map geeTestRequestMap;
                    Intrinsics.checkNotNullParameter(uiResult, "uiResult");
                    if (!(uiResult instanceof GeeTestHelper.GeeTestUiResult.Verified)) {
                        if ((uiResult instanceof GeeTestHelper.GeeTestUiResult.UserAnswerWrong) || !(uiResult instanceof GeeTestHelper.GeeTestUiResult.Failed)) {
                            return;
                        }
                        iView = VerCodePImpl.this.mView;
                        iView.onCodeFailed("安全验证已取消或失败，请重试");
                        return;
                    }
                    Gt4ApiHelper gt4ApiHelper = Gt4ApiHelper.INSTANCE;
                    VerCodePImpl verCodePImpl = VerCodePImpl.this;
                    String uuid2 = uuid;
                    Intrinsics.checkNotNullExpressionValue(uuid2, "$uuid");
                    geeTestRequestMap = verCodePImpl.getGeeTestRequestMap(uuid2);
                    Map<String, String> mutableMap = MapsKt.toMutableMap(geeTestRequestMap);
                    String responseJson = ((GeeTestHelper.GeeTestUiResult.Verified) uiResult).getResponseJson();
                    final VerCodePImpl verCodePImpl2 = VerCodePImpl.this;
                    final String str = phoneNum;
                    final int i = type;
                    final String str2 = uuid;
                    gt4ApiHelper.requestGt4SecondVerify(verCodePImpl, mutableMap, responseJson, false, 1, new Function1<String, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.code.VerCodePImpl$requestVerCode$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(String str3) {
                            invoke2(str3);
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@Nullable String str3) {
                            VerCodeContract.IView iView2;
                            if (str3 != null) {
                                try {
                                    VerCodePImpl verCodePImpl3 = VerCodePImpl.this;
                                    String str4 = str;
                                    int i2 = i;
                                    String uuid3 = str2;
                                    Intrinsics.checkNotNullExpressionValue(uuid3, "$uuid");
                                    verCodePImpl3.requestVerCode(str4, i2, uuid3);
                                    return;
                                } catch (Exception e) {
                                    e.printStackTrace();
                                    MobclickAgent.reportError(MyApplication.INSTANCE.getMInstance(), "验证码极验二次校验异常 ---> " + GsonUtil.GsonString(e) + " result -> " + str3);
                                }
                            }
                            iView2 = VerCodePImpl.this.mView;
                            iView2.onCodeFailed("安全验证失败，请重试");
                        }
                    });
                }
            }, (GTCaptcha4Config) null, 4, (Object) null);
        } catch (Exception e) {
            e.printStackTrace();
            this.mView.onCodeFailed("安全验证启动失败，请重试");
        }
    }

    public final void requestVerCode(@NotNull String phoneNum, int type, @NotNull String uuid) {
        Intrinsics.checkNotNullParameter(phoneNum, "phoneNum");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        FlowKt.launchIn(CommonApiManager.INSTANCE.getSendCode(phoneNum, type, uuid, new HttpCallback<String>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.code.VerCodePImpl$requestVerCode$2
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                VerCodeContract.IView iView;
                iView = VerCodePImpl.this.mView;
                if (message == null) {
                    message = "发送失败";
                }
                iView.onCodeFailed(message);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable String result) {
                VerCodeContract.IView iView;
                iView = VerCodePImpl.this.mView;
                iView.onCodeSuccess();
            }
        }), ViewModelKt.getViewModelScope(this));
    }
}
