package com.byazt.ag;

import android.app.Activity;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.tencent.smtt.sdk.TbsListener;
import com.umeng.analytics.pro.q;
import java.util.HashMap;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 1682, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class dm extends k {
    public dm(com.byazt.rq.st stVar) {
        super(stVar);
    }

    private com.byazt.ihi.st iv() {
        return (com.byazt.ihi.st) this.mi;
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
    public boolean oc() {
        if (((k) this).dm == null) {
            return super.oc();
        }
        Object apply = ((k) this).dm.apply(com.byazt.kz.k.st().st(q.a.C).st(Boolean.class).ix());
        return apply instanceof Boolean ? ((Boolean) apply).booleanValue() : super.oc();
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
        if (i == 8115) {
            if (this.mi instanceof com.byazt.ihi.st) {
                iv().j_();
            }
        } else if (i == 8116) {
            if (this.mi instanceof com.byazt.ihi.st) {
                iv().l();
            }
        } else if (i == 8117) {
            if (this.mi instanceof com.byazt.ihi.st) {
                iv().eb();
            }
        } else if (i == 8118) {
            if (this.mi instanceof com.byazt.ihi.st) {
                iv().k();
            }
        } else if (i == 8119) {
            if (this.mi instanceof com.byazt.ihi.st) {
                iv().re();
            }
        } else if (i == 8230) {
            if (this.mi instanceof com.byazt.ihi.st) {
                iv().i_();
            }
        } else if (i == 8231) {
            if (this.mi instanceof com.byazt.ihi.st) {
                final boolean booleanValue = pluginValueSet.booleanValue(8017);
                final float intValue = pluginValueSet.intValue(8018);
                final String stringValue = pluginValueSet.stringValue(8019);
                Map map = (Map) pluginValueSet.objectValue(8020, Map.class);
                final HashMap hashMap = new HashMap();
                if (map != null) {
                    hashMap.putAll(map);
                }
                com.byazt.ucq.st stVar = new com.byazt.ucq.st() { // from class: com.byazt.ag.dm.1
                    @Override // com.byazt.ucq.st
                    public float ix() {
                        return intValue;
                    }

                    @Override // com.byazt.ucq.st
                    public Map<String, Object> k() {
                        return hashMap;
                    }

                    @Override // com.byazt.ucq.st
                    public String l() {
                        return stringValue;
                    }

                    @Override // com.byazt.ucq.st
                    public boolean st() {
                        return booleanValue;
                    }
                };
                com.byazt.dh.k.st(stVar, "GMRewardAd reward verify");
                iv().st(stVar);
            }
        } else if (i == 1017) {
            if (this.mi instanceof com.byazt.ihi.st) {
                int i2 = 0;
                if (pluginValueSet != null) {
                    i2 = pluginValueSet.intValue(8014, 0);
                    str = pluginValueSet.stringValue(8015);
                } else {
                    str = "";
                }
                iv().st(new com.byazt.rc.st(i2, str));
            }
        } else if (i == 8111) {
            st(pluginValueSet.doubleValue(8016));
        }
        return (T) com.byazt.fuv.st.st(cls);
    }
}
