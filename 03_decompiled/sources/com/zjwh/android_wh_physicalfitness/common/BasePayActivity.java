package com.zjwh.android_wh_physicalfitness.common;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.viewbinding.ViewBinding;
import com.alipay.sdk.app.PayTask;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.huawei.openalliance.ad.constant.br;
import com.tencent.mm.opensdk.modelpay.PayReq;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.common.BasePayActivity;
import com.zjwh.android_wh_physicalfitness.entity.pay.PayResult;
import com.zjwh.android_wh_physicalfitness.entity.pay.ThirdPayEntity;
import com.zjwh.android_wh_physicalfitness.entity.pay.WeChatPayInfoEntity;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import com.zjwh.android_wh_physicalfitness.utils.log.Log;
import com.zjwh.android_wh_physicalfitness.wxapi.WXPayEntryActivity;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\b\u0016\u0018\u0000 ,*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0003,-.B\u0005¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0004J\u0006\u0010\u0018\u001a\u00020\u0019J\u0012\u0010\u001a\u001a\u00020\u00152\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0014J\b\u0010\u001d\u001a\u00020\u0015H\u0014J\u0010\u0010\u001e\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u001fJ\u0010\u0010 \u001a\u00020\u00152\b\u0010!\u001a\u0004\u0018\u00010\"J\b\u0010#\u001a\u00020\u0015H\u0002J\b\u0010$\u001a\u00020\u0015H\u0002J\u000e\u0010%\u001a\u00020\u00152\u0006\u0010&\u001a\u00020\fJ\u0018\u0010'\u001a\u00020\u00152\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020)H\u0002J\b\u0010+\u001a\u00020\u0015H\u0002R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\r\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\b\"\u0004\b\u000f\u0010\nR\u001a\u0010\u0010\u001a\u000e\u0018\u00010\u0011R\b\u0012\u0004\u0012\u00028\u00000\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/common/BasePayActivity;", "VB", "Landroidx/viewbinding/ViewBinding;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseShareActivity;", "()V", "mHandler", "Landroid/os/Handler;", "getMHandler", "()Landroid/os/Handler;", "setMHandler", "(Landroid/os/Handler;)V", "mPayDoneStatusListener", "Lcom/zjwh/android_wh_physicalfitness/common/BasePayActivity$PayDoneStatusListener;", "mWXPayHandler", "getMWXPayHandler", "setMWXPayHandler", "mWXPayStatusReceiver", "Lcom/zjwh/android_wh_physicalfitness/common/BasePayActivity$WXPayDoneReceiver;", "mWeChatPayApi", "Lcom/tencent/mm/opensdk/openapi/IWXAPI;", "checkedPayAndGotoPay", "", "payInfo", "Lcom/zjwh/android_wh_physicalfitness/entity/pay/ThirdPayEntity;", "isWXAppInstalled", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "payByAliPay", "", "payByWeChat", "weChatPay", "Lcom/zjwh/android_wh_physicalfitness/entity/pay/WeChatPayInfoEntity;", "registerWeChatPay", "registerWeChatPayReceiver", "setPayDoneStatusListener", br.f.s, "togglePayDoneStatusListener", "payType", "", "payDoneStatus", "unRegisterWeChatPayReceiver", "Companion", "PayDoneStatusListener", "WXPayDoneReceiver", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class BasePayActivity<VB extends ViewBinding> extends BaseShareActivity<VB> {
    public static final int PAY_STATUS_CANCEL = -10001;
    public static final int PAY_STATUS_FAILED = -10000;
    public static final int PAY_STATUS_SUCCESS = 10000;
    public static final int PAY_STATUS_UNKNOWN = -10002;
    public static final int PAY_TYPE_ALI = 1;
    public static final int PAY_TYPE_UNKNOWN = -1;
    public static final int PAY_TYPE_WX = 2;
    private static final int SDK_CHECK_FLAG = 2;
    private static final int SDK_PAY_FLAG = 1;

    @NotNull
    public static final String TAG = "BasePayActivity";

    @SuppressLint({"HandlerLeak"})
    @NotNull
    private Handler mHandler;

    @Nullable
    private PayDoneStatusListener mPayDoneStatusListener;

    @SuppressLint({"HandlerLeak"})
    @NotNull
    private Handler mWXPayHandler;

    @Nullable
    private BasePayActivity<VB>.WXPayDoneReceiver mWXPayStatusReceiver;

    @Nullable
    private IWXAPI mWeChatPayApi;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/common/BasePayActivity$PayDoneStatusListener;", "", "payDoneStatusReturn", "", "payType", "", "payDoneStatus", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface PayDoneStatusListener {
        void payDoneStatusReturn(int payType, int payDoneStatus);
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\t"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/common/BasePayActivity$WXPayDoneReceiver;", "Landroid/content/BroadcastReceiver;", "(Lcom/zjwh/android_wh_physicalfitness/common/BasePayActivity;)V", "onReceive", "", "context", "Landroid/content/Context;", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "Landroid/content/Intent;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class WXPayDoneReceiver extends BroadcastReceiver {
        public WXPayDoneReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(@Nullable Context context, @Nullable Intent intent) {
            if ((intent != null ? intent.getAction() : null) != null && StringsKt.equals$default(intent.getAction(), WXPayEntryActivity.ACTION_WXPAY_DONE, false, 2, null)) {
                Bundle extras = intent.getExtras();
                final Integer valueOf = extras != null ? Integer.valueOf(extras.getInt(br.f.m)) : null;
                Bundle extras2 = intent.getExtras();
                final String string = extras2 != null ? extras2.getString("errMessage") : null;
                final BasePayActivity<VB> basePayActivity = BasePayActivity.this;
                ThreadsKt.thread$default(false, false, null, null, 0, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.common.BasePayActivity$WXPayDoneReceiver$onReceive$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        Message message = new Message();
                        Integer num = valueOf;
                        if (num != null) {
                            message.what = num.intValue();
                        }
                        message.obj = string;
                        basePayActivity.getMWXPayHandler().sendMessage(message);
                    }
                }, 31, null).start();
            }
        }
    }

    public BasePayActivity() {
        final Looper mainLooper = Looper.getMainLooper();
        this.mWXPayHandler = new Handler(this, mainLooper) { // from class: com.zjwh.android_wh_physicalfitness.common.BasePayActivity$mWXPayHandler$1
            final /* synthetic */ BasePayActivity<VB> this$0;

            {
                this.this$0 = this;
            }

            @Override // android.os.Handler
            public void handleMessage(@NotNull Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                Log.d(BasePayActivity.TAG, "mWXPayHandler message: " + msg);
                int i = msg.what;
                if (i == 0) {
                    this.this$0.togglePayDoneStatusListener(2, 10000);
                } else if (i == -2) {
                    this.this$0.togglePayDoneStatusListener(2, -10001);
                } else {
                    this.this$0.togglePayDoneStatusListener(2, -10000);
                }
            }
        };
        this.mHandler = new Handler(this) { // from class: com.zjwh.android_wh_physicalfitness.common.BasePayActivity$mHandler$1
            final /* synthetic */ BasePayActivity<VB> this$0;

            {
                this.this$0 = this;
            }

            @Override // android.os.Handler
            public void handleMessage(@NotNull Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                int i = msg.what;
                if (i != 1) {
                    if (i != 2) {
                        return;
                    }
                    ToastUtil.INSTANCE.show("检查结果为：" + msg.obj);
                    return;
                }
                Object obj = msg.obj;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                String resultStatus = new PayResult((Map) obj).getResultStatus();
                Intrinsics.checkNotNullExpressionValue(resultStatus, "getResultStatus(...)");
                Log.d(BasePayActivity.TAG, "alipay result: " + resultStatus);
                if (TextUtils.equals(resultStatus, "9000")) {
                    this.this$0.togglePayDoneStatusListener(1, 10000);
                    return;
                }
                if (TextUtils.equals(resultStatus, "6001")) {
                    this.this$0.togglePayDoneStatusListener(1, -10001);
                } else if (TextUtils.equals(resultStatus, "8000")) {
                    ToastUtil.INSTANCE.show("支付结果确认中");
                } else {
                    ToastUtil.INSTANCE.show("支付失败");
                    this.this$0.togglePayDoneStatusListener(1, -10000);
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void payByAliPay$lambda$0(BasePayActivity this$0, String str) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Map<String, String> payV2 = new PayTask(this$0).payV2(str, true);
        Message message = new Message();
        message.what = 1;
        message.obj = payV2;
        this$0.mHandler.sendMessage(message);
    }

    private final void registerWeChatPay() {
        this.mWeChatPayApi = WXAPIFactory.createWXAPI(this, getString(R.string.wechat_app_id));
    }

    private final void registerWeChatPayReceiver() {
        LocalBroadcastManager localBroadcastManager = LocalBroadcastManager.getInstance(this);
        Intrinsics.checkNotNullExpressionValue(localBroadcastManager, "getInstance(...)");
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(WXPayEntryActivity.ACTION_WXPAY_DONE);
        if (this.mWXPayStatusReceiver == null) {
            this.mWXPayStatusReceiver = new WXPayDoneReceiver();
        }
        BasePayActivity<VB>.WXPayDoneReceiver wXPayDoneReceiver = this.mWXPayStatusReceiver;
        Intrinsics.checkNotNull(wXPayDoneReceiver);
        localBroadcastManager.registerReceiver(wXPayDoneReceiver, intentFilter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void togglePayDoneStatusListener(int payType, int payDoneStatus) {
        PayDoneStatusListener payDoneStatusListener = this.mPayDoneStatusListener;
        if (payDoneStatusListener != null) {
            payDoneStatusListener.payDoneStatusReturn(payType, payDoneStatus);
        }
    }

    private final void unRegisterWeChatPayReceiver() {
        if (this.mWXPayStatusReceiver != null) {
            LocalBroadcastManager localBroadcastManager = LocalBroadcastManager.getInstance(this);
            Intrinsics.checkNotNullExpressionValue(localBroadcastManager, "getInstance(...)");
            BasePayActivity<VB>.WXPayDoneReceiver wXPayDoneReceiver = this.mWXPayStatusReceiver;
            Intrinsics.checkNotNull(wXPayDoneReceiver);
            localBroadcastManager.unregisterReceiver(wXPayDoneReceiver);
            this.mWXPayStatusReceiver = null;
        }
    }

    public final void checkedPayAndGotoPay(@NotNull ThirdPayEntity payInfo) {
        Intrinsics.checkNotNullParameter(payInfo, "payInfo");
        if (payInfo.getPayChannel() != 1) {
            if (payInfo.getPayChannel() == 2) {
                payByWeChat(payInfo.getWeChatPay());
                return;
            } else {
                ToastUtil.INSTANCE.show("暂不支持该支付类型！");
                return;
            }
        }
        if (payInfo.getAliPay() != null) {
            payByAliPay(payInfo.getAliPay().getOrderInfo());
        } else {
            ToastUtil.INSTANCE.show("支付宝支付失败");
            togglePayDoneStatusListener(1, -10000);
        }
    }

    @NotNull
    public final Handler getMHandler() {
        return this.mHandler;
    }

    @NotNull
    public final Handler getMWXPayHandler() {
        return this.mWXPayHandler;
    }

    public final boolean isWXAppInstalled() {
        IWXAPI iwxapi = this.mWeChatPayApi;
        if (iwxapi == null) {
            return false;
        }
        Intrinsics.checkNotNull(iwxapi);
        return iwxapi.isWXAppInstalled();
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        registerWeChatPay();
        registerWeChatPayReceiver();
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseShareActivity, com.zjwh.android_wh_physicalfitness.common.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        unRegisterWeChatPayReceiver();
        super.onDestroy();
        this.mWeChatPayApi = null;
    }

    public final void payByAliPay(@Nullable final String payInfo) {
        new Thread(new Runnable() { // from class: s1
            @Override // java.lang.Runnable
            public final void run() {
                BasePayActivity.payByAliPay$lambda$0(BasePayActivity.this, payInfo);
            }
        }).start();
    }

    public final void payByWeChat(@Nullable WeChatPayInfoEntity weChatPay) {
        if (!isWXAppInstalled()) {
            ToastUtil.show(R.string.umeng_socialize_text_wechat_no_install);
            dismissLoadingDialog();
            return;
        }
        if (weChatPay == null) {
            ToastUtil.INSTANCE.show("微信支付失败!");
            togglePayDoneStatusListener(2, -10000);
            dismissLoadingDialog();
            return;
        }
        PayReq payReq = new PayReq();
        payReq.appId = weChatPay.getAppid();
        payReq.partnerId = weChatPay.getPartnerid();
        payReq.prepayId = weChatPay.getPrepayid();
        payReq.packageValue = weChatPay.getPrepayidpackage();
        payReq.nonceStr = weChatPay.getNoncestr();
        payReq.timeStamp = weChatPay.getTimestamp();
        payReq.sign = weChatPay.getSign();
        payReq.extData = "app data";
        if (this.mWeChatPayApi == null) {
            this.mWeChatPayApi = WXAPIFactory.createWXAPI(this, getString(R.string.wechat_app_id));
        }
        IWXAPI iwxapi = this.mWeChatPayApi;
        Intrinsics.checkNotNull(iwxapi);
        iwxapi.registerApp(getString(R.string.wechat_app_id));
        IWXAPI iwxapi2 = this.mWeChatPayApi;
        Intrinsics.checkNotNull(iwxapi2);
        iwxapi2.sendReq(payReq);
        dismissLoadingDialog();
    }

    public final void setMHandler(@NotNull Handler handler) {
        Intrinsics.checkNotNullParameter(handler, "<set-?>");
        this.mHandler = handler;
    }

    public final void setMWXPayHandler(@NotNull Handler handler) {
        Intrinsics.checkNotNullParameter(handler, "<set-?>");
        this.mWXPayHandler = handler;
    }

    public final void setPayDoneStatusListener(@NotNull PayDoneStatusListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mPayDoneStatusListener = listener;
    }
}
