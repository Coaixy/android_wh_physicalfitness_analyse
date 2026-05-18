package com.zjwh.android_wh_physicalfitness.mvi.splash;

import android.content.Intent;
import android.text.TextUtils;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.mvi.login.LoginActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;
import org.xutils.common.util.LogUtil;

@Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J$\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\t\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u000b"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/splash/SplashActivity$getNet$1", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/net/HttpCallback;", "", "onError", "", "code", "", "message", "data", "onSuccess", "result", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSplashActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SplashActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/splash/SplashActivity$getNet$1\n+ 2 AppExtend.kt\ncom/zjwh/android_wh_physicalfitness/utils/AppExtendKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,470:1\n325#2,4:471\n329#2,11:476\n340#2,2:488\n325#2,4:490\n329#2,11:495\n340#2,2:507\n13309#3:475\n13310#3:487\n13309#3:494\n13310#3:506\n*S KotlinDebug\n*F\n+ 1 SplashActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/splash/SplashActivity$getNet$1\n*L\n111#1:471,4\n111#1:476,11\n111#1:488,2\n124#1:490,4\n124#1:495,11\n124#1:507,2\n111#1:475\n111#1:487\n124#1:494\n124#1:506\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class SplashActivity$getNet$1 implements HttpCallback<String> {
    final /* synthetic */ SplashActivity this$0;

    public SplashActivity$getNet$1(SplashActivity splashActivity) {
        this.this$0 = splashActivity;
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onError(int code, @Nullable String message, @Nullable String data) {
        if (code != -10000) {
            this.this$0.startData();
            return;
        }
        this.this$0.removeFinishHandler();
        LogUtil.d("测试接口不可用" + message);
        SplashActivity splashActivity = this.this$0;
        splashActivity.startActivity(new Intent(splashActivity, (Class<?>) LoginActivity.class));
        this.this$0.finish();
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onFinished() {
        HttpCallback.DefaultImpls.onFinished(this);
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onSuccess(@Nullable String result) {
        LogUtil.d("测试接口不可用" + result);
        if (result == null || TextUtils.isEmpty(result)) {
            this.this$0.startData();
            return;
        }
        this.this$0.removeFinishHandler();
        SplashActivity splashActivity = this.this$0;
        splashActivity.startActivity(new Intent(splashActivity, (Class<?>) LoginActivity.class));
        this.this$0.finish();
    }
}
