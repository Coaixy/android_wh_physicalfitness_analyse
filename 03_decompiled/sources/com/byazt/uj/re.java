package com.byazt.uj;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 471, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re implements Function<SparseArray<Object>, Object> {
    public Function<SparseArray<Object>, Object> st;

    public re(Function<SparseArray<Object>, Object> function) {
        Function<SparseArray<Object>, Object> function2 = com.byazt.n.st.ix;
        this.st = function2;
        this.st = function == null ? function2 : function;
    }

    public String ix() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 241104);
        sparseArray.put(-99999985, String.class);
        return (String) this.st.apply(sparseArray);
    }

    public List<re> k() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 241108);
        sparseArray.put(-99999985, List.class);
        List list = (List) this.st.apply(sparseArray);
        if (list == null) {
            list = new ArrayList(0);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new re(com.byazt.pj.l.st(it.next())));
        }
        return arrayList;
    }

    public boolean l() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 241105);
        sparseArray.put(-99999985, Boolean.TYPE);
        return ((Boolean) this.st.apply(sparseArray)).booleanValue();
    }

    public boolean mi() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 241106);
        sparseArray.put(-99999985, Boolean.TYPE);
        return ((Boolean) this.st.apply(sparseArray)).booleanValue();
    }

    public boolean re() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 241107);
        sparseArray.put(-99999985, Boolean.TYPE);
        return ((Boolean) this.st.apply(sparseArray)).booleanValue();
    }

    public String st() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 241103);
        sparseArray.put(-99999985, String.class);
        return (String) this.st.apply(sparseArray);
    }

    public void st(re reVar) {
        SparseArray<Object> sparseArray = new SparseArray<>(3);
        sparseArray.put(0, reVar);
        sparseArray.put(-99999987, 241101);
        sparseArray.put(-99999985, Void.class);
        this.st.apply(sparseArray);
    }

    public void st(boolean z) {
        SparseArray<Object> sparseArray = new SparseArray<>(3);
        sparseArray.put(0, Boolean.valueOf(z));
        sparseArray.put(-99999987, 241102);
        sparseArray.put(-99999985, Void.class);
        this.st.apply(sparseArray);
    }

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
        if (intValue != -99999986) {
            switch (intValue) {
                case 241101:
                    st(new re((Function) ix.objectValue(0, Function.class)));
                    return null;
                case 241102:
                    st(ix.booleanValue(0));
                    return null;
                case 241103:
                    return st();
                case 241104:
                    return ix();
                case 241105:
                    return Boolean.class.cast(Boolean.valueOf(l()));
                case 241106:
                    return Boolean.class.cast(Boolean.valueOf(mi()));
                case 241107:
                    return Boolean.class.cast(Boolean.valueOf(re()));
                case 241108:
                    return k();
                default:
                    return null;
            }
        }
        return new SparseArray();
    }
}
