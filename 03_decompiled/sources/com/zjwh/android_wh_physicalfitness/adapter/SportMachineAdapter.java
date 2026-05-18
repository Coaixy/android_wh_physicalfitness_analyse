package com.zjwh.android_wh_physicalfitness.adapter;

import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.entity.MachineListEntity;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0002H\u0014R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\r\u0010\u000e¨\u0006\u0014"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/SportMachineAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/zjwh/android_wh_physicalfitness/entity/MachineListEntity;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "()V", "abSize", "Landroid/text/style/AbsoluteSizeSpan;", "getAbSize", "()Landroid/text/style/AbsoluteSizeSpan;", "abSize$delegate", "Lkotlin/Lazy;", "colorSpan", "Landroid/text/style/ForegroundColorSpan;", "getColorSpan", "()Landroid/text/style/ForegroundColorSpan;", "colorSpan$delegate", "convert", "", "holder", "item", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class SportMachineAdapter extends BaseQuickAdapter<MachineListEntity, BaseViewHolder> {

    /* renamed from: abSize$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy abSize;

    /* renamed from: colorSpan$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy colorSpan;

    public SportMachineAdapter() {
        super(R.layout.item_machine_record, null, 2, null);
        this.colorSpan = LazyKt.lazy(new Function0<ForegroundColorSpan>() { // from class: com.zjwh.android_wh_physicalfitness.adapter.SportMachineAdapter$colorSpan$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ForegroundColorSpan invoke() {
                return new ForegroundColorSpan(AppExtendKt.toResourceColor(R.color.color_text_secondary_alpha));
            }
        });
        this.abSize = LazyKt.lazy(new Function0<AbsoluteSizeSpan>() { // from class: com.zjwh.android_wh_physicalfitness.adapter.SportMachineAdapter$abSize$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbsoluteSizeSpan invoke() {
                return new AbsoluteSizeSpan(AppExtendKt.getDp(14));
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

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0096, code lost:
    
        if (r2.equals("standingLongJump") == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00ae, code lost:
    
        r2 = java.lang.String.valueOf(r10.getValue1() / 10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a0, code lost:
    
        if (r2.equals("dash100") == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c2, code lost:
    
        r2 = new java.text.DecimalFormat(com.baidu.mobads.sdk.internal.cn.d);
        r2.setRoundingMode(java.math.RoundingMode.UP);
        r3 = kotlin.Unit.INSTANCE;
        r2 = r2.format(java.lang.Float.valueOf(r10.getValue1() / 1000.0f));
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00aa, code lost:
    
        if (r2.equals("sitAndReach") == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00bf, code lost:
    
        if (r2.equals("dash") == false) goto L34;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void convert(@org.jetbrains.annotations.NotNull com.chad.library.adapter.base.viewholder.BaseViewHolder r9, @org.jetbrains.annotations.NotNull final com.zjwh.android_wh_physicalfitness.entity.MachineListEntity r10) {
        /*
            Method dump skipped, instructions count: 396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.adapter.SportMachineAdapter.convert(com.chad.library.adapter.base.viewholder.BaseViewHolder, com.zjwh.android_wh_physicalfitness.entity.MachineListEntity):void");
    }
}
