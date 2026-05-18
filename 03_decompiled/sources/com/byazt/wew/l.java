package com.byazt.wew;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.de.eb;
import com.byazt.mjm.lg;
import com.bykv.vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.uc.crashsdk.export.LogType;
import com.umeng.analytics.pro.f;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1922, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l extends ix {
    public st ix;
    public com.byazt.wf.ix k;
    public com.byazt.rq.ix l;

    public l(com.byazt.ag.ix ixVar) {
        super(ixVar);
    }

    @Override // com.byazt.wew.ix
    public void ix(Context context, com.byazt.rq.ix ixVar, com.byazt.wf.ix ixVar2, Map<String, Object> map) {
        this.l = ixVar;
        this.k = ixVar2;
        com.byazt.kz.k st = st(ixVar, ixVar2, map);
        if (st != null) {
            this.ix = new st(ixVar2, ixVar, this);
            st.st(8429, ixVar.e());
            st.st(8430, ixVar.iy());
            st.st(AVMDLDataLoader.KeyIsLiveMobileDownloadAllow, this.ix);
            st.st(AVMDLDataLoader.KeyIsLiveMobileUploadAllow, ixVar.f());
            st.st(8561, Integer.valueOf(ixVar.by()));
            st(context, ixVar.t(), st);
        }
    }

    @Override // com.byazt.wew.ix, com.byazt.ag.st
    public String st(Context context, com.byazt.rq.ix ixVar, com.byazt.wf.ix ixVar2) {
        if (ixVar != null && ixVar2 != null) {
            HashMap hashMap = new HashMap();
            hashMap.put("bidding_token", "true");
            if (this.ix == null) {
                this.ix = new st(ixVar2, ixVar, this);
                com.byazt.kz.k st = com.byazt.kz.k.st();
                st.st(AVMDLDataLoader.KeyIsLiveMobileDownloadAllow, this.ix);
                st.st(AVMDLDataLoader.KeyIsLiveMobileUploadAllow, ixVar.f());
                com.byazt.kz.k st2 = com.byazt.kz.k.st();
                st2.st(8449, hashMap);
                com.byazt.kz.k st3 = com.byazt.kz.k.st();
                st3.st(8443, st2.ix());
                st.st(8090, com.byazt.kz.k.st(ixVar2.vr()).st(8089, st3.ix()).ix());
                Function<SparseArray<Object>, Object> re = com.byazt.dg.st.st().re();
                if (re != null) {
                    com.byazt.kz.k st4 = com.byazt.kz.k.st();
                    st4.st(AVMDLDataLoader.KeyIsLiveWaitP2pReadyThreshold, com.byazt.orw.st.st(context)).st(8106).st(Void.class);
                    eb.st(st4, st);
                    re.apply(st4.ix());
                } else {
                    com.byazt.orw.ix.ix("TTMediationSDK", "load ad class loader is null ");
                }
            }
            if (this.ix != null && ixVar2.iy() != null) {
                com.byazt.nk.ix qj = ixVar2.iy().qj();
                return this.ix.st(context, ixVar.sl(), com.byazt.fuv.st.st(qj != null ? qj.re() : null));
            }
        }
        return null;
    }

    private void st(Context context, String str, com.byazt.kz.k kVar) {
        com.byazt.rq.ix ixVar = this.l;
        Function<SparseArray<Object>, Object> st = (ixVar == null || this.k == null) ? null : com.byazt.tcp.eb.st(ixVar.t(), this.k.f(), this.l.ek());
        com.byazt.de.st.st(str, st != null);
        if (st != null) {
            this.l.ix(true);
            st.apply(com.byazt.kz.k.st().st(8241).st(Void.class).st(AVMDLDataLoader.KeyIsLiveWaitP2pReadyThreshold, com.byazt.orw.st.st(context)).st(8424, kVar.ix()).ix());
        } else {
            this.l.ix(false);
            st(context, kVar);
        }
    }

    private void st(Context context, com.byazt.kz.k kVar) {
        Function<SparseArray<Object>, Object> re = com.byazt.dg.st.st().re();
        if (re != null) {
            if (com.byazt.ra.ix.st() >= 5900) {
                com.byazt.kz.k st = com.byazt.kz.k.st().st(AVMDLDataLoader.KeyIsLiveWaitP2pReadyThreshold, com.byazt.orw.st.st(context)).st(8106).st(Void.class);
                eb.st(st, kVar);
                re.apply(st.ix());
                return;
            } else {
                kVar.st(AVMDLDataLoader.KeyIsLiveWaitP2pReadyThreshold, com.byazt.orw.st.st(context)).st(8106).st(Void.class);
                re.apply(kVar.ix());
                return;
            }
        }
        com.byazt.orw.ix.ix("TTMediationSDK", "load ad class loader is null ");
    }

    private com.byazt.kz.k st(com.byazt.rq.ix ixVar, com.byazt.wf.ix ixVar2, Map<String, Object> map) {
        HashMap hashMap = null;
        if (ixVar == null || ixVar2 == null || ixVar2.iy() == null) {
            return null;
        }
        com.byazt.kz.k st = com.byazt.kz.k.st();
        com.byazt.nk.st iy = ixVar2.iy();
        com.byazt.nk.ix qj = iy.qj();
        com.byazt.kz.k st2 = com.byazt.kz.k.st(ixVar2.vr()).st(15, iy.ax()).st(13, Integer.valueOf(ixVar2.p())).st(7, Integer.valueOf(iy.re())).st(8, Integer.valueOf(iy.mi())).st(16, Integer.valueOf(iy.ek())).st(20, Integer.valueOf(iy.f())).st(11, Boolean.valueOf(iy.m())).st(17, Integer.valueOf(ixVar2.ek()));
        com.byazt.kz.k st3 = com.byazt.kz.k.st();
        HashMap hashMap2 = new HashMap();
        if (qj != null) {
            if (qj.re() != null) {
                hashMap2.putAll(qj.re());
            }
            if (ixVar.dm() != null) {
                hashMap2.put("waterfall_config", ixVar.dm());
            }
            hashMap2.put("dynamic_adapter_type", Integer.valueOf(com.byazt.jyd.ix.st().k()));
            hashMap2.put("wf_dynamic_adapter_type", Integer.valueOf(com.byazt.jyd.ix.st().eb()));
            com.byazt.ajx.st.st(ixVar2, ixVar.dm(), hashMap2);
            st3.st(8444, Boolean.valueOf(qj.l())).st(8445, Boolean.valueOf(qj.st())).st(8446, Boolean.valueOf(qj.ix())).st(8447, Float.valueOf(qj.k())).st(LogType.UNEXP_EXIT, Boolean.valueOf(qj.eb())).st(8450, Boolean.valueOf(qj.mi())).st(8451, qj.dm()).st(8454, Boolean.valueOf(qj.lg())).st(8455, Float.valueOf(qj.v())).st(8456, Float.valueOf(qj.sl()));
        } else {
            hashMap2.put("dynamic_adapter_type", Integer.valueOf(com.byazt.jyd.ix.st().k()));
            hashMap2.put("wf_dynamic_adapter_type", Integer.valueOf(com.byazt.jyd.ix.st().eb()));
        }
        lg ix = com.byazt.cm.st.v().jf().ix();
        if (ix != null) {
            hashMap2.put(f.D, Double.valueOf(ix.ix()));
            hashMap2.put(f.C, Double.valueOf(ix.st()));
            hashMap2.put("loc_time", Long.valueOf(System.currentTimeMillis() / 1000));
        } else {
            hashMap2.put(f.D, -1);
            hashMap2.put(f.C, -1);
            hashMap2.put("loc_time", -1);
        }
        hashMap2.put("load_can_log", Boolean.valueOf(com.byazt.jyd.ix.st().mi()));
        st3.st(8449, hashMap2);
        st3.st(8044, hashMap2);
        st(st3, iy, qj);
        st2.st(8443, st3.ix());
        st.st(8090, com.byazt.th.k.st(com.byazt.kz.k.st(ixVar2.vr()).st(8089, st2.ix()).ix()));
        st.st(AVMDLDataLoader.KeyIsLiveCacheThresholdP2pToHttp, ixVar.sl());
        st.st(4, ixVar2.q());
        st.st(8003, ixVar.t());
        st.st(17, Integer.valueOf(ixVar2.ek()));
        if (ixVar2.y() != null) {
            HashMap hashMap3 = new HashMap();
            for (Map.Entry<String, Object> entry : ixVar2.y().entrySet()) {
                Object value = entry.getValue();
                hashMap3.put(entry.getKey(), value == null ? null : value.toString());
            }
            hashMap = hashMap3;
        }
        if (hashMap != null) {
            st.st(8013, hashMap);
        }
        if (map != null) {
            st.st(8096, Integer.valueOf(map.get("ad_load_timeout") != null ? ((Integer) map.get("ad_load_timeout")).intValue() : 3000));
        }
        Object obj = map.get("contentUrl");
        if (obj instanceof String) {
            st.st(8083, (String) obj);
        }
        Object obj2 = map.get("testDevices");
        if (obj2 instanceof String) {
            st.st(8084, (String) obj2);
        }
        Object obj3 = map.get("tt_ad_origin_type");
        if (obj3 != null) {
            Integer num = (Integer) obj3;
            int intValue = num.intValue();
            if (intValue == 1 || intValue == 3) {
                st.st(8033, Boolean.TRUE);
            }
            st.st(8085, num);
        }
        Object obj4 = map.get("tt_ad_sub_type");
        if (obj4 != null) {
            st.st(8094, (Integer) obj4);
        }
        Object obj5 = map.get("render_control");
        if (obj5 instanceof Integer) {
            Integer num2 = (Integer) obj5;
            num2.intValue();
            st.st(8553, num2);
        }
        return st;
    }

    private void st(com.byazt.kz.k kVar, com.byazt.nk.st stVar, com.byazt.nk.ix ixVar) {
        if (kVar == null || stVar == null) {
            return;
        }
        if (ixVar != null && !TextUtils.isEmpty(ixVar.ax()) && ixVar.ek() != 0) {
            kVar.st(8452, ixVar.ax());
            kVar.st(8453, Integer.valueOf(ixVar.ek()));
        } else {
            if (TextUtils.isEmpty(stVar.x()) || stVar.c() == 0) {
                return;
            }
            kVar.st(8452, stVar.x());
            kVar.st(8453, Integer.valueOf(stVar.c()));
        }
    }

    @Override // com.byazt.ag.st
    public String st(String str) {
        com.byazt.sa.k st = com.byazt.de.ix.st().st(str);
        if (st != null) {
            return st.ix();
        }
        return null;
    }
}
