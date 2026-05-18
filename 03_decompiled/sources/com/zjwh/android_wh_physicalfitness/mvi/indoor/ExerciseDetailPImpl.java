package com.zjwh.android_wh_physicalfitness.mvi.indoor;

import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.ViewModelKt;
import com.zjwh.android_wh_physicalfitness.common.BasePImpl;
import com.zjwh.android_wh_physicalfitness.entity.PrizeListBean;
import com.zjwh.android_wh_physicalfitness.entity.sport.ExerciseRecordBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseDetailContract;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u001a2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u001aB\r\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0002\u0010\u0005J\u001c\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bj\n\u0012\u0004\u0012\u00020\f\u0018\u0001`\rH\u0016J\b\u0010\u000f\u001a\u00020\tH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\u0012\u0010\u0012\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0014H\u0016J\u0010\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0019H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bj\n\u0012\u0004\u0012\u00020\f\u0018\u0001`\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/indoor/ExerciseDetailPImpl;", "Lcom/zjwh/android_wh_physicalfitness/common/BasePImpl;", "Lcom/zjwh/android_wh_physicalfitness/mvi/indoor/ExerciseDetailContract$IView;", "Lcom/zjwh/android_wh_physicalfitness/mvi/indoor/ExerciseDetailContract$IPresenter;", "view", "(Lcom/zjwh/android_wh_physicalfitness/mvi/indoor/ExerciseDetailContract$IView;)V", "mIndoorId", "", "mTotalStep", "", "prizeList", "Ljava/util/ArrayList;", "Lcom/zjwh/android_wh_physicalfitness/entity/PrizeListBean;", "Lkotlin/collections/ArrayList;", "getPrizeList", "getRrid", "handleCompleteDialog", "", "initExtra", "bundle", "Landroid/os/Bundle;", "onSaveInstanceState", "outState", "requestDetail", "weakReference", "Landroid/content/Context;", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ExerciseDetailPImpl extends BasePImpl<ExerciseDetailContract.IView> implements ExerciseDetailContract.IPresenter {

    @NotNull
    public static final String EXTRA_DRAW_BEAN_CONDITION = "extra_draw_bean_condition";

    @NotNull
    public static final String EXTRA_KEY_ID = "extra_key_id";

    @NotNull
    public static final String EXTRA_TOTAL_STEP = "extra_total_step";
    private long mIndoorId;
    private int mTotalStep;

    @Nullable
    private ArrayList<PrizeListBean> prizeList;

    /* JADX WARN: Multi-variable type inference failed */
    public ExerciseDetailPImpl(@NotNull ExerciseDetailContract.IView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.mIndoorId = -1L;
        this.mTotalStep = -1;
        this.mView = view;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseDetailContract.IPresenter
    @Nullable
    public ArrayList<PrizeListBean> getPrizeList() {
        return this.prizeList;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseDetailContract.IPresenter
    public int getRrid() {
        return (int) this.mIndoorId;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseDetailContract.IPresenter
    public void handleCompleteDialog() {
        ExerciseDetailContract.IView iView;
        int i = this.mTotalStep;
        if (i < 0 || (iView = (ExerciseDetailContract.IView) this.mView) == null) {
            return;
        }
        iView.showCompleteDialog(i);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseDetailContract.IPresenter
    public void initExtra(@Nullable Bundle bundle) {
        if (bundle != null) {
            this.mIndoorId = bundle.getLong(EXTRA_KEY_ID, -1L);
            this.mTotalStep = bundle.getInt(EXTRA_TOTAL_STEP, -1);
            this.prizeList = bundle.getParcelableArrayList(EXTRA_DRAW_BEAN_CONDITION);
            if (this.mIndoorId > 0) {
                return;
            }
        }
        ExerciseDetailContract.IView iView = (ExerciseDetailContract.IView) this.mView;
        if (iView != null) {
            iView.showExtraError();
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseDetailContract.IPresenter
    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        outState.putLong(EXTRA_KEY_ID, this.mIndoorId);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseDetailContract.IPresenter
    public void requestDetail(@NotNull Context weakReference) {
        Intrinsics.checkNotNullParameter(weakReference, "weakReference");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("indoorId", this.mIndoorId);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        CommonApiManager commonApiManager = CommonApiManager.INSTANCE;
        String jSONObject2 = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
        FlowKt.launchIn(commonApiManager.getIndoorDetail(jSONObject2, new HttpCallback<ExerciseRecordBean>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseDetailPImpl$requestDetail$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable ExerciseRecordBean result) {
                Object obj;
                if (result != null) {
                    obj = ((BasePImpl) ExerciseDetailPImpl.this).mView;
                    ExerciseDetailContract.IView iView = (ExerciseDetailContract.IView) obj;
                    if (iView != null) {
                        iView.showView(result);
                    }
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }
}
