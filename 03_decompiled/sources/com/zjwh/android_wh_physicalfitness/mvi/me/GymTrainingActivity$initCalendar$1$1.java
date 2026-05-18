package com.zjwh.android_wh_physicalfitness.mvi.me;

import com.haibin.calendarview.Calendar;
import com.haibin.calendarview.CalendarView;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityGymTrainingBinding;
import com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.GymTrainingViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/me/GymTrainingActivity$initCalendar$1$1", "Lcom/haibin/calendarview/CalendarView$OnCalendarSelectListener;", "onCalendarOutOfRange", "", "calendar", "Lcom/haibin/calendarview/Calendar;", "onCalendarSelect", "isClick", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class GymTrainingActivity$initCalendar$1$1 implements CalendarView.OnCalendarSelectListener {
    final /* synthetic */ GymTrainingActivity this$0;

    public GymTrainingActivity$initCalendar$1$1(GymTrainingActivity gymTrainingActivity) {
        this.this$0 = gymTrainingActivity;
    }

    @Override // com.haibin.calendarview.CalendarView.OnCalendarSelectListener
    public void onCalendarOutOfRange(@Nullable Calendar calendar) {
    }

    @Override // com.haibin.calendarview.CalendarView.OnCalendarSelectListener
    public void onCalendarSelect(@NotNull Calendar calendar, boolean isClick) {
        ActivityGymTrainingBinding binding;
        GymTrainingViewModel viewModel;
        Intrinsics.checkNotNullParameter(calendar, "calendar");
        binding = this.this$0.getBinding();
        binding.tvYearMonth.setText(calendar.getYear() + "年" + calendar.getMonth() + "月");
        GymTrainingActivity gymTrainingActivity = this.this$0;
        String str = calendar.getYear() + "-" + calendar.getMonth() + "-" + calendar.getDay();
        viewModel = gymTrainingActivity.getViewModel();
        GymTrainingViewModel.getMonthTrainingData$default(viewModel, null, str, 1, null);
        calendar.hasScheme();
    }
}
