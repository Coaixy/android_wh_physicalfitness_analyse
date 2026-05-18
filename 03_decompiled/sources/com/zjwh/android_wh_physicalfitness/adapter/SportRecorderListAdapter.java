package com.zjwh.android_wh_physicalfitness.adapter;

import android.graphics.Color;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.adapter.SportRecorderListAdapter;
import com.zjwh.android_wh_physicalfitness.entity.ai.RecordInfo;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.DateUtil;
import java.text.SimpleDateFormat;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001BK\u0012!\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005\u0012!\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\u0002\u0010\fJ\u0018\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u0002H\u0014J\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0002J\u0010\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0006H\u0002J\u0018\u0010'\u001a\u00020(2\u0006\u0010\u001e\u001a\u00020\u00032\u0006\u0010)\u001a\u00020#H\u0002J\u0010\u0010*\u001a\u00020(2\u0006\u0010\b\u001a\u00020#H\u0002J\u0018\u0010+\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u0002H\u0002R\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u0018\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0012\u001a\u0004\b\u001a\u0010\u001bR)\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R)\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/SportRecorderListAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/zjwh/android_wh_physicalfitness/entity/ai/RecordInfo;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "onUploadOnclickListener", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "position", "", "onItemOnclickListener", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "abSize", "Landroid/text/style/AbsoluteSizeSpan;", "getAbSize", "()Landroid/text/style/AbsoluteSizeSpan;", "abSize$delegate", "Lkotlin/Lazy;", "colorSpan", "Landroid/text/style/ForegroundColorSpan;", "getColorSpan", "()Landroid/text/style/ForegroundColorSpan;", "colorSpan$delegate", "dateFormat", "Ljava/text/SimpleDateFormat;", "getDateFormat", "()Ljava/text/SimpleDateFormat;", "dateFormat$delegate", "convert", "holder", "item", "effectiveTime", "Landroid/text/SpannableString;", "s", "", "getContentSpannable", "Landroid/text/SpannableStringBuilder;", "frequency", "isEquallyDayLast", "", "customScoreDate", "isFreeSport", "setDayAndSportCount", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class SportRecorderListAdapter extends BaseQuickAdapter<RecordInfo, BaseViewHolder> {

    /* renamed from: abSize$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy abSize;

    /* renamed from: colorSpan$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy colorSpan;

    /* renamed from: dateFormat$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy dateFormat;

    @NotNull
    private final Function1<Integer, Unit> onItemOnclickListener;

    @NotNull
    private final Function1<Integer, Unit> onUploadOnclickListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SportRecorderListAdapter(@NotNull Function1<? super Integer, Unit> onUploadOnclickListener, @NotNull Function1<? super Integer, Unit> onItemOnclickListener) {
        super(R.layout.sport_list_item, null, 2, null);
        Intrinsics.checkNotNullParameter(onUploadOnclickListener, "onUploadOnclickListener");
        Intrinsics.checkNotNullParameter(onItemOnclickListener, "onItemOnclickListener");
        this.onUploadOnclickListener = onUploadOnclickListener;
        this.onItemOnclickListener = onItemOnclickListener;
        this.dateFormat = LazyKt.lazy(new Function0<SimpleDateFormat>() { // from class: com.zjwh.android_wh_physicalfitness.adapter.SportRecorderListAdapter$dateFormat$2
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final SimpleDateFormat invoke() {
                return new SimpleDateFormat(DateUtil.FORMAT_TYPE_HM, Locale.getDefault());
            }
        });
        this.colorSpan = LazyKt.lazy(new Function0<ForegroundColorSpan>() { // from class: com.zjwh.android_wh_physicalfitness.adapter.SportRecorderListAdapter$colorSpan$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ForegroundColorSpan invoke() {
                return new ForegroundColorSpan(AppExtendKt.toResourceColor(R.color.color_text_secondary_alpha));
            }
        });
        this.abSize = LazyKt.lazy(new Function0<AbsoluteSizeSpan>() { // from class: com.zjwh.android_wh_physicalfitness.adapter.SportRecorderListAdapter$abSize$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbsoluteSizeSpan invoke() {
                return new AbsoluteSizeSpan(AppExtendKt.getDp(14));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void convert$lambda$4$lambda$1$lambda$0(RecordInfo item, SportRecorderListAdapter this$0, BaseViewHolder this_apply, View view) {
        Intrinsics.checkNotNullParameter(item, "$item");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        if (item.getIsSending()) {
            return;
        }
        this$0.onUploadOnclickListener.invoke(Integer.valueOf(this_apply.getAdapterPosition()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void convert$lambda$4$lambda$3$lambda$2(SportRecorderListAdapter this$0, BaseViewHolder this_apply, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        this$0.onItemOnclickListener.invoke(Integer.valueOf(this_apply.getAdapterPosition()));
    }

    private final SpannableString effectiveTime(String s) {
        SpannableString spannableString = new SpannableString("有效时长" + s + "秒");
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#BF404040")), 0, 4, 33);
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#BF404040")), spannableString.length() + (-1), spannableString.length(), 33);
        spannableString.setSpan(new RelativeSizeSpan(0.7f), 0, 4, 33);
        spannableString.setSpan(new RelativeSizeSpan(0.7f), spannableString.length() + (-1), spannableString.length(), 33);
        return spannableString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AbsoluteSizeSpan getAbSize() {
        return (AbsoluteSizeSpan) this.abSize.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ForegroundColorSpan getColorSpan() {
        return (ForegroundColorSpan) this.colorSpan.getValue();
    }

    private final SpannableStringBuilder getContentSpannable(int frequency) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("锻炼 " + frequency + " 次");
        spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor("#202020")), 3, String.valueOf(frequency).length() + 3, 33);
        return spannableStringBuilder;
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

    private final boolean isFreeSport(String name) {
        return StringsKt.contains$default((CharSequence) name, (CharSequence) "平板支撑", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) name, (CharSequence) "坐位体前屈", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) name, (CharSequence) "平板支撐", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) name, (CharSequence) "坐位體前屈", false, 2, (Object) null);
    }

    private final void setDayAndSportCount(BaseViewHolder holder, RecordInfo item) {
        holder.setText(R.id.tvDay, Intrinsics.areEqual(DateUtil.INSTANCE.getYYMMSSStyle1().format(Long.valueOf(System.currentTimeMillis())), item.getCustomScoreDate()) ? "今天" : item.getCustomScoreDate());
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull BaseViewHolder holder, @NotNull final RecordInfo item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        setDayAndSportCount(holder, item);
        Function1<Object, SpannableStringBuilder> function1 = new Function1<Object, SpannableStringBuilder>() { // from class: com.zjwh.android_wh_physicalfitness.adapter.SportRecorderListAdapter$convert$styleTv$1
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
                String str = score + "个";
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                colorSpan = SportRecorderListAdapter.this.getColorSpan();
                spannableStringBuilder.setSpan(colorSpan, str.length() - 1, str.length(), 33);
                abSize = SportRecorderListAdapter.this.getAbSize();
                spannableStringBuilder.setSpan(abSize, str.length() - 1, str.length(), 33);
                return spannableStringBuilder;
            }
        };
        holder.setText(R.id.sportName, item.getName());
        int type = item.getType();
        boolean z = true;
        if (type == 1) {
            holder.setText(R.id.tvScore, function1.invoke(Long.valueOf(item.getScore())));
        } else if (type == 2) {
            holder.setText(R.id.tvScore, DateUtil.INSTANCE.getMMSS().format(Long.valueOf(item.getScore())));
        } else if (type == 3) {
            holder.setText(R.id.tvScore, effectiveTime(String.valueOf(item.getScore() / 1000)));
        } else if (type == 4) {
            if (isFreeSport(item.getName())) {
                holder.setText(R.id.tvScore, effectiveTime(String.valueOf(item.getScore() / 1000)));
            } else {
                holder.setText(R.id.tvScore, function1.invoke(Long.valueOf(item.getScore())));
            }
        }
        BaseViewHolder text = holder.setText(R.id.tvMin, getDateFormat().format(Long.valueOf(item.getScoreDate())));
        int i = R.id.tvReUpload;
        if (!item.getIsSending() && item.getSqlDataModel() != null && !item.getIsUploadComplete()) {
            z = false;
        }
        final BaseViewHolder visible = text.setGone(i, z).setVisible(R.id.tvSending, item.getIsSending());
        visible.getView(R.id.tvReUpload).setOnClickListener(new View.OnClickListener() { // from class: nv0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SportRecorderListAdapter.convert$lambda$4$lambda$1$lambda$0(RecordInfo.this, this, visible, view);
            }
        });
        visible.getView(R.id.itemParentView).setOnClickListener(new View.OnClickListener() { // from class: ov0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SportRecorderListAdapter.convert$lambda$4$lambda$3$lambda$2(SportRecorderListAdapter.this, visible, view);
            }
        });
        holder.setVisible(R.id.stvState, item.isShow());
    }
}
