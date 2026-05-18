package com.zjwh.android_wh_physicalfitness.adapter;

import android.graphics.Color;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.entity.DianaReportEntity;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.DateUtil;
import java.text.SimpleDateFormat;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0002H\u0014J\u0018\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u0018\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0002H\u0002R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\n\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001e"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/DianaReportAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/zjwh/android_wh_physicalfitness/entity/DianaReportEntity;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "()V", "abSize", "Landroid/text/style/AbsoluteSizeSpan;", "getAbSize", "()Landroid/text/style/AbsoluteSizeSpan;", "abSize$delegate", "Lkotlin/Lazy;", "colorSpan", "Landroid/text/style/ForegroundColorSpan;", "getColorSpan", "()Landroid/text/style/ForegroundColorSpan;", "colorSpan$delegate", "dateFormat", "Ljava/text/SimpleDateFormat;", "getDateFormat", "()Ljava/text/SimpleDateFormat;", "dateFormat$delegate", "convert", "", "holder", "item", "isEquallyDayLast", "", "customScoreDate", "", "setDayAndSportCount", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class DianaReportAdapter extends BaseQuickAdapter<DianaReportEntity, BaseViewHolder> {

    /* renamed from: abSize$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy abSize;

    /* renamed from: colorSpan$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy colorSpan;

    /* renamed from: dateFormat$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy dateFormat;

    public DianaReportAdapter() {
        super(R.layout.item_diana_report_record, null, 2, null);
        this.colorSpan = LazyKt.lazy(new Function0<ForegroundColorSpan>() { // from class: com.zjwh.android_wh_physicalfitness.adapter.DianaReportAdapter$colorSpan$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ForegroundColorSpan invoke() {
                return new ForegroundColorSpan(Color.parseColor("#FF999999"));
            }
        });
        this.abSize = LazyKt.lazy(new Function0<AbsoluteSizeSpan>() { // from class: com.zjwh.android_wh_physicalfitness.adapter.DianaReportAdapter$abSize$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbsoluteSizeSpan invoke() {
                return new AbsoluteSizeSpan(AppExtendKt.getDp(14));
            }
        });
        this.dateFormat = LazyKt.lazy(new Function0<SimpleDateFormat>() { // from class: com.zjwh.android_wh_physicalfitness.adapter.DianaReportAdapter$dateFormat$2
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final SimpleDateFormat invoke() {
                return new SimpleDateFormat(DateUtil.FORMAT_TYPE_HM, Locale.getDefault());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AbsoluteSizeSpan getAbSize() {
        return (AbsoluteSizeSpan) this.abSize.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ForegroundColorSpan getColorSpan() {
        return (ForegroundColorSpan) this.colorSpan.getValue();
    }

    private final SimpleDateFormat getDateFormat() {
        return (SimpleDateFormat) this.dateFormat.getValue();
    }

    private final boolean isEquallyDayLast(BaseViewHolder holder, String customScoreDate) {
        if (holder.getAdapterPosition() == 0) {
            return false;
        }
        return Intrinsics.areEqual(getData().get(holder.getAdapterPosition() - 1).getCustomScoreDate(), customScoreDate);
    }

    private final void setDayAndSportCount(BaseViewHolder holder, DianaReportEntity item) {
        holder.setGone(R.id.tvDay, isEquallyDayLast(holder, item.getCustomScoreDate())).setText(R.id.tvDay, Intrinsics.areEqual(DateUtil.INSTANCE.getYYMMSSStyle1().format(Long.valueOf(System.currentTimeMillis())), item.getCustomScoreDate()) ? "今天" : item.getCustomScoreDate());
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull BaseViewHolder holder, @NotNull DianaReportEntity item) {
        int i;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        Function2<Object, Integer, SpannableStringBuilder> function2 = new Function2<Object, Integer, SpannableStringBuilder>() { // from class: com.zjwh.android_wh_physicalfitness.adapter.DianaReportAdapter$convert$styleGradeTv$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ SpannableStringBuilder invoke(Object obj, Integer num) {
                return invoke(obj, num.intValue());
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x0049  */
            @org.jetbrains.annotations.NotNull
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final android.text.SpannableStringBuilder invoke(@org.jetbrains.annotations.NotNull java.lang.Object r12, int r13) {
                /*
                    r11 = this;
                    java.lang.String r0 = "score"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
                    java.lang.String r12 = java.lang.String.valueOf(r12)
                    android.text.SpannableStringBuilder r0 = new android.text.SpannableStringBuilder
                    r0.<init>(r12)
                    com.zjwh.android_wh_physicalfitness.adapter.DianaReportAdapter r1 = com.zjwh.android_wh_physicalfitness.adapter.DianaReportAdapter.this
                    android.text.style.ForegroundColorSpan r1 = com.zjwh.android_wh_physicalfitness.adapter.DianaReportAdapter.access$getColorSpan(r1)
                    r2 = 9
                    r3 = 8
                    r4 = 5
                    r5 = 4
                    r6 = 2
                    r7 = 1
                    if (r13 == r7) goto L34
                    if (r13 == r6) goto L2e
                    if (r13 == r5) goto L2e
                    if (r13 == r4) goto L2e
                    if (r13 == r3) goto L34
                    if (r13 == r2) goto L34
                    int r8 = r12.length()
                    int r8 = r8 - r7
                    goto L38
                L2e:
                    int r8 = r12.length()
                    int r8 = r8 - r6
                    goto L38
                L34:
                    int r8 = r12.length()
                L38:
                    int r9 = r12.length()
                    r10 = 33
                    r0.setSpan(r1, r8, r9, r10)
                    com.zjwh.android_wh_physicalfitness.adapter.DianaReportAdapter r1 = com.zjwh.android_wh_physicalfitness.adapter.DianaReportAdapter.this
                    android.text.style.AbsoluteSizeSpan r1 = com.zjwh.android_wh_physicalfitness.adapter.DianaReportAdapter.access$getAbSize(r1)
                    if (r13 == r7) goto L5f
                    if (r13 == r6) goto L59
                    if (r13 == r5) goto L59
                    if (r13 == r4) goto L59
                    if (r13 == r3) goto L5f
                    if (r13 == r2) goto L5f
                    int r13 = r12.length()
                    int r13 = r13 - r7
                    goto L63
                L59:
                    int r13 = r12.length()
                    int r13 = r13 - r6
                    goto L63
                L5f:
                    int r13 = r12.length()
                L63:
                    int r12 = r12.length()
                    r0.setSpan(r1, r13, r12, r10)
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.adapter.DianaReportAdapter$convert$styleGradeTv$1.invoke(java.lang.Object, int):android.text.SpannableStringBuilder");
            }
        };
        Function1<Object, SpannableStringBuilder> function1 = new Function1<Object, SpannableStringBuilder>() { // from class: com.zjwh.android_wh_physicalfitness.adapter.DianaReportAdapter$convert$styleScoreTv$1
            {
                super(1);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final SpannableStringBuilder invoke(@NotNull Object score) {
                ForegroundColorSpan colorSpan;
                AbsoluteSizeSpan abSize;
                Intrinsics.checkNotNullParameter(score, "score");
                String str = score + "分";
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                colorSpan = DianaReportAdapter.this.getColorSpan();
                spannableStringBuilder.setSpan(colorSpan, str.length() - 1, str.length(), 33);
                abSize = DianaReportAdapter.this.getAbSize();
                spannableStringBuilder.setSpan(abSize, str.length() - 1, str.length(), 33);
                return spannableStringBuilder;
            }
        };
        setDayAndSportCount(holder, item);
        holder.setText(R.id.sportName, item.typeName());
        holder.setText(R.id.tvGrade, function2.invoke(item.m852getScore(), Integer.valueOf(item.getType())));
        holder.setText(R.id.tvScore, function1.invoke(String.valueOf(item.getScore() / 100)));
        holder.setText(R.id.tvScoreState, item.levelString());
        holder.setTextColor(R.id.tvScoreState, AppExtendKt.toResourceColor((item.getLevel() == -99999 || item.getLevel() == 4) ? R.color.select_course_red : R.color.select_course_green));
        holder.setVisible(R.id.guideView, item.getSource() == 6);
        holder.setText(R.id.tvMin, getDateFormat().format(Long.valueOf(item.getCreateTime())));
        int i2 = R.id.iv_sport_type;
        switch (item.getSource()) {
            case 0:
                i = R.drawable.diana_report_record_type_0;
                break;
            case 1:
                i = R.drawable.diana_report_record_type_1;
                break;
            case 2:
                i = R.drawable.diana_report_record_type_2;
                break;
            case 3:
            case 4:
                i = R.drawable.diana_report_record_type_3;
                break;
            case 5:
                i = R.drawable.diana_report_record_type_5;
                break;
            case 6:
                i = R.drawable.diana_report_record_type_6;
                break;
            case 7:
                i = R.drawable.diana_report_record_type_7;
                break;
            default:
                i = R.drawable.ai_sport_type_physical_measurement;
                break;
        }
        holder.setImageResource(i2, i);
    }
}
