package com.zjwh.android_wh_physicalfitness.mvi.me;

import android.content.Intent;
import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.statistics.EventTrackingManager;
import com.zjwh.android_wh_physicalfitness.statistics.MeTab;
import com.zjwh.android_wh_physicalfitness.statistics.TrackingModelEnum;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class PersonalInfoActivity$onOnclick$1$2 extends Lambda implements Function0<Unit> {
    final /* synthetic */ PersonalInfoActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PersonalInfoActivity$onOnclick$1$2(PersonalInfoActivity personalInfoActivity) {
        super(0);
        this.this$0 = personalInfoActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        EventTrackingManager.statistics$default(EventTrackingManager.INSTANCE, TrackingModelEnum.ME.getModelId(), MeTab.ME_USER_INFO_SIGNATURE_CLICK.getModelType(), null, 4, null);
        this.this$0.setIntent(new Intent(this.this$0, (Class<?>) EditUserInfoActivity.class));
        this.this$0.getIntent().putExtra("type", 3);
        PersonalInfoActivity personalInfoActivity = this.this$0;
        Intent intent = personalInfoActivity.getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        personalInfoActivity.startActivityForResult(intent, 3);
    }
}
