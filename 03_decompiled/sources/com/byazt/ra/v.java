package com.byazt.ra;

import android.content.Context;
import android.util.SparseArray;
import com.byazt.hv.ab;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 101, 98})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class v implements Function<SparseArray<Object>, Object> {
    public eb ix = new eb();
    public dm l;
    public ab st;

    public v(ab abVar) {
        this.st = abVar;
        this.l = new dm(this.st);
    }

    @Override // java.util.function.Function
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        PluginValueSet ix = com.byazt.n.st.st(sparseArray).ix();
        int intValue = ix.intValue(-99999987);
        if (intValue == -99999986) {
            ab abVar = this.st;
            if (abVar != null) {
                return abVar.st();
            }
        } else if (intValue != -999800) {
            if (intValue == 8303 || intValue == 999801) {
                if (intValue == 8303) {
                    com.byazt.orw.ix.ix("TMe", "initRequestCondition getBridge");
                    return this.ix;
                }
                if (this.st != null) {
                    return this.l;
                }
            }
        } else if (this.st != null) {
            Context context = (Context) ix.objectValue(-998000, Context.class);
            return new mi(context, this.st.st(context));
        }
        return null;
    }
}
