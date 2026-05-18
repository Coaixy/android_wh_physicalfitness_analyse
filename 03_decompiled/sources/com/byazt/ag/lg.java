package com.byazt.ag;

import android.app.Activity;
import android.view.ViewGroup;
import com.bykv.vk.openvk.api.proto.PluginValueSet;

@com.byazt.od.st(st = {0, 1, 1682, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class lg extends k {
    public com.byazt.per.re m;

    public lg(com.byazt.rq.st stVar) {
        super(stVar);
    }

    private com.byazt.per.eb iv() {
        return (com.byazt.per.eb) this.mi;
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
    public void st(ViewGroup viewGroup) {
        super.st(viewGroup);
        if (((k) this).dm != null) {
            ((k) this).dm.apply(com.byazt.kz.k.st().st(6152).st(Void.class).st(20060, viewGroup).ix());
        }
    }

    @Override // com.byazt.esl.l
    public void st(ViewGroup viewGroup, Activity activity) {
        super.st(viewGroup, activity);
        if (((k) this).dm != null) {
            ((k) this).dm.apply(com.byazt.kz.k.st().st(6154).st(Void.class).st(20060, viewGroup).st(20033, activity).ix());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.byazt.ag.k
    public <T> T st(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        String str;
        if (i == 8143) {
            return (T) Double.valueOf(w());
        }
        int i2 = 0;
        if (i == 1009) {
            if (pluginValueSet != null ? pluginValueSet.booleanValue(20040, false) : false) {
                com.byazt.per.re reVar = this.m;
                if (!(reVar instanceof com.byazt.eqa.ix)) {
                    return null;
                }
                ((com.byazt.eqa.ix) reVar).k();
                return null;
            }
            if (iv() == null) {
                return null;
            }
            iv().k();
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
        if (i == 1011) {
            boolean booleanValue = pluginValueSet != null ? pluginValueSet.booleanValue(20040, false) : false;
            if (pluginValueSet != null) {
                pluginValueSet.intValue(8552);
            }
            if (booleanValue) {
                com.byazt.per.re reVar2 = this.m;
                if (!(reVar2 instanceof com.byazt.eqa.ix)) {
                    return null;
                }
                ((com.byazt.eqa.ix) reVar2).ix(2);
                return null;
            }
            if (iv() == null) {
                return null;
            }
            iv().ix(2);
            return null;
        }
        if (i == 1008) {
            if (pluginValueSet != null ? pluginValueSet.booleanValue(20040, false) : false) {
                com.byazt.per.re reVar3 = this.m;
                if (!(reVar3 instanceof com.byazt.eqa.ix)) {
                    return null;
                }
                ((com.byazt.eqa.ix) reVar3).eb();
                return null;
            }
            if (iv() == null) {
                return null;
            }
            iv().eb();
            return null;
        }
        if (i == 1019) {
            boolean booleanValue2 = pluginValueSet != null ? pluginValueSet.booleanValue(20040, false) : false;
            if (pluginValueSet != null) {
                pluginValueSet.intValue(8552);
            }
            if (booleanValue2) {
                com.byazt.per.re reVar4 = this.m;
                if (!(reVar4 instanceof com.byazt.eqa.ix)) {
                    return null;
                }
                ((com.byazt.eqa.ix) reVar4).st(1);
                return null;
            }
            if (iv() == null) {
                return null;
            }
            iv().st(1);
            return null;
        }
        if (i == 1074) {
            if (iv() != null) {
                return (T) iv().getActivity();
            }
            return null;
        }
        if (i == 1051) {
            iv();
            return null;
        }
        if (i == 1052) {
            iv();
            return null;
        }
        if (i == 6156) {
            if (iv() == null) {
                return null;
            }
            iv().l();
            return null;
        }
        if (i != 8111) {
            return null;
        }
        st(pluginValueSet.doubleValue(8016));
        return null;
    }
}
