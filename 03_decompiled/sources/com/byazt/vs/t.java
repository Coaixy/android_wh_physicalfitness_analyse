package com.byazt.vs;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.vs.st;
import com.bytedance.pangle.wrapper.PluginActivityWrapper;
import com.bytedance.pangle.wrapper.PluginApplicationWrapper;
import java.util.Map;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 965, 71})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class t implements st {
    @Override // com.byazt.vs.st
    public void ix(st.InterfaceC0299st interfaceC0299st) {
        interfaceC0299st.st((String) null);
    }

    @Override // com.byazt.vs.st
    public void st(st.InterfaceC0299st interfaceC0299st) {
        com.byazt.qjd.ix st = interfaceC0299st.st();
        com.byazt.wf.ix q = st.q();
        String st2 = com.byazt.xq.st.st(q.wy());
        if (!TextUtils.isEmpty(st2)) {
            q.k(2);
            com.byazt.np.ix st3 = com.byazt.xq.st.st(st.sl(), st2);
            if (st3 == null) {
                com.byazt.vmi.re.st(st.q(), (String) null, !st.p(), st.vr().st, 81012, (Map<String, Object>) null);
                st.st(new com.byazt.irm.st(81012, com.byazt.rc.st.st(81012)));
                return;
            }
            st.st(st3);
            com.byazt.orw.ix.k("TTMediationSDK", com.byazt.orw.k.st(st3) + "测试工具加载广告........rit_id:" + q.q() + " ,slot_id:" + st2);
        } else if (com.byazt.br.l.st() && com.byazt.hv.dm.iy().d()) {
            try {
                SharedPreferences st4 = st(com.byazt.cm.ix.getContext());
                if (st4 == null) {
                    interfaceC0299st.st(interfaceC0299st.st());
                    return;
                }
                String string = st4.getString(q.q(), "");
                if (!TextUtils.isEmpty(string)) {
                    JSONObject jSONObject = new JSONObject(string);
                    String optString = jSONObject.optString("sub_rit_id");
                    if (System.currentTimeMillis() - jSONObject.optLong("save_time") > 3600000) {
                        st4.edit().remove(q.q()).apply();
                        interfaceC0299st.st(interfaceC0299st.st());
                        return;
                    } else {
                        com.byazt.np.ix st5 = com.byazt.xq.st.st(st.sl(), optString);
                        if (st5 != null) {
                            st.st(st5);
                        }
                    }
                }
            } catch (Exception e) {
                ax.st(e);
            }
        }
        interfaceC0299st.st(interfaceC0299st.st());
    }

    private SharedPreferences st(Context context) {
        if (context == null) {
            return null;
        }
        try {
            if (context.getClass() == PluginActivityWrapper.class && ((PluginActivityWrapper) context).mOriginActivity != null) {
                return com.byazt.nt.ix.ix(((PluginActivityWrapper) context).mOriginActivity, "tools_pre_view_name", 0);
            }
            if (context.getClass() == PluginApplicationWrapper.class && ((PluginApplicationWrapper) context).mOriginApplication != null) {
                return com.byazt.nt.ix.ix(((PluginApplicationWrapper) context).mOriginApplication, "tools_pre_view_name", 0);
            }
            return com.byazt.nt.ix.ix(context, "tools_pre_view_name", 0);
        } catch (Throwable th) {
            ax.st(th);
            return null;
        }
    }
}
