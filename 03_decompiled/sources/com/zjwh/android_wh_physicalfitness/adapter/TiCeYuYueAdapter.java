package com.zjwh.android_wh_physicalfitness.adapter;

import android.content.Context;
import android.content.Intent;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.entity.tice.PhysicalDTO;
import com.zjwh.android_wh_physicalfitness.mvi.tice.TiCeYuYueActivity2;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.DateUtil;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0014¨\u0006\u000b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/TiCeYuYueAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/zjwh/android_wh_physicalfitness/entity/tice/PhysicalDTO;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "items", "", "(Ljava/util/List;)V", "convert", "", "holder", "item", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class TiCeYuYueAdapter extends BaseQuickAdapter<PhysicalDTO, BaseViewHolder> {
    /* JADX WARN: Multi-variable type inference failed */
    public TiCeYuYueAdapter() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public /* synthetic */ TiCeYuYueAdapter(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull BaseViewHolder holder, @NotNull final PhysicalDTO item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        AppExtendKt.setOnClickListen$default(holder.getView(R.id.clContainer), 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.adapter.TiCeYuYueAdapter$convert$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Context context = TiCeYuYueAdapter.this.getContext();
                Pair[] pairArr = {TuplesKt.to("PhysicalId", Long.valueOf(item.getPhysicalId()))};
                Intent intent = new Intent(context, (Class<?>) TiCeYuYueActivity2.class);
                Pair pair = pairArr[0];
                Object second = pair.getSecond();
                if (second instanceof String) {
                    String str = (String) pair.getFirst();
                    Object second2 = pair.getSecond();
                    Intrinsics.checkNotNull(second2, "null cannot be cast to non-null type kotlin.String");
                    intent.putExtra(str, (String) second2);
                } else if (second instanceof Integer) {
                    String str2 = (String) pair.getFirst();
                    Object second3 = pair.getSecond();
                    Intrinsics.checkNotNull(second3, "null cannot be cast to non-null type kotlin.Int");
                    intent.putExtra(str2, ((Integer) second3).intValue());
                } else if (second instanceof Long) {
                    String str3 = (String) pair.getFirst();
                    Object second4 = pair.getSecond();
                    Intrinsics.checkNotNull(second4, "null cannot be cast to non-null type kotlin.Long");
                    intent.putExtra(str3, ((Long) second4).longValue());
                } else if (second instanceof Float) {
                    String str4 = (String) pair.getFirst();
                    Object second5 = pair.getSecond();
                    Intrinsics.checkNotNull(second5, "null cannot be cast to non-null type kotlin.Float");
                    intent.putExtra(str4, ((Float) second5).floatValue());
                } else if (second instanceof Double) {
                    String str5 = (String) pair.getFirst();
                    Object second6 = pair.getSecond();
                    Intrinsics.checkNotNull(second6, "null cannot be cast to non-null type kotlin.Double");
                    intent.putExtra(str5, ((Double) second6).doubleValue());
                } else if (second instanceof Serializable) {
                    String str6 = (String) pair.getFirst();
                    Object second7 = pair.getSecond();
                    Intrinsics.checkNotNull(second7, "null cannot be cast to non-null type java.io.Serializable");
                    intent.putExtra(str6, (Serializable) second7);
                }
                context.startActivity(intent);
            }
        }, 1, null);
        holder.setImageResource(R.id.ivTop, item.getFinish() == 1 ? R.drawable.tice_ic_top_0 : R.drawable.tice_ic_top_1);
        holder.setText(R.id.tvTop, item.getName());
        holder.setImageResource(R.id.ivBottom, item.getFinish() == 1 ? R.drawable.tice_ic_bottom_0 : R.drawable.tice_ic_bottom_1);
        DateUtil dateUtil = DateUtil.INSTANCE;
        holder.setText(R.id.tvBottom, dateUtil.dateFormat(DateUtil.FORMAT_TYPE_YMD_2, item.getStartTime()) + "-" + dateUtil.dateFormat(DateUtil.FORMAT_TYPE_YMD_2, item.getEndTime()));
    }

    public TiCeYuYueAdapter(@Nullable List<PhysicalDTO> list) {
        super(R.layout.item_ticeyuyue, list);
    }
}
