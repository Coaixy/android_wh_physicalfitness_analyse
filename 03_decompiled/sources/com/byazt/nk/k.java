package com.byazt.nk;

import android.app.Activity;
import android.content.Context;
import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 774, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class k implements Function<SparseArray<Object>, Object> {
    public PluginValueSet st;

    private PluginValueSet l() {
        return com.byazt.n.st.st().ix();
    }

    public PluginValueSet ix() {
        PluginValueSet pluginValueSet = this.st;
        if (pluginValueSet != null) {
            return pluginValueSet;
        }
        PluginValueSet l = l();
        this.st = l;
        return l;
    }

    public abstract int st(com.byazt.rw.k kVar);

    public abstract Object st(int i, PluginValueSet pluginValueSet);

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.util.function.Function
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        PluginValueSet ix = com.byazt.n.st.st(sparseArray).ix();
        int intValue = ix.intValue(-99999987);
        ix.objectValue(-99999985, Class.class);
        switch (intValue) {
            case -99999986:
                return ix().sparseArray();
            case 270024:
                return st();
            case 271043:
                return st(ix.intValue(0), com.byazt.n.st.st((SparseArray<Object>) ix.objectValue(1, SparseArray.class)).ix());
            case 271050:
                st((Map<String, Object>) ix.objectValue(0, Map.class));
                return null;
            default:
                switch (intValue) {
                    case 270013:
                        Activity activity = (Activity) ix.objectValue(0, Activity.class);
                        List list = (List) ix.objectValue(1, List.class);
                        if (list == null) {
                            list = new ArrayList(0);
                        }
                        ArrayList arrayList = new ArrayList();
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(new eb((Function) it.next()));
                        }
                        st(activity, arrayList, ix.intValue(2), ix.intValue(3), (Function) ix.objectValue(4, Function.class));
                        return null;
                    case 270014:
                        st(new com.byazt.ek.l((SparseArray) ix.objectValue(0, SparseArray.class)));
                        return null;
                    case 270015:
                        st((String) ix.objectValue(0, String.class));
                        return null;
                    case 270016:
                        st(new com.byazt.cy.k((SparseArray) ix.objectValue(0, SparseArray.class)));
                        return null;
                    case 270017:
                        st((Context) ix.objectValue(0, Context.class));
                        return null;
                    case 270018:
                        st((Context) ix.objectValue(0, Context.class), (int[]) ix.objectValue(1, int[].class));
                        return null;
                    case 270019:
                        st(ix.intValue(0));
                        return null;
                    case 270020:
                        return Integer.class.cast(Integer.valueOf(st(new com.byazt.rw.k((Function) ix.objectValue(0, Function.class)))));
                    case 270021:
                        Context context = (Context) ix.objectValue(0, Context.class);
                        Function<SparseArray<Object>, Object> function = (Function) ix.objectValue(3, Function.class);
                        st(context, new st((SparseArray) ix.objectValue(1, SparseArray.class)), new com.byazt.rw.l((Function) ix.objectValue(2, Function.class)), function);
                        return null;
                    case 270022:
                        Context context2 = (Context) ix.objectValue(0, Context.class);
                        Function<SparseArray<Object>, Object> function2 = (Function) ix.objectValue(3, Function.class);
                        st(context2, new st((SparseArray) ix.objectValue(1, SparseArray.class)), new com.byazt.rw.st((Function) ix.objectValue(2, Function.class)), function2);
                        return null;
                    default:
                        return null;
                }
        }
    }

    public abstract Map<String, Object> st();

    public abstract void st(int i);

    public abstract void st(Activity activity, List<eb> list, int i, int i2, Function<SparseArray<Object>, Object> function);

    public abstract void st(Context context);

    public abstract void st(Context context, st stVar, com.byazt.rw.l lVar, Function<SparseArray<Object>, Object> function);

    public abstract void st(Context context, st stVar, com.byazt.rw.st stVar2, Function<SparseArray<Object>, Object> function);

    public abstract void st(Context context, int[] iArr);

    public abstract void st(com.byazt.cy.k kVar);

    public abstract void st(com.byazt.ek.l lVar);

    public abstract void st(String str);

    public abstract void st(Map<String, Object> map);
}
