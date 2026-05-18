package com.zjwh.android_wh_physicalfitness.mvi.register;

import android.app.Activity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.huawei.hms.support.feature.result.CommonConstant;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.advertise.AdManager;
import com.zjwh.android_wh_physicalfitness.config.SpKey;
import com.zjwh.android_wh_physicalfitness.entity.database.UserInfo;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import com.zjwh.android_wh_physicalfitness.utils.SPUtils;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import java.io.File;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.random.Random;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0012\u001a\u00020\u0004H\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0002J3\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00172#\u0010\u0018\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00140\u0019JC\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00172#\u0010\u0018\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00140\u0019J2\u0010 \u001a\u00020\u00142\u0006\u0010!\u001a\u00020\"2\u0014\u0010#\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00140\u00192\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00140%R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\b¨\u0006&"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/register/TouristAccountViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "mImgPath", "", "getMImgPath", "()Ljava/lang/String;", "setMImgPath", "(Ljava/lang/String;)V", "mSex", "", "getMSex", "()I", "setMSex", "(I)V", "userName", "getUserName", "setUserName", "generateRandomSixDigitNumber", "getAdItemOpen", "", "getUserInfo", "context", "Landroid/app/Activity;", "onError", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "message", "getVisitorUserinfo", "nickName", CommonConstant.KEY_GENDER, "uploadFile", "imgFile", "Ljava/io/File;", "onSuccess", "onFinished", "Lkotlin/Function0;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class TouristAccountViewModel extends ViewModel {

    @Nullable
    private String mImgPath;
    private int mSex = 1;

    @NotNull
    private String userName = generateRandomSixDigitNumber();

    private final String generateRandomSixDigitNumber() {
        int nextInt = Random.INSTANCE.nextInt(1, 1000000);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format("%06d", Arrays.copyOf(new Object[]{Integer.valueOf(nextInt)}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getAdItemOpen() {
        AdManager.requestAdConfig$default(AdManager.INSTANCE, false, 1, null);
    }

    @Nullable
    public final String getMImgPath() {
        return this.mImgPath;
    }

    public final int getMSex() {
        return this.mSex;
    }

    public final void getUserInfo(@NotNull Activity context, @NotNull Function1<? super String, Unit> onError) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onError, "onError");
        UserInfo userInfo = UserManager.getInstance().getUserInfo();
        if (userInfo == null || userInfo.isLogout()) {
            return;
        }
        CommonApiManager commonApiManager = CommonApiManager.INSTANCE;
        commonApiManager.getEmitSenseData(new Function2<String, Integer, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.register.TouristAccountViewModel$getUserInfo$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(String str, Integer num) {
                invoke(str, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(@Nullable String str, int i) {
                try {
                    CommonApiManager commonApiManager2 = CommonApiManager.INSTANCE;
                    if (str == null) {
                        str = "";
                    }
                    FlowKt.launchIn(CommonApiManager.getKeepReceipt$default(commonApiManager2, str, 2, 0, null, i, 12, null), ViewModelKt.getViewModelScope(TouristAccountViewModel.this));
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        });
        SPUtils.setParam(SpKey.RECEIVER_BROADCAST, Boolean.TRUE);
        FlowKt.launchIn(FlowKt.onEach(commonApiManager.getSplashRequestUserInfo(), new TouristAccountViewModel$getUserInfo$2(onError, userInfo, this, context, null)), ViewModelKt.getViewModelScope(this));
    }

    @NotNull
    public final String getUserName() {
        return this.userName;
    }

    public final void getVisitorUserinfo(@NotNull String nickName, @NotNull String gender, @NotNull final Activity context, @NotNull final Function1<? super String, Unit> onError) {
        Intrinsics.checkNotNullParameter(nickName, "nickName");
        Intrinsics.checkNotNullParameter(gender, "gender");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onError, "onError");
        final UserInfo userInfo = UserManager.getInstance().getUserInfo();
        FlowKt.launchIn(CommonApiManager.INSTANCE.getVisitorUserinfo(nickName, gender, new HttpCallback<String>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.register.TouristAccountViewModel$getVisitorUserinfo$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                onError.invoke(message);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable String result) {
                if (result != null) {
                    UserInfo userInfo2 = UserInfo.this;
                    TouristAccountViewModel touristAccountViewModel = this;
                    Activity activity = context;
                    Function1<String, Unit> function1 = onError;
                    userInfo2.setInfoComplete(true);
                    userInfo2.setLogout(false);
                    UserManager.getInstance().setUserInfo(userInfo2);
                    touristAccountViewModel.getUserInfo(activity, function1);
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    public final void setMImgPath(@Nullable String str) {
        this.mImgPath = str;
    }

    public final void setMSex(int i) {
        this.mSex = i;
    }

    public final void setUserName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.userName = str;
    }

    public final void uploadFile(@NotNull File imgFile, @NotNull final Function1<? super String, Unit> onSuccess, @NotNull final Function0<Unit> onFinished) {
        Intrinsics.checkNotNullParameter(imgFile, "imgFile");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFinished, "onFinished");
        FlowKt.launchIn(CommonApiManager.INSTANCE.uploadHeadImg(imgFile, 1, new HttpCallback<String>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.register.TouristAccountViewModel$uploadFile$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                ToastUtil.showSuccessToast(message, false);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                onFinished.invoke();
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable String result) {
                try {
                    ToastUtil.show(R.string.msg_head_upload_success);
                    onSuccess.invoke("");
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }
}
