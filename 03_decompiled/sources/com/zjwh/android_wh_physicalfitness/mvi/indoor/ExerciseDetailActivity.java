package com.zjwh.android_wh_physicalfitness.mvi.indoor;

import android.view.View;
import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityExerciseDetailBinding;
import com.zjwh.android_wh_physicalfitness.entity.PrizeListBean;
import com.zjwh.android_wh_physicalfitness.entity.sport.ExerciseRecordBean;
import com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseDetailContract;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0014J\b\u0010\t\u001a\u00020\bH\u0014J\u0016\u0010\n\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\bH\u0016J\u0010\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/indoor/ExerciseDetailActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/ActivityExerciseDetailBinding;", "Lcom/zjwh/android_wh_physicalfitness/mvi/indoor/ExerciseDetailContract$IView;", "()V", "mPresenter", "Lcom/zjwh/android_wh_physicalfitness/mvi/indoor/ExerciseDetailContract$IPresenter;", a.c, "", "initView", "setPrizeDialog", "prizeList", "", "Lcom/zjwh/android_wh_physicalfitness/entity/PrizeListBean;", "showCompleteDialog", "step", "", "showExtraError", "showView", "bean", "Lcom/zjwh/android_wh_physicalfitness/entity/sport/ExerciseRecordBean;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExerciseDetailActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExerciseDetailActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/indoor/ExerciseDetailActivity\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,230:1\n256#2,2:231\n256#2,2:233\n256#2,2:235\n*S KotlinDebug\n*F\n+ 1 ExerciseDetailActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/indoor/ExerciseDetailActivity\n*L\n105#1:231,2\n128#1:233,2\n164#1:235,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ExerciseDetailActivity extends BaseActivity<ActivityExerciseDetailBinding> implements ExerciseDetailContract.IView {

    @Nullable
    private ExerciseDetailContract.IPresenter mPresenter;

    /* JADX INFO: Access modifiers changed from: private */
    public final native void setPrizeDialog(List<? extends PrizeListBean> prizeList);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void showView$lambda$2$lambda$0(ExerciseRecordBean exerciseRecordBean, ExerciseDetailActivity exerciseDetailActivity, View view);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void showView$lambda$2$lambda$1(ExerciseDetailActivity exerciseDetailActivity, ExerciseRecordBean exerciseRecordBean, View view);

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public void initData() {
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initView();

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseDetailContract.IView
    public native void showCompleteDialog(int step);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseDetailContract.IView
    public native void showExtraError();

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseDetailContract.IView
    public native void showView(@NotNull ExerciseRecordBean bean);
}
