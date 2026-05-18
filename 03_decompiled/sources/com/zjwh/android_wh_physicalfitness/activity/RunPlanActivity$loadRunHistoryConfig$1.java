package com.zjwh.android_wh_physicalfitness.activity;

import com.zjwh.android_wh_physicalfitness.entity.config.RunHistoryConfig;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0001J$\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\u0018\u0010\u000b\u001a\u00020\u00052\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¨\u0006\r"}, d2 = {"com/zjwh/android_wh_physicalfitness/activity/RunPlanActivity$loadRunHistoryConfig$1", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/net/HttpCallback;", "", "Lcom/zjwh/android_wh_physicalfitness/entity/config/RunHistoryConfig;", "onError", "", "code", "", "message", "", "data", "onSuccess", "result", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRunPlanActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RunPlanActivity.kt\ncom/zjwh/android_wh_physicalfitness/activity/RunPlanActivity$loadRunHistoryConfig$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1038:1\n288#2,2:1039\n*S KotlinDebug\n*F\n+ 1 RunPlanActivity.kt\ncom/zjwh/android_wh_physicalfitness/activity/RunPlanActivity$loadRunHistoryConfig$1\n*L\n291#1:1039,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class RunPlanActivity$loadRunHistoryConfig$1 implements HttpCallback<List<? extends RunHistoryConfig>> {
    final /* synthetic */ RunPlanActivity this$0;

    public RunPlanActivity$loadRunHistoryConfig$1(RunPlanActivity runPlanActivity) {
        this.this$0 = runPlanActivity;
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
        boolean checkEditMode;
        RunPlanActivity runPlanActivity = this.this$0;
        RunHistoryConfig runHistoryConfig = null;
        if (result != null) {
            Iterator<T> it = result.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((RunHistoryConfig) next).getEnabled() == 1) {
                    runHistoryConfig = next;
                    break;
                }
            }
            runHistoryConfig = runHistoryConfig;
        }
        runPlanActivity.runHistoryConfig = runHistoryConfig;
        checkEditMode = this.this$0.checkEditMode();
        if (checkEditMode) {
            this.this$0.checkPlanAchievability();
        }
    }
}
