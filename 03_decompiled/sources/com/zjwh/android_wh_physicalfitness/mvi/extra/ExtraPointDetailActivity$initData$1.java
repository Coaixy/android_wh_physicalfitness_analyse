package com.zjwh.android_wh_physicalfitness.mvi.extra;

import android.content.Intent;
import com.cdo.oaps.ad.Launcher;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExtraPointDetailActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExtraPointDetailActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/extra/ExtraPointDetailActivity$initData$1\n+ 2 AppExtend.kt\ncom/zjwh/android_wh_physicalfitness/utils/AppExtendKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,207:1\n325#2,4:208\n329#2,11:213\n340#2,2:225\n13309#3:212\n13310#3:224\n*S KotlinDebug\n*F\n+ 1 ExtraPointDetailActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/extra/ExtraPointDetailActivity$initData$1\n*L\n53#1:208,4\n53#1:213,11\n53#1:225,2\n53#1:212\n53#1:224\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ExtraPointDetailActivity$initData$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ ExtraPointDetailActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExtraPointDetailActivity$initData$1(ExtraPointDetailActivity extraPointDetailActivity) {
        super(0);
        this.this$0 = extraPointDetailActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ExtraPointDetailActivity extraPointDetailActivity = this.this$0;
        extraPointDetailActivity.startActivity(new Intent(extraPointDetailActivity, (Class<?>) ExtraPointActivity.class));
        this.this$0.finish();
    }
}
