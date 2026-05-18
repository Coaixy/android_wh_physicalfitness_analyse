package com.byazt.ag;

import android.app.Activity;
import com.bykv.vk.openvk.api.proto.PluginValueSet;

@com.byazt.od.st(st = {0, 1, 1682, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class re extends k {
    public re(com.byazt.rq.st stVar) {
        super(stVar);
    }

    private com.byazt.okc.st iv() {
        return (com.byazt.okc.st) this.mi;
    }

    @Override // com.byazt.esl.l
    public String fq() {
        if (((k) this).dm == null) {
            return super.fq();
        }
        Object apply = ((k) this).dm.apply(com.byazt.kz.k.st().st(8147).st(String.class).ix());
        if (apply instanceof String) {
            return apply.toString();
        }
        return null;
    }

    @Override // com.byazt.esl.l
    public Integer re() {
        return k.st(((k) this).dm);
    }

    @Override // com.byazt.esl.l
    public void st(Activity activity, Object obj, String str) {
        super.st(activity, obj, str);
        if (((k) this).dm != null) {
            ((k) this).dm.apply(com.byazt.kz.k.st().st(8113).st(Void.class).st(20033, activity).ix());
        }
    }

    @Override // com.byazt.ag.k
    public <T> T st(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        String str;
        if (i == 8143) {
            return (T) Double.valueOf(w());
        }
        if (i == 8111) {
            if (pluginValueSet == null) {
                return null;
            }
            if (!yj() && !hu()) {
                return null;
            }
            st(pluginValueSet.doubleValue(8016));
            return null;
        }
        int i2 = 0;
        if (i == 8129) {
            if (pluginValueSet == null) {
                return null;
            }
            mi(pluginValueSet.booleanValue(8033, false));
            return null;
        }
        if (i == 1008) {
            if (iv() == null) {
                return null;
            }
            iv().st();
            return null;
        }
        if (i == 1017) {
            if (iv() == null) {
                return null;
            }
            if (pluginValueSet != null) {
                i2 = pluginValueSet.intValue(8014, 0);
                str = pluginValueSet.stringValue(8015);
            } else {
                str = "";
            }
            iv().st(new com.byazt.rc.st(i2, str));
            return null;
        }
        if (i == 1009) {
            if (iv() == null) {
                return null;
            }
            iv().ix();
            return null;
        }
        if (i == 1014) {
            if (iv() == null) {
                return null;
            }
            iv().l();
            return null;
        }
        if (i == 1015) {
            if (iv() == null) {
                return null;
            }
            iv().k();
            return null;
        }
        if (i != 1016 || iv() == null) {
            return null;
        }
        iv().eb();
        return null;
    }
}
