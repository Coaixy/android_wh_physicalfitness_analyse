package com.zjwh.android_wh_physicalfitness.mvi.me;

import com.zjwh.android_wh_physicalfitness.adapter.DynamicAdapter;
import com.zjwh.android_wh_physicalfitness.entity.dynamic.DynamicListTO;
import com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailActivityKt;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J \u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\tH\u0016¨\u0006\u000f"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/me/UserInfoActivity$initData$1", "Lcom/zjwh/android_wh_physicalfitness/adapter/DynamicAdapter$OnItemClickListener;", "onItemClick", "", "dynamicList", "Ljava/util/ArrayList;", "Lcom/zjwh/android_wh_physicalfitness/entity/dynamic/DynamicListTO;", "Lkotlin/collections/ArrayList;", "position", "", "onLikeClick", "isLike", "", "id", "uid", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class UserInfoActivity$initData$1 implements DynamicAdapter.OnItemClickListener {
    final /* synthetic */ UserInfoActivity this$0;

    public UserInfoActivity$initData$1(UserInfoActivity userInfoActivity) {
        this.this$0 = userInfoActivity;
    }

    @Override // com.zjwh.android_wh_physicalfitness.adapter.DynamicAdapter.OnItemClickListener
    public void onItemClick(@NotNull ArrayList<DynamicListTO> dynamicList, int position) {
        Intrinsics.checkNotNullParameter(dynamicList, "dynamicList");
        DynamicDetailActivityKt.startDynamicDetailActivity(this.this$0, dynamicList, position);
    }

    @Override // com.zjwh.android_wh_physicalfitness.adapter.DynamicAdapter.OnItemClickListener
    public void onLikeClick(boolean isLike, int id, int uid) {
    }
}
