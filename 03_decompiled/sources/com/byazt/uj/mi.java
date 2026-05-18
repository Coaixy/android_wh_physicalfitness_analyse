package com.byazt.uj;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 471, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class mi implements Function<SparseArray<Object>, Object> {
    public abstract void ix();

    public abstract boolean l();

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
        if (intValue == -99999986) {
            return new SparseArray();
        }
        switch (intValue) {
            case 240101:
                st();
                return null;
            case 240102:
                st(new com.byazt.pz.st((Function) ix.objectValue(0, Function.class)));
                return null;
            case 240103:
                st((String) ix.objectValue(0, String.class));
                return null;
            case 240104:
                ix();
                return null;
            case 240105:
                return Boolean.class.cast(Boolean.valueOf(l()));
            default:
                return null;
        }
    }

    public abstract void st();

    public abstract void st(com.byazt.pz.st stVar);

    public abstract void st(String str);
}
