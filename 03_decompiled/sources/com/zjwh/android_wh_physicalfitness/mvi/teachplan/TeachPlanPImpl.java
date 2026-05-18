package com.zjwh.android_wh_physicalfitness.mvi.teachplan;

import android.content.Context;
import androidx.lifecycle.ViewModelKt;
import com.zjwh.android_wh_physicalfitness.common.BasePImpl;
import com.zjwh.android_wh_physicalfitness.entity.mine.teachplan.TeachPlanClassBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.mvi.teachplan.TeachPlanContract;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/teachplan/TeachPlanPImpl;", "Lcom/zjwh/android_wh_physicalfitness/common/BasePImpl;", "Lcom/zjwh/android_wh_physicalfitness/mvi/teachplan/TeachPlanContract$IView;", "Lcom/zjwh/android_wh_physicalfitness/mvi/teachplan/TeachPlanContract$IPresenter;", "view", "(Lcom/zjwh/android_wh_physicalfitness/mvi/teachplan/TeachPlanContract$IView;)V", "getData", "", "context", "Landroid/content/Context;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class TeachPlanPImpl extends BasePImpl<TeachPlanContract.IView> implements TeachPlanContract.IPresenter {
    /* JADX WARN: Multi-variable type inference failed */
    public TeachPlanPImpl(@NotNull TeachPlanContract.IView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.mView = view;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.zjwh.android_wh_physicalfitness.mvi.teachplan.TeachPlanContract.IPresenter
    public void getData(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        FlowKt.launchIn(CommonApiManager.INSTANCE.getTeachPlanClassList(new HttpCallback<List<? extends TeachPlanClassBean>>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.teachplan.TeachPlanPImpl$getData$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                Object obj;
                obj = ((BasePImpl) TeachPlanPImpl.this).mView;
                TeachPlanContract.IView iView = (TeachPlanContract.IView) obj;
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
            public /* bridge */ /* synthetic */ void onSuccess(List<? extends TeachPlanClassBean> list) {
                onSuccess2((List<TeachPlanClassBean>) list);
            }

            /* renamed from: onSuccess, reason: avoid collision after fix types in other method */
            public void onSuccess2(@Nullable List<TeachPlanClassBean> result) {
                Object obj;
                Object obj2;
                List<TeachPlanClassBean> list = result;
                if (list == null || list.isEmpty()) {
                    obj = ((BasePImpl) TeachPlanPImpl.this).mView;
                    TeachPlanContract.IView iView = (TeachPlanContract.IView) obj;
                    if (iView != null) {
                        iView.showEmpty();
                        return;
                    }
                    return;
                }
                obj2 = ((BasePImpl) TeachPlanPImpl.this).mView;
                TeachPlanContract.IView iView2 = (TeachPlanContract.IView) obj2;
                if (iView2 != null) {
                    iView2.showData(result);
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }
}
