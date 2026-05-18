package com.byazt.ra;

import android.app.Activity;
import android.content.Context;
import android.util.SparseArray;
import com.baidu.oauth.sdkbqt.result.OauthResult;
import com.byazt.mjm.t;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.igexin.push.core.b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 101, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class lg extends com.byazt.nk.k {
    @Override // com.byazt.nk.k
    public void st(Activity activity, List<com.byazt.nk.eb> list, int i, int i2, Function<SparseArray<Object>, Object> function) {
        com.byazt.wf.ix st;
        com.byazt.orw.ix.ix("TMe", "mediationManager preload activity = " + activity + " list = " + list + " parallelNum = " + i + " requestIntervalS = " + i2 + " classLoader = " + function);
        if (list == null || list.size() == 0) {
            com.byazt.orw.ix.k("TMe", OauthResult.RESULT_MSG_PARAMS_INVALID);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (com.byazt.nk.eb ebVar : list) {
            if (ebVar != null && (st = com.byazt.bru.st.st(ebVar.st(), ebVar.ix(), function)) != null) {
                arrayList.add(new t(st, ebVar.l()));
            }
        }
        if (arrayList.size() > 0) {
            com.byazt.mjm.m.st(activity, arrayList, i, i2);
        } else {
            com.byazt.orw.ix.k("TMe", OauthResult.RESULT_MSG_PARAMS_INVALID);
        }
    }

    @Override // com.byazt.nk.k
    public void st(String str) {
        com.byazt.orw.ix.ix("TMe", "mediationManager setPulisherDid configUserInfoForSegment = ".concat(String.valueOf(str)));
        com.byazt.mjm.m.st(str);
    }

    @Override // com.byazt.nk.k
    public void st(Context context) {
        com.byazt.orw.ix.ix("TMe", "mediationManager requestPermissionIfNecessary context = ".concat(String.valueOf(context)));
        com.byazt.mjm.m.st(context);
    }

    @Override // com.byazt.nk.k
    public void st(Context context, int[] iArr) {
        com.byazt.orw.ix.ix("TMe", "mediationManager requestPermissionIfNecessary context = " + context + " permissions = " + iArr);
        com.byazt.mjm.m.st(context, iArr);
    }

    @Override // com.byazt.nk.k
    public void st(int i) {
        com.byazt.orw.ix.ix("TMe", "mediationManager setThemeStatus themeStatus = ".concat(String.valueOf(i)));
        com.byazt.mjm.m.st(i);
    }

    @Override // com.byazt.nk.k
    public int st(final com.byazt.rw.k kVar) {
        com.byazt.orw.ix.ix("TMe", "mediationManager showOpenOrInstallAppDialog");
        return com.byazt.mjm.m.st(new com.byazt.mjm.l() { // from class: com.byazt.ra.lg.1
            @Override // com.byazt.mjm.l
            public void st(int i) {
                com.byazt.rw.k kVar2 = kVar;
                if (kVar2 != null) {
                    kVar2.st(i);
                }
            }
        });
    }

    @Override // com.byazt.nk.k
    public void st(com.byazt.ek.l lVar) {
        com.byazt.mjm.m.st(l.st(lVar));
    }

    @Override // com.byazt.nk.k
    public void st(com.byazt.cy.k kVar) {
        com.byazt.orw.ix.ix("TMe", "mediationManager updatePrivacyConfig customController = ".concat(String.valueOf(kVar)));
        com.byazt.mjm.m.st(kVar);
    }

    @Override // com.byazt.nk.k
    public void st(Map<String, Object> map) {
        com.byazt.orw.ix.ix("TMe", "mediationManager updateLocalExtra map = ".concat(String.valueOf(map)) == null ? b.m : map.toString());
        com.byazt.cm.st.v().ix(map);
    }

    @Override // com.byazt.nk.k
    public void st(Context context, com.byazt.nk.st stVar, final com.byazt.rw.l lVar, Function<SparseArray<Object>, Object> function) {
        if (context == null || stVar == null) {
            com.byazt.orw.ix.k("TMe", OauthResult.RESULT_MSG_PARAMS_INVALID);
            return;
        }
        com.byazt.orw.ix.ix("TMe", "mediationManager loadNativeToken context = " + context + " adSlot = " + stVar + " pluginIMediationNativeAdTokenCallback = " + lVar + " classLoader = " + function);
        com.byazt.wf.ix st = com.byazt.bru.st.st(5, stVar, function);
        if (st != null) {
            final com.byazt.cft.lg lgVar = new com.byazt.cft.lg(context);
            lgVar.st(st, new com.byazt.bru.l() { // from class: com.byazt.ra.lg.2
                @Override // com.byazt.bru.l
                public void st(String str) {
                    com.byazt.rw.l lVar2 = lVar;
                    if (lVar2 != null) {
                        lVar2.st(str, new com.byazt.hk.st(lgVar));
                    }
                }

                @Override // com.byazt.bru.l
                public void st(com.byazt.rc.st stVar2) {
                    com.byazt.rw.l lVar2;
                    if (stVar2 == null || (lVar2 = lVar) == null) {
                        return;
                    }
                    lVar2.st(stVar2.st, stVar2.ix);
                }
            });
        }
    }

    @Override // com.byazt.nk.k
    public void st(Context context, com.byazt.nk.st stVar, final com.byazt.rw.st stVar2, Function<SparseArray<Object>, Object> function) {
        if (context == null || stVar == null) {
            com.byazt.orw.ix.k("TMe", OauthResult.RESULT_MSG_PARAMS_INVALID);
            return;
        }
        com.byazt.orw.ix.ix("TMe", "mediationManager loadDrawToken context = " + context + " adSlot = " + stVar + " pluginIMediationDrawAdTokenCallback = " + stVar2 + " classLoader = " + function);
        com.byazt.wf.ix st = com.byazt.bru.st.st(9, stVar, function);
        if (st != null) {
            final com.byazt.cft.mi miVar = new com.byazt.cft.mi(context);
            miVar.st(st, new com.byazt.bru.l() { // from class: com.byazt.ra.lg.3
                @Override // com.byazt.bru.l
                public void st(String str) {
                    com.byazt.rw.st stVar3 = stVar2;
                    if (stVar3 != null) {
                        stVar3.st(str, new com.byazt.cs.k(miVar));
                    }
                }

                @Override // com.byazt.bru.l
                public void st(com.byazt.rc.st stVar3) {
                    com.byazt.rw.st stVar4;
                    if (stVar3 == null || (stVar4 = stVar2) == null) {
                        return;
                    }
                    stVar4.st(stVar3.st, stVar3.ix);
                }
            });
        }
    }

    @Override // com.byazt.nk.k
    public Map<String, Object> st() {
        com.byazt.orw.ix.ix("TMe", "getMediationExtraInfo");
        return com.byazt.mjm.m.t();
    }

    @Override // com.byazt.nk.k
    public Object st(int i, PluginValueSet pluginValueSet) {
        String str;
        String str2;
        if (i == 8259) {
            return st();
        }
        if (i == 1001) {
            return Boolean.valueOf(com.byazt.mjm.m.st());
        }
        if (i == 1002) {
            return Boolean.valueOf(com.byazt.mjm.m.st(pluginValueSet.stringValue(1001), pluginValueSet.stringValue(1002)));
        }
        if (i == 1003) {
            return Boolean.valueOf(com.byazt.mjm.m.ix(pluginValueSet.stringValue(1001), pluginValueSet.stringValue(1003)));
        }
        if (i == 1004) {
            return com.byazt.mjm.m.eb();
        }
        if (i == 1005) {
            return com.byazt.mjm.m.v();
        }
        if (i == 1006) {
            return com.byazt.mjm.m.m();
        }
        if (i == 1007) {
            return com.byazt.mjm.m.ix((Context) pluginValueSet.objectValue(1004, Context.class));
        }
        if (i == 1008) {
            com.byazt.mjm.m.ix(2);
        } else if (i == 1009) {
            com.byazt.mjm.m.sl();
        } else {
            if (i == 1010) {
                return Boolean.valueOf(com.byazt.mjm.m.k(pluginValueSet.stringValue(1001)));
            }
            if (i == 1011) {
                String stringValue = pluginValueSet.stringValue(1001);
                com.byazt.bx.st eb = com.byazt.mjm.m.eb(stringValue);
                com.byazt.sa.k re = com.byazt.mjm.m.re(stringValue);
                if (eb != null) {
                    str = eb.l();
                    str2 = eb.k();
                } else if (re != null) {
                    String ix = re.ix();
                    str2 = re.st();
                    str = ix;
                } else {
                    str = "";
                    str2 = "";
                }
                HashMap hashMap = new HashMap(2);
                hashMap.put("networdSdkVersion", str);
                hashMap.put("adapterSdkVersion", str2);
                return hashMap;
            }
            if (i == 2001) {
                if (pluginValueSet == null) {
                    return null;
                }
                com.byazt.fh.st.st((Function<SparseArray<Object>, Object>) pluginValueSet.objectValue(2002, Function.class));
                return com.byazt.fh.st.st();
            }
            if (i == 1012) {
                return Boolean.valueOf(com.byazt.cm.st.v().jf().l());
            }
        }
        return null;
    }
}
