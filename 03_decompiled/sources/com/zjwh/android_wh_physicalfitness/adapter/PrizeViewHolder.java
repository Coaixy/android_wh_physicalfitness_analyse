package com.zjwh.android_wh_physicalfitness.adapter;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.entity.PrizeListBean;
import com.zjwh.android_wh_physicalfitness.othe.JPushCmdUtils;
import com.zjwh.android_wh_physicalfitness.statistics.StatisticsManage;
import com.zjwh.android_wh_physicalfitness.statistics.UMengHelper;
import com.zjwh.android_wh_physicalfitness.utils.DateUtil;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import com.zjwh.android_wh_physicalfitness.utils.Utils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class PrizeViewHolder extends RecyclerView.ViewHolder {
    private ImageView ivIcon;
    private LinearLayout llDetail;
    private TextView tvCode;
    private TextView tvCopy;
    private TextView tvDate;
    private TextView tvDetail;
    private TextView tvExplain;
    private TextView tvName;
    private TextView tvStatus;

    public PrizeViewHolder(View itemView) {
        super(itemView);
        this.ivIcon = (ImageView) itemView.findViewById(R.id.iv_icon);
        this.tvName = (TextView) itemView.findViewById(R.id.tv_name);
        this.tvDate = (TextView) itemView.findViewById(R.id.tv_date);
        this.tvCode = (TextView) itemView.findViewById(R.id.tv_code);
        this.tvExplain = (TextView) itemView.findViewById(R.id.tvExplain);
        this.tvDetail = (TextView) itemView.findViewById(R.id.tvDetail);
        this.tvStatus = (TextView) itemView.findViewById(R.id.tvStatus);
        this.tvCopy = (TextView) itemView.findViewById(R.id.tvCopy);
        this.llDetail = (LinearLayout) itemView.findViewById(R.id.llDetail);
    }

    public void onBind(final PrizeListBean bean, final StatisticsManage manage) {
        String defineText2;
        if (bean == null) {
            return;
        }
        if (TextUtils.isEmpty(bean.getLogoUrl())) {
            this.ivIcon.setImageResource(R.color.color_text_secondary_alpha);
        } else {
            Glide.with(this.itemView.getContext()).load(bean.getLogoUrl()).into(this.ivIcon);
        }
        this.tvName.setText(bean.getPrizeName());
        this.tvDate.setVisibility(4);
        TextView textView = this.tvDate;
        DateUtil dateUtil = DateUtil.INSTANCE;
        textView.setText(String.format("有效日期：%s ~ %s", dateUtil.dateFormat(DateUtil.FORMAT_TYPE_YMD_2, bean.getPrizeValidStartTime()), dateUtil.dateFormat(DateUtil.FORMAT_TYPE_YMD_2, bean.getPrizeValidEndTime())));
        if (bean.isRedeem()) {
            defineText2 = bean.getRedeemText();
            this.tvCode.setVisibility(0);
            this.tvCode.setText(String.format("兑换码：%s", bean.getDefineText2()));
        } else {
            defineText2 = bean.getDefineText2();
            this.tvCode.setVisibility(8);
        }
        TextView textView2 = this.tvExplain;
        String str = "";
        if (TextUtils.isEmpty(defineText2)) {
            defineText2 = "";
        }
        textView2.setText(defineText2);
        boolean z = bean.isRedeem() && !TextUtils.isEmpty(bean.getDefineText2());
        this.tvCode.setVisibility(z ? 0 : 8);
        this.tvCopy.setVisibility(z ? 0 : 8);
        this.tvCopy.setOnClickListener(new View.OnClickListener() { // from class: com.zjwh.android_wh_physicalfitness.adapter.PrizeViewHolder.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (bean.isRedeem()) {
                    ToastUtil.INSTANCE.show("复制成功");
                    Utils.clipText(PrizeViewHolder.this.itemView.getContext(), null, bean.getDefineText2());
                }
            }
        });
        boolean z2 = bean.getStatus() == 0 || bean.getStatus() == 4;
        if (bean.getStatus() != 1) {
            bean.getStatus();
        }
        this.tvStatus.setVisibility(z2 ? 8 : 0);
        TextView textView3 = this.tvStatus;
        if (bean.getStatus() == 1) {
            str = "已使用";
        } else if (bean.getStatus() == 2) {
            str = "过期";
        } else if (bean.getStatus() == 3) {
            str = "未开始";
        }
        textView3.setText(str);
        this.tvStatus.setBackgroundResource(R.drawable.prize_list_disable_border);
        this.llDetail.setVisibility(TextUtils.isEmpty(bean.getDefinedUrl()) ? 8 : 0);
        this.tvDetail.setOnClickListener(new View.OnClickListener() { // from class: com.zjwh.android_wh_physicalfitness.adapter.PrizeViewHolder.2
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (manage != null && bean.getPrizeName().equals(PrizeViewHolder.this.itemView.getContext().getString(R.string.default_prize_name))) {
                    manage.click(PrizeViewHolder.this.itemView.getContext(), null, UMengHelper.UMengEventId.MYREWARD, "click_" + bean.getPrizeName());
                }
                if (TextUtils.isEmpty(bean.getDefinedUrl())) {
                    return;
                }
                JPushCmdUtils.jumpAppActivity((Activity) PrizeViewHolder.this.itemView.getContext(), bean.getDefinedUrl());
            }
        });
    }
}
