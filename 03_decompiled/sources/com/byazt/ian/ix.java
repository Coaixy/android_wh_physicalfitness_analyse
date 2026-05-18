package com.byazt.ian;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.TTNativeAd;
import java.util.function.Function;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1780, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix implements Function<SparseArray<Object>, Object> {
    public final TTNativeAd.EasyPlayWidgetListener st;

    public ix(TTNativeAd.EasyPlayWidgetListener easyPlayWidgetListener) {
        this.st = easyPlayWidgetListener;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.util.function.Function
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        if (this.st == null) {
            return null;
        }
        ValueSet ix = com.byazt.n.l.st(sparseArray).ix();
        switch (ix.intValue(-99999987)) {
            case 144101:
                this.st.onInfo((JSONObject) ix.objectValue(0, JSONObject.class));
                return null;
            case 144102:
                return this.st.getEstimatedInteractionArea();
            case 144103:
                this.st.onCanRenderSuccess((JSONObject) ix.objectValue(0, JSONObject.class));
                return null;
            case 144104:
                this.st.onCanRenderFail((JSONObject) ix.objectValue(0, JSONObject.class));
                return null;
            case 144105:
                this.st.onClose();
                return null;
            default:
                return null;
        }
    }
}
