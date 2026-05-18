package com.zjwh.android_wh_physicalfitness.adapter;

import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.adapter.SportClockAdapter;
import com.zjwh.android_wh_physicalfitness.entity.Clock;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0004\u0012\u00020\u00040\u00012\u00020\u0005B-\u0012\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\u0010\nJ\u001e\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00042\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0014J\u000f\u0010\u0017\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0002\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0014\u0010\u001c\u001a\u00020\u0010*\u00020\u00042\u0006\u0010\u001d\u001a\u00020\rH\u0002J\u001a\u0010\u001e\u001a\u00020\u0004*\u00020\u00042\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002J\u001a\u0010\u001f\u001a\u00020\u0004*\u00020\u00042\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\u0012X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0013¨\u0006 "}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/SportClockAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "", "Lcom/zjwh/android_wh_physicalfitness/entity/Clock;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "data", "onclickListener", "Lkotlin/Function1;", "", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "checkDay", "Lkotlin/Pair;", "", "checkDayEntity", "isInitStatus", "", "tvIds", "", "[Ljava/lang/Integer;", "convert", "holder", "item", "invokeListener", "()Lkotlin/Unit;", "onResume", "owner", "Landroidx/lifecycle/LifecycleOwner;", "isCheckToday", "index", "setStyleAndOnClick", "setTextDate", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportClockAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportClockAdapter.kt\ncom/zjwh/android_wh_physicalfitness/adapter/SportClockAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,130:1\n1#2:131\n13374#3,3:132\n13374#3,3:135\n13374#3,3:141\n1864#4,3:138\n*S KotlinDebug\n*F\n+ 1 SportClockAdapter.kt\ncom/zjwh/android_wh_physicalfitness/adapter/SportClockAdapter\n*L\n83#1:132,3\n103#1:135,3\n123#1:141,3\n112#1:138,3\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class SportClockAdapter extends BaseQuickAdapter<List<Clock>, BaseViewHolder> implements DefaultLifecycleObserver {

    @NotNull
    private Pair<Integer, Integer> checkDay;

    @Nullable
    private Clock checkDayEntity;
    private boolean isInitStatus;

    @NotNull
    private final Function1<Clock, Unit> onclickListener;

    @NotNull
    private final Integer[] tvIds;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SportClockAdapter(@NotNull List<List<Clock>> data, @NotNull Function1<? super Clock, Unit> onclickListener) {
        super(R.layout.item_ai_week, data);
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onclickListener, "onclickListener");
        this.onclickListener = onclickListener;
        this.checkDay = TuplesKt.to(-1, -1);
        this.isInitStatus = true;
        this.tvIds = new Integer[]{Integer.valueOf(R.id.tv1), Integer.valueOf(R.id.tv2), Integer.valueOf(R.id.tv3), Integer.valueOf(R.id.tv4), Integer.valueOf(R.id.tv5), Integer.valueOf(R.id.tv6), Integer.valueOf(R.id.tv7)};
    }

    private final Unit invokeListener() {
        Clock clock = this.checkDayEntity;
        if (clock == null) {
            return null;
        }
        this.onclickListener.invoke(clock);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isCheckToday(BaseViewHolder baseViewHolder, int i) {
        return this.checkDay.getFirst().intValue() == baseViewHolder.getAdapterPosition() && this.checkDay.getSecond().intValue() == i;
    }

    private final BaseViewHolder setStyleAndOnClick(final BaseViewHolder baseViewHolder, final List<Clock> list) {
        final SportClockAdapter$setStyleAndOnClick$1$ring$1 sportClockAdapter$setStyleAndOnClick$1$ring$1 = new Function1<Integer, Integer>() { // from class: com.zjwh.android_wh_physicalfitness.adapter.SportClockAdapter$setStyleAndOnClick$1$ring$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
                return invoke(num.intValue());
            }

            @NotNull
            public final Integer invoke(int i) {
                int i2 = 0;
                if (i != -1) {
                    i2 = new Integer[]{Integer.valueOf(R.drawable.shape_ring_gree), Integer.valueOf(R.drawable.shape_ring_orange)}[((Number) AppExtendKt.go(TuplesKt.to(0, 1), i == 1)).intValue()].intValue();
                }
                return Integer.valueOf(i2);
            }
        };
        final SportClockAdapter$setStyleAndOnClick$1$solid$1 sportClockAdapter$setStyleAndOnClick$1$solid$1 = new Function1<Integer, Integer>() { // from class: com.zjwh.android_wh_physicalfitness.adapter.SportClockAdapter$setStyleAndOnClick$1$solid$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
                return invoke(num.intValue());
            }

            @NotNull
            public final Integer invoke(int i) {
                int intValue;
                if (i == -1) {
                    intValue = R.drawable.shape_ring_gay;
                } else {
                    intValue = new Integer[]{Integer.valueOf(R.drawable.shape_ring_gree1), Integer.valueOf(R.drawable.shape_ring_orange1)}[((Number) AppExtendKt.go(TuplesKt.to(0, 1), i == 1)).intValue()].intValue();
                }
                return Integer.valueOf(intValue);
            }
        };
        Integer[] numArr = {Integer.valueOf(R.id.ring1), Integer.valueOf(R.id.ring2), Integer.valueOf(R.id.ring3), Integer.valueOf(R.id.ring4), Integer.valueOf(R.id.ring5), Integer.valueOf(R.id.ring6), Integer.valueOf(R.id.ring7)};
        Function1<Integer, Integer> function1 = new Function1<Integer, Integer>() { // from class: com.zjwh.android_wh_physicalfitness.adapter.SportClockAdapter$setStyleAndOnClick$1$tvBg$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
                return invoke(num.intValue());
            }

            @NotNull
            public final Integer invoke(int i) {
                boolean isCheckToday;
                isCheckToday = SportClockAdapter.this.isCheckToday(baseViewHolder, i);
                return Integer.valueOf(!isCheckToday ? sportClockAdapter$setStyleAndOnClick$1$ring$1.invoke(Integer.valueOf(list.get(i).getIsComplete())).intValue() : sportClockAdapter$setStyleAndOnClick$1$solid$1.invoke(Integer.valueOf(list.get(i).getIsComplete())).intValue());
            }
        };
        Integer[] numArr2 = this.tvIds;
        int length = numArr2.length;
        int i = 0;
        final int i2 = 0;
        while (i < length) {
            int i3 = i2 + 1;
            int intValue = numArr2[i].intValue();
            int intValue2 = ((Number) AppExtendKt.go(TuplesKt.to(0, function1.invoke(Integer.valueOf(i2))), list.get(i2).isFuture())).intValue();
            int color = AppExtendKt.toColor((String) AppExtendKt.go(TuplesKt.to("#FFFFFF", AppExtendKt.go(TuplesKt.to("#B2B2B2", "#707070"), list.get(i2).isFuture() || !list.get(i2).isCurrentDayInSection())), isCheckToday(baseViewHolder, i2)));
            TextView textView = (TextView) baseViewHolder.getView(intValue);
            textView.setEnabled(!list.get(i2).isFuture() && list.get(i2).isCurrentDayInSection());
            textView.setBackgroundResource(intValue2);
            textView.setTextColor(color);
            textView.setOnClickListener(new View.OnClickListener() { // from class: hv0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SportClockAdapter.setStyleAndOnClick$lambda$8$lambda$3$lambda$2(SportClockAdapter.this, baseViewHolder, i2, list, view);
                }
            });
            i++;
            i2 = i3;
        }
        int i4 = 0;
        int i5 = 0;
        while (i4 < 7) {
            baseViewHolder.getView(numArr[i4].intValue()).setBackgroundResource(((Number) AppExtendKt.go(TuplesKt.to(sportClockAdapter$setStyleAndOnClick$1$solid$1.invoke((SportClockAdapter$setStyleAndOnClick$1$solid$1) Integer.valueOf(list.get(i5).getIsComplete())), 0), isCheckToday(baseViewHolder, i5))).intValue());
            i4++;
            i5++;
        }
        if (this.isInitStatus) {
            this.isInitStatus = false;
            int i6 = 0;
            for (Object obj : list) {
                int i7 = i6 + 1;
                if (i6 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                if (((Clock) obj).getDistanceCurrentDay() == 0) {
                    final View view = baseViewHolder.getView(this.tvIds[i6].intValue());
                    view.post(new Runnable() { // from class: iv0
                        @Override // java.lang.Runnable
                        public final void run() {
                            SportClockAdapter.setStyleAndOnClick$lambda$8$lambda$7$lambda$6$lambda$5(view);
                        }
                    });
                }
                i6 = i7;
            }
        }
        return baseViewHolder;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setStyleAndOnClick$lambda$8$lambda$3$lambda$2(SportClockAdapter this$0, BaseViewHolder this_apply, int i, List item, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        Intrinsics.checkNotNullParameter(item, "$item");
        this$0.checkDay = TuplesKt.to(Integer.valueOf(this_apply.getAdapterPosition()), Integer.valueOf(i));
        this$0.notifyDataSetChanged();
        this$0.checkDayEntity = (Clock) item.get(i);
        this$0.invokeListener();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setStyleAndOnClick$lambda$8$lambda$7$lambda$6$lambda$5(View this_apply) {
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        this_apply.callOnClick();
    }

    private final BaseViewHolder setTextDate(BaseViewHolder baseViewHolder, List<Clock> list) {
        Integer[] numArr = this.tvIds;
        int length = numArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            baseViewHolder.setText(numArr[i].intValue(), (CharSequence) AppExtendKt.go(TuplesKt.to("今", String.valueOf(list.get(i2).getDate())), list.get(i2).isToday()));
            i++;
            i2++;
        }
        return baseViewHolder;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onResume(@NotNull LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        invokeListener();
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull BaseViewHolder holder, @NotNull List<Clock> item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        setStyleAndOnClick(setTextDate(holder, item), item);
    }
}
