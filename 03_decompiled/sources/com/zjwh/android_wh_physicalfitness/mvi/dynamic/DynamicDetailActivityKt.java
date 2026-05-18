package com.zjwh.android_wh_physicalfitness.mvi.dynamic;

import android.app.Activity;
import com.zjwh.android_wh_physicalfitness.entity.dynamic.DynamicListTO;
import java.util.ArrayList;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0000\u001a.\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u00072\u0006\u0010\b\u001a\u00020\t\u001af\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0011¨\u0006\u0012"}, d2 = {"startDynamicDetailActivity", "", "activity", "Landroid/app/Activity;", "dynamicList", "Ljava/util/ArrayList;", "Lcom/zjwh/android_wh_physicalfitness/entity/dynamic/DynamicListTO;", "Lkotlin/collections/ArrayList;", "position", "", "lastDynamicId", "uId", "topicId", "requestType", "pageNum", "offset", "lastTimestamp", "", "sportsword_1_3_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class DynamicDetailActivityKt {
    public static final native void startDynamicDetailActivity(@NotNull Activity activity, @NotNull ArrayList<DynamicListTO> arrayList, int i);

    public static final native void startDynamicDetailActivity(@NotNull Activity activity, @NotNull ArrayList<DynamicListTO> arrayList, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j);
}
