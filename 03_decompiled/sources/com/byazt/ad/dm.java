package com.byazt.ad;

import android.util.SparseArray;
import com.byazt.hv.f;
import com.byazt.hv.jf;
import com.byazt.iv.uh;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.hihonor.adsdk.base.mediation.adn.AdnConfig;
import com.tencent.smtt.sdk.TbsListener;
import java.util.UUID;
import java.util.function.LongSupplier;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 730, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class dm extends com.byazt.ls.k implements LongSupplier {
    @Override // com.byazt.ls.k
    public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        st(i, (SparseArray<Object>) pluginValueSet.objectValue(-99999979, SparseArray.class));
        return null;
    }

    @Override // java.util.function.LongSupplier
    public long getAsLong() {
        return -99999981L;
    }

    public PluginValueSet ix(int i, SparseArray<Object> sparseArray) {
        return null;
    }

    public PluginValueSet l(int i, SparseArray<Object> sparseArray) {
        JSONObject id = jf.ix().id();
        if (id != null) {
            return com.byazt.n.st.st().st(33, id).ix();
        }
        return null;
    }

    public PluginValueSet st(int i, eb ebVar) {
        return null;
    }

    public PluginValueSet ix(int i) {
        return com.byazt.n.st.st().st(32, String.valueOf(uh.eb())).ix();
    }

    public PluginValueSet st(int i, lg lgVar) {
        return null;
    }

    public PluginValueSet st(int i, SparseArray<Object> sparseArray) {
        if (i == 1) {
            return st(i);
        }
        if (i == 6) {
            return st(i, new eb(sparseArray, i));
        }
        if (i == 3) {
            return l(i, sparseArray);
        }
        if (i != 4) {
            switch (i) {
                case 8:
                    return st(i, new lg(sparseArray, i));
                case 9:
                    return ix(i, sparseArray);
                case 10:
                    st(sparseArray);
                    return null;
                default:
                    return null;
            }
        }
        return ix(i);
    }

    private void st(SparseArray<Object> sparseArray) {
        if (sparseArray != null) {
            try {
                PluginValueSet k = new com.byazt.kz.ix(sparseArray).k();
                if (k != null) {
                    String stringValue = k.stringValue(6);
                    JSONObject jSONObject = (JSONObject) k.objectValue(7, JSONObject.class);
                    jSONObject.put("label", stringValue);
                    com.byazt.st.st stVar = new com.byazt.st.st(UUID.randomUUID().toString(), jSONObject);
                    stVar.st((byte) 0);
                    stVar.ix((byte) 2);
                    com.byazt.nj.l.st(stVar);
                    com.byazt.go.st.st(stVar, AdnConfig.a.hnadsb);
                }
            } catch (Exception e) {
                com.byazt.hd.ax.st(e);
            }
        }
    }

    public PluginValueSet st(int i) {
        return com.byazt.n.st.st().st(31, f.l()).ix();
    }
}
