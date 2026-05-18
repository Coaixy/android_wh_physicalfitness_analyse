package com.zjwh.android_wh_physicalfitness.mvi.auth;

import androidx.lifecycle.ViewModelKt;
import com.heytap.mcssdk.constant.b;
import com.zjwh.android_wh_physicalfitness.common.BasePImpl;
import com.zjwh.android_wh_physicalfitness.entity.authorize.AuthorizeBean;
import com.zjwh.android_wh_physicalfitness.entity.authorize.AuthorizePreBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.mvi.auth.AuthorizeContract;
import com.zjwh.android_wh_physicalfitness.net.DiscoveryApiManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u00020\u0003B\u000f\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016¨\u0006\f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/auth/AuthorizePImpl;", "Lcom/zjwh/android_wh_physicalfitness/common/BasePImpl;", "Lcom/zjwh/android_wh_physicalfitness/mvi/auth/AuthorizeContract$IView;", "Lcom/zjwh/android_wh_physicalfitness/mvi/auth/AuthorizeContract$IPresenter;", "view", "(Lcom/zjwh/android_wh_physicalfitness/mvi/auth/AuthorizeContract$IView;)V", "getPreAuthorizeInfo", "", b.z, "", "goAuthorize", "code", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class AuthorizePImpl extends BasePImpl<AuthorizeContract.IView> implements AuthorizeContract.IPresenter {
    /* JADX WARN: Multi-variable type inference failed */
    public AuthorizePImpl(@Nullable AuthorizeContract.IView iView) {
        this.mView = iView;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.auth.AuthorizeContract.IPresenter
    public void getPreAuthorizeInfo(@NotNull String appKey) {
        Intrinsics.checkNotNullParameter(appKey, "appKey");
        FlowKt.launchIn(DiscoveryApiManager.INSTANCE.getPreAuth(appKey, new HttpCallback<AuthorizePreBean>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.auth.AuthorizePImpl$getPreAuthorizeInfo$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                Object obj;
                obj = ((BasePImpl) AuthorizePImpl.this).mView;
                AuthorizeContract.IView iView = (AuthorizeContract.IView) obj;
                if (iView != null) {
                    iView.getPreAuthorizeInfoError();
                }
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable AuthorizePreBean result) {
                Object obj;
                Object obj2;
                if (result != null) {
                    obj2 = ((BasePImpl) AuthorizePImpl.this).mView;
                    AuthorizeContract.IView iView = (AuthorizeContract.IView) obj2;
                    if (iView != null) {
                        iView.getPreAuthorizeInfoSuccess(result);
                        return;
                    }
                    return;
                }
                obj = ((BasePImpl) AuthorizePImpl.this).mView;
                AuthorizeContract.IView iView2 = (AuthorizeContract.IView) obj;
                if (iView2 != null) {
                    iView2.getPreAuthorizeInfoError();
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.auth.AuthorizeContract.IPresenter
    public void goAuthorize(@NotNull String appKey, @NotNull String code) {
        Intrinsics.checkNotNullParameter(appKey, "appKey");
        Intrinsics.checkNotNullParameter(code, "code");
        FlowKt.launchIn(DiscoveryApiManager.INSTANCE.getAuth(appKey, code, new HttpCallback<AuthorizeBean>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.auth.AuthorizePImpl$goAuthorize$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code2, @Nullable String message, @Nullable String data) {
                Object obj;
                obj = ((BasePImpl) AuthorizePImpl.this).mView;
                AuthorizeContract.IView iView = (AuthorizeContract.IView) obj;
                if (iView != null) {
                    iView.authorizeError();
                }
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable AuthorizeBean result) {
                Object obj;
                if (result != null) {
                    obj = ((BasePImpl) AuthorizePImpl.this).mView;
                    AuthorizeContract.IView iView = (AuthorizeContract.IView) obj;
                    if (iView != null) {
                        iView.authorizeSuccess(result);
                    }
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }
}
