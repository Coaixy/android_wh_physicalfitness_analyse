package com.zjwh.android_wh_physicalfitness.mvi.home;

import android.annotation.SuppressLint;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.databinding.ActivitySportInfoBinding;
import com.zjwh.android_wh_physicalfitness.entity.eventbus.MainDataEvt;
import com.zjwh.android_wh_physicalfitness.entity.homepage.RunModel;
import com.zjwh.android_wh_physicalfitness.entity.homepage.SemesterInfoModel;
import com.zjwh.android_wh_physicalfitness.entity.mine.SemesterRunRecordBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import com.zjwh.android_wh_physicalfitness.utils.ViewExtKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J$\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010\n\u001a\u00020\u0004H\u0016J\u0012\u0010\u000b\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u0002H\u0017¨\u0006\r"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/home/SportProgressActivity$refreshData$1$1", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/net/HttpCallback;", "Lcom/zjwh/android_wh_physicalfitness/entity/mine/SemesterRunRecordBean;", "onError", "", "code", "", "message", "", "data", "onFinished", "onSuccess", "result", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class SportProgressActivity$refreshData$1$1 implements HttpCallback<SemesterRunRecordBean> {
    final /* synthetic */ ActivitySportInfoBinding $this_with;
    final /* synthetic */ SportProgressActivity this$0;

    public SportProgressActivity$refreshData$1$1(ActivitySportInfoBinding activitySportInfoBinding, SportProgressActivity sportProgressActivity) {
        this.$this_with = activitySportInfoBinding;
        this.this$0 = sportProgressActivity;
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onError(int code, @Nullable String message, @Nullable String data) {
        if (message != null) {
            AppExtendKt.toast(message);
        }
        this.$this_with.swipeLayout.setRefreshing(false);
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onFinished() {
        this.$this_with.swipeLayout.setRefreshing(false);
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    @SuppressLint({"SetTextI18n"})
    public void onSuccess(@Nullable final SemesterRunRecordBean result) {
        RunModel runModel;
        SemesterInfoModel semesterInfoModel;
        SemesterInfoModel semesterInfoModel2;
        SemesterInfoModel semesterInfoModel3;
        SemesterInfoModel semesterInfoModel4;
        SemesterInfoModel semesterInfoModel5;
        SemesterInfoModel semesterInfoModel6;
        SemesterInfoModel semesterInfoModel7;
        if (result != null) {
            ActivitySportInfoBinding activitySportInfoBinding = this.$this_with;
            final SportProgressActivity sportProgressActivity = this.this$0;
            activitySportInfoBinding.swipeLayout.setRefreshing(false);
            runModel = sportProgressActivity.runModel();
            if (runModel != null) {
                semesterInfoModel = sportProgressActivity.getSemesterInfoModel();
                Intrinsics.checkNotNull(semesterInfoModel);
                sportProgressActivity.isOpenRunListener(semesterInfoModel.isOpenRun());
                semesterInfoModel2 = sportProgressActivity.getSemesterInfoModel();
                Intrinsics.checkNotNull(semesterInfoModel2);
                sportProgressActivity.showData(semesterInfoModel2, runModel.getValidTotalDis(), runModel.getValidTotalCount());
                semesterInfoModel3 = sportProgressActivity.getSemesterInfoModel();
                Intrinsics.checkNotNull(semesterInfoModel3);
                sportProgressActivity.isOpenMorningRunListener(semesterInfoModel3.isOpenMorningRun());
                semesterInfoModel4 = sportProgressActivity.getSemesterInfoModel();
                Intrinsics.checkNotNull(semesterInfoModel4);
                if (semesterInfoModel4.isOpenMorningRun()) {
                    semesterInfoModel7 = sportProgressActivity.getSemesterInfoModel();
                    Intrinsics.checkNotNull(semesterInfoModel7);
                    sportProgressActivity.showDataMorning(semesterInfoModel7, runModel.getMorningValidTotalDis(), runModel.getMorningValidTotalCount());
                }
                semesterInfoModel5 = sportProgressActivity.getSemesterInfoModel();
                Intrinsics.checkNotNull(semesterInfoModel5);
                if (semesterInfoModel5.getDaysGoal() != -1) {
                    semesterInfoModel6 = sportProgressActivity.getSemesterInfoModel();
                    Intrinsics.checkNotNull(semesterInfoModel6);
                    sportProgressActivity.showDataSpecial(semesterInfoModel6, runModel.getReachStandardDays());
                }
            } else {
                sportProgressActivity.showExtraError();
                Unit unit = Unit.INSTANCE;
            }
            activitySportInfoBinding.tvFinishDis.setText(Utils.convertDouble3(result.getSemesterRunLength()) + "公里");
            activitySportInfoBinding.tvSemesterDay.setText(MathKt.roundToInt(result.getRunCount()) + AppExtendKt.toResourceString(R.string.day));
            EventBus.getDefault().post(new MainDataEvt(true));
            if (result.isShow()) {
                LinearLayout llRunScore = activitySportInfoBinding.llRunScore;
                Intrinsics.checkNotNullExpressionValue(llRunScore, "llRunScore");
                ViewExtKt.visible(llRunScore);
            } else {
                LinearLayout llRunScore2 = activitySportInfoBinding.llRunScore;
                Intrinsics.checkNotNullExpressionValue(llRunScore2, "llRunScore");
                ViewExtKt.gone(llRunScore2);
            }
            activitySportInfoBinding.tvRunScore.setText((result.getTotalRunScore() != null ? Float.valueOf(r3.intValue() / 10) : null) + "分");
            TextView textView = activitySportInfoBinding.tvRunScore;
            textView.setClickable(result.dialogClick());
            textView.setEnabled(result.dialogClick());
            textView.setTextColor(AppExtendKt.toResourceColor(!result.dialogClick() ? R.color.text_color_major : R.color.color_primary));
            Intrinsics.checkNotNullExpressionValue(textView, "apply(...)");
            AppExtendKt.setOnClickListen$default(textView, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.SportProgressActivity$refreshData$1$1$onSuccess$1$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    if (SemesterRunRecordBean.this.dialogClick()) {
                        new BaseDialog.Builder(sportProgressActivity).setContentView(R.layout.dialog_sport_progress).setText(R.id.tv_number_1, SemesterRunRecordBean.this.runScore()).setText(R.id.tv_number_title1, SemesterRunRecordBean.this.proportion()).setText(R.id.tv_number_2, SemesterRunRecordBean.this.morningRunScore()).setText(R.id.tv_number_title2, SemesterRunRecordBean.this.morningProportion()).setOnClickListener(R.id.tv_ui_confirm, new BaseDialog.OnClickListener<TextView>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.SportProgressActivity$refreshData$1$1$onSuccess$1$4.1
                            @Override // com.zjwh.android_wh_physicalfitness.common.BaseDialog.OnClickListener
                            public native void onClick(@Nullable BaseDialog dialog, @NotNull TextView view);
                        }).show();
                    }
                }
            }, 1, null);
        }
    }
}
