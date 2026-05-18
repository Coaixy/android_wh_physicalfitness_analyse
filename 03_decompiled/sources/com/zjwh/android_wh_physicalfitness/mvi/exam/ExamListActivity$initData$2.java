package com.zjwh.android_wh_physicalfitness.mvi.exam;

import com.cdo.oaps.ad.Launcher;
import com.igexin.push.g.q;
import com.zjwh.android_wh_physicalfitness.adapter.ExamListAdapter;
import com.zjwh.android_wh_physicalfitness.mvi.exam.ExamModuleActivity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", q.f, "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ExamListActivity$initData$2 extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ ExamListActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExamListActivity$initData$2(ExamListActivity examListActivity) {
        super(1);
        this.this$0 = examListActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        ExamListAdapter adapter;
        ExamModuleActivity.Companion companion = ExamModuleActivity.INSTANCE;
        ExamListActivity examListActivity = this.this$0;
        adapter = examListActivity.getAdapter();
        companion.start(examListActivity, String.valueOf(adapter.getItemData(i).getId()));
    }
}
