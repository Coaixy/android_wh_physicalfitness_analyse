package com.zjwh.android_wh_physicalfitness.adapter;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.huawei.openalliance.ad.constant.br;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.adapter.RunHistoryAdapter;
import com.zjwh.android_wh_physicalfitness.databinding.RunHistoryListItemBinding;
import com.zjwh.android_wh_physicalfitness.entity.rundata.RunDataEntity;
import com.zjwh.android_wh_physicalfitness.entity.sport.RunHistoryBean;
import com.zjwh.android_wh_physicalfitness.mvi.me.PrizeListActivity;
import com.zjwh.android_wh_physicalfitness.mvi.run.RunHistoryDetailActivity;
import com.zjwh.android_wh_physicalfitness.utils.DateUtil;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import com.zjwh.android_wh_physicalfitness.utils.log.Log;
import com.zjwh.android_wh_physicalfitness.utils.rundata.RunDataUploadManger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0014B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0014J\u000e\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0006J&\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000fR\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/RunHistoryAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/zjwh/android_wh_physicalfitness/entity/sport/RunHistoryBean;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "()V", "mListener", "Lcom/zjwh/android_wh_physicalfitness/adapter/RunHistoryAdapter$OnUploadListener;", "convert", "", "holder", "item", "setUploadListener", br.f.s, "uploadSuccess", "position", "", "rrid", "complete", "", "status", "OnUploadListener", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRunHistoryAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RunHistoryAdapter.kt\ncom/zjwh/android_wh_physicalfitness/adapter/RunHistoryAdapter\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,192:1\n256#2,2:193\n*S KotlinDebug\n*F\n+ 1 RunHistoryAdapter.kt\ncom/zjwh/android_wh_physicalfitness/adapter/RunHistoryAdapter\n*L\n67#1:193,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class RunHistoryAdapter extends BaseQuickAdapter<RunHistoryBean, BaseViewHolder> {

    @Nullable
    private OnUploadListener mListener;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H&¨\u0006\t"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/RunHistoryAdapter$OnUploadListener;", "", "uploadRecord", "", "recordId", "", "flag", "", "position", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface OnUploadListener {
        void uploadRecord(int recordId, long flag, int position);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RunHistoryAdapter() {
        super(R.layout.run_history_list_item, null, 2, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void convert$lambda$3$lambda$0(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        v.getContext().startActivity(new Intent(v.getContext(), (Class<?>) PrizeListActivity.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void convert$lambda$3$lambda$1(final RunHistoryBean item, View v) {
        Intrinsics.checkNotNullParameter(item, "$item");
        Intrinsics.checkNotNullParameter(v, "v");
        if (TextUtils.isEmpty(item.getRecordUrl())) {
            RunDataUploadManger.INSTANCE.queryUUID2(item.getFlag(), new Function1<RunDataEntity, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.adapter.RunHistoryAdapter$convert$1$2$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(RunDataEntity runDataEntity) {
                    invoke2(runDataEntity);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@Nullable RunDataEntity runDataEntity) {
                    if (runDataEntity != null) {
                        Log.d("日志", "查询数据" + runDataEntity.getUpload_success());
                        if (runDataEntity.getUpload_success()) {
                            return;
                        }
                        int recordId = RunHistoryBean.this.getRecordId();
                        StringBuilder sb = new StringBuilder();
                        sb.append(recordId);
                        runDataEntity.setRrid(sb.toString());
                        String dateFormat = DateUtil.INSTANCE.dateFormat(DateUtil.FORMAT_TYPE_YMDH, RunHistoryBean.this.getStartTime());
                        RunDataUploadManger runDataUploadManger = RunDataUploadManger.INSTANCE;
                        long flag = RunHistoryBean.this.getFlag();
                        int rrid = RunHistoryBean.this.getRrid();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(rrid);
                        runDataUploadManger.updateUUid(dateFormat, flag, sb2.toString());
                    }
                }
            });
            if (!Utils.isNetworkConnected(v.getContext())) {
                Utils.showNifty(Utils.scanForActivity(v.getContext()), v.getContext().getString(R.string.network_not_connected));
                return;
            }
            RunHistoryDetailActivity.Companion companion = RunHistoryDetailActivity.INSTANCE;
            Activity scanForActivity = Utils.scanForActivity(v.getContext());
            Intrinsics.checkNotNullExpressionValue(scanForActivity, "scanForActivity(...)");
            companion.start(scanForActivity, item.getRecordId(), null, false, item.getSportType(), item.getUuid(), item.getRrid(), false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void convert$lambda$3$lambda$2(RunHistoryAdapter this$0, RunHistoryBean item, BaseViewHolder holder, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(item, "$item");
        Intrinsics.checkNotNullParameter(holder, "$holder");
        OnUploadListener onUploadListener = this$0.mListener;
        if (onUploadListener != null) {
            Intrinsics.checkNotNull(onUploadListener);
            onUploadListener.uploadRecord(item.getRecordId(), item.getFlag(), holder.getAdapterPosition());
        }
    }

    public final void setUploadListener(@NotNull OnUploadListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mListener = listener;
    }

    public final void uploadSuccess(int position, int rrid, boolean complete, int status) {
        if (getData().size() > position) {
            RunHistoryBean runHistoryBean = getData().get(position);
            runHistoryBean.setIsUpload(true);
            runHistoryBean.setRrid(rrid);
            runHistoryBean.setComplete(complete);
            runHistoryBean.setStatus(status);
            notifyItemChanged(position);
        }
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull final BaseViewHolder holder, @NotNull final RunHistoryBean item) {
        String str;
        int i;
        int i2;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        RunHistoryListItemBinding bind = RunHistoryListItemBinding.bind(holder.itemView);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        TextView textView = bind.tvStartTime;
        DateUtil dateUtil = DateUtil.INSTANCE;
        textView.setText(dateUtil.dateFormat(DateUtil.FORMAT_TYPE_YMDHM, item.getStartTime()));
        bind.tvRunTime.setText(dateUtil.formatDate4HourMinSen(item.getTotalTime()));
        String str4 = "0";
        bind.tvRunDis.setText(item.getTotalDis() == 0 ? "0" : Utils.convertKmDouble2(item.getTotalDis()));
        if (item.getPrize() != null) {
            TextView textView2 = bind.tvRunDisPrize;
            if (item.getType() == 0) {
                Integer prize = item.getPrize();
                if (prize == null || prize.intValue() != 0) {
                    str4 = Utils.convertKmDouble2(item.getPrize() != null ? r2.intValue() : 0.0d);
                }
                str3 = "(奖励" + str4 + "公里)";
            } else {
                str3 = "(奖励" + item.getPrize() + "次)";
            }
            textView2.setText(str3);
        }
        bind.ivNode.setBackground(ContextCompat.getDrawable(holder.itemView.getContext(), (item.getIsUpload() && item.getStatus() == 0 && item.getComplete()) ? R.drawable.blue_dot : R.drawable.red_dot));
        View itemTopView = bind.itemTopView;
        Intrinsics.checkNotNullExpressionValue(itemTopView, "itemTopView");
        itemTopView.setVisibility(holder.getAdapterPosition() != 0 ? 0 : 8);
        bind.tvReload.setVisibility(item.getIsUpload() ? 8 : 0);
        bind.ivPrize.setVisibility(TextUtils.isEmpty(item.getPrizeName()) ? 8 : 0);
        if (item.getIsUpload()) {
            int status = item.getStatus();
            str = "不达标";
            if (status == 0) {
                str = item.getComplete() ? item.getValidDis() >= item.getTotalDis() ? "达标" : "部分达标" : "不达标";
                i = item.getComplete() ? R.color.sport_green_cyan : R.color.color_warning;
                i2 = item.getComplete() ? R.drawable.run_log_bg_green : R.drawable.run_log_bg_red;
            } else if (status == 1) {
                i = R.color.color_warning;
                i2 = R.drawable.run_log_bg_red;
            } else if (status != 2) {
                i = R.color.color_warning;
                i2 = R.drawable.run_log_bg_red;
            } else {
                i = R.color.color_warning;
                i2 = R.drawable.run_log_bg_green;
                str = "不达标，存在异常";
            }
            bind.tvStatus.setText(str);
            bind.tvStatus.setTextColor(ContextCompat.getColor(holder.itemView.getContext(), i));
            bind.tvStatus.setBackgroundResource(i2);
            int sportType = item.getSportType();
            if (sportType == 1) {
                str2 = "计分跑";
            } else if (sportType != 6) {
                str2 = "一起跑";
                if (sportType != 3 && sportType == 4) {
                    str2 = "自由跑";
                }
            } else {
                str2 = "户外跑";
            }
            bind.tvType.setText(str2);
        } else {
            bind.tvType.setText("数据上传失败");
            bind.tvStatus.setText("数据上传失败");
            bind.tvStatus.setTextColor(ContextCompat.getColor(holder.itemView.getContext(), R.color.color_warning));
            bind.tvStatus.setBackgroundResource(R.drawable.run_log_bg_red);
        }
        bind.ivPrize.setOnClickListener(new View.OnClickListener() { // from class: tp0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RunHistoryAdapter.convert$lambda$3$lambda$0(view);
            }
        });
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: up0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RunHistoryAdapter.convert$lambda$3$lambda$1(RunHistoryBean.this, view);
            }
        });
        bind.tvReload.setOnClickListener(new View.OnClickListener() { // from class: vp0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RunHistoryAdapter.convert$lambda$3$lambda$2(RunHistoryAdapter.this, item, holder, view);
            }
        });
    }
}
