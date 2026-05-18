package com.zjwh.android_wh_physicalfitness.mvi.me;

import android.content.Context;
import androidx.lifecycle.ViewModelKt;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.common.BasePImpl;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.mvi.me.FeedbackContract;
import com.zjwh.android_wh_physicalfitness.net.DiscoveryApiManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u00020\u0003B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0002\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J \u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016¨\u0006\u000f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/me/FeedbackPImpl;", "Lcom/zjwh/android_wh_physicalfitness/common/BasePImpl;", "Lcom/zjwh/android_wh_physicalfitness/mvi/me/FeedbackContract$IView;", "Lcom/zjwh/android_wh_physicalfitness/mvi/me/FeedbackContract$IPresenter;", "view", "(Lcom/zjwh/android_wh_physicalfitness/mvi/me/FeedbackContract$IView;)V", "onDestroy", "", "submitFeed", "weakReference", "Landroid/content/Context;", "content", "", "checkedId", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class FeedbackPImpl extends BasePImpl<FeedbackContract.IView> implements FeedbackContract.IPresenter {
    /* JADX WARN: Multi-variable type inference failed */
    public FeedbackPImpl(@NotNull FeedbackContract.IView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.mView = view;
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BasePImpl, com.zjwh.android_wh_physicalfitness.common.IBasePresenter
    public void onDestroy() {
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.me.FeedbackContract.IPresenter
    public void submitFeed(@NotNull Context weakReference, @NotNull String content, int checkedId) {
        int i;
        Intrinsics.checkNotNullParameter(weakReference, "weakReference");
        Intrinsics.checkNotNullParameter(content, "content");
        if (content.length() == 0) {
            FeedbackContract.IView iView = (FeedbackContract.IView) this.mView;
            if (iView != null) {
                iView.showMessage("填写具体意见");
                return;
            }
            return;
        }
        if (checkedId == R.id.rBtnHard) {
            i = 0;
        } else if (checkedId == R.id.rBtnComplex) {
            i = 1;
        } else {
            if (checkedId != R.id.rBtnOther) {
                FeedbackContract.IView iView2 = (FeedbackContract.IView) this.mView;
                if (iView2 != null) {
                    iView2.showMessage("请选择意见类型");
                    return;
                }
                return;
            }
            i = 2;
        }
        FlowKt.launchIn(DiscoveryApiManager.INSTANCE.requestFeedback(content, i, new HttpCallback<String>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.FeedbackPImpl$submitFeed$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                Object obj;
                obj = ((BasePImpl) FeedbackPImpl.this).mView;
                FeedbackContract.IView iView3 = (FeedbackContract.IView) obj;
                if (iView3 != null) {
                    if (message == null) {
                        message = "";
                    }
                    iView3.showMessage(message);
                }
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable String result) {
                Object obj;
                obj = ((BasePImpl) FeedbackPImpl.this).mView;
                FeedbackContract.IView iView3 = (FeedbackContract.IView) obj;
                if (iView3 != null) {
                    iView3.showSuccessView();
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }
}
