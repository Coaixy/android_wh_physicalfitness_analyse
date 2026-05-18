package a.b.c.d.e.f.gng;

import android.util.SparseArray;
import com.bytedance.msdk.adapter.gdt.GdtManager;
import com.bytedance.msdk.adapter.gdt.base.proto.AdnAdapterBaseFunction;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class GngFunction extends AdnAdapterBaseFunction {
    @Override // com.bytedance.msdk.adapter.gdt.base.proto.AdnAdapterBaseFunction
    public <T> T applyFunction(int i, SparseArray<Object> sparseArray, Class<T> cls) {
        if (i != 9000) {
            return null;
        }
        return (T) new GdtManager();
    }

    @Override // com.bytedance.msdk.adapter.gdt.base.proto.AdnAdapterBaseFunction
    public SparseArray<Object> get() {
        return null;
    }
}
