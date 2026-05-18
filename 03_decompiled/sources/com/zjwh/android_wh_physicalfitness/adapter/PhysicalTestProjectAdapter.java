package com.zjwh.android_wh_physicalfitness.adapter;

import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0002H\u0014J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0018\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0019H\u0002R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/PhysicalTestProjectAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/zjwh/android_wh_physicalfitness/adapter/PhysicalTestProjectItem;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "data", "", "(Ljava/util/List;)V", "abSize", "Landroid/text/style/AbsoluteSizeSpan;", "getAbSize", "()Landroid/text/style/AbsoluteSizeSpan;", "abSize$delegate", "Lkotlin/Lazy;", "colorSpan", "Landroid/text/style/ForegroundColorSpan;", "getColorSpan", "()Landroid/text/style/ForegroundColorSpan;", "colorSpan$delegate", "convert", "", "holder", "item", "formatTime", "", "milliseconds", "", "formatValue", "name", "", "value", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class PhysicalTestProjectAdapter extends BaseQuickAdapter<PhysicalTestProjectItem, BaseViewHolder> {

    /* renamed from: abSize$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy abSize;

    /* renamed from: colorSpan$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy colorSpan;

    /* JADX WARN: Multi-variable type inference failed */
    public PhysicalTestProjectAdapter() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    private final CharSequence formatTime(int milliseconds) {
        double d = milliseconds / 1000;
        double d2 = 60;
        return ((int) Math.floor(d / d2)) + "'" + ((int) Math.floor(d % d2)) + "''";
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0046, code lost:
    
        if (r9.equals("引体向上") == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:?, code lost:
    
        return r0.invoke(java.lang.Integer.valueOf(r10), "(个)");
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0051, code lost:
    
        if (r9.equals("仰卧起坐") == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0069, code lost:
    
        if (r9.equals("800米跑") == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x001f, code lost:
    
        if (r9.equals("1000米跑") == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:?, code lost:
    
        return r0.invoke(formatTime(r10), "(分'秒)");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.CharSequence formatValue(java.lang.String r9, int r10) {
        /*
            Method dump skipped, instructions count: 330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.adapter.PhysicalTestProjectAdapter.formatValue(java.lang.String, int):java.lang.CharSequence");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AbsoluteSizeSpan getAbSize() {
        return (AbsoluteSizeSpan) this.abSize.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ForegroundColorSpan getColorSpan() {
        return (ForegroundColorSpan) this.colorSpan.getValue();
    }

    public /* synthetic */ PhysicalTestProjectAdapter(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull BaseViewHolder holder, @NotNull PhysicalTestProjectItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.setText(R.id.item_title, item.getName());
        int value = item.getValue();
        holder.setText(R.id.item_value, value != -99999 ? value != -999 ? formatValue(item.getName(), item.getValue()) : "免测" : "--");
    }

    public PhysicalTestProjectAdapter(@Nullable List<PhysicalTestProjectItem> list) {
        super(R.layout.item_physicalld_project, list);
        this.colorSpan = LazyKt.lazy(new Function0<ForegroundColorSpan>() { // from class: com.zjwh.android_wh_physicalfitness.adapter.PhysicalTestProjectAdapter$colorSpan$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ForegroundColorSpan invoke() {
                return new ForegroundColorSpan(AppExtendKt.toResourceColor(R.color.color_text_secondary_alpha));
            }
        });
        this.abSize = LazyKt.lazy(new Function0<AbsoluteSizeSpan>() { // from class: com.zjwh.android_wh_physicalfitness.adapter.PhysicalTestProjectAdapter$abSize$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbsoluteSizeSpan invoke() {
                return new AbsoluteSizeSpan(AppExtendKt.getDp(10));
            }
        });
    }
}
