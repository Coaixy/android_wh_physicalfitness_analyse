package com.zjwh.android_wh_physicalfitness.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.entity.ai.Score;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0002H\u0014J\u001e\u0010\u0010\u001a\u00020\r2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u0014\u0010\u0012\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J$\u0010\u0014\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\bH\u0002R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/SportClockActivityAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/zjwh/android_wh_physicalfitness/entity/ai/Score;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "data", "", "(Ljava/util/List;)V", "isToday", "", "()Z", "setToday", "(Z)V", "convert", "", "holder", "item", "setNewInstance", "list", NotificationCompat.CATEGORY_PROGRESS, "", "tvProgress", "finishCount", "", "allCount", "timeModel", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class SportClockActivityAdapter extends BaseQuickAdapter<Score, BaseViewHolder> {
    private boolean isToday;

    /* JADX WARN: Multi-variable type inference failed */
    public SportClockActivityAdapter() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    private final BaseViewHolder progress(BaseViewHolder baseViewHolder, float f) {
        int intValue;
        View view = baseViewHolder.getView(R.id.progress);
        if (this.isToday) {
            intValue = ((Number) AppExtendKt.go(TuplesKt.to(Integer.valueOf(R.drawable.shape_green_radius), Integer.valueOf(R.drawable.res_shape_circular_orange)), f >= 1.0f)).intValue();
        } else {
            intValue = ((Number) AppExtendKt.go(TuplesKt.to(Integer.valueOf(R.drawable.shape_green_radius), Integer.valueOf(R.drawable.res_shape_circular_gray2)), f >= 1.0f)).intValue();
        }
        view.setBackgroundResource(intValue);
        AppExtendKt.progress(baseViewHolder.getView(R.id.progressParent), view, f);
        return baseViewHolder;
    }

    private final BaseViewHolder tvProgress(BaseViewHolder baseViewHolder, String str, String str2, boolean z) {
        String str3 = str + "/" + str2 + AppExtendKt.go((Pair<? extends Object, ? extends Object>) TuplesKt.to("s", ""), z);
        AppExtendKt.setTextSpan((TextView) baseViewHolder.getView(R.id.tvProgress), str3, AppExtendKt.go(TuplesKt.to(0, Integer.valueOf(str.length())), AppExtendKt.go(TuplesKt.to(AppExtendKt.toForegroundColorSpan("#ff15cd85"), AppExtendKt.toForegroundColorSpan("#FB8333")), Integer.parseInt(str) >= Integer.parseInt(str2))), AppExtendKt.go(TuplesKt.to(AppExtendKt.go(TuplesKt.to(Integer.valueOf(str3.length() - 1), Integer.valueOf(str3.length())), z), Integer.valueOf(str3.length())), AppExtendKt.toRelativeSizeSpan(0.6f)));
        return baseViewHolder;
    }

    /* renamed from: isToday, reason: from getter */
    public final boolean getIsToday() {
        return this.isToday;
    }

    public final void setNewInstance(@Nullable List<Score> list, boolean isToday) {
        this.isToday = isToday;
        setNewInstance(list);
    }

    public final void setToday(boolean z) {
        this.isToday = z;
    }

    public /* synthetic */ SportClockActivityAdapter(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull BaseViewHolder holder, @NotNull Score item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        AppExtendKt.load((ImageView) progress(tvProgress(holder.setText(R.id.name, item.getSportName()).setText(R.id.completeStatus, (CharSequence) AppExtendKt.go(TuplesKt.to("已完成", "未完成"), item.finishCount() >= item.goalCount())), String.valueOf(item.finishCount()), String.valueOf(item.goalCount()), item.isTimeModel()), item.finishCount() / item.goalCount()).getView(R.id.ivIcon), Integer.valueOf(AppExtendKt.aiIcon(item.getSportName())));
    }

    public SportClockActivityAdapter(@Nullable List<Score> list) {
        super(R.layout.item_ai_complete_progress, list);
    }
}
