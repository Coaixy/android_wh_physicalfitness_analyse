package com.zjwh.android_wh_physicalfitness.mvi.me.viewmode;

import android.content.BroadcastReceiver;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.config.MyKey;
import com.zjwh.android_wh_physicalfitness.entity.MineFragmentListBean;
import com.zjwh.android_wh_physicalfitness.entity.database.UserInfo;
import com.zjwh.android_wh_physicalfitness.entity.mine.BaseExtendedInfoEntity;
import com.zjwh.android_wh_physicalfitness.entity.mine.BaseUserInfoEntity;
import com.zjwh.android_wh_physicalfitness.entity.mine.SelectedComponentsBean;
import com.zjwh.android_wh_physicalfitness.entity.mine.UserModuleTypeEntity;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import com.zjwh.android_wh_physicalfitness.net.DiscoveryApiManager;
import com.zjwh.android_wh_physicalfitness.utils.DataStoreUtils;
import com.zjwh.android_wh_physicalfitness.utils.GsonUtil;
import com.zjwh.android_wh_physicalfitness.utils.SPUtils;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import java.io.File;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u00100\u001a\u0002012\u0006\u00102\u001a\u00020\u0018J8\u00103\u001a\u0002042\u0014\u00105\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u000101\u0012\u0004\u0012\u000204062\u001a\u00107\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u000101\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020408J\b\u00109\u001a\u000204H\u0002JA\u0010:\u001a\u0002042\u0014\u00105\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010;\u0012\u0004\u0012\u000204062#\u00107\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u000101¢\u0006\f\b<\u0012\b\b=\u0012\u0004\b\b(>\u0012\u0004\u0012\u00020406J \u0010?\u001a\u0002042\u0018\u0010@\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020B0A\u0012\u0004\u0012\u00020406J2\u0010C\u001a\u0002042\u0006\u0010D\u001a\u00020E2\u0014\u00105\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u000101\u0012\u0004\u0012\u000204062\f\u0010F\u001a\b\u0012\u0004\u0012\u0002040GR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0016\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013R\u001a\u0010\u0017\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0006\"\u0004\b\u001f\u0010\bR\u001a\u0010 \u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0006\"\u0004\b\"\u0010\bR\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010'\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u001a\"\u0004\b)\u0010\u001cR\u001c\u0010*\u001a\u0004\u0018\u00010+X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u0006H"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/me/viewmode/UserInfoViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "IsHome", "", "getIsHome", "()Z", "setIsHome", "(Z)V", "_homePageBaseUserInfo", "Landroidx/lifecycle/MutableLiveData;", "Lcom/zjwh/android_wh_physicalfitness/entity/mine/BaseUserInfoEntity;", "_homePageHeadInfoBean", "Lcom/zjwh/android_wh_physicalfitness/entity/mine/BaseExtendedInfoEntity;", "mHomePageBaseUserInfo", "Landroidx/lifecycle/LiveData;", "getMHomePageBaseUserInfo", "()Landroidx/lifecycle/LiveData;", "setMHomePageBaseUserInfo", "(Landroidx/lifecycle/LiveData;)V", "mHomePageHeadInfoBean", "getMHomePageHeadInfoBean", "setMHomePageHeadInfoBean", "mInterestStatus", "", "getMInterestStatus", "()I", "setMInterestStatus", "(I)V", "mIsLoadingUserLevel", "getMIsLoadingUserLevel", "setMIsLoadingUserLevel", "mIsMySelf", "getMIsMySelf", "setMIsMySelf", "mLocalBroadcastManager", "Landroidx/localbroadcastmanager/content/LocalBroadcastManager;", "mReceiver", "Landroid/content/BroadcastReceiver;", "mUId", "getMUId", "setMUId", "mUserInfo", "Lcom/zjwh/android_wh_physicalfitness/entity/database/UserInfo;", "getMUserInfo", "()Lcom/zjwh/android_wh_physicalfitness/entity/database/UserInfo;", "setMUserInfo", "(Lcom/zjwh/android_wh_physicalfitness/entity/database/UserInfo;)V", "convertToDecimalWithSymbol", "", "number", "getData", "", "onSuccess", "Lkotlin/Function1;", "onError", "Lkotlin/Function2;", "getMeBaseUserInfo", "getPhotoPendant", "Lcom/zjwh/android_wh_physicalfitness/entity/mine/SelectedComponentsBean;", "Lkotlin/ParameterName;", "name", "error", "requestTopList", "onSuccessListener", "", "Lcom/zjwh/android_wh_physicalfitness/entity/MineFragmentListBean;", "uploadFile", "imgFile", "Ljava/io/File;", "onFinished", "Lkotlin/Function0;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class UserInfoViewModel extends ViewModel {
    private boolean IsHome;

    @NotNull
    private final MutableLiveData<BaseUserInfoEntity> _homePageBaseUserInfo;

    @NotNull
    private final MutableLiveData<BaseExtendedInfoEntity> _homePageHeadInfoBean;

    @NotNull
    private LiveData<BaseUserInfoEntity> mHomePageBaseUserInfo;

    @NotNull
    private LiveData<BaseExtendedInfoEntity> mHomePageHeadInfoBean;
    private int mInterestStatus;
    private boolean mIsLoadingUserLevel;
    private boolean mIsMySelf;

    @Nullable
    private LocalBroadcastManager mLocalBroadcastManager;

    @Nullable
    private BroadcastReceiver mReceiver;
    private int mUId;

    @Nullable
    private UserInfo mUserInfo;

    public UserInfoViewModel() {
        this.mUserInfo = UserManager.getInstance().getUserInfo() != null ? UserManager.getInstance().getUserInfo() : null;
        this.mUId = -1;
        this.IsHome = true;
        MutableLiveData<BaseExtendedInfoEntity> mutableLiveData = new MutableLiveData<>();
        this._homePageHeadInfoBean = mutableLiveData;
        this.mHomePageHeadInfoBean = mutableLiveData;
        MutableLiveData<BaseUserInfoEntity> mutableLiveData2 = new MutableLiveData<>();
        this._homePageBaseUserInfo = mutableLiveData2;
        this.mHomePageBaseUserInfo = mutableLiveData2;
    }

    private final void getMeBaseUserInfo() {
        FlowKt.launchIn(DiscoveryApiManager.INSTANCE.getMeBaseExtendedUserInfo(this.mUId, new HttpCallback<BaseExtendedInfoEntity>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.UserInfoViewModel$getMeBaseUserInfo$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                MutableLiveData mutableLiveData;
                mutableLiveData = UserInfoViewModel.this._homePageHeadInfoBean;
                mutableLiveData.postValue(null);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable BaseExtendedInfoEntity result) {
                MutableLiveData mutableLiveData;
                mutableLiveData = UserInfoViewModel.this._homePageHeadInfoBean;
                mutableLiveData.postValue(result);
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    @NotNull
    public final String convertToDecimalWithSymbol(int number) {
        double d;
        String str;
        if (number >= 10000) {
            d = number / 10000.0d;
            str = "W";
        } else {
            d = number;
            str = "";
        }
        String format = String.format("%.2f%s", Arrays.copyOf(new Object[]{Double.valueOf(d), str}, 2));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    public final void getData(@NotNull final Function1<? super String, Unit> onSuccess, @NotNull final Function2<? super String, ? super Integer, Unit> onError) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        FlowKt.launchIn(CommonApiManager.INSTANCE.getMeBaseUserInfo(this.mUId, new HttpCallback<BaseUserInfoEntity>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.UserInfoViewModel$getData$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                onError.invoke(message, Integer.valueOf(code));
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable BaseUserInfoEntity result) {
                MutableLiveData mutableLiveData;
                mutableLiveData = UserInfoViewModel.this._homePageBaseUserInfo;
                mutableLiveData.postValue(result);
                onSuccess.invoke(null);
            }
        }), ViewModelKt.getViewModelScope(this));
        getMeBaseUserInfo();
    }

    public final boolean getIsHome() {
        return this.IsHome;
    }

    @NotNull
    public final LiveData<BaseUserInfoEntity> getMHomePageBaseUserInfo() {
        return this.mHomePageBaseUserInfo;
    }

    @NotNull
    public final LiveData<BaseExtendedInfoEntity> getMHomePageHeadInfoBean() {
        return this.mHomePageHeadInfoBean;
    }

    public final int getMInterestStatus() {
        return this.mInterestStatus;
    }

    public final boolean getMIsLoadingUserLevel() {
        return this.mIsLoadingUserLevel;
    }

    public final boolean getMIsMySelf() {
        return this.mIsMySelf;
    }

    public final int getMUId() {
        return this.mUId;
    }

    @Nullable
    public final UserInfo getMUserInfo() {
        return this.mUserInfo;
    }

    public final void getPhotoPendant(@NotNull final Function1<? super SelectedComponentsBean, Unit> onSuccess, @NotNull final Function1<? super String, Unit> onError) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        FlowKt.launchIn(DiscoveryApiManager.INSTANCE.getHeadImageSelect(new HttpCallback<SelectedComponentsBean>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.UserInfoViewModel$getPhotoPendant$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                onError.invoke(message);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable SelectedComponentsBean result) {
                onSuccess.invoke(result);
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    public final void requestTopList(@NotNull final Function1<? super List<MineFragmentListBean>, Unit> onSuccessListener) {
        Intrinsics.checkNotNullParameter(onSuccessListener, "onSuccessListener");
        FlowKt.launchIn(CommonApiManager.INSTANCE.getMineList(new HttpCallback<UserModuleTypeEntity>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.UserInfoViewModel$requestTopList$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                ToastUtil toastUtil = ToastUtil.INSTANCE;
                if (message == null) {
                    message = "获取失败";
                }
                toastUtil.show(message);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable UserModuleTypeEntity result) {
                if (result != null) {
                    Function1<List<MineFragmentListBean>, Unit> function1 = onSuccessListener;
                    List<MineFragmentListBean> normalList = result.getNormalList();
                    if (normalList != null && !normalList.isEmpty()) {
                        DataStoreUtils.INSTANCE.putSyncData(MyKey.MineSportList, GsonUtil.GsonString(result.getNormalList()));
                    }
                    List<MineFragmentListBean> sportList = result.getSportList();
                    if (sportList == null || sportList.isEmpty()) {
                        return;
                    }
                    SPUtils.setParam(MyKey.MineList, GsonUtil.GsonString(result.getNormalList()));
                    DataStoreUtils.INSTANCE.putSyncData(MyKey.MineList, GsonUtil.GsonString(result.getSportList()));
                    function1.invoke(CollectionsKt.toMutableList((Collection) result.getSportList()));
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    public final void setIsHome(boolean z) {
        this.IsHome = z;
    }

    public final void setMHomePageBaseUserInfo(@NotNull LiveData<BaseUserInfoEntity> liveData) {
        Intrinsics.checkNotNullParameter(liveData, "<set-?>");
        this.mHomePageBaseUserInfo = liveData;
    }

    public final void setMHomePageHeadInfoBean(@NotNull LiveData<BaseExtendedInfoEntity> liveData) {
        Intrinsics.checkNotNullParameter(liveData, "<set-?>");
        this.mHomePageHeadInfoBean = liveData;
    }

    public final void setMInterestStatus(int i) {
        this.mInterestStatus = i;
    }

    public final void setMIsLoadingUserLevel(boolean z) {
        this.mIsLoadingUserLevel = z;
    }

    public final void setMIsMySelf(boolean z) {
        this.mIsMySelf = z;
    }

    public final void setMUId(int i) {
        this.mUId = i;
    }

    public final void setMUserInfo(@Nullable UserInfo userInfo) {
        this.mUserInfo = userInfo;
    }

    public final void uploadFile(@NotNull File imgFile, @NotNull final Function1<? super String, Unit> onSuccess, @NotNull final Function0<Unit> onFinished) {
        Intrinsics.checkNotNullParameter(imgFile, "imgFile");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFinished, "onFinished");
        FlowKt.launchIn(CommonApiManager.INSTANCE.uploadHeadImg(imgFile, 2, new HttpCallback<String>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.UserInfoViewModel$uploadFile$1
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
                    ToastUtil.show(R.string.msg_cover_upload_success);
                    onSuccess.invoke("");
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }
}
