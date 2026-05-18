package com.zjwh.android_wh_physicalfitness.mvi.home;

import com.cdo.oaps.ad.Launcher;
import com.igexin.push.g.q;
import com.zjwh.android_wh_physicalfitness.adapter.InterestLabelAdapter;
import com.zjwh.android_wh_physicalfitness.entity.InterestLabelBean;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", q.f, "", "Lcom/zjwh/android_wh_physicalfitness/entity/InterestLabelBean;", "kotlin.jvm.PlatformType", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class InterestLabelActivity$initData$2 extends Lambda implements Function1<List<? extends InterestLabelBean>, Unit> {
    final /* synthetic */ InterestLabelActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InterestLabelActivity$initData$2(InterestLabelActivity interestLabelActivity) {
        super(1);
        this.this$0 = interestLabelActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends InterestLabelBean> list) {
        invoke2((List<InterestLabelBean>) list);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(List<InterestLabelBean> list) {
        ArrayList arrayList;
        ArrayList arrayList2;
        InterestLabelAdapter adapter;
        arrayList = this.this$0.dataList;
        arrayList.clear();
        arrayList2 = this.this$0.dataList;
        arrayList2.addAll(list);
        adapter = this.this$0.getAdapter();
        adapter.notifyDataSetChanged();
    }
}
