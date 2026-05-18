package com.life.humanaction.staisport.utils.feed;

import android.graphics.PointF;
import com.life.humanaction.staisport.utils.STLine;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J6\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u00062\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0004j\b\u0012\u0004\u0012\u00020\b`\u00062\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/life/humanaction/staisport/utils/feed/STLineUtils;", "", "()V", "legsList", "Ljava/util/ArrayList;", "Lcom/life/humanaction/staisport/utils/STLine;", "Lkotlin/collections/ArrayList;", "error_key", "Landroid/graphics/PointF;", "visibles", "", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class STLineUtils {

    @NotNull
    public static final STLineUtils INSTANCE = new STLineUtils();

    private STLineUtils() {
    }

    @NotNull
    public final ArrayList<STLine> legsList(@NotNull ArrayList<PointF> error_key, @NotNull float[] visibles) {
        Intrinsics.checkNotNullParameter(error_key, "error_key");
        Intrinsics.checkNotNullParameter(visibles, "visibles");
        ArrayList<STLine> arrayList = new ArrayList<>();
        arrayList.add(new STLine(error_key.get(0), error_key.get(2), visibles[0], visibles[1]));
        arrayList.add(new STLine(error_key.get(2), error_key.get(4), visibles[0], visibles[1]));
        arrayList.add(new STLine(error_key.get(1), error_key.get(3), visibles[0], visibles[1]));
        arrayList.add(new STLine(error_key.get(3), error_key.get(5), visibles[0], visibles[1]));
        return arrayList;
    }
}
