package com.bytedance.msdk.adapter.baidu.base.proto;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.Bridge;
import java.util.function.Function;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class AdnAdapterBridgeWrapper extends AdnAdapterBaseFunction {

    /* renamed from: a, reason: collision with root package name */
    private final Bridge f3914a;

    public AdnAdapterBridgeWrapper(Bridge bridge) {
        this.f3914a = bridge == null ? AdnAdapterValueSetBuilder.EMPTY_BRIDGE : bridge;
    }

    public static Function<SparseArray<Object>, Object> covertToFunction(Object obj) {
        if (obj instanceof Bridge) {
            return new AdnAdapterBridgeWrapper((Bridge) obj);
        }
        if (obj instanceof Function) {
            return (Function) obj;
        }
        return null;
    }

    @Override // com.bytedance.msdk.adapter.baidu.base.proto.AdnAdapterBaseFunction
    public <T> T applyFunction(int i, SparseArray<Object> sparseArray, Class<T> cls) {
        return (T) this.f3914a.call(i, AdnAdapterValueSetBuilder.create(sparseArray).build(), cls);
    }

    @Override // com.bytedance.msdk.adapter.baidu.base.proto.AdnAdapterBaseFunction
    public SparseArray<Object> get() {
        return AdnAdapterValueSetBuilder.converToSparseArray(this.f3914a.values());
    }

    public Bridge getBridge() {
        return this.f3914a;
    }
}
