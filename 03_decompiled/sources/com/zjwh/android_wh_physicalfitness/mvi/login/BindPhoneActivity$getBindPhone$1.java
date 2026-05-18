package com.zjwh.android_wh_physicalfitness.mvi.login;

import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.mvi.register.BindAccountActivity;
import com.zjwh.android_wh_physicalfitness.utils.ActivityStack;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J$\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\t\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u000b"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/login/BindPhoneActivity$getBindPhone$1", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/net/HttpCallback;", "", "onError", "", "code", "", "message", "data", "onSuccess", "result", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class BindPhoneActivity$getBindPhone$1 implements HttpCallback<String> {
    final /* synthetic */ String $phoneNum;
    final /* synthetic */ BindPhoneActivity this$0;

    public BindPhoneActivity$getBindPhone$1(BindPhoneActivity bindPhoneActivity, String str) {
        this.this$0 = bindPhoneActivity;
        this.$phoneNum = str;
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onError(int code, @Nullable String message, @Nullable String data) {
        this.this$0.handleNetworkError(code, message, data);
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onFinished() {
        HttpCallback.DefaultImpls.onFinished(this);
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onSuccess(@Nullable String result) {
        BindPhoneViewModel myViewModel;
        myViewModel = this.this$0.getMyViewModel();
        if (myViewModel.getIsUserBind()) {
            this.this$0.showToast("重启app后生效");
        } else {
            ActivityStack.INSTANCE.remove(LoginActivity.class);
            if (this.$phoneNum == null) {
                BindAccountActivity.INSTANCE.start(this.this$0, true, true);
            } else {
                BindAccountActivity.Companion.start$default(BindAccountActivity.INSTANCE, this.this$0, true, false, 4, null);
            }
        }
        this.this$0.finish();
    }
}
