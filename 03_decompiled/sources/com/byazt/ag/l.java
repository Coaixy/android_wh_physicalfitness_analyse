package com.byazt.ag;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.byazt.tuv.m;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.List;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 1682, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l extends k {
    public l(com.byazt.rq.st stVar) {
        super(stVar);
    }

    private com.byazt.sx.st iv() {
        return (com.byazt.sx.st) this.mi;
    }

    @Override // com.byazt.esl.l
    public String fq() {
        if (((k) this).dm == null) {
            return super.fq();
        }
        Object apply = ((k) this).dm.apply(com.byazt.kz.k.st().st(8147).st(String.class).ix());
        if (apply instanceof String) {
            return (String) apply;
        }
        return null;
    }

    @Override // com.byazt.esl.l
    public boolean g() {
        try {
            if (((k) this).dm != null) {
                Object apply = ((k) this).dm.apply(com.byazt.kz.k.st().st(8135).st(Boolean.class).ix());
                if (apply instanceof Boolean) {
                    return ((Boolean) apply).booleanValue();
                }
                return false;
            }
        } catch (Exception unused) {
        }
        return super.g();
    }

    @Override // com.byazt.esl.l
    public View lg() {
        if (((k) this).dm == null) {
            return super.lg();
        }
        Object apply = ((k) this).dm.apply(com.byazt.kz.k.st().st(6081).st(View.class).ix());
        if (apply instanceof View) {
            return (View) apply;
        }
        return null;
    }

    @Override // com.byazt.esl.l
    public Integer re() {
        return k.st(((k) this).dm);
    }

    @Override // com.byazt.esl.l
    public void st(Activity activity, @NonNull ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, m mVar, List<View> list4) {
        if (((k) this).dm != null) {
            ((k) this).dm.apply(com.byazt.kz.k.st().st(8159).st(Void.class).st(20033, activity).st(8067, viewGroup).st(8068, list).st(8069, list2).st(8070, list3).st(8071, m.st(mVar)).ix());
        }
    }

    @Override // com.byazt.ag.k
    public <T> T st(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        if (i == 1008) {
            if (!(this.mi instanceof com.byazt.sx.st)) {
                return null;
            }
            iv().ix(null);
            return null;
        }
        if (i != 1009) {
            if (i != 1014) {
                if (i == 1016) {
                    boolean z = this.mi instanceof com.byazt.sx.st;
                } else if (i == 8111) {
                    st(pluginValueSet.doubleValue(8016));
                } else if (i == 8140) {
                    String stringValue = pluginValueSet.stringValue(8045);
                    String stringValue2 = pluginValueSet.stringValue(8046);
                    int intValue = pluginValueSet.intValue(8047);
                    String stringValue3 = pluginValueSet.stringValue(8048);
                    String stringValue4 = pluginValueSet.stringValue(8049);
                    String stringValue5 = pluginValueSet.stringValue(8050);
                    int intValue2 = pluginValueSet.intValue(8051);
                    int intValue3 = pluginValueSet.intValue(8052);
                    List<String> list = (List) pluginValueSet.objectValue(8053, List.class);
                    String stringValue6 = pluginValueSet.stringValue(8054);
                    boolean booleanValue = pluginValueSet.booleanValue(8055);
                    String stringValue7 = pluginValueSet.stringValue(8056);
                    String stringValue8 = pluginValueSet.stringValue(8057);
                    Object objectValue = pluginValueSet.objectValue(8036, Object.class);
                    String stringValue9 = pluginValueSet.stringValue(8058);
                    double doubleValue = pluginValueSet.doubleValue(8016);
                    boolean booleanValue2 = pluginValueSet.booleanValue(8033);
                    int intValue4 = pluginValueSet.intValue(8060);
                    String stringValue10 = pluginValueSet.stringValue(8061);
                    String stringValue11 = pluginValueSet.stringValue(8061);
                    long longValue = pluginValueSet.longValue(8078);
                    String stringValue12 = pluginValueSet.stringValue(8079);
                    Map<String, String> map = (Map) pluginValueSet.objectValue(8427, Map.class);
                    String stringValue13 = pluginValueSet.stringValue(8080);
                    String stringValue14 = pluginValueSet.stringValue(8081);
                    double doubleValue2 = pluginValueSet.doubleValue(8082);
                    int intValue5 = pluginValueSet.intValue(8059);
                    String stringValue15 = pluginValueSet.stringValue(8551);
                    String stringValue16 = pluginValueSet.stringValue(8559);
                    wy(stringValue);
                    mp(stringValue2);
                    g(intValue);
                    gi(stringValue3);
                    y(stringValue4);
                    qj(stringValue5);
                    q(intValue2);
                    f(intValue3);
                    st(list);
                    ab(stringValue6);
                    dm(booleanValue);
                    i(stringValue7);
                    p(stringValue8);
                    if (TextUtils.equals(px(), "baidu")) {
                        st(MediationConstant.BAIDU_DISLIKE_INFO, objectValue);
                    }
                    ax(stringValue9);
                    st(doubleValue);
                    mi(booleanValue2);
                    v(intValue4);
                    sl(intValue5);
                    z(stringValue10);
                    jf(stringValue11);
                    ix(longValue);
                    x(stringValue12);
                    eb(map);
                    c(stringValue13);
                    dw(stringValue14);
                    k(doubleValue2);
                    sl(stringValue15);
                    m(stringValue16);
                } else if (i == 8207) {
                    ax(pluginValueSet.stringValue(8058));
                }
            } else if (this.mi instanceof com.byazt.sx.st) {
                com.byazt.rq.st stVar = ((k) this).lg;
                if (stVar != null) {
                    com.byazt.wq.st.st(stVar.ix());
                }
                iv().f_();
            }
        } else if (this.mi instanceof com.byazt.sx.st) {
            iv().st((View) null);
            return null;
        }
        return null;
    }
}
