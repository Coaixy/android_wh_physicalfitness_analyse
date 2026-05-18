package com.zjwh.android_wh_physicalfitness.mvi.setting;

import android.content.Intent;
import com.lufunds.sdk.asset.LuAssetServer;
import com.zjwh.android_wh_physicalfitness.config.MyKey;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.mvi.home.HomeActivity;
import com.zjwh.android_wh_physicalfitness.mvi.home.HomeViewModel;
import com.zjwh.android_wh_physicalfitness.mvi.login.LoginActivity;
import com.zjwh.android_wh_physicalfitness.mvi.me.PersonalInfoActivity;
import com.zjwh.android_wh_physicalfitness.othe.JPushCmdUtils;
import com.zjwh.android_wh_physicalfitness.service.BluetoothService;
import com.zjwh.android_wh_physicalfitness.utils.ActivityStack;
import com.zjwh.android_wh_physicalfitness.utils.CacheDataUtils;
import com.zjwh.android_wh_physicalfitness.utils.DataStoreUtils;
import com.zjwh.android_wh_physicalfitness.utils.NotificationUtil;
import com.zjwh.android_wh_physicalfitness.utils.SkipManger;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J$\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\t\u001a\u00020\u0004H\u0016J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\f"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/setting/SettingActivity$loginOut$1", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/net/HttpCallback;", "", "onError", "", "code", "", "message", "data", "onFinished", "onSuccess", "result", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class SettingActivity$loginOut$1 implements HttpCallback<String> {
    final /* synthetic */ SettingActivity this$0;

    public SettingActivity$loginOut$1(SettingActivity settingActivity) {
        this.this$0 = settingActivity;
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onError(int code, @Nullable String message, @Nullable String data) {
        ToastUtil toastUtil = ToastUtil.INSTANCE;
        if (message == null) {
            message = "退出失败";
        }
        toastUtil.show(message);
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onFinished() {
        this.this$0.dismissLoadingDialog();
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onSuccess(@Nullable String result) {
        try {
            JPushCmdUtils.clearAliasAndTags();
            new NotificationUtil(this.this$0).cancelAllNotification();
            UserManager.getInstance().logoutUser();
            this.this$0.stopService(new Intent(this.this$0, (Class<?>) BluetoothService.class));
            DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
            dataStoreUtils.putSyncData(MyKey.MineSportList, "");
            dataStoreUtils.putSyncData(MyKey.MineList, "");
            dataStoreUtils.putSyncData(SkipManger.homeBottomKey, "");
            CacheDataUtils.clearCache(true);
            HomeViewModel.INSTANCE.clearHomePageInfoFlow();
            ActivityStack activityStack = ActivityStack.INSTANCE;
            activityStack.moveFirst(PersonalInfoActivity.class);
            activityStack.remove(HomeActivity.class);
            this.this$0.removeAllCookie();
            LuAssetServer.getInstance().exitLogin();
            this.this$0.startActivity(new Intent(this.this$0, (Class<?>) LoginActivity.class));
            this.this$0.finish();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
