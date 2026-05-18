package com.zjwh.android_wh_physicalfitness.mvi.teachplan;

import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.ViewModelKt;
import com.zjwh.android_wh_physicalfitness.common.BasePImpl;
import com.zjwh.android_wh_physicalfitness.entity.mine.teachplan.TeachPlanDetailBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.mvi.teachplan.TeachPlanDetailContract;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0002\u0010\u0005J\b\u0010\t\u001a\u00020\u0007H\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0012\u0010\u000e\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u0012\u0010\u0011\u001a\u00020\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0010H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/teachplan/TeachPlanDetailPImpl;", "Lcom/zjwh/android_wh_physicalfitness/common/BasePImpl;", "Lcom/zjwh/android_wh_physicalfitness/mvi/teachplan/TeachPlanDetailContract$IView;", "Lcom/zjwh/android_wh_physicalfitness/mvi/teachplan/TeachPlanDetailContract$IPresenter;", "view", "(Lcom/zjwh/android_wh_physicalfitness/mvi/teachplan/TeachPlanDetailContract$IView;)V", "mCid", "", "mClassIndex", "getClassIndex", "getData", "", "context", "Landroid/content/Context;", "initExtra", "bundle", "Landroid/os/Bundle;", "onSaveInstanceState", "outState", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class TeachPlanDetailPImpl extends BasePImpl<TeachPlanDetailContract.IView> implements TeachPlanDetailContract.IPresenter {
    private int mCid;
    private int mClassIndex;

    /* JADX WARN: Multi-variable type inference failed */
    public TeachPlanDetailPImpl(@NotNull TeachPlanDetailContract.IView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.mView = view;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.teachplan.TeachPlanDetailContract.IPresenter
    /* renamed from: getClassIndex, reason: from getter */
    public int getMClassIndex() {
        return this.mClassIndex;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.teachplan.TeachPlanDetailContract.IPresenter
    public void getData(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        FlowKt.launchIn(CommonApiManager.INSTANCE.getTeachPlanDetail(this.mCid, this.mClassIndex, new HttpCallback<TeachPlanDetailBean>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.teachplan.TeachPlanDetailPImpl$getData$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                Object obj;
                obj = ((BasePImpl) TeachPlanDetailPImpl.this).mView;
                TeachPlanDetailContract.IView iView = (TeachPlanDetailContract.IView) obj;
                if (iView != null) {
                    if (message == null) {
                        message = "";
                    }
                    iView.showError(message);
                }
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable TeachPlanDetailBean result) {
                Object obj;
                Object obj2;
                if (result != null) {
                    obj2 = ((BasePImpl) TeachPlanDetailPImpl.this).mView;
                    TeachPlanDetailContract.IView iView = (TeachPlanDetailContract.IView) obj2;
                    if (iView != null) {
                        iView.showData(result);
                        return;
                    }
                    return;
                }
                obj = ((BasePImpl) TeachPlanDetailPImpl.this).mView;
                TeachPlanDetailContract.IView iView2 = (TeachPlanDetailContract.IView) obj;
                if (iView2 != null) {
                    iView2.showEmpty();
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.teachplan.TeachPlanDetailContract.IPresenter
    public void initExtra(@Nullable Bundle bundle) {
        if (bundle != null) {
            try {
                this.mCid = bundle.getInt("extra_cid", -1);
                this.mClassIndex = bundle.getInt(TeachPlanDetailActivity.EXTRA_CLASS_INDEX, 0);
                if (this.mCid != -1) {
                    return;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        TeachPlanDetailContract.IView iView = (TeachPlanDetailContract.IView) this.mView;
        if (iView != null) {
            iView.showExtra();
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.teachplan.TeachPlanDetailContract.IPresenter
    public void onSaveInstanceState(@Nullable Bundle outState) {
        if (outState != null) {
            outState.putInt("extra_cid", this.mCid);
        }
        if (outState != null) {
            outState.putInt(TeachPlanDetailActivity.EXTRA_CLASS_INDEX, this.mClassIndex);
        }
    }
}
