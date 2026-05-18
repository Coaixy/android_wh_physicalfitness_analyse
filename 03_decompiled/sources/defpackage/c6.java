package defpackage;

import com.zjwh.android_wh_physicalfitness.entity.School;
import com.zjwh.android_wh_physicalfitness.mvi.choose.ChooseCampusActivity;
import java.util.Comparator;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* synthetic */ class c6 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int sort$lambda$5$lambda$4;
        sort$lambda$5$lambda$4 = ChooseCampusActivity.sort$lambda$5$lambda$4((School) obj, (School) obj2);
        return sort$lambda$5$lambda$4;
    }
}
