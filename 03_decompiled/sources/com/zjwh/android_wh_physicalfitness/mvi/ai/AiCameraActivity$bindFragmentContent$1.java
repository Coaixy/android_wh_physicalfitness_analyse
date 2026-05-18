package com.zjwh.android_wh_physicalfitness.mvi.ai;

import com.alipay.sdk.widget.d;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.life.humanaction.staisport.entity.AiSportSealed;
import com.life.humanaction.staisport.interfaces.ISportFragmentCallback;
import com.zjwh.android_wh_physicalfitness.entity.ai.AiCameraParamSealed;
import com.zjwh.android_wh_physicalfitness.mvi.ai.AiSportReportActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0003H\u0016J\b\u0010\b\u001a\u00020\u0003H\u0016J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¨\u0006\r"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/ai/AiCameraActivity$bindFragmentContent$1", "Lcom/life/humanaction/staisport/interfaces/ISportFragmentCallback;", "onAdvanceExit", "", "sportSealed", "Lcom/life/humanaction/staisport/entity/AiSportSealed;", "onComplete", d.i, "onReady", "onScoreChange", "timestamp", "", "score", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class AiCameraActivity$bindFragmentContent$1 implements ISportFragmentCallback {
    final /* synthetic */ AiCameraActivity this$0;

    public AiCameraActivity$bindFragmentContent$1(AiCameraActivity aiCameraActivity) {
        this.this$0 = aiCameraActivity;
    }

    @Override // com.life.humanaction.staisport.interfaces.ISportFragmentCallback
    public void onAdvanceExit(@NotNull AiSportSealed sportSealed) {
        Intrinsics.checkNotNullParameter(sportSealed, "sportSealed");
        this.this$0.finish();
    }

    @Override // com.life.humanaction.staisport.interfaces.ISportFragmentCallback
    public void onComplete(@NotNull AiSportSealed sportSealed) {
        AiCameraParamSealed aiCameraParamSealed;
        long j;
        Intrinsics.checkNotNullParameter(sportSealed, "sportSealed");
        if (sportSealed.getScore() > 0) {
            AiSportReportActivity.Companion companion = AiSportReportActivity.INSTANCE;
            AiCameraActivity aiCameraActivity = this.this$0;
            aiCameraParamSealed = aiCameraActivity.param;
            if (aiCameraParamSealed == null) {
                Intrinsics.throwUninitializedPropertyAccessException(RemoteMessageConst.MessageBody.PARAM);
                aiCameraParamSealed = null;
            }
            j = this.this$0.scoreDate;
            companion.launch(aiCameraActivity, sportSealed, aiCameraParamSealed, j);
        }
        this.this$0.finish();
    }

    @Override // com.life.humanaction.staisport.interfaces.ISportFragmentCallback
    public void onExit() {
        this.this$0.finish();
    }

    @Override // com.life.humanaction.staisport.interfaces.ISportFragmentCallback
    public void onReady() {
    }

    @Override // com.life.humanaction.staisport.interfaces.ISportFragmentCallback
    public void onScoreChange(long timestamp, long score) {
    }
}
