package com.zjwh.android_wh_physicalfitness.mvi.ai;

import androidx.lifecycle.LifecycleOwnerKt;
import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.entity.ai.SportDetailEntity;
import com.zjwh.android_wh_physicalfitness.entity.ai.SportDongleMovement;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Lkotlinx/coroutines/Job;", "data1", "Lcom/zjwh/android_wh_physicalfitness/entity/ai/SportDongleMovement;", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class AiSportExplainActivity$initView$request2$1 extends Lambda implements Function1<SportDongleMovement, Job> {
    final /* synthetic */ AiSportExplainActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiSportExplainActivity$initView$request2$1(AiSportExplainActivity aiSportExplainActivity) {
        super(1);
        this.this$0 = aiSportExplainActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    @NotNull
    public final Job invoke(@NotNull final SportDongleMovement data1) {
        Intrinsics.checkNotNullParameter(data1, "data1");
        CommonApiManager commonApiManager = CommonApiManager.INSTANCE;
        int i = this.this$0.id;
        final AiSportExplainActivity aiSportExplainActivity = this.this$0;
        return FlowKt.launchIn(commonApiManager.getAiSportDetail(i, new HttpCallback<SportDetailEntity>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.ai.AiSportExplainActivity$initView$request2$1.1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable SportDetailEntity result) {
                if (result != null) {
                    AiSportExplainActivity.this.setUi(data1, result);
                }
            }
        }), LifecycleOwnerKt.getLifecycleScope(this.this$0));
    }
}
