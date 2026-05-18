package com.zjwh.android_wh_physicalfitness.mvi.me;

import com.cdo.oaps.ad.Launcher;
import com.haibin.calendarview.Calendar;
import com.haibin.calendarview.CalendarView;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityGymTrainingBinding;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012&\u0010\u0002\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005 \u0006*\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "schemes", "", "", "Lcom/haibin/calendarview/Calendar;", "kotlin.jvm.PlatformType", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class GymTrainingActivity$initObserver$4 extends Lambda implements Function1<Map<String, ? extends Calendar>, Unit> {
    final /* synthetic */ GymTrainingActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GymTrainingActivity$initObserver$4(GymTrainingActivity gymTrainingActivity) {
        super(1);
        this.this$0 = gymTrainingActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Map<String, ? extends Calendar> map) {
        invoke2((Map<String, Calendar>) map);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Map<String, Calendar> map) {
        ActivityGymTrainingBinding binding;
        binding = this.this$0.getBinding();
        CalendarView calendarView = binding.calendarView;
        calendarView.clearSchemeDate();
        calendarView.addSchemeDate(map);
    }
}
