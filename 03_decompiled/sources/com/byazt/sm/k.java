package com.byazt.sm;

import android.app.Application;
import android.util.SparseArray;
import com.byazt.sm.st;
import com.byazt.vot.Stub_SingleTask_Activity_T;
import com.byazt.vot.Stub_Standard_Activity;
import com.byazt.vot.Stub_Standard_Activity_T;
import com.byazt.vot.Stub_Standard_Landscape_Activity;
import com.byazt.vot.Stub_Standard_Portrait_Activity;
import com.bytedance.sdk.openadsdk.TTAppContextHolder;
import java.util.HashMap;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1055, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class k implements Function<SparseArray<Object>, Object> {
    public static volatile k st;
    public l ix;
    public final st l = new st();

    private k() {
    }

    public static k st() {
        if (st == null) {
            synchronized (k.class) {
                try {
                    if (st == null) {
                        st = new k();
                    }
                } finally {
                }
            }
        }
        return st;
    }

    public Application.ActivityLifecycleCallbacks ix() {
        return this.l;
    }

    public void st(l lVar) {
        this.ix = lVar;
    }

    private Function<SparseArray<Object>, Object> st(int i) {
        if (i == 2) {
            return com.byazt.ux.l.st();
        }
        if (i == 3) {
            return com.byazt.iw.l.st(TTAppContextHolder.getContext());
        }
        if (i != 4) {
            return null;
        }
        return com.byazt.kq.st.st();
    }

    private void st(final ix ixVar) {
        this.l.st(new st.InterfaceC0271st() { // from class: com.byazt.sm.k.1
            @Override // com.byazt.sm.st.InterfaceC0271st
            public void ix() {
                ixVar.ix();
            }

            @Override // com.byazt.sm.st.InterfaceC0271st
            public void st() {
                ixVar.st();
            }
        });
    }

    @Override // java.util.function.Function
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        Function<SparseArray<Object>, Object> st2;
        int intValue = ((Integer) sparseArray.get(-99999987)).intValue();
        if (intValue != -99999986) {
            switch (intValue) {
                case 2:
                    return this.l.st();
                case 3:
                    return TTAppContextHolder.getContext();
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                    l lVar = this.ix;
                    if (lVar != null && (st2 = lVar.st(4)) != null) {
                        return st2.apply(sparseArray);
                    }
                    return null;
                case 9:
                    Object obj = sparseArray.get(0);
                    if (obj instanceof Function) {
                        st(new ix((Function) obj));
                    }
                    return null;
                case 10:
                    l lVar2 = this.ix;
                    return lVar2 == null ? st(((Integer) sparseArray.get(0)).intValue()) : lVar2.st(((Integer) sparseArray.get(0)).intValue());
                default:
                    switch (intValue) {
                        case 14:
                            return this.l.ix();
                        case 15:
                            HashMap hashMap = new HashMap();
                            hashMap.put("STUB_STANDARD_ACTIVITY_T", Stub_Standard_Activity_T.class.getName());
                            hashMap.put("STUB_STANDARD_PORTRAIT_ACTIVITY_T", Stub_Standard_Portrait_Activity.class.getName());
                            hashMap.put("STUB_STANDARD_ACTIVITY", Stub_Standard_Activity.class.getName());
                            hashMap.put("STUB_STANDARD_LANDSCAPE_ACTIVITY", Stub_Standard_Landscape_Activity.class.getName());
                            hashMap.put("STUB_SINGLE_TASK_ACTIVITY_T", Stub_SingleTask_Activity_T.class.getName());
                            return hashMap;
                        case 16:
                            return TTAppContextHolder.class;
                        case 17:
                            return eb.st();
                        case 18:
                            com.byazt.od.st stVar = (com.byazt.od.st) ((Class) sparseArray.get(0)).getAnnotation(com.byazt.od.st.class);
                            if (stVar != null) {
                                return stVar.st();
                            }
                            return null;
                        default:
                            return null;
                    }
            }
        }
        SparseArray sparseArray2 = new SparseArray();
        sparseArray2.put(10000, 5);
        return sparseArray2;
    }
}
