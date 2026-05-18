package com.bytedance.msdk.adapter.baidu.base.proto;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.msdk.adapter.baidu.base.utils.MediationValueUtil;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.function.Function;
import java.util.function.IntSupplier;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class AdnAdapterBaseFunction implements Function<SparseArray<Object>, Object>, IntSupplier {
    private static final int PROTO2_6800 = 2;
    private static final int PROTO2_6900 = 6900;
    private static final int PROTO2_7000 = 7000;

    private Object processReadyStatusForProto2(Integer num, Integer num2) {
        int intValue;
        if (num != null && num.intValue() > 0) {
            return num2;
        }
        try {
            intValue = num2.intValue();
        } catch (Throwable unused) {
        }
        return intValue != 1 ? intValue != 2 ? intValue != 3 ? intValue != 4 ? num2 : MediationConstant.AdIsReadyStatus.AD_IS_NOT_READY : MediationConstant.AdIsReadyStatus.AD_IS_EXPIRED : MediationConstant.AdIsReadyStatus.AD_IS_READY : MediationConstant.AdIsReadyStatus.ADN_NO_READY_API;
    }

    @Override // java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        int intValue = ((Integer) MediationValueUtil.objectValue(sparseArray.get(-99999987), Integer.class, 0)).intValue();
        return intValue == -99999986 ? get() : applyFunction(intValue, sparseArray, (Class) MediationValueUtil.objectValue(sparseArray.get(-99999985), Class.class, null));
    }

    public abstract <T> T applyFunction(int i, SparseArray<Object> sparseArray, Class<T> cls);

    public abstract SparseArray<Object> get();

    @Override // java.util.function.IntSupplier
    public int getAsInt() {
        return 7000;
    }

    public Object isReadyStatusForProto2(Integer num, Object obj, Class cls) {
        if (num == null) {
            return null;
        }
        int i = 0;
        if (obj instanceof SparseArray) {
            i = (Integer) MediationValueUtil.objectValue(((SparseArray) obj).get(20068), Integer.class, 0);
        } else if (obj instanceof ValueSet) {
            i = Integer.valueOf(((ValueSet) obj).intValue(20068, 0));
        }
        return processReadyStatusForProto2(i, num);
    }
}
