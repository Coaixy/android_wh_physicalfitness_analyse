package com.zjwh.android_wh_physicalfitness.adapter;

import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.entity.rank.RankCheatBean;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import java.util.Arrays;
import java.util.Collection;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u001e\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0014J\u001e\u0010\u000b\u001a\u00020\b2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u0006R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/RankReportAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/zjwh/android_wh_physicalfitness/entity/rank/RankCheatBean;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "()V", "indexAdd", "", "convert", "", "holder", "item", "setList", "list", "", "addIndex", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class RankReportAdapter extends BaseQuickAdapter<RankCheatBean, BaseViewHolder> {
    private boolean indexAdd;

    public RankReportAdapter() {
        super(R.layout.rank_list_item, null, 2, null);
    }

    public final void setList(@Nullable Collection<RankCheatBean> list, boolean addIndex) {
        super.setList(list);
        this.indexAdd = addIndex;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull BaseViewHolder holder, @NotNull RankCheatBean item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        TextView textView = (TextView) holder.getView(R.id.tvNumber);
        textView.setVisibility(0);
        textView.setText(String.valueOf(!this.indexAdd ? holder.getAdapterPosition() + 1 : holder.getAdapterPosition()));
        ((LinearLayout) holder.getView(R.id.item_rank_layout)).setBackgroundResource(R.drawable.shape_white_radius8);
        ImageView imageView = (ImageView) holder.getView(R.id.imageView);
        TextView textView2 = (TextView) holder.getView(R.id.tvTitle);
        TextView textView3 = (TextView) holder.getView(R.id.tvSubTitle);
        TextView textView4 = (TextView) holder.getView(R.id.tvTagView);
        String name = item.getName();
        if (name == null) {
            name = "";
        }
        textView2.setText(AppExtendKt.encryptRealName(name));
        String str = (UserManager.getInstance().getUnId() == 26702 || UserManager.getInstance().getUnId() == 26703) ? "作弊%d次" : "可疑%d次";
        int length = String.valueOf(item.getCount()).length();
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format(Locale.getDefault(), str, Arrays.copyOf(new Object[]{Integer.valueOf(item.getCount())}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        int i = length + 2;
        AppExtendKt.setTextSpan(textView4, format, AppExtendKt.go(TuplesKt.to(Integer.valueOf(i), Integer.valueOf(format.length())), new ForegroundColorSpan(AppExtendKt.toResourceColor(R.color.color_text_bright))), AppExtendKt.go(TuplesKt.to(0, 2), new ForegroundColorSpan(AppExtendKt.toResourceColor(R.color.text_color_black))), AppExtendKt.go(TuplesKt.to(Integer.valueOf(i), Integer.valueOf(format.length())), new RelativeSizeSpan(0.7f)), AppExtendKt.go(TuplesKt.to(0, 2), new RelativeSizeSpan(0.7f)));
        textView3.setText(item.getCampusId());
        Utils.setIcon(holder.itemView.getContext(), item.getIconUrl(), imageView, item.getSex());
    }
}
