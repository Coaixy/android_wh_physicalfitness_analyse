package com.byazt.mz;

import android.util.SparseArray;
import com.byazt.n.l;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.google.android.exoplayer2.audio.AacUtil;
import java.util.function.Function;
import java.util.function.IntSupplier;
import java.util.function.Supplier;

@com.byazt.od.st(st = {0, 1, 1603, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class st implements Function<SparseArray<Object>, Object>, IntSupplier {
    public static <T> T objectValue(Object obj, Class<T> cls, T t) {
        if (obj instanceof ValueSet.ValueGetter) {
            obj = (T) ((ValueSet.ValueGetter) obj).get();
        } else if ((obj instanceof Supplier) && !(obj instanceof Function) && !(obj instanceof ValueSet)) {
            obj = (T) ((Supplier) obj).get();
        }
        return cls.isInstance(obj) ? (T) obj : t;
    }

    public abstract <T> T applyFunction(int i, ValueSet valueSet, Class<T> cls);

    public abstract SparseArray<Object> get();

    @Override // java.util.function.IntSupplier
    public int getAsInt() {
        return AacUtil.AAC_HE_V2_MAX_RATE_BYTES_PER_SECOND;
    }

    @Override // java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        ValueSet ix = l.st(sparseArray).ix();
        int intValue = ix.intValue(-99999987, 0);
        return intValue == -99999986 ? get() : applyFunction(intValue, ix, (Class) ix.objectValue(-99999985, Class.class));
    }
}
