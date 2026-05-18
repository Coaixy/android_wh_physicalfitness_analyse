package com.zjwh.android_wh_physicalfitness.adapter;

import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.openalliance.ad.constant.br;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.adapter.RankingListAdapter;
import com.zjwh.android_wh_physicalfitness.entity.rank.RankBean;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0007\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0006\u0019\u001a\u001b\u001c\u001d\u001eB\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0016J\u001c\u0010\r\u001a\u00020\u000e2\n\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\f\u001a\u00020\nH\u0016J\u001c\u0010\u0010\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\nH\u0016J\u000e\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\bJ\u0014\u0010\u0016\u001a\u00020\u000e2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u0018R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/RankingListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/zjwh/android_wh_physicalfitness/adapter/RankingListAdapter$BaseViewHolder;", "()V", "mList", "", "Lcom/zjwh/android_wh_physicalfitness/entity/rank/RankBean;", "mOnItemClickListener", "Lcom/zjwh/android_wh_physicalfitness/adapter/RankingListAdapter$OnItemClickListener;", "getItemCount", "", "getItemViewType", "position", "onBindViewHolder", "", "holder", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", br.f.F, "setOnItemClickListener", "onItemClickListener", "setRankBeanData", "list", "", "BaseViewHolder", "ClassViewHolder", "DepartViewHolder", "HeaderViewHolder", "OnItemClickListener", "PersonalViewHolder", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class RankingListAdapter extends RecyclerView.Adapter<BaseViewHolder> {

    @NotNull
    private List<RankBean> mList = new ArrayList();

    @Nullable
    private OnItemClickListener mOnItemClickListener;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0096\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0013\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\nR\u000e\u0010\u0015\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/RankingListAdapter$BaseViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/zjwh/android_wh_physicalfitness/adapter/RankingListAdapter;Landroid/view/View;)V", "mBg", "Landroid/widget/LinearLayout;", "mDepartIcon", "Landroid/widget/TextView;", "getMDepartIcon", "()Landroid/widget/TextView;", "mDisNum", "getMDisNum", "mIcon", "Landroid/widget/ImageView;", "getMIcon", "()Landroid/widget/ImageView;", "mIvNumber", "mStudentName", "mStudentSign", "getMStudentSign", "mTvNumber", "onBind", "", "bean", "Lcom/zjwh/android_wh_physicalfitness/entity/rank/RankBean;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public class BaseViewHolder extends RecyclerView.ViewHolder {

        @NotNull
        private final LinearLayout mBg;

        @NotNull
        private final TextView mDepartIcon;

        @NotNull
        private final TextView mDisNum;

        @NotNull
        private final ImageView mIcon;

        @NotNull
        private final ImageView mIvNumber;

        @NotNull
        private final TextView mStudentName;

        @NotNull
        private final TextView mStudentSign;

        @NotNull
        private final TextView mTvNumber;
        final /* synthetic */ RankingListAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BaseViewHolder(@NotNull RankingListAdapter rankingListAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = rankingListAdapter;
            View findViewById = itemView.findViewById(R.id.item_rank_layout);
            Intrinsics.checkNotNull(findViewById, "null cannot be cast to non-null type android.widget.LinearLayout");
            this.mBg = (LinearLayout) findViewById;
            View findViewById2 = itemView.findViewById(R.id.tvTitle);
            Intrinsics.checkNotNull(findViewById2, "null cannot be cast to non-null type android.widget.TextView");
            this.mStudentName = (TextView) findViewById2;
            View findViewById3 = itemView.findViewById(R.id.tvNumber);
            Intrinsics.checkNotNull(findViewById3, "null cannot be cast to non-null type android.widget.TextView");
            this.mTvNumber = (TextView) findViewById3;
            View findViewById4 = itemView.findViewById(R.id.ivNumber);
            Intrinsics.checkNotNull(findViewById4, "null cannot be cast to non-null type android.widget.ImageView");
            this.mIvNumber = (ImageView) findViewById4;
            View findViewById5 = itemView.findViewById(R.id.imageView);
            Intrinsics.checkNotNull(findViewById5, "null cannot be cast to non-null type android.widget.ImageView");
            this.mIcon = (ImageView) findViewById5;
            View findViewById6 = itemView.findViewById(R.id.tvDepartmentIcon);
            Intrinsics.checkNotNull(findViewById6, "null cannot be cast to non-null type android.widget.TextView");
            this.mDepartIcon = (TextView) findViewById6;
            View findViewById7 = itemView.findViewById(R.id.tvSubTitle);
            Intrinsics.checkNotNull(findViewById7, "null cannot be cast to non-null type android.widget.TextView");
            this.mStudentSign = (TextView) findViewById7;
            View findViewById8 = itemView.findViewById(R.id.tvTagView);
            Intrinsics.checkNotNull(findViewById8, "null cannot be cast to non-null type android.widget.TextView");
            this.mDisNum = (TextView) findViewById8;
        }

        @NotNull
        public final TextView getMDepartIcon() {
            return this.mDepartIcon;
        }

        @NotNull
        public final TextView getMDisNum() {
            return this.mDisNum;
        }

        @NotNull
        public final ImageView getMIcon() {
            return this.mIcon;
        }

        @NotNull
        public final TextView getMStudentSign() {
            return this.mStudentSign;
        }

        public void onBind(@NotNull RankBean bean) {
            Intrinsics.checkNotNullParameter(bean, "bean");
            if (bean.getSid() == -1) {
                return;
            }
            this.mStudentName.setText(TextUtils.isEmpty(bean.getName()) ? "" : bean.getName());
            this.mIcon.setVisibility(8);
            this.mDepartIcon.setVisibility(8);
            this.mTvNumber.setText(String.valueOf(bean.getOrder()));
            int order = bean.getOrder();
            if (order == 1) {
                this.mIvNumber.setImageResource(R.drawable.rank_first_icon);
                this.mBg.setBackgroundResource(R.drawable.share_rank_first_bg);
                this.mIvNumber.setVisibility(0);
                this.mTvNumber.setVisibility(8);
                return;
            }
            if (order == 2) {
                this.mIvNumber.setImageResource(R.drawable.rank_second_icon);
                this.mBg.setBackgroundResource(R.drawable.shape_rank_second_bg);
                this.mIvNumber.setVisibility(0);
                this.mTvNumber.setVisibility(8);
                return;
            }
            if (order != 3) {
                this.mBg.setBackgroundResource(R.drawable.shape_white_radius8);
                this.mIvNumber.setVisibility(8);
                this.mTvNumber.setVisibility(0);
            } else {
                this.mIvNumber.setImageResource(R.drawable.rank_third_icon);
                this.mBg.setBackgroundResource(R.drawable.shape_ank_third_bg);
                this.mIvNumber.setVisibility(0);
                this.mTvNumber.setVisibility(8);
            }
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u0016\u0010\u0006\u001a\n \u0007*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/RankingListAdapter$ClassViewHolder;", "Lcom/zjwh/android_wh_physicalfitness/adapter/RankingListAdapter$BaseViewHolder;", "Lcom/zjwh/android_wh_physicalfitness/adapter/RankingListAdapter;", "itemView", "Landroid/view/View;", "(Lcom/zjwh/android_wh_physicalfitness/adapter/RankingListAdapter;Landroid/view/View;)V", "mLayoutIcon", "kotlin.jvm.PlatformType", "onBind", "", "bean", "Lcom/zjwh/android_wh_physicalfitness/entity/rank/RankBean;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class ClassViewHolder extends BaseViewHolder {
        private final View mLayoutIcon;
        final /* synthetic */ RankingListAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ClassViewHolder(@NotNull RankingListAdapter rankingListAdapter, View itemView) {
            super(rankingListAdapter, itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = rankingListAdapter;
            this.mLayoutIcon = itemView.findViewById(R.id.layoutIcon);
        }

        @Override // com.zjwh.android_wh_physicalfitness.adapter.RankingListAdapter.BaseViewHolder
        public void onBind(@NotNull RankBean bean) {
            String name;
            Intrinsics.checkNotNullParameter(bean, "bean");
            super.onBind(bean);
            this.mLayoutIcon.setVisibility(8);
            if (TextUtils.isEmpty(bean.getName())) {
                name = "";
            } else if (bean.getName().length() >= 2) {
                name = bean.getName().substring(0, 2);
                Intrinsics.checkNotNullExpressionValue(name, "substring(...)");
            } else {
                name = bean.getName();
            }
            getMDepartIcon().setText(name);
            Utils.setTvBackgroundColor(getMDepartIcon(), name);
            TextView mStudentSign = getMStudentSign();
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string = this.itemView.getContext().getString(R.string.class_num);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String format = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(bean.getNum())}, 1));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            mStudentSign.setText(format);
            int length = String.valueOf(Utils.convertKmDouble(bean.getLength())).length();
            String format2 = String.format(Locale.getDefault(), "%.2f 公里/人", Arrays.copyOf(new Object[]{Double.valueOf(Utils.convertKmDouble(bean.getLength()))}, 1));
            Intrinsics.checkNotNullExpressionValue(format2, "format(...)");
            int i = length + 1;
            AppExtendKt.setTextSpan(getMDisNum(), format2, AppExtendKt.go(TuplesKt.to(Integer.valueOf(i), Integer.valueOf(format2.length())), new ForegroundColorSpan(AppExtendKt.toResourceColor(R.color.color_text_bright))), AppExtendKt.go(TuplesKt.to(Integer.valueOf(i), Integer.valueOf(format2.length())), new RelativeSizeSpan(0.7f)));
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/RankingListAdapter$DepartViewHolder;", "Lcom/zjwh/android_wh_physicalfitness/adapter/RankingListAdapter$BaseViewHolder;", "Lcom/zjwh/android_wh_physicalfitness/adapter/RankingListAdapter;", "itemView", "Landroid/view/View;", "(Lcom/zjwh/android_wh_physicalfitness/adapter/RankingListAdapter;Landroid/view/View;)V", "onBind", "", "bean", "Lcom/zjwh/android_wh_physicalfitness/entity/rank/RankBean;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class DepartViewHolder extends BaseViewHolder {
        final /* synthetic */ RankingListAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DepartViewHolder(@NotNull RankingListAdapter rankingListAdapter, View itemView) {
            super(rankingListAdapter, itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = rankingListAdapter;
        }

        @Override // com.zjwh.android_wh_physicalfitness.adapter.RankingListAdapter.BaseViewHolder
        public void onBind(@NotNull RankBean bean) {
            String name;
            Intrinsics.checkNotNullParameter(bean, "bean");
            super.onBind(bean);
            if (TextUtils.isEmpty(bean.getName())) {
                name = "";
            } else if (bean.getName().length() >= 2) {
                name = bean.getName().substring(0, 2);
                Intrinsics.checkNotNullExpressionValue(name, "substring(...)");
            } else {
                name = bean.getName();
            }
            getMDepartIcon().setVisibility(0);
            getMDepartIcon().setText(name);
            Utils.setTvBackgroundColor(getMDepartIcon(), name);
            TextView mStudentSign = getMStudentSign();
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string = this.itemView.getContext().getString(R.string.depart_participate_num);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String format = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(bean.getNum())}, 1));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            mStudentSign.setText(format);
            int length = String.valueOf(Utils.convertKmDouble(bean.getLength())).length();
            String format2 = String.format(Locale.getDefault(), "%.2f 公里/人", Arrays.copyOf(new Object[]{Double.valueOf(Utils.convertKmDouble(bean.getLength()))}, 1));
            Intrinsics.checkNotNullExpressionValue(format2, "format(...)");
            int i = length + 1;
            AppExtendKt.setTextSpan(getMDisNum(), format2, AppExtendKt.go(TuplesKt.to(Integer.valueOf(i), Integer.valueOf(format2.length())), new ForegroundColorSpan(AppExtendKt.toResourceColor(R.color.color_text_bright))), AppExtendKt.go(TuplesKt.to(Integer.valueOf(i), Integer.valueOf(format2.length())), new RelativeSizeSpan(0.7f)));
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/RankingListAdapter$HeaderViewHolder;", "Lcom/zjwh/android_wh_physicalfitness/adapter/RankingListAdapter$BaseViewHolder;", "Lcom/zjwh/android_wh_physicalfitness/adapter/RankingListAdapter;", "itemView", "Landroid/view/View;", "(Lcom/zjwh/android_wh_physicalfitness/adapter/RankingListAdapter;Landroid/view/View;)V", "mSelfRank", "Landroid/widget/TextView;", "onBind", "", "bean", "Lcom/zjwh/android_wh_physicalfitness/entity/rank/RankBean;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class HeaderViewHolder extends BaseViewHolder {

        @NotNull
        private final TextView mSelfRank;
        final /* synthetic */ RankingListAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HeaderViewHolder(@NotNull RankingListAdapter rankingListAdapter, View itemView) {
            super(rankingListAdapter, itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = rankingListAdapter;
            View findViewById = itemView.findViewById(R.id.tvSelfRank);
            Intrinsics.checkNotNull(findViewById, "null cannot be cast to non-null type android.widget.TextView");
            this.mSelfRank = (TextView) findViewById;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onBind$lambda$0(RankingListAdapter this$0, RankBean bean, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(bean, "$bean");
            OnItemClickListener onItemClickListener = this$0.mOnItemClickListener;
            if (onItemClickListener != null) {
                onItemClickListener.onItemClickListener(bean);
            }
        }

        @Override // com.zjwh.android_wh_physicalfitness.adapter.RankingListAdapter.BaseViewHolder
        public void onBind(@NotNull final RankBean bean) {
            String str;
            String str2;
            Intrinsics.checkNotNullParameter(bean, "bean");
            super.onBind(bean);
            getMIcon().setVisibility(0);
            TextView textView = this.mSelfRank;
            if (bean.getOrder() > 0) {
                str = "你是第" + bean.getOrder() + "名 继续努力哦~";
            } else {
                str = "未上榜单";
            }
            textView.setText(str);
            getMStudentSign().setText(TextUtils.isEmpty(bean.getSign()) ? this.itemView.getContext().getString(R.string.txt_default_signature) : bean.getSign());
            TextView mDisNum = getMDisNum();
            if (bean.getLength() > 0.0d) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                str2 = String.format(Locale.getDefault(), "%.2f公里", Arrays.copyOf(new Object[]{Double.valueOf(Utils.convertKmDouble(bean.getLength()))}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            } else {
                str2 = "";
            }
            mDisNum.setText(str2);
            Utils.setIcon(this.itemView.getContext(), bean.getLogo(), getMIcon(), bean.getGender());
            View view = this.itemView;
            final RankingListAdapter rankingListAdapter = this.this$0;
            view.setOnClickListener(new View.OnClickListener() { // from class: sm0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    RankingListAdapter.HeaderViewHolder.onBind$lambda$0(RankingListAdapter.this, bean, view2);
                }
            });
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/RankingListAdapter$OnItemClickListener;", "", "onItemClickListener", "", "bean", "Lcom/zjwh/android_wh_physicalfitness/entity/rank/RankBean;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface OnItemClickListener {
        void onItemClickListener(@NotNull RankBean bean);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/RankingListAdapter$PersonalViewHolder;", "Lcom/zjwh/android_wh_physicalfitness/adapter/RankingListAdapter$BaseViewHolder;", "Lcom/zjwh/android_wh_physicalfitness/adapter/RankingListAdapter;", "itemView", "Landroid/view/View;", "(Lcom/zjwh/android_wh_physicalfitness/adapter/RankingListAdapter;Landroid/view/View;)V", "onBind", "", "bean", "Lcom/zjwh/android_wh_physicalfitness/entity/rank/RankBean;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class PersonalViewHolder extends BaseViewHolder {
        final /* synthetic */ RankingListAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PersonalViewHolder(@NotNull RankingListAdapter rankingListAdapter, View itemView) {
            super(rankingListAdapter, itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = rankingListAdapter;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onBind$lambda$0(RankingListAdapter this$0, RankBean bean, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(bean, "$bean");
            OnItemClickListener onItemClickListener = this$0.mOnItemClickListener;
            if (onItemClickListener != null) {
                onItemClickListener.onItemClickListener(bean);
            }
        }

        @Override // com.zjwh.android_wh_physicalfitness.adapter.RankingListAdapter.BaseViewHolder
        public void onBind(@NotNull final RankBean bean) {
            Intrinsics.checkNotNullParameter(bean, "bean");
            super.onBind(bean);
            getMIcon().setVisibility(0);
            Utils.setIcon(this.itemView.getContext(), bean.getLogo(), getMIcon(), bean.getGender());
            getMStudentSign().setText(TextUtils.isEmpty(bean.getSign()) ? this.itemView.getContext().getString(R.string.txt_default_signature) : bean.getSign());
            int length = String.valueOf(Utils.convertKmDouble(bean.getLength())).length();
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String format = String.format(Locale.getDefault(), "%.2f 公里/人", Arrays.copyOf(new Object[]{Double.valueOf(Utils.convertKmDouble(bean.getLength()))}, 1));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            int i = length + 1;
            AppExtendKt.setTextSpan(getMDisNum(), format, AppExtendKt.go(TuplesKt.to(Integer.valueOf(i), Integer.valueOf(format.length())), new ForegroundColorSpan(AppExtendKt.toResourceColor(R.color.color_text_bright))), AppExtendKt.go(TuplesKt.to(Integer.valueOf(i), Integer.valueOf(format.length())), new RelativeSizeSpan(0.7f)));
            View view = this.itemView;
            final RankingListAdapter rankingListAdapter = this.this$0;
            view.setOnClickListener(new View.OnClickListener() { // from class: tm0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    RankingListAdapter.PersonalViewHolder.onBind$lambda$0(RankingListAdapter.this, bean, view2);
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return this.mList.get(position).getViewType();
    }

    public final void setOnItemClickListener(@NotNull OnItemClickListener onItemClickListener) {
        Intrinsics.checkNotNullParameter(onItemClickListener, "onItemClickListener");
        this.mOnItemClickListener = onItemClickListener;
    }

    public final void setRankBeanData(@NotNull List<RankBean> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.mList.clear();
        this.mList.addAll(list);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull BaseViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.onBind(this.mList.get(position));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public BaseViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == 2) {
            View inflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.rank_list_item, parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return new PersonalViewHolder(this, inflate);
        }
        if (viewType == 3) {
            View inflate2 = LayoutInflater.from(parent.getContext()).inflate(R.layout.rank_list_item, parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate2, "inflate(...)");
            return new DepartViewHolder(this, inflate2);
        }
        if (viewType != 4) {
            View inflate3 = LayoutInflater.from(parent.getContext()).inflate(R.layout.rank_list_item, parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate3, "inflate(...)");
            return new BaseViewHolder(this, inflate3);
        }
        View inflate4 = LayoutInflater.from(parent.getContext()).inflate(R.layout.rank_list_item, parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate4, "inflate(...)");
        return new ClassViewHolder(this, inflate4);
    }
}
