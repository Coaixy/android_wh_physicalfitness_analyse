package com.byazt.uj;

import android.app.Activity;
import android.app.Dialog;
import android.util.SparseArray;
import android.view.View;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Supplier;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 471, TbsListener.ErrorCode.DEXOAT_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class ax extends dm {
    public PluginValueSet st;

    private PluginValueSet v() {
        com.byazt.n.st st = com.byazt.n.st.st();
        st.st(150001, com.byazt.th.k.st((Supplier) new Supplier<View>() { // from class: com.byazt.uj.ax.1
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public View get() {
                return ax.this.st();
            }
        }));
        st.st(150002, com.byazt.th.k.st((Supplier) new Supplier<Integer>() { // from class: com.byazt.uj.ax.2
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public Integer get() {
                return Integer.valueOf(ax.this.ix());
            }
        }));
        st.st(150003, com.byazt.th.k.st((Supplier) new Supplier<k>() { // from class: com.byazt.uj.ax.3
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public k get() {
                return ax.this.re();
            }
        }));
        st.st(150004, com.byazt.th.k.st((Supplier) new Supplier<Integer>() { // from class: com.byazt.uj.ax.4
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public Integer get() {
                return Integer.valueOf(ax.this.l());
            }
        }));
        st.st(150005, com.byazt.th.k.st((Supplier) new Supplier<Map<String, Object>>() { // from class: com.byazt.uj.ax.5
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public Map<String, Object> get() {
                return ax.this.dm();
            }
        }));
        return st.ix();
    }

    public abstract Map<String, Object> dm();

    public abstract void eb();

    public abstract int ix();

    public abstract void k();

    public abstract int l();

    public abstract com.byazt.yq.eb lg();

    public abstract String m();

    public abstract void mi();

    public abstract k re();

    public abstract View st();

    public abstract mi st(Activity activity);

    @Override // com.byazt.uj.dm, java.util.function.Function
    /* renamed from: st */
    public Object apply(SparseArray<Object> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        PluginValueSet ix = com.byazt.n.st.st(sparseArray).ix();
        int intValue = ix.intValue(-99999987);
        ix.objectValue(-99999985, Class.class);
        if (intValue == -99999986) {
            return t().sparseArray();
        }
        switch (intValue) {
            case 150101:
                st(new com.byazt.ob.ix((Function) ix.objectValue(0, Function.class)));
                return null;
            case 150102:
                st(new com.byazt.ob.st((Function) ix.objectValue(0, Function.class)));
                return null;
            case 150103:
                st(new com.byazt.pll.l((Function) ix.objectValue(0, Function.class)));
                return null;
            case 150104:
                k();
                return null;
            case 150105:
                eb();
                return null;
            case 150106:
                st((Activity) ix.objectValue(0, Activity.class), new com.byazt.pz.st((Function) ix.objectValue(1, Function.class)));
                return null;
            case 150107:
                Dialog dialog = (Dialog) ix.objectValue(0, Dialog.class);
                Integer[] numArr = (Integer[]) ix.arrayValue(1, Integer.class);
                if (numArr == null) {
                    numArr = new Integer[0];
                }
                st(dialog, numArr);
                return null;
            case 150108:
                return st((Activity) ix.objectValue(0, Activity.class));
            case 150109:
                ix.objectValue(0, Activity.class);
                return null;
            case 150110:
                st(ix.intValue(0));
                return null;
            case 150111:
                st(new com.byazt.ob.l((Function) ix.objectValue(0, Function.class)));
                return null;
            case 150112:
                st(ix.booleanValue(0));
                return null;
            case 150113:
                return lg();
            case 150114:
                st((String) ix.objectValue(0, String.class));
                return null;
            case 150115:
                st((JSONObject) ix.objectValue(0, JSONObject.class));
                return null;
            case 150116:
                mi();
                return null;
            default:
                return super.apply(sparseArray);
        }
    }

    public abstract void st(int i);

    public abstract void st(Activity activity, com.byazt.pz.st stVar);

    public abstract void st(Dialog dialog, Integer[] numArr);

    public abstract void st(com.byazt.ob.ix ixVar);

    public abstract void st(com.byazt.ob.l lVar);

    public abstract void st(com.byazt.ob.st stVar);

    public abstract void st(com.byazt.pll.l lVar);

    public abstract void st(String str);

    public abstract void st(JSONObject jSONObject);

    public abstract void st(boolean z);

    public PluginValueSet t() {
        PluginValueSet pluginValueSet = this.st;
        if (pluginValueSet != null) {
            return pluginValueSet;
        }
        PluginValueSet v = v();
        this.st = v;
        return v;
    }
}
