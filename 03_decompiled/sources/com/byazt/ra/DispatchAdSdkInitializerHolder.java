package com.byazt.ra;

import android.content.Context;
import android.os.Bundle;
import android.util.SparseArray;
import com.byazt.hv.ab;
import com.byazt.hv.wy;
import com.byazt.ze.t;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 101, 2072})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class DispatchAdSdkInitializerHolder implements t, Function {
    public static com.byazt.hv.l ix;
    public static volatile Object st;

    public static wy getCsjLoader(Context context) {
        if (getCsjManger() != null) {
            return getCsjManger().st(context);
        }
        return null;
    }

    public static ab getCsjManger() {
        com.byazt.hv.l lVar = ix;
        if (lVar != null) {
            return lVar.ix();
        }
        return null;
    }

    public static boolean isInitSuccess() {
        com.byazt.hv.l lVar = ix;
        return lVar != null && lVar.st();
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        if (((Integer) sparseArray.get(0)).intValue() != 1) {
            return null;
        }
        return getDispatchAdSdkInitializer((Bundle) sparseArray.get(1), sparseArray.get(2));
    }

    @Override // com.byazt.ze.t
    public Object getDispatchAdSdkInitializer(Bundle bundle, Object obj) {
        com.byazt.hv.l lVar = (com.byazt.hv.l) obj;
        ix = lVar;
        if (st == null) {
            synchronized (DispatchAdSdkInitializerHolder.class) {
                try {
                    if (st == null) {
                        st = new sl(bundle, lVar);
                    }
                } finally {
                }
            }
        }
        return st;
    }
}
