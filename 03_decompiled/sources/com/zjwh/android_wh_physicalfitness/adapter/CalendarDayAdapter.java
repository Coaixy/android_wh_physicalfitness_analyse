package com.zjwh.android_wh_physicalfitness.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.adapter.CalendarDayAdapter;
import com.zjwh.android_wh_physicalfitness.model.CalendarDayModel;
import com.zjwh.android_wh_physicalfitness.model.CalendarDayStatus;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0002H\u0014J\u0006\u0010\u0011\u001a\u00020\u0007J\u000e\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0007R.\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/CalendarDayAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/zjwh/android_wh_physicalfitness/model/CalendarDayModel;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "()V", "onItemClickListener", "Lkotlin/Function2;", "", "", "getOnItemClickListener", "()Lkotlin/jvm/functions/Function2;", "setOnItemClickListener", "(Lkotlin/jvm/functions/Function2;)V", "selectedPosition", "convert", "holder", "item", "getSelectedPosition", "setSelectedPosition", "position", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class CalendarDayAdapter extends BaseQuickAdapter<CalendarDayModel, BaseViewHolder> {

    @Nullable
    private Function2<? super CalendarDayModel, ? super Integer, Unit> onItemClickListener;
    private int selectedPosition;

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
                iArr[CalendarDayStatus.PLANNED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CalendarDayStatus.INCOMPLETE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CalendarDayStatus.NO_PLAN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public CalendarDayAdapter() {
        super(R.layout.item_calendar_day, null, 2, null);
        this.selectedPosition = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void convert$lambda$0(BaseViewHolder holder, CalendarDayAdapter this$0, CalendarDayModel item, View view) {
        Intrinsics.checkNotNullParameter(holder, "$holder");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(item, "$item");
        int bindingAdapterPosition = holder.getBindingAdapterPosition();
        int i = this$0.selectedPosition;
        if (bindingAdapterPosition != i) {
            this$0.selectedPosition = bindingAdapterPosition;
            this$0.notifyItemChanged(i);
            this$0.notifyItemChanged(this$0.selectedPosition);
            Function2<? super CalendarDayModel, ? super Integer, Unit> function2 = this$0.onItemClickListener;
            if (function2 != null) {
                function2.invoke(item, Integer.valueOf(bindingAdapterPosition));
            }
        }
    }

    @Nullable
    public final Function2<CalendarDayModel, Integer, Unit> getOnItemClickListener() {
        return this.onItemClickListener;
    }

    public final int getSelectedPosition() {
        return this.selectedPosition;
    }

    public final void setOnItemClickListener(@Nullable Function2<? super CalendarDayModel, ? super Integer, Unit> function2) {
        this.onItemClickListener = function2;
    }

    public final void setSelectedPosition(int position) {
        int i = this.selectedPosition;
        this.selectedPosition = position;
        if (i != -1) {
            notifyItemChanged(i);
        }
        int i2 = this.selectedPosition;
        if (i2 != -1) {
            notifyItemChanged(i2);
        }
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull final BaseViewHolder holder, @NotNull final CalendarDayModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        View itemView = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        ImageView imageView = (ImageView) holder.getView(R.id.calendar_day_check_icon);
        TextView textView = (TextView) holder.getView(R.id.calendar_day_text);
        TextView textView2 = (TextView) holder.getView(R.id.calendar_day_today_text);
        boolean z = holder.getBindingAdapterPosition() == this.selectedPosition;
        textView.setText(String.valueOf(item.getDayOfMonth()));
        imageView.setVisibility(8);
        textView2.setVisibility(8);
        textView.setVisibility(8);
        if (item.isToday()) {
            textView2.setVisibility(0);
            itemView.setBackgroundResource(z ? R.drawable.bg_calendar_day_selected : R.drawable.bg_calendar_day_un_selected);
            textView2.setTextColor(ContextCompat.getColor(holder.itemView.getContext(), z ? R.color.color_card_1 : R.color.color_primary));
        } else {
            int i = WhenMappings.$EnumSwitchMapping$0[item.getStatus().ordinal()];
            if (i == 1) {
                imageView.setVisibility(0);
                itemView.setBackgroundResource(z ? R.drawable.bg_calendar_day_selected : R.drawable.bg_calendar_day_un_selected);
                imageView.setColorFilter(ContextCompat.getColor(holder.itemView.getContext(), z ? R.color.color_card_1 : R.color.color_primary));
            } else if (i == 2) {
                textView.setVisibility(0);
                itemView.setBackgroundResource(z ? R.drawable.bg_calendar_day_selected : R.drawable.bg_calendar_day_un_selected);
                textView.setTextColor(ContextCompat.getColor(holder.itemView.getContext(), z ? R.color.color_card_1 : R.color.color_primary));
            } else if (i == 3) {
                textView.setVisibility(0);
                itemView.setBackgroundResource(z ? R.drawable.bg_calendar_day_selected : R.drawable.bg_calendar_day_incomplete);
                textView.setTextColor(ContextCompat.getColor(holder.itemView.getContext(), z ? R.color.color_card_1 : R.color.color_module_1));
            } else if (i == 4) {
                textView.setVisibility(0);
                itemView.setBackgroundResource(z ? R.drawable.bg_calendar_day_selected : R.drawable.bg_calendar_day_default);
                textView.setTextColor(holder.itemView.getContext().getColor(z ? R.color.color_card_1 : R.color.color_text_secondary_alpha));
            }
        }
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: w3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CalendarDayAdapter.convert$lambda$0(BaseViewHolder.this, this, item, view);
            }
        });
    }
}
