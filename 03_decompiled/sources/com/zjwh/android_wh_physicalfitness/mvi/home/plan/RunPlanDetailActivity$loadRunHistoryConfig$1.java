package com.zjwh.android_wh_physicalfitness.mvi.home.plan;

import android.widget.LinearLayout;
import com.zjwh.android_wh_physicalfitness.entity.config.CampusConfigModel;
import com.zjwh.android_wh_physicalfitness.entity.config.RandomValidTime;
import com.zjwh.android_wh_physicalfitness.entity.config.RunHistoryConfig;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0001J$\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\u0018\u0010\u000b\u001a\u00020\u00052\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¨\u0006\r"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/home/plan/RunPlanDetailActivity$loadRunHistoryConfig$1", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/net/HttpCallback;", "", "Lcom/zjwh/android_wh_physicalfitness/entity/config/RunHistoryConfig;", "onError", "", "code", "", "message", "", "data", "onSuccess", "result", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRunPlanDetailActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RunPlanDetailActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/home/plan/RunPlanDetailActivity$loadRunHistoryConfig$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,1292:1\n288#2,2:1293\n256#3,2:1295\n256#3,2:1297\n256#3,2:1299\n*S KotlinDebug\n*F\n+ 1 RunPlanDetailActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/home/plan/RunPlanDetailActivity$loadRunHistoryConfig$1\n*L\n697#1:1293,2\n702#1:1295,2\n708#1:1297,2\n712#1:1299,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunPlanDetailActivity$loadRunHistoryConfig$1 implements HttpCallback<List<? extends RunHistoryConfig>> {
    final /* synthetic */ RunPlanDetailActivity this$0;

    public RunPlanDetailActivity$loadRunHistoryConfig$1(RunPlanDetailActivity runPlanDetailActivity) {
        this.this$0 = runPlanDetailActivity;
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onError(int code, @Nullable String message, @Nullable String data) {
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onFinished() {
        HttpCallback.DefaultImpls.onFinished(this);
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public /* bridge */ /* synthetic */ void onSuccess(List<? extends RunHistoryConfig> list) {
        onSuccess2((List<RunHistoryConfig>) list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: onSuccess, reason: avoid collision after fix types in other method */
    public void onSuccess2(@Nullable List<RunHistoryConfig> result) {
        RunHistoryConfig runHistoryConfig;
        RunHistoryConfig runHistoryConfig2;
        CampusConfigModel campusConfigModel;
        List<RandomValidTime> randomValidTimes;
        String str;
        RunPlanDetailActivity runPlanDetailActivity = this.this$0;
        RunHistoryConfig runHistoryConfig3 = null;
        if (result != null) {
            Iterator<T> it = result.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((RunHistoryConfig) next).getEnabled() == 1) {
                    runHistoryConfig3 = next;
                    break;
                }
            }
            runHistoryConfig3 = runHistoryConfig3;
        }
        runPlanDetailActivity.runHistoryConfig = runHistoryConfig3;
        runHistoryConfig = this.this$0.runHistoryConfig;
        if (runHistoryConfig != null) {
            runHistoryConfig2 = this.this$0.runHistoryConfig;
            String str2 = "全天";
            if (runHistoryConfig2 != null && (campusConfigModel = runHistoryConfig2.getCampusConfigModel()) != null && (randomValidTimes = campusConfigModel.getRandomValidTimes()) != null) {
                RunPlanDetailActivity runPlanDetailActivity2 = this.this$0;
                if (true ^ randomValidTimes.isEmpty()) {
                    LinearLayout tvRunningTimeLayout = RunPlanDetailActivity.access$getBinding(runPlanDetailActivity2).tvRunningTimeLayout;
                    Intrinsics.checkNotNullExpressionValue(tvRunningTimeLayout, "tvRunningTimeLayout");
                    tvRunningTimeLayout.setVisibility(0);
                    str = CollectionsKt.joinToString$default(randomValidTimes, "、", null, null, 0, null, new Function1<RandomValidTime, CharSequence>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.plan.RunPlanDetailActivity$loadRunHistoryConfig$1$onSuccess$runningTime$1$1
                        @Override // kotlin.jvm.functions.Function1
                        @NotNull
                        public final native CharSequence invoke(@NotNull RandomValidTime randomValidTime);
                    }, 30, null);
                } else {
                    LinearLayout tvRunningTimeLayout2 = RunPlanDetailActivity.access$getBinding(runPlanDetailActivity2).tvRunningTimeLayout;
                    Intrinsics.checkNotNullExpressionValue(tvRunningTimeLayout2, "tvRunningTimeLayout");
                    tvRunningTimeLayout2.setVisibility(8);
                    str = "全天";
                }
                if (str != null) {
                    str2 = str;
                    RunPlanDetailActivity.access$getBinding(this.this$0).tvRunningTime.setText(str2);
                }
            }
            LinearLayout tvRunningTimeLayout3 = RunPlanDetailActivity.access$getBinding(this.this$0).tvRunningTimeLayout;
            Intrinsics.checkNotNullExpressionValue(tvRunningTimeLayout3, "tvRunningTimeLayout");
            tvRunningTimeLayout3.setVisibility(8);
            RunPlanDetailActivity.access$getBinding(this.this$0).tvRunningTime.setText(str2);
        }
    }
}
