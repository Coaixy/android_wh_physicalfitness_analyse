package com.zjwh.android_wh_physicalfitness.mvi.survey;

import android.content.Intent;
import android.net.Uri;
import com.cdo.oaps.ad.Launcher;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.zjwh.android_wh_physicalfitness.entity.UserResearchLatestEntity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSurveyActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SurveyActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/survey/SurveyActivity$updateUI$2\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,160:1\n29#2:161\n*S KotlinDebug\n*F\n+ 1 SurveyActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/survey/SurveyActivity$updateUI$2\n*L\n141#1:161\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class SurveyActivity$updateUI$2 extends Lambda implements Function0<Unit> {
    final /* synthetic */ UserResearchLatestEntity $data;
    final /* synthetic */ SurveyActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SurveyActivity$updateUI$2(UserResearchLatestEntity userResearchLatestEntity, SurveyActivity surveyActivity) {
        super(0);
        this.$data = userResearchLatestEntity;
        this.this$0 = surveyActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        String h5Url = this.$data.getH5Url();
        if (h5Url == null || h5Url.length() == 0) {
            return;
        }
        try {
            this.this$0.startActivity(new Intent(CommonConstant.ACTION.HWID_SCHEME_URL, Uri.parse(this.$data.getH5Url())));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
