package com.zjwh.android_wh_physicalfitness.mvi.choose;

import androidx.recyclerview.widget.GridLayoutManager;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/choose/SchoolNumBackActivity$initView$1", "Landroidx/recyclerview/widget/GridLayoutManager$SpanSizeLookup;", "getSpanSize", "", "position", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class SchoolNumBackActivity$initView$1 extends GridLayoutManager.SpanSizeLookup {
    final /* synthetic */ SchoolNumBackActivity this$0;

    public SchoolNumBackActivity$initView$1(SchoolNumBackActivity schoolNumBackActivity) {
        this.this$0 = schoolNumBackActivity;
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
    public int getSpanSize(int position) {
        List list;
        list = this.this$0.mList;
        return list.size() <= 0 ? 2 : 1;
    }
}
