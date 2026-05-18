package com.zjwh.android_wh_physicalfitness.mvi.choose;

import androidx.recyclerview.widget.GridLayoutManager;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/choose/SchoolNumBackActivity$gridLayoutManager$1", "Landroidx/recyclerview/widget/GridLayoutManager;", "canScrollVertically", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class SchoolNumBackActivity$gridLayoutManager$1 extends GridLayoutManager {
    public SchoolNumBackActivity$gridLayoutManager$1(SchoolNumBackActivity schoolNumBackActivity) {
        super(schoolNumBackActivity, 2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollVertically() {
        return false;
    }
}
