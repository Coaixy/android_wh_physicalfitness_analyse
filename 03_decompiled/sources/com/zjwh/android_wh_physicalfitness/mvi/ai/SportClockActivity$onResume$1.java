package com.zjwh.android_wh_physicalfitness.mvi.ai;

import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.adapter.SportClockActivityAdapter;
import com.zjwh.android_wh_physicalfitness.adapter.SportClockAdapter;
import com.zjwh.android_wh_physicalfitness.databinding.ActivitySportClockBinding;
import com.zjwh.android_wh_physicalfitness.entity.Clock;
import com.zjwh.android_wh_physicalfitness.entity.ai.Calendar;
import com.zjwh.android_wh_physicalfitness.entity.ai.SportRecord;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/zjwh/android_wh_physicalfitness/entity/ai/SportRecord;", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportClockActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportClockActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/ai/SportClockActivity$onResume$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,199:1\n1864#2,2:200\n1747#2,3:202\n1866#2:205\n*S KotlinDebug\n*F\n+ 1 SportClockActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/ai/SportClockActivity$onResume$1\n*L\n150#1:200,2\n151#1:202,3\n150#1:205\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class SportClockActivity$onResume$1 extends Lambda implements Function1<SportRecord, Unit> {
    final /* synthetic */ SportClockActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportClockActivity$onResume$1(SportClockActivity sportClockActivity) {
        super(1);
        this.this$0 = sportClockActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(SportRecord sportRecord) {
        invoke2(sportRecord);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull final SportRecord httpData) {
        ActivitySportClockBinding binding;
        SportClockActivityAdapter sportClockActivityAdapter;
        ActivitySportClockBinding binding2;
        ActivitySportClockBinding binding3;
        ActivitySportClockBinding binding4;
        ActivitySportClockBinding binding5;
        ActivitySportClockBinding binding6;
        ActivitySportClockBinding binding7;
        Intrinsics.checkNotNullParameter(httpData, "$this$httpData");
        binding = this.this$0.getBinding();
        RecyclerView recyclerView = binding.taskRv;
        sportClockActivityAdapter = this.this$0.rvAdapter;
        recyclerView.setAdapter(sportClockActivityAdapter);
        if (httpData.isEnd()) {
            binding5 = this.this$0.getBinding();
            binding5.tvSurplus.setText("已过期");
            binding6 = this.this$0.getBinding();
            binding6.surplus.setText("");
            binding7 = this.this$0.getBinding();
            binding7.surplus1.setText(AppExtendKt.dateFormat(httpData.getTaskStartDate()) + "-" + AppExtendKt.dateFormat(httpData.getTaskEndDate()));
        } else {
            SportClockActivity sportClockActivity = this.this$0;
            binding2 = sportClockActivity.getBinding();
            TextView tvSurplus = binding2.tvSurplus;
            Intrinsics.checkNotNullExpressionValue(tvSurplus, "tvSurplus");
            sportClockActivity.setDayStyle(tvSurplus, String.valueOf(httpData.surplusDay()));
        }
        SportClockActivity sportClockActivity2 = this.this$0;
        binding3 = sportClockActivity2.getBinding();
        TextView tvComplete = binding3.tvComplete;
        Intrinsics.checkNotNullExpressionValue(tvComplete, "tvComplete");
        sportClockActivity2.setDayStyle(tvComplete, httpData.getFinishCount() + "/" + httpData.getGoalCount());
        final List<List<Clock>> clockCalendar = AppExtendKt.getClockCalendar(httpData.getSystemDate(), httpData.getTaskStartDate(), httpData.getTaskEndDate(), new Function1<List<Clock>, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.ai.SportClockActivity$onResume$1$data$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<Clock> list) {
                invoke2(list);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull List<Clock> list) {
                Intrinsics.checkNotNullParameter(list, "list");
                SportRecord sportRecord = SportRecord.this;
                for (Clock clock : list) {
                    Calendar isStandard = sportRecord.isStandard(clock.getTimeStamp());
                    clock.setComplete(isStandard != null ? isStandard.getStatus() : -1);
                }
            }
        });
        binding4 = this.this$0.getBinding();
        ViewPager2 viewPager2 = binding4.vp2;
        final SportClockActivity sportClockActivity3 = this.this$0;
        SportClockAdapter sportClockAdapter = new SportClockAdapter(clockCalendar, new Function1<Clock, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.ai.SportClockActivity$onResume$1$1$1
            {
                super(1);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull Clock it) {
                Intrinsics.checkNotNullParameter(it, "it");
                SportClockActivity sportClockActivity4 = SportClockActivity.this;
                String dateFormat1 = AppExtendKt.dateFormat1(it.getTimeStamp());
                Intrinsics.checkNotNullExpressionValue(dateFormat1, "dateFormat1(...)");
                sportClockActivity4.requestAiList(dateFormat1, it.isToday());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Clock clock) {
                invoke2(clock);
                return Unit.INSTANCE;
            }
        });
        sportClockActivity3.getLifecycle().addObserver(sportClockAdapter);
        viewPager2.setAdapter(sportClockAdapter);
        viewPager2.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.zjwh.android_wh_physicalfitness.mvi.ai.SportClockActivity$onResume$1$1$3
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int position) {
                ActivitySportClockBinding binding8;
                List<Clock> list = clockCalendar.get(position);
                binding8 = sportClockActivity3.getBinding();
                binding8.tvMonthBetween.setText(list.get(0).monthDay() + "-" + list.get(CollectionsKt.getLastIndex(list)).monthDay());
            }
        });
        int i = 0;
        for (Object obj : clockCalendar) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            List list = (List) obj;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((Clock) it.next()).isToday()) {
                            viewPager2.setCurrentItem(i, false);
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
            i = i2;
        }
    }
}
