package com.zjwh.android_wh_physicalfitness.mvi.me;

import com.zjwh.android_wh_physicalfitness.entity.database.UserInfo;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.utils.ActivityStack;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J$\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\t\u001a\u00020\u0004H\u0016J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\f"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/me/ChangeMyPhoneNumActivity$submitInfo$1", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/net/HttpCallback;", "", "onError", "", "code", "", "message", "data", "onFinished", "onSuccess", "result", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ChangeMyPhoneNumActivity$submitInfo$1 implements HttpCallback<String> {
    final /* synthetic */ String $mPhoneNum;
    final /* synthetic */ ChangeMyPhoneNumActivity this$0;

    public ChangeMyPhoneNumActivity$submitInfo$1(ChangeMyPhoneNumActivity changeMyPhoneNumActivity, String str) {
        this.this$0 = changeMyPhoneNumActivity;
        this.$mPhoneNum = str;
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onError(int code, @Nullable String message, @Nullable String data) {
        this.this$0.dismissLoadingDialog();
        ToastUtil.INSTANCE.show(message);
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onFinished() {
        this.this$0.dismissLoadingDialog();
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onSuccess(@Nullable String result) {
        UserInfo userInfo;
        UserInfo userInfo2;
        UserInfo userInfo3;
        userInfo = this.this$0.mUserInfo;
        if (userInfo != null) {
            userInfo2 = this.this$0.mUserInfo;
            Intrinsics.checkNotNull(userInfo2);
            userInfo2.setUsername(this.$mPhoneNum);
            UserManager userManager = UserManager.getInstance();
            userInfo3 = this.this$0.mUserInfo;
            userManager.setUserInfo(userInfo3);
        }
        ActivityStack activityStack = ActivityStack.INSTANCE;
        activityStack.moveFirst(PersonalInfoActivity.class);
        activityStack.remove(CheckMyPhoneNumActivity.class);
        activityStack.remove(ChangeMyPhoneNumActivity.class);
    }
}
