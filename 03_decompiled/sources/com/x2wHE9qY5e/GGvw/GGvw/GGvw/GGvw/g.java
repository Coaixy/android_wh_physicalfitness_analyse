package com.x2wHE9qY5e.GGvw.GGvw.GGvw.GGvw;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import com.bytedance.msdk.adapter.gdt.base.config.MediationAdSlotValueSet;
import com.bytedance.msdk.adapter.gdt.base.proto.AdnAdapterBridgeWrapper;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.function.Function;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class g {

    public interface a {
        void useOriginLoader();
    }

    public static void a(Context context, MediationAdSlotValueSet mediationAdSlotValueSet, Function function, Function function2, a aVar) {
        boolean a2 = a(mediationAdSlotValueSet, function);
        a(mediationAdSlotValueSet);
        boolean a3 = a2 ? a(context, function, function2) : false;
        if ((a2 && a3) || aVar == null) {
            return;
        }
        aVar.useOriginLoader();
    }

    private static void a(MediationAdSlotValueSet mediationAdSlotValueSet) {
        Object obj = Boolean.FALSE;
        if (mediationAdSlotValueSet != null && mediationAdSlotValueSet.getExtraObject() != null) {
            obj = mediationAdSlotValueSet.getExtraObject().get("load_can_log");
        }
        t.f11774a = (obj instanceof Boolean) && ((Boolean) obj).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v5, types: [com.bykv.vk.openvk.api.proto.Bridge] */
    private static boolean a(Context context, Function function, Function function2) {
        if (context == null || function == null || function2 == null) {
            return false;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(-99999987, 20000);
        sparseArray.put(-99999985, null);
        boolean z = function2 instanceof AdnAdapterBridgeWrapper;
        Function function3 = function2;
        if (z) {
            function3 = ((AdnAdapterBridgeWrapper) function2).getBridge();
        }
        sparseArray.put(10010, function3);
        sparseArray.put(10011, MediationConstant.ADN_GDT);
        sparseArray.put(10000, context);
        function.apply(sparseArray);
        return true;
    }

    private static boolean a(MediationAdSlotValueSet mediationAdSlotValueSet, Function function) {
        return TextUtils.equals((mediationAdSlotValueSet == null || mediationAdSlotValueSet.getExtraObject() == null) ? "" : (String) mediationAdSlotValueSet.getExtraObject().get(com.hihonor.adsdk.base.g.j.e.a.hnadsd), "load_plugin_gdt_adapter_v2") && function != null;
    }
}
