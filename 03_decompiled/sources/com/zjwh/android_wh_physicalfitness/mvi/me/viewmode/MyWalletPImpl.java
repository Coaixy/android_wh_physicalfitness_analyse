package com.zjwh.android_wh_physicalfitness.mvi.me.viewmode;

import android.content.Context;
import androidx.lifecycle.ViewModelKt;
import com.zjwh.android_wh_physicalfitness.common.BasePImpl;
import com.zjwh.android_wh_physicalfitness.entity.PrizeListBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.MyWalletContract;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/me/viewmode/MyWalletPImpl;", "Lcom/zjwh/android_wh_physicalfitness/common/BasePImpl;", "Lcom/zjwh/android_wh_physicalfitness/mvi/me/viewmode/MyWalletContract$IView;", "Lcom/zjwh/android_wh_physicalfitness/mvi/me/viewmode/MyWalletContract$IPresenter;", "view", "(Lcom/zjwh/android_wh_physicalfitness/mvi/me/viewmode/MyWalletContract$IView;)V", "getPrize", "", "context", "Landroid/content/Context;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class MyWalletPImpl extends BasePImpl<MyWalletContract.IView> implements MyWalletContract.IPresenter {
    /* JADX WARN: Multi-variable type inference failed */
    public MyWalletPImpl(@NotNull MyWalletContract.IView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.mView = view;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.MyWalletContract.IPresenter
    public void getPrize(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        FlowKt.launchIn(CommonApiManager.INSTANCE.getGiftList(1, 2, new HttpCallback<List<? extends PrizeListBean>>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.MyWalletPImpl$getPrize$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable List<? extends PrizeListBean> result) {
                Object obj;
                ArrayList arrayList = new ArrayList();
                List<? extends PrizeListBean> list = result;
                if (list != null && !list.isEmpty()) {
                    arrayList.addAll(list);
                }
                obj = ((BasePImpl) MyWalletPImpl.this).mView;
                MyWalletContract.IView iView = (MyWalletContract.IView) obj;
                if (iView != null) {
                    iView.showPrize(arrayList);
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }
}
