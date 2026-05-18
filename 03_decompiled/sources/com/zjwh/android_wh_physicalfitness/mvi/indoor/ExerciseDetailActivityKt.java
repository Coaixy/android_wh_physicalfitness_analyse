package com.zjwh.android_wh_physicalfitness.mvi.indoor;

import android.app.Activity;
import com.zjwh.android_wh_physicalfitness.entity.PrizeListBean;
import java.util.ArrayList;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005\u001a6\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b¨\u0006\f"}, d2 = {"startExerciseDetailActivity", "", "activity", "Landroid/app/Activity;", "indoorId", "", "totalStep", "", "prizeListBean", "Ljava/util/ArrayList;", "Lcom/zjwh/android_wh_physicalfitness/entity/PrizeListBean;", "Lkotlin/collections/ArrayList;", "sportsword_1_3_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ExerciseDetailActivityKt {
    public static final native void startExerciseDetailActivity(@NotNull Activity activity, long j);

    public static final native void startExerciseDetailActivity(@NotNull Activity activity, long j, int i, @NotNull ArrayList<PrizeListBean> arrayList);
}
