package com.x2wHE9qY5e.GGvw.GGvw.GGvw.GGvw;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.Bridge;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.msdk.adapter.gdt.base.proto.AdnAdapterBaseFunction;
import com.bytedance.msdk.adapter.gdt.base.proto.AdnAdapterBridgeWrapper;
import com.bytedance.msdk.adapter.gdt.base.proto.AdnAdapterValueSetBuilder;
import com.bytedance.msdk.adapter.gdt.base.utils.MediationValueUtil;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.huawei.hms.hihealth.HiHealthStatusCodes;
import com.qq.e.ads.banner2.UnifiedBannerView;
import java.util.Map;
import java.util.function.Function;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a extends AdnAdapterBaseFunction implements Bridge {

    /* renamed from: a, reason: collision with root package name */
    private UnifiedBannerView f11736a;
    private Function<SparseArray<Object>, Object> b;

    public a(UnifiedBannerView unifiedBannerView) {
        this.f11736a = unifiedBannerView;
    }

    private void e() {
        UnifiedBannerView unifiedBannerView = this.f11736a;
        if (unifiedBannerView != null) {
            unifiedBannerView.destroy();
        }
    }

    private Map<String, Object> f() {
        UnifiedBannerView unifiedBannerView = this.f11736a;
        if (unifiedBannerView != null) {
            return unifiedBannerView.getExtraInfo();
        }
        return null;
    }

    public void a() {
        if (this.b != null) {
            SparseArray<Object> sparseArray = new SparseArray<>();
            sparseArray.put(-99999987, 60009);
            sparseArray.put(-99999985, Void.class);
            this.b.apply(sparseArray);
        }
    }

    @Override // com.bytedance.msdk.adapter.gdt.base.proto.AdnAdapterBaseFunction
    public <T> T applyFunction(int i, SparseArray<Object> sparseArray, Class<T> cls) {
        if (i == 40035) {
            return (T) this.f11736a;
        }
        if (i == 40010) {
            UnifiedBannerView unifiedBannerView = this.f11736a;
            T t = (T) Boolean.valueOf(unifiedBannerView != null ? unifiedBannerView.isValid() : false);
            t.a("isValid  flag  = " + t);
            return t;
        }
        if (i == 40011) {
            t.a("onDestroy");
            e();
        } else if (i == 40013) {
            int intValue = ((Integer) MediationValueUtil.objectValue(sparseArray.get(50007), Integer.class, 0)).intValue();
            t.a("sendWinNotification  ecpm  = " + intValue);
            a(intValue);
        } else if (i == 40014) {
            Map<String, Object> map = (Map) MediationValueUtil.objectValue(sparseArray.get(HiHealthStatusCodes.APP_NOT_ENABLED_ERROR), Map.class, null);
            t.a("sendLossNotification  map  = " + map);
            a(map);
        } else if (i == 40009) {
            this.b = AdnAdapterBridgeWrapper.covertToFunction(MediationValueUtil.objectValue(sparseArray.get(50009), Object.class, null));
        } else {
            if (i == 40015) {
                T t2 = (T) f();
                t.a("getExtraInfo  map  = " + t2);
                return t2;
            }
            if (i == 40003) {
                UnifiedBannerView unifiedBannerView2 = this.f11736a;
                int ecpm = unifiedBannerView2 != null ? unifiedBannerView2.getECPM() : -1;
                t.a("getECPM ecpm = " + ecpm);
                return (T) Integer.valueOf(ecpm);
            }
            if (i == 40004) {
                UnifiedBannerView unifiedBannerView3 = this.f11736a;
                Object obj = unifiedBannerView3 != null ? (T) unifiedBannerView3.getECPMLevel() : (T) "";
                t.a("getECPMLevel level = " + ((String) obj));
                return (T) obj;
            }
        }
        return null;
    }

    public void b() {
        if (this.b != null) {
            SparseArray<Object> sparseArray = new SparseArray<>();
            sparseArray.put(-99999987, 60004);
            sparseArray.put(-99999985, Void.class);
            this.b.apply(sparseArray);
        }
    }

    public void c() {
        if (this.b != null) {
            SparseArray<Object> sparseArray = new SparseArray<>();
            sparseArray.put(-99999987, 60006);
            sparseArray.put(-99999985, Void.class);
            this.b.apply(sparseArray);
        }
    }

    @Override // com.bykv.vk.openvk.api.proto.Caller
    public <T> T call(int i, ValueSet valueSet, Class<T> cls) {
        return (T) applyFunction(i, AdnAdapterValueSetBuilder.converToSparseArray(valueSet), cls);
    }

    public void d() {
        if (this.b != null) {
            SparseArray<Object> sparseArray = new SparseArray<>();
            sparseArray.put(-99999987, 60012);
            sparseArray.put(-99999985, Void.class);
            this.b.apply(sparseArray);
        }
    }

    @Override // com.bytedance.msdk.adapter.gdt.base.proto.AdnAdapterBaseFunction
    public SparseArray<Object> get() {
        ValueSet values = values();
        if (values != null) {
            return values.sparseArray();
        }
        return null;
    }

    @Override // com.bykv.vk.openvk.api.proto.Bridge
    public ValueSet values() {
        return null;
    }

    private void a(int i) {
        UnifiedBannerView unifiedBannerView = this.f11736a;
        if (unifiedBannerView != null) {
            unifiedBannerView.sendWinNotification(i);
        }
    }

    private void a(Map<String, Object> map) {
        int a2;
        if (map == null || this.f11736a == null || (a2 = com.GGvw.GGvw.GGvw.GGvw.a.a(map.get(MediationConstant.BIDDING_LOSE_REASON))) <= 0) {
            return;
        }
        this.f11736a.sendLossNotification(0, a2, null);
    }
}
