package com.byazt.fcy;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.np.lg;
import com.byazt.ys.ab;
import com.bykv.vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.hihonor.adsdk.base.g.j.e.a;
import com.huawei.hms.framework.common.BundleUtil;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 211, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l {
    public static com.byazt.ag.st st(com.byazt.rq.ix ixVar, com.byazt.wf.ix ixVar2, com.byazt.ag.ix ixVar3) {
        com.byazt.np.st st;
        com.byazt.exi.st st2;
        if (ixVar == null || ixVar2 == null) {
            return null;
        }
        ixVar.st(st(ixVar2, ixVar));
        ixVar.ix(ixVar2.q());
        if (!ixVar.m()) {
            if (ixVar.v()) {
                return com.byazt.wew.k.st(ixVar, ixVar3);
            }
            if (com.byazt.oo.l.st(ixVar.dm())) {
                return new com.byazt.wew.l(ixVar3);
            }
            return null;
        }
        com.byazt.eex.ix.st(com.byazt.cm.ix.getContext(), ixVar.t());
        if (com.byazt.de.st.st(ixVar.t()) == null || (st = com.byazt.jyd.l.st().st(ixVar.t())) == null || st.k() == null || (st2 = st.k().st(ixVar.dw(), ixVar.ek())) == null || !st(st2)) {
            return null;
        }
        return com.byazt.wew.k.st(st2.st(), ixVar, ixVar3);
    }

    public static String st(com.byazt.wf.ix ixVar, com.byazt.rq.ix ixVar2) {
        if (ixVar == null || ixVar2 == null) {
            return null;
        }
        String st = TextUtils.isEmpty(ixVar.st()) ? null : ixVar.st();
        if (TextUtils.isEmpty(ixVar2.sl())) {
            return st;
        }
        return (st + BundleUtil.UNDERLINE_TAG) + ixVar2.sl();
    }

    public static boolean st(com.byazt.exi.st stVar) {
        if (stVar == null) {
            return false;
        }
        Function<SparseArray<Object>, Object> re = com.byazt.dg.st.st().re();
        if (re != null) {
            if (!TextUtils.isEmpty(stVar.st())) {
                com.byazt.n.st st = com.byazt.n.st.st();
                st.st(AVMDLDataLoader.KeyIsLiveMobileUploadAllow, stVar.st());
                com.byazt.orw.ix.ix("TMe", "custom className is " + stVar.st());
                st.st(-99999987, 8229);
                st.st(-99999985, Boolean.class);
                return ((Boolean) re.apply(st.ix().sparseArray())).booleanValue();
            }
            com.byazt.orw.ix.ix("TMe", "custom className is empty");
        } else {
            com.byazt.orw.ix.ix("TTMediationSDK", "load ad check custom name class loader is null ");
        }
        return false;
    }

    public static Map<String, Object> st(com.byazt.rq.ix ixVar, com.byazt.wf.ix ixVar2, Map<String, Object> map) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        if (ixVar != null && ixVar2 != null) {
            com.byazt.np.st st = com.byazt.cm.ix.ix().st(ixVar.t());
            if (st != null) {
                concurrentHashMap.put("tt_ad_network_config_appid", st.ix());
                concurrentHashMap.put("tt_ad_network_config_appKey", st.l());
            }
            concurrentHashMap.put("tt_ad_origin_type", Integer.valueOf(ixVar.ax()));
            concurrentHashMap.put("tt_ad_sub_type", Integer.valueOf(ixVar.ek()));
            Map<String, Object> y = ixVar2.y();
            if (y != null && y.size() > 0) {
                for (Map.Entry<String, Object> entry : y.entrySet()) {
                    if (entry.getKey() != null && entry.getValue() != null) {
                        concurrentHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
            }
            int jf = ixVar2.jf();
            int i = ixVar2.i();
            if (jf < 0) {
                jf = 0;
            }
            if (i < 0) {
                i = 0;
            }
            concurrentHashMap.put("ad_height", Integer.valueOf(i));
            concurrentHashMap.put("ad_width", Integer.valueOf(jf));
            concurrentHashMap.put(a.hnadsc, Integer.valueOf(ixVar2.f()));
            if (map != null && map.size() > 0) {
                for (Map.Entry<String, Object> entry2 : map.entrySet()) {
                    if (entry2.getKey() != null && entry2.getValue() != null) {
                        concurrentHashMap.put(entry2.getKey(), entry2.getValue());
                    }
                }
            }
        }
        return concurrentHashMap;
    }

    public static void st(com.byazt.esl.l lVar, com.byazt.wf.ix ixVar, com.byazt.rq.ix ixVar2, lg lgVar, String str) {
        if (lVar == null || ixVar2 == null || ixVar == null) {
            return;
        }
        if ((ixVar2.q() == 0 || ixVar2.q() == 100) && ixVar2.qj() != 0.0d) {
            lVar.st(ixVar2.qj());
        }
        if (ixVar2.p()) {
            lVar.ix(ixVar2.z());
            lVar.l(ixVar2.ab());
            if (ixVar2.wy() != null) {
                lVar.eb(ixVar2.wy().l());
                lVar.re(ixVar2.wy().k());
                lVar.l(ixVar2.wy().dm());
                lVar.k(ixVar2.wy().lg());
                lVar.k(ixVar2.wy().st());
            }
        }
        lVar.ek(ixVar2.q());
        lVar.iy(ixVar2.g());
        lVar.e(ixVar2.jf());
        if (str == null) {
            str = "";
        }
        lVar.f(str);
        lVar.e(ixVar2.t());
        lVar.iy(ixVar2.dm() != null ? ixVar2.dm().e() : "");
        lVar.ek(ixVar2.mp());
        lVar.st(SystemClock.elapsedRealtime());
        lVar.g(ixVar2.sl());
        lVar.q(ixVar2.ix());
        lVar.t(com.byazt.esl.st.ix(ixVar2.t()));
        lVar.mi(ixVar2.mi());
        lVar.dm(ixVar2.re());
        lVar.mi(ixVar.st());
        lVar.lg(ixVar2.mi());
        lVar.m(ixVar2.re());
        lVar.re(ixVar2.ax());
        lVar.eb(ixVar2.ek());
        lVar.ax(ixVar.f());
        lVar.l(ixVar2.y());
        lVar.st(ixVar2.gi());
        ab.st(lVar, ixVar2.dm(), ixVar, false);
        if (lgVar != null) {
            int i = lgVar.ix;
            lVar.ix("if_test", Integer.valueOf(i == 1 ? i : 0));
            lVar.ix("server_bidding_extra", lgVar.st);
            int dm = lVar.dm(ixVar.st());
            if (dm == 1 || dm == 2) {
                lVar.l(lgVar.eb);
            }
        }
        if (ixVar2.wy() != null && ixVar2.wy() != null) {
            lVar.st("extra_data_and_no_parse", ixVar2.wy().ix());
        }
        lVar.v(ixVar2.j());
    }
}
