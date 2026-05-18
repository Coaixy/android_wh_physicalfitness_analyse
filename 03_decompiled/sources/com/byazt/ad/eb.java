package com.byazt.ad;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.tencent.smtt.sdk.TbsListener;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 730, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class eb extends lg {
    public eb(SparseArray<Object> sparseArray, int i) {
        super(sparseArray, i);
    }

    public mi ix() {
        PluginValueSet k;
        if (l() == null || (k = l().k()) == null) {
            return null;
        }
        return new mi((JSONObject) k.objectValue(4, JSONObject.class));
    }

    public boolean st() {
        if (l() != null) {
            return l().st();
        }
        return false;
    }
}
