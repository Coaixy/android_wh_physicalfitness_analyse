package com.zjwh.android_wh_physicalfitness.adapter;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.bumptech.glide.Glide;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.adapter.ExerciseRecordAdapter;
import com.zjwh.android_wh_physicalfitness.databinding.ExerciseRecordCompleteListItemBinding;
import com.zjwh.android_wh_physicalfitness.entity.sport.ExerciseRecordBean;
import com.zjwh.android_wh_physicalfitness.listener.OnRecordClickListener;
import com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseDetailActivityKt;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.DateUtil;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import com.zjwh.android_wh_physicalfitness.utils.ViewExtKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0014J\u000e\u0010\u000b\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/ExerciseRecordAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/zjwh/android_wh_physicalfitness/entity/sport/ExerciseRecordBean;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "mOnRecordClickListener", "Lcom/zjwh/android_wh_physicalfitness/listener/OnRecordClickListener;", "(Lcom/zjwh/android_wh_physicalfitness/listener/OnRecordClickListener;)V", "convert", "", "holder", "bean", "updatePunchData", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ExerciseRecordAdapter extends BaseQuickAdapter<ExerciseRecordBean, BaseViewHolder> {

    @Nullable
    private final OnRecordClickListener mOnRecordClickListener;

    /* JADX WARN: Multi-variable type inference failed */
    public ExerciseRecordAdapter(@Nullable OnRecordClickListener onRecordClickListener) {
        super(R.layout.exercise_record_complete_list_item, null, 2, 0 == true ? 1 : 0);
        this.mOnRecordClickListener = onRecordClickListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void convert$lambda$2(boolean z, ExerciseRecordAdapter this$0, ExerciseRecordBean bean, View view) {
        OnRecordClickListener onRecordClickListener;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(bean, "$bean");
        if (z || (onRecordClickListener = this$0.mOnRecordClickListener) == null) {
            return;
        }
        onRecordClickListener.onPunch(bean);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void convert$lambda$3(ExerciseRecordAdapter this$0, ExerciseRecordBean bean, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(bean, "$bean");
        OnRecordClickListener onRecordClickListener = this$0.mOnRecordClickListener;
        if (onRecordClickListener != null) {
            onRecordClickListener.onUpload(bean);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void convert$lambda$4(ExerciseRecordBean bean, View view) {
        Intrinsics.checkNotNullParameter(bean, "$bean");
        if (bean.getState() == 99) {
            return;
        }
        Activity scanForActivity = Utils.scanForActivity(view.getContext());
        Intrinsics.checkNotNullExpressionValue(scanForActivity, "scanForActivity(...)");
        ExerciseDetailActivityKt.startExerciseDetailActivity(scanForActivity, bean.getIndoorId());
    }

    public final void updatePunchData(@NotNull ExerciseRecordBean bean) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        int size = getData().size() - 1;
        for (int i = 0; i < size; i++) {
            ExerciseRecordBean exerciseRecordBean = getData().get(i);
            if ((exerciseRecordBean.getStartTime() == bean.getStartTime() && bean.getStartTime() > 0) || exerciseRecordBean.getIndoorId() == bean.getIndoorId()) {
                exerciseRecordBean.setIndoorId(bean.getIndoorId());
                exerciseRecordBean.setState(bean.getState());
                exerciseRecordBean.setImageUrl(bean.getImageUrl());
                exerciseRecordBean.setLocation(bean.getLocation());
                exerciseRecordBean.setPunchedTime(bean.getPunchedTime());
                exerciseRecordBean.setComplete(bean.getComplete());
                notifyItemChanged(i);
                return;
            }
        }
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull BaseViewHolder holder, @NotNull final ExerciseRecordBean bean) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(bean, "bean");
        ExerciseRecordCompleteListItemBinding bind = ExerciseRecordCompleteListItemBinding.bind(holder.itemView);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        final boolean isStartTimeOverThreeDays = AppExtendKt.isStartTimeOverThreeDays(bean.getStartTime(), 3);
        bind.tvStep.setText(String.valueOf(bean.getTotalStep()));
        TextView textView = bind.tvTime;
        DateUtil dateUtil = DateUtil.INSTANCE;
        textView.setText(dateUtil.formatDate4HourMinSen(bean.getTotalTime()));
        bind.tvStartTime.setText("锻炼开始时间：" + dateUtil.dateFormat(DateUtil.FORMAT_TYPE_YMDHM, bean.getStartTime()));
        bind.tvStep.setTextColor(ContextCompat.getColor(bind.getRoot().getContext(), R.color.color_text_bright));
        bind.tvTime.setTextColor(ContextCompat.getColor(bind.getRoot().getContext(), R.color.color_text_bright));
        bind.layoutUploadImg.setClickable(isStartTimeOverThreeDays ^ true);
        bind.addPhotoTv.setImageResource(isStartTimeOverThreeDays ? R.drawable.ic_no_pic : R.drawable.ic_add_pic);
        String str = "数据上传失败";
        if (bean.getComplete()) {
            int state = bean.getState();
            if (state == 0) {
                bind.tvLocation.setVisibility(0);
                bind.tvStatus.setVisibility(8);
                bind.tvReUpload.setVisibility(8);
                bind.layoutUploadImg.setVisibility(8);
                bind.cardView.setVisibility(0);
                bind.ivComplete.setVisibility(0);
                bind.tvPunchedTime.setVisibility(0);
                TextView tvPunchedTimeLabel = bind.tvPunchedTimeLabel;
                Intrinsics.checkNotNullExpressionValue(tvPunchedTimeLabel, "tvPunchedTimeLabel");
                ViewExtKt.visible(tvPunchedTimeLabel);
                bind.tvLocation.setText(String.valueOf(bean.getLocation()));
                bind.tvPunchedTime.setText(String.valueOf(dateUtil.dateFormat(DateUtil.FORMAT_TYPE_YMDHM2, bean.getPunchedTime())));
                if (TextUtils.isEmpty(bean.getImageUrl())) {
                    bind.imageView.setImageResource(R.color.color_FF666666);
                } else if (bean.getImgStatus() == 0) {
                    Glide.with(bind.getRoot().getContext()).load(bean.getImageUrl()).error(R.drawable.image_error_ic).into(bind.imageView);
                } else {
                    bind.imageView.setImageResource(R.drawable.image_error_ic);
                }
            } else if (state == 1) {
                bind.tvLocation.setVisibility(0);
                bind.tvStatus.setVisibility(0);
                bind.tvReUpload.setVisibility(8);
                bind.layoutUploadImg.setVisibility(0);
                bind.cardView.setVisibility(8);
                bind.ivComplete.setVisibility(0);
                bind.tvPunchedTime.setVisibility(8);
                TextView tvPunchedTimeLabel2 = bind.tvPunchedTimeLabel;
                Intrinsics.checkNotNullExpressionValue(tvPunchedTimeLabel2, "tvPunchedTimeLabel");
                ViewExtKt.gone(tvPunchedTimeLabel2);
                bind.tvStatus.setText(!isStartTimeOverThreeDays ? "数据达标，需在3天内补充照片" : "已失效,未在三天内补充照片");
                bind.tvStatus.setTextColor(ContextCompat.getColor(bind.getRoot().getContext(), !isStartTimeOverThreeDays ? R.color.color_primary : R.color.color_warning));
            } else if (state == 2) {
                bind.tvStatus.setVisibility(0);
                bind.tvReUpload.setVisibility(8);
                bind.layoutUploadImg.setVisibility(8);
                bind.ivComplete.setVisibility(8);
                bind.tvStatus.setText("数据达标，锻炼过程存在异常");
                bind.tvStatus.setTextColor(ContextCompat.getColor(bind.getRoot().getContext(), R.color.color_warning));
                if (TextUtils.isEmpty(bean.getLocation())) {
                    bind.tvLocation.setText("");
                    bind.tvPunchedTime.setText("");
                    bind.tvLocation.setVisibility(8);
                    bind.tvPunchedTime.setVisibility(8);
                    TextView tvPunchedTimeLabel3 = bind.tvPunchedTimeLabel;
                    Intrinsics.checkNotNullExpressionValue(tvPunchedTimeLabel3, "tvPunchedTimeLabel");
                    ViewExtKt.gone(tvPunchedTimeLabel3);
                } else {
                    bind.tvLocation.setText(String.valueOf(bean.getLocation()));
                    bind.tvPunchedTime.setText(String.valueOf(dateUtil.dateFormat(DateUtil.FORMAT_TYPE_YMDHM2, bean.getPunchedTime())));
                    bind.tvLocation.setVisibility(0);
                    bind.tvPunchedTime.setVisibility(0);
                    TextView tvPunchedTimeLabel4 = bind.tvPunchedTimeLabel;
                    Intrinsics.checkNotNullExpressionValue(tvPunchedTimeLabel4, "tvPunchedTimeLabel");
                    ViewExtKt.visible(tvPunchedTimeLabel4);
                }
                if (TextUtils.isEmpty(bean.getImageUrl())) {
                    bind.cardView.setVisibility(8);
                } else {
                    Glide.with(bind.getRoot().getContext()).load(bean.getImageUrl()).error(R.color.color_FF666666).placeholder(R.color.color_FF666666).into(bind.imageView);
                    bind.cardView.setVisibility(0);
                }
            } else if (state == 99) {
                bind.tvLocation.setVisibility(8);
                bind.tvStatus.setVisibility(0);
                bind.tvReUpload.setVisibility(0);
                bind.layoutUploadImg.setVisibility(8);
                bind.cardView.setVisibility(8);
                bind.ivComplete.setVisibility(8);
                bind.tvPunchedTime.setVisibility(8);
                TextView tvPunchedTimeLabel5 = bind.tvPunchedTimeLabel;
                Intrinsics.checkNotNullExpressionValue(tvPunchedTimeLabel5, "tvPunchedTimeLabel");
                ViewExtKt.gone(tvPunchedTimeLabel5);
                TextView textView2 = bind.tvStatus;
                if (isStartTimeOverThreeDays) {
                    bind.tvReUpload.setVisibility(8);
                    bind.tvBecameInvalid.setVisibility(0);
                    str = "已失效，3天内未补充照片";
                }
                textView2.setText(str);
                bind.tvStatus.setTextColor(ContextCompat.getColor(bind.getRoot().getContext(), R.color.color_warning));
            }
        } else {
            int state2 = bean.getState();
            if (state2 == 0 || state2 == 1) {
                bind.tvLocation.setVisibility(8);
                bind.tvStatus.setVisibility(8);
                bind.tvReUpload.setVisibility(8);
                bind.layoutUploadImg.setVisibility(8);
                bind.cardView.setVisibility(8);
                bind.ivComplete.setVisibility(0);
                bind.tvPunchedTime.setVisibility(8);
                TextView tvPunchedTimeLabel6 = bind.tvPunchedTimeLabel;
                Intrinsics.checkNotNullExpressionValue(tvPunchedTimeLabel6, "tvPunchedTimeLabel");
                ViewExtKt.gone(tvPunchedTimeLabel6);
                bind.ivComplete.setText("不达标");
                bind.ivComplete.setTextColor(ContextCompat.getColor(bind.getRoot().getContext(), R.color.color_warning));
                bind.ivComplete.setBackgroundResource(R.drawable.run_log_bg_red);
                bind.tvStep.setTextColor(ContextCompat.getColor(bind.getRoot().getContext(), bean.getTotalStep() < bean.getMinSteps() ? R.color.color_warning : R.color.color_text_bright));
                bind.tvTime.setTextColor(ContextCompat.getColor(bind.getRoot().getContext(), bean.getTotalTime() < bean.getMinRunTime() ? R.color.color_warning : R.color.color_text_bright));
            } else if (state2 == 2) {
                bind.tvLocation.setVisibility(8);
                bind.cardView.setVisibility(8);
                bind.tvStatus.setVisibility(0);
                bind.tvReUpload.setVisibility(8);
                bind.layoutUploadImg.setVisibility(8);
                bind.ivComplete.setVisibility(8);
                bind.tvPunchedTime.setVisibility(8);
                TextView tvPunchedTimeLabel7 = bind.tvPunchedTimeLabel;
                Intrinsics.checkNotNullExpressionValue(tvPunchedTimeLabel7, "tvPunchedTimeLabel");
                ViewExtKt.gone(tvPunchedTimeLabel7);
                TextView ivComplete = bind.ivComplete;
                Intrinsics.checkNotNullExpressionValue(ivComplete, "ivComplete");
                ViewExtKt.visible(ivComplete);
                bind.ivComplete.setText("不达标");
                bind.ivComplete.setTextColor(ContextCompat.getColor(bind.getRoot().getContext(), R.color.color_warning));
                bind.ivComplete.setBackgroundResource(R.drawable.run_log_bg_red);
                bind.tvStatus.setText("未达标，锻炼过程存在异常");
                bind.tvStatus.setTextColor(ContextCompat.getColor(bind.getRoot().getContext(), R.color.color_warning));
            } else if (state2 == 99) {
                bind.tvLocation.setVisibility(0);
                bind.tvStatus.setVisibility(8);
                bind.tvReUpload.setVisibility(0);
                bind.layoutUploadImg.setVisibility(8);
                bind.cardView.setVisibility(8);
                bind.ivComplete.setVisibility(8);
                bind.tvPunchedTime.setVisibility(8);
                TextView tvPunchedTimeLabel8 = bind.tvPunchedTimeLabel;
                Intrinsics.checkNotNullExpressionValue(tvPunchedTimeLabel8, "tvPunchedTimeLabel");
                ViewExtKt.gone(tvPunchedTimeLabel8);
                TextView textView3 = bind.tvLocation;
                if (isStartTimeOverThreeDays) {
                    bind.tvReUpload.setVisibility(8);
                    bind.tvBecameInvalid.setVisibility(0);
                    str = "已失效，3天内未补充照片";
                }
                textView3.setText(str);
                bind.tvLocation.setTextColor(ContextCompat.getColor(bind.getRoot().getContext(), R.color.color_warning));
            }
        }
        bind.layoutUploadImg.setOnClickListener(new View.OnClickListener() { // from class: fl
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ExerciseRecordAdapter.convert$lambda$2(isStartTimeOverThreeDays, this, bean, view);
            }
        });
        bind.tvReUpload.setOnClickListener(new View.OnClickListener() { // from class: gl
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ExerciseRecordAdapter.convert$lambda$3(ExerciseRecordAdapter.this, bean, view);
            }
        });
        bind.getRoot().setOnClickListener(new View.OnClickListener() { // from class: hl
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ExerciseRecordAdapter.convert$lambda$4(ExerciseRecordBean.this, view);
            }
        });
    }
}
