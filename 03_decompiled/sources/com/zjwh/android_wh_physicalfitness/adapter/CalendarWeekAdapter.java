package com.zjwh.android_wh_physicalfitness.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.huawei.openalliance.ad.constant.br;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.model.CalendarDayModel;
import com.zjwh.android_wh_physicalfitness.model.CalendarDayStatus;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001bB?\u0012\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u0018\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u000fH\u0016J\u0018\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000fH\u0016J\u001c\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002H\u0002J\u0014\u0010\u0019\u001a\u00020\b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/CalendarWeekAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/zjwh/android_wh_physicalfitness/adapter/CalendarWeekAdapter$CalendarWeekViewHolder;", "weekDays", "", "Lcom/zjwh/android_wh_physicalfitness/model/CalendarDayModel;", "onDayClick", "Lkotlin/Function1;", "", "onFilterClick", "Lkotlin/Function0;", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "dayAdapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/CalendarDayAdapter;", "getItemCount", "", "onBindViewHolder", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", br.f.F, "updateStatusInfo", "day", "updateWeekDays", "newWeekDays", "CalendarWeekViewHolder", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCalendarWeekAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CalendarWeekAdapter.kt\ncom/zjwh/android_wh_physicalfitness/adapter/CalendarWeekAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,108:1\n1#2:109\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class CalendarWeekAdapter extends RecyclerView.Adapter<CalendarWeekViewHolder> {

    @NotNull
    private final CalendarDayAdapter dayAdapter;

    @Nullable
    private final Function1<CalendarDayModel, Unit> onDayClick;

    @Nullable
    private final Function0<Unit> onFilterClick;

    @NotNull
    private List<CalendarDayModel> weekDays;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\bR\u0011\u0010\u000f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\bR\u0011\u0010\u0011\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\fR\u0011\u0010\u0013\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\bR\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/CalendarWeekAdapter$CalendarWeekViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", MediationConstant.KEY_EXTRA_INFO, "Landroid/widget/TextView;", "getExtraInfo", "()Landroid/widget/TextView;", "progressLayout", "Landroid/widget/LinearLayout;", "getProgressLayout", "()Landroid/widget/LinearLayout;", "statusCalories", "getStatusCalories", "statusIcon", "getStatusIcon", "statusLayout", "getStatusLayout", "statusTitle", "getStatusTitle", "weekRecycler", "Landroidx/recyclerview/widget/RecyclerView;", "getWeekRecycler", "()Landroidx/recyclerview/widget/RecyclerView;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class CalendarWeekViewHolder extends RecyclerView.ViewHolder {

        @NotNull
        private final TextView extraInfo;

        @NotNull
        private final LinearLayout progressLayout;

        @NotNull
        private final TextView statusCalories;

        @NotNull
        private final TextView statusIcon;

        @NotNull
        private final LinearLayout statusLayout;

        @NotNull
        private final TextView statusTitle;

        @NotNull
        private final RecyclerView weekRecycler;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CalendarWeekViewHolder(@NotNull View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            View findViewById = itemView.findViewById(R.id.calendar_week_recycler);
            Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
            this.weekRecycler = (RecyclerView) findViewById;
            View findViewById2 = itemView.findViewById(R.id.calendar_status_layout);
            Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
            this.statusLayout = (LinearLayout) findViewById2;
            View findViewById3 = itemView.findViewById(R.id.calendar_status_icon);
            Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
            this.statusIcon = (TextView) findViewById3;
            View findViewById4 = itemView.findViewById(R.id.calendar_status_title);
            Intrinsics.checkNotNullExpressionValue(findViewById4, "findViewById(...)");
            this.statusTitle = (TextView) findViewById4;
            View findViewById5 = itemView.findViewById(R.id.calendar_status_calories);
            Intrinsics.checkNotNullExpressionValue(findViewById5, "findViewById(...)");
            this.statusCalories = (TextView) findViewById5;
            View findViewById6 = itemView.findViewById(R.id.calendar_progress_layout);
            Intrinsics.checkNotNullExpressionValue(findViewById6, "findViewById(...)");
            this.progressLayout = (LinearLayout) findViewById6;
            View findViewById7 = itemView.findViewById(R.id.calendar_extra_info);
            Intrinsics.checkNotNullExpressionValue(findViewById7, "findViewById(...)");
            this.extraInfo = (TextView) findViewById7;
        }

        @NotNull
        public final TextView getExtraInfo() {
            return this.extraInfo;
        }

        @NotNull
        public final LinearLayout getProgressLayout() {
            return this.progressLayout;
        }

        @NotNull
        public final TextView getStatusCalories() {
            return this.statusCalories;
        }

        @NotNull
        public final TextView getStatusIcon() {
            return this.statusIcon;
        }

        @NotNull
        public final LinearLayout getStatusLayout() {
            return this.statusLayout;
        }

        @NotNull
        public final TextView getStatusTitle() {
            return this.statusTitle;
        }

        @NotNull
        public final RecyclerView getWeekRecycler() {
            return this.weekRecycler;
        }
    }

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CalendarDayStatus.values().length];
            try {
                iArr[CalendarDayStatus.COMPLETED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CalendarDayStatus.INCOMPLETE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CalendarDayStatus.PLANNED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CalendarDayStatus.NO_PLAN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public CalendarWeekAdapter() {
        this(null, null, null, 7, null);
    }

    private final void updateStatusInfo(CalendarDayModel day, CalendarWeekViewHolder holder) {
        if (holder == null) {
            return;
        }
        if (day.isToday()) {
            if (day.getGoal() <= 0.0f) {
                holder.getStatusLayout().setVisibility(0);
                holder.getStatusIcon().setText("🎉");
                holder.getStatusTitle().setText("今日没有跑步计划，适当休息下吧～");
                holder.getStatusCalories().setText(day.getCalories() + "千卡");
                holder.getProgressLayout().setVisibility(8);
                holder.getExtraInfo().setVisibility(8);
                return;
            }
            holder.getStatusLayout().setVisibility(0);
            holder.getStatusIcon().setText("🏃");
            holder.getStatusTitle().setText("校园跑目标·" + (day.getGoal() / 1000) + "公里");
            holder.getStatusCalories().setText(day.getCalories() + "千卡");
            holder.getProgressLayout().setVisibility(8);
            holder.getExtraInfo().setVisibility(8);
            return;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[day.getStatus().ordinal()];
        if (i == 1) {
            holder.getStatusLayout().setVisibility(0);
            holder.getStatusIcon().setText("🎉");
            holder.getStatusTitle().setText("今日跑步目标已完成");
            holder.getStatusCalories().setText(day.getCalories() + "千卡");
            holder.getProgressLayout().setVisibility(8);
            holder.getExtraInfo().setVisibility(8);
            return;
        }
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    return;
                }
                holder.getStatusLayout().setVisibility(8);
                return;
            }
            holder.getStatusLayout().setVisibility(0);
            holder.getStatusIcon().setText("🏃");
            holder.getStatusTitle().setText("校园跑目标·" + (day.getGoal() / 1000) + "公里");
            holder.getStatusCalories().setText(day.getCalories() + "千卡");
            holder.getProgressLayout().setVisibility(8);
            holder.getExtraInfo().setVisibility(8);
            return;
        }
        holder.getStatusLayout().setVisibility(0);
        holder.getStatusIcon().setText("🏃");
        float f = 1000;
        holder.getStatusTitle().setText("校园跑目标·" + (day.getGoal() / f) + "公里");
        holder.getStatusCalories().setText(day.getCalories() + "千卡");
        holder.getProgressLayout().setVisibility(0);
        holder.getExtraInfo().setVisibility(0);
        holder.getExtraInfo().setText("黄色区域(" + (day.getGoal() / f) + "公里)不计入成绩");
    }

    public static /* synthetic */ void updateStatusInfo$default(CalendarWeekAdapter calendarWeekAdapter, CalendarDayModel calendarDayModel, CalendarWeekViewHolder calendarWeekViewHolder, int i, Object obj) {
        if ((i & 2) != 0) {
            calendarWeekViewHolder = null;
        }
        calendarWeekAdapter.updateStatusInfo(calendarDayModel, calendarWeekViewHolder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return 1;
    }

    public final void updateWeekDays(@NotNull List<CalendarDayModel> newWeekDays) {
        Intrinsics.checkNotNullParameter(newWeekDays, "newWeekDays");
        this.weekDays = newWeekDays;
        notifyDataSetChanged();
    }

    public /* synthetic */ CalendarWeekAdapter(List list, Function1 function1, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? null : function1, (i & 4) != 0 ? null : function0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull CalendarWeekViewHolder holder, int position) {
        Object obj;
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.getWeekRecycler().setAdapter(this.dayAdapter);
        Iterator<T> it = this.weekDays.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (((CalendarDayModel) obj).isToday()) {
                    break;
                }
            }
        }
        CalendarDayModel calendarDayModel = (CalendarDayModel) obj;
        if (calendarDayModel != null) {
            updateStatusInfo(calendarDayModel, holder);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public CalendarWeekViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View inflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_calendar_week, parent, false);
        Intrinsics.checkNotNull(inflate);
        return new CalendarWeekViewHolder(inflate);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CalendarWeekAdapter(@NotNull List<CalendarDayModel> weekDays, @Nullable Function1<? super CalendarDayModel, Unit> function1, @Nullable Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(weekDays, "weekDays");
        this.weekDays = weekDays;
        this.onDayClick = function1;
        this.onFilterClick = function0;
        this.dayAdapter = new CalendarDayAdapter();
    }
}
