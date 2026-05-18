package com.byazt.ux;

import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import com.alipay.sdk.app.statistic.b;
import com.byazt.ip.re;
import com.byazt.sm.k;
import com.byazt.tck.ek;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.android.live.base.api.ILiveHostContextParam;
import com.bytedance.android.live.base.api.ILiveInitCallback;
import com.bytedance.android.live.base.api.IOuterLiveService;
import com.bytedance.android.live.base.api.MethodChannelService;
import com.bytedance.android.openliveplugin.LivePluginHelper;
import com.bytedance.sdk.openadsdk.ILiveAdCustomConfig;
import com.bytedance.sdk.openadsdk.TTAdManager;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.sdk.openadsdk.TTAppContextHolder;
import com.bytedance.sdk.openadsdk.TTPluginListener;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.hihonor.adsdk.base.g.j.e.a;
import com.tencent.smtt.sdk.TbsListener;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1322, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class l implements Function<SparseArray<Object>, Object> {
    public static final l st = new l();
    public volatile ILiveInitCallback eb;
    public volatile Function<SparseArray<Object>, Object> ix;
    public volatile C0291l k;
    public Map<String, String> l;

    @com.byazt.od.st(st = {0, 1, 1322, 877})
    public final class ix implements ILiveInitCallback {
        private ix() {
        }

        @Override // com.bytedance.android.live.base.api.ILiveInitCallback
        public void onLiveInitFailed(String str) {
            re.st("TTLiveSDkBridge", "onLiveInitFailed! ", str);
            if (l.this.k != null) {
                l.this.k.st(-3, str, false);
            }
        }

        @Override // com.bytedance.android.live.base.api.ILiveInitCallback
        public void onLiveInitFinish() {
            re.ix("TTLiveSDkBridge", "onLiveInitFinish!");
            com.byazt.ux.ix.st();
            if (l.this.k != null) {
                l.this.k.st(2, null, false);
            }
            l.this.l = null;
        }
    }

    @com.byazt.od.st(st = {0, 1, 1322, 117})
    /* renamed from: com.byazt.ux.l$l, reason: collision with other inner class name */
    public final class C0291l implements TTPluginListener {
        public String ix;
        public int st;

        private C0291l() {
        }

        @Override // com.bytedance.sdk.openadsdk.TTPluginListener
        public Bundle config() {
            return null;
        }

        @Override // com.bytedance.sdk.openadsdk.TTPluginListener
        public void onPluginListener(int i, ClassLoader classLoader, Resources resources, Bundle bundle) {
            st(i, classLoader, resources, bundle, false);
        }

        @Override // com.bytedance.sdk.openadsdk.TTPluginListener
        public String packageName() {
            return "com.byted.live.lite";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void st(int i, ClassLoader classLoader, Resources resources, Bundle bundle, boolean z) {
            this.st = i;
            if (l.this.ix != null) {
                l.this.ix.apply(com.byazt.n.l.st().st(0, i).st(1, classLoader).st(2, resources).st(3, bundle).st(4, l.this.st(z)).st(-99999987, 3).ix().sparseArray());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void st(int i, String str, boolean z) {
            this.st = i;
            this.ix = str;
            if (l.this.ix != null) {
                com.byazt.n.l st = com.byazt.n.l.st().st(0, i);
                if (str != null) {
                    st.st(1, str);
                }
                st.st(2, l.this.st(z)).st(-99999987, 2);
                l.this.ix.apply(st.ix().sparseArray());
            }
        }
    }

    @com.byazt.od.st(st = {0, 1, 1322, TbsListener.ErrorCode.INCR_UPDATE_FAIL})
    public static final class st implements Function<SparseArray<Object>, Object> {
        public ILiveAdCustomConfig st;

        public st(ILiveAdCustomConfig iLiveAdCustomConfig) {
            this.st = iLiveAdCustomConfig;
        }

        @Override // java.util.function.Function
        /* renamed from: st, reason: merged with bridge method [inline-methods] */
        public Object apply(SparseArray<Object> sparseArray) {
            int intValue = ((Integer) sparseArray.get(-99999987)).intValue();
            if (intValue == -99999986) {
                return com.byazt.n.l.st().st(10000, 1).ix().sparseArray();
            }
            if (intValue == 0) {
                return Integer.valueOf(this.st.openLR((String) sparseArray.get(0)));
            }
            if (intValue == 1) {
                return this.st.convertToEnterFromMerge(((Integer) sparseArray.get(0)).intValue());
            }
            if (intValue == 2) {
                return this.st.convertToEnterMethod(((Integer) sparseArray.get(0)).intValue(), ((Boolean) sparseArray.get(1)).booleanValue());
            }
            if (intValue == 3) {
                return this.st.invoke(((Integer) sparseArray.get(0)).intValue(), (Bundle) sparseArray.get(1));
            }
            if (intValue == 4) {
                this.st.onEventV3((String) sparseArray.get(0), (JSONObject) sparseArray.get(1));
                return null;
            }
            if (intValue != 5) {
                return null;
            }
            return this.st;
        }
    }

    private l() {
    }

    private Object eb(Map<String, Object> map) {
        String str;
        try {
            str = (String) map.get("expand_method_name");
            try {
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                IOuterLiveService liveRoomService = LivePluginHelper.getLiveRoomService();
                Object[] objArr = (Object[]) map.get("expand_method_param");
                if (objArr == null) {
                    return liveRoomService.callExpandMethod(str, new Object[0]);
                }
                for (int i = 0; i < objArr.length; i++) {
                    Object obj = objArr[i];
                    if (obj instanceof Function) {
                        objArr[i] = new com.byazt.ux.st((Function) obj);
                    }
                }
                return liveRoomService.callExpandMethod(str, objArr);
            } catch (Throwable th) {
                th = th;
                st("invokeLiveExpandMethod-".concat(String.valueOf(str)), th);
                re.ix("TTLiveSDkBridge", th);
                return null;
            }
        } catch (Throwable th2) {
            th = th2;
            str = null;
        }
    }

    private Context getContext(Object obj) {
        if (obj instanceof Context) {
            return (Context) obj;
        }
        return null;
    }

    private Function<SparseArray<Object>, Object> k(Map map) {
        return ek.st(map.get("c_control"));
    }

    private void l(Map map) {
        ILiveHostContextParam.Builder addHostInitExtra = new ILiveHostContextParam.Builder().setAppName(String.valueOf(map.get("app_name"))).setChannel(String.valueOf(map.get("channel"))).setECHostAppId(String.valueOf(map.get("ec_host_appid"))).setPartner(String.valueOf(map.get(b.ap))).provideMethodChannel(new MethodChannelService() { // from class: com.byazt.ux.l.1
            @Override // com.bytedance.android.live.base.api.MethodChannelService
            public String identity() {
                return MediationConstant.ADN_PANGLE;
            }

            @Override // com.bytedance.android.live.base.api.MethodChannelService
            public Object invokeMethod(String str, Map<String, String> map2) {
                if (l.this.ix == null) {
                    return null;
                }
                return l.this.ix.apply(com.byazt.n.l.st().st(0, str).st(1, map2).st(-99999987, 0).ix().sparseArray());
            }
        }).setPartnerSecret("p_secret").setHostPermission(new com.byazt.ui.st(k(map))).setHostActionParam(new com.byazt.ui.ix(this.ix)).addHostInitExtra(ix(map));
        Map<String, String> map2 = this.l;
        if (map2 != null) {
            addHostInitExtra.addHostInitExtra(map2);
        }
        if (this.eb == null) {
            this.eb = new ix();
        }
        if (TTAppContextHolder.getContext() instanceof Application) {
            addHostInitExtra.setContext((Application) TTAppContextHolder.getContext());
        }
        Boolean valueOf = Boolean.valueOf(String.valueOf(map.get("sub_process")));
        re.st("TTLiveSDkBridge", "execute live sdk initLive method end, (方法顺利执行结果)result: ", Boolean.valueOf(com.byazt.ux.ix.st(TTAppContextHolder.getContext(), String.valueOf(map.get("g_appid")), addHostInitExtra, this.eb, valueOf.booleanValue())), " subProcess=", valueOf);
    }

    private Boolean re(Map<String, Object> map) {
        try {
            String str = (String) map.get("scheme_uri");
            if (TextUtils.isEmpty(str)) {
                return Boolean.FALSE;
            }
            Context context = getContext(map.get("context"));
            Uri parse = Uri.parse(str);
            if (parse != null && context != null) {
                return Boolean.valueOf(com.byazt.ux.ix.st(context, parse));
            }
            return Boolean.FALSE;
        } catch (Throwable th) {
            st("handleLiveScheme", th);
            re.ix("TTLiveSDkBridge", th);
            return Boolean.FALSE;
        }
    }

    private Map<String, String> ix(Map map) {
        Object obj = map.get("live_tob_init_extra");
        return obj instanceof Map ? (Map) obj : new HashMap();
    }

    public static l st() {
        return st;
    }

    public static Function<SparseArray<Object>, Object> st(ILiveAdCustomConfig iLiveAdCustomConfig) {
        return new st(iLiveAdCustomConfig);
    }

    public void st(Map<String, String> map) {
        if (map == null || map.size() == 0) {
            return;
        }
        this.l = map;
    }

    public <T> T st(int i, Map<String, Object> map) {
        if (i == 0) {
            if (!com.byazt.ux.ix.st(getContext(map.get("context")), st(map.get("bundle")))) {
                return (T) 2;
            }
            return (T) 0;
        }
        if (i == 7) {
            return (T) eb(map);
        }
        if (i != 8) {
            return null;
        }
        return (T) re(map);
    }

    private Bundle st(Object obj) {
        if (obj instanceof Bundle) {
            return (Bundle) obj;
        }
        return null;
    }

    public static void st(String str, Throwable th) {
        try {
            TTAdManager adManager = TTAdSdk.getAdManager();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(a.InterfaceC0463a.hnadsd, str);
            if (th != null) {
                jSONObject.put("msg", Log.getStackTraceString(th));
            }
            Bundle bundle = new Bundle();
            bundle.putInt("action", 1);
            bundle.putString("event_name", "exception");
            bundle.putString("event_extra", jSONObject.toString());
            adManager.getExtra(Bundle.class, bundle);
        } catch (Exception e) {
            re.ix("TTLiveSDkBridge", e);
        }
    }

    @Override // java.util.function.Function
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        ValueSet ix2 = com.byazt.n.l.st(sparseArray).ix();
        int intValue = ix2.intValue(-99999987);
        if (intValue == -99999986) {
            SparseArray sparseArray2 = new SparseArray();
            sparseArray2.put(10000, 2);
            return sparseArray2;
        }
        if (intValue == 5) {
            l((Map) ix2.objectValue(0, Map.class));
            return null;
        }
        if (intValue != 9) {
            return st(intValue, (Map<String, Object>) ix2.objectValue(0, Map.class));
        }
        this.ix = ek.st(ix2.objectValue(0, Object.class));
        if (this.k != null) {
            if (this.k.st == 2 || this.k.st == -3) {
                this.k.st(this.k.st, this.k.ix, true);
            } else if (this.k.st != 0) {
                this.k.st(this.k.st, null, null, null, true);
            }
        } else {
            this.k = new C0291l();
            Function<SparseArray<Object>, Object> st2 = ek.st(k.st().apply(com.byazt.n.l.st(2).st(0, 4).st(-99999987, 10).ix().sparseArray()));
            ValueSet ix3 = com.byazt.n.l.st(2).st(-99999987, 106).st(0, this.k).ix();
            if (st2 != null) {
                st2.apply(ix3.sparseArray());
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map st(boolean z) {
        HashMap hashMap = new HashMap();
        hashMap.put("onlyUpdateState", Boolean.valueOf(z));
        return hashMap;
    }
}
