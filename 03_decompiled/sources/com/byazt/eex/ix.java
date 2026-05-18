package com.byazt.eex;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.byazt.hd.ax;
import com.byazt.np.m;
import com.byazt.vmi.re;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@com.byazt.od.st(st = {0, 1, 831, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix {
    public static final Map<String, Boolean> st = new ConcurrentHashMap();

    public static final synchronized boolean ix(String str) {
        synchronized (ix.class) {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            Boolean bool = st.get(str);
            if (bool == null) {
                return false;
            }
            return bool.booleanValue();
        }
    }

    public static final synchronized void st(String str) {
        synchronized (ix.class) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            st.put(str, Boolean.TRUE);
        }
    }

    public static synchronized void st(Context context, List<com.byazt.np.st> list) {
        synchronized (ix.class) {
            if (list != null) {
                for (com.byazt.np.st stVar : list) {
                    final com.byazt.exi.ix k = stVar.k();
                    try {
                        if (!ix(stVar.re())) {
                            st(context, k, new com.byazt.sa.l() { // from class: com.byazt.eex.ix.1
                                @Override // com.byazt.sa.l
                                public void st() {
                                    com.byazt.de.st.st(com.byazt.exi.ix.this.ix(), (Pair<Boolean, String>) new Pair(Boolean.TRUE, ""));
                                }

                                @Override // com.byazt.sa.l
                                public void st(@NonNull com.byazt.rc.st stVar2) {
                                    if (stVar2 != null) {
                                        com.byazt.de.st.st(com.byazt.exi.ix.this.ix(), (Pair<Boolean, String>) new Pair(Boolean.FALSE, "errorCode = " + stVar2.st + " errorMessage = " + stVar2.ix));
                                    }
                                }
                            });
                            st(stVar.re());
                        }
                    } catch (Exception e) {
                        ax.st(e);
                        com.byazt.de.st.st(k.ix(), (Pair<Boolean, String>) new Pair(Boolean.FALSE, e.toString()));
                        re.st(k.ix(), (com.byazt.esl.l) null, (com.byazt.wf.ix) null, (m) null, new com.byazt.rc.st(49013, e.toString()));
                    }
                }
                return;
            }
            re.st("", (com.byazt.esl.l) null, (com.byazt.wf.ix) null, (m) null, new com.byazt.rc.st(49013, "获取的自定义Adapter总配置为null"));
        }
    }

    private static com.byazt.bx.st st(com.byazt.exi.ix ixVar, com.byazt.sa.l lVar) {
        com.byazt.bx.st st2 = com.byazt.de.st.k().st(ixVar.ix());
        if (st2 != null) {
            return st2;
        }
        com.byazt.bx.st stVar = new com.byazt.bx.st();
        com.byazt.de.st.k().st(ixVar.ix(), stVar);
        return stVar;
    }

    private static void st(Context context, com.byazt.exi.ix ixVar, com.byazt.sa.l lVar) throws Exception {
        if (ixVar == null || TextUtils.isEmpty(ixVar.l())) {
            if (ixVar == null) {
                throw new Exception("自定义ADN初始化失败，获取的自定义Adapter单条配置为null");
            }
            throw new Exception("自定义ADN初始化失败，获取的自定义Adapter单条配置初始化类名为空");
        }
        com.byazt.bx.st st2 = st(ixVar, lVar);
        if (st2 != null) {
            if (!st2.ix()) {
                st(context, ixVar, st2);
            }
            lVar.st();
            return;
        }
        throw new Exception("GMCustomAdapterConfiguration is null");
    }

    private static void st(Context context, com.byazt.exi.ix ixVar, com.byazt.bx.st stVar) {
        if (context == null) {
            re.st(ixVar.ix(), (com.byazt.esl.l) null, (com.byazt.wf.ix) null, (m) null, new com.byazt.rc.st(49013, "context为null"));
            return;
        }
        try {
            stVar.st(context.getApplicationContext(), ixVar, com.byazt.cm.st.v().p());
        } catch (Exception e) {
            re.st(ixVar.ix(), (com.byazt.esl.l) null, (com.byazt.wf.ix) null, (m) null, new com.byazt.rc.st(49013, "调用自定义Adapter初始化方法出现异常 " + e.getClass().getName()));
            ax.st(e);
        }
    }

    public static synchronized void st(Context context, String str) {
        synchronized (ix.class) {
            if (!ix(str)) {
                st(context, com.byazt.jyd.l.st().ix());
            }
        }
    }
}
