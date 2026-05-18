package com.byazt.nt;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.SparseArray;
import com.byazt.id.v;
import com.byazt.ip.st;
import com.byazt.nt.lg;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bykv.vk.openvk.api.proto.EventListener;
import com.bykv.vk.openvk.api.proto.Initializer;
import com.bykv.vk.openvk.api.proto.Manager;
import com.bykv.vk.openvk.api.proto.Result;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.android.openliveplugin.process.LiveProcessUtils;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.plugin.Plugin;
import com.bytedance.sdk.openadsdk.AdConfig;
import com.bytedance.sdk.openadsdk.ILiveAdCustomConfig;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.TTAdInteractionListener;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.sdk.openadsdk.TTAppContextHolder;
import com.bytedance.sdk.openadsdk.TTPluginListener;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.function.Function;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1028, 104})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class m extends com.byazt.ip.st {
    public static final st st = new st();
    public SharedPreferences eb;
    public mi k;
    public boolean mi;
    public volatile Initializer ix = eb();
    public volatile Initializer l = null;
    public boolean re = false;
    public com.byazt.sm.l dm = new com.byazt.sm.l() { // from class: com.byazt.nt.m.1
        @Override // com.byazt.sm.l
        public Function<SparseArray<Object>, Object> st(int i) {
            return m.this.st(i);
        }
    };

    @com.byazt.od.st(st = {0, 1, 1028, 1029})
    public static final class l {
        public static final l st = new l();
        public volatile Initializer ix;

        private l() {
        }

        private static Initializer ix(mi miVar) throws k {
            try {
                Plugin plugin = Zeus.getPlugin("com.byted.pangle");
                miVar.ix("call_create_initializer");
                plugin.setApiBridge(com.byazt.sm.k.st());
                if (lg.st(TTAppContextHolder.getContext()).st(miVar, 60000) == null) {
                    throw new k(4205, "Get ClassLoader failed");
                }
                Function pluginBridge = plugin.getPluginBridge();
                if (pluginBridge == null) {
                    throw new k(4206, "Get Bridge failed");
                }
                miVar.ix("get_bridge_cost");
                SparseArray sparseArray = new SparseArray();
                Bundle bundle = new Bundle();
                bundle.putSerializable(PluginConstants.KEY_PL_UPDATE_EVENT_LISTENER, new lg.l());
                bundle.putInt("api_sdk_version", 7421);
                sparseArray.put(0, bundle);
                sparseArray.put(-99999987, 1);
                miVar.ix("create_bundle_cost");
                Object apply = pluginBridge.apply(sparseArray);
                if (apply == null) {
                    throw new k(4206, "Get Initializer null");
                }
                miVar.ix("get_init_method_cost");
                try {
                    com.byazt.ip.k kVar = new com.byazt.ip.k((Function) apply);
                    miVar.ix("get_init_instance_cost");
                    com.byazt.ip.re.ix("TTPluginManager", "Create initializer success");
                    return kVar;
                } catch (Throwable th) {
                    Zeus.unInstallPlugin("com.byted.pangle");
                    throw th;
                }
            } catch (Throwable th2) {
                if (th2 instanceof k) {
                    throw th2;
                }
                throw new k(4206, "Create initializer failed", th2);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Initializer st(mi miVar) throws k {
            if (this.ix == null) {
                synchronized (this) {
                    try {
                        if (this.ix == null) {
                            this.ix = ix(miVar);
                        }
                    } finally {
                    }
                }
            }
            return this.ix;
        }
    }

    @com.byazt.od.st(st = {0, 1, 1028, MediaPlayer.MEDIA_PLAYER_OPTION_COLOR_SPACE})
    public static final class st extends st.l {
        private st() {
        }

        @Override // com.byazt.ip.st.l
        public void st(Throwable th) {
            lg.st(th);
        }

        @Override // com.byazt.ip.st.l
        public Object st(Object obj) {
            boolean z = obj instanceof TTPluginListener;
            if (z) {
                lg.st(TTAppContextHolder.getContext()).st((TTPluginListener) obj);
            }
            if (!z) {
                return obj instanceof ILiveAdCustomConfig ? com.byazt.ux.l.st((ILiveAdCustomConfig) obj) : com.byazt.pj.ix.st(obj) ? new com.byazt.pj.ix(obj) : obj instanceof TTAdInteractionListener ? new com.byazt.hg.ix((TTAdInteractionListener) obj) : obj;
            }
            TTPluginListener tTPluginListener = (TTPluginListener) obj;
            return lg.st(TTAppContextHolder.getContext()).st(tTPluginListener.packageName(), tTPluginListener.config());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void re() {
        ExecutorService executorService = (ExecutorService) st(ExecutorService.class, 1);
        if (executorService != null && (executorService instanceof ThreadPoolExecutor)) {
            ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) executorService;
            v.ix.st(threadPoolExecutor);
            com.byazt.gc.st.st().st(threadPoolExecutor);
        }
        ExecutorService executorService2 = (ExecutorService) st(ExecutorService.class, 2);
        if (executorService2 != null) {
            v.ix.ix((ThreadPoolExecutor) executorService2);
        }
        ExecutorService executorService3 = (ExecutorService) st(ExecutorService.class, 3);
        if (executorService3 != null) {
            v.ix.st((ScheduledExecutorService) executorService3);
        }
    }

    private static Initializer eb() {
        String str;
        Object obj;
        try {
            if (com.byazt.ip.eb.st()) {
                return null;
            }
            Bundle bundle = new Bundle();
            bundle.putSerializable(PluginConstants.KEY_PL_UPDATE_EVENT_LISTENER, new lg.l());
            bundle.putInt("api_sdk_version", 7421);
            com.byazt.ze.eb ebVar = (com.byazt.ze.eb) com.byazt.zx.l.st("boost");
            if (ebVar != null) {
                obj = ebVar.getInitialInstance(bundle);
                str = null;
            } else {
                str = "service null";
                obj = null;
            }
            if (obj == null) {
                if (str == null) {
                    str = "getNewInstance null";
                }
                re.st(4206, str, false, null, null);
            }
            return new com.byazt.ip.k((Function) obj);
        } catch (Throwable th) {
            re.st(4206, th.getMessage(), false, null, th);
            com.byazt.ip.re.eb("_tt_ad_sdk_", "Get direct initializer failed", th);
            return null;
        }
    }

    @Override // com.byazt.ip.st
    public boolean ix(Context context, AdConfig adConfig, TTAdSdk.InitCallback initCallback) {
        super.ix(context, adConfig, initCallback);
        this.k = mi.st("duration");
        boolean z = false;
        try {
            if (LiveProcessUtils.inLiveProcess(TTAppContextHolder.getContext()).booleanValue()) {
                return false;
            }
        } catch (Exception e) {
            com.byazt.ip.re.ix("_tt_ad_sdk_", e);
        }
        if (com.byazt.ip.eb.st()) {
            ix(com.byazt.n.ix.st().st(false).st(4204).st("Only support >= 7.0").ix());
            return false;
        }
        if (adConfig != null && adConfig.isDebug()) {
            z = true;
        }
        this.mi = z;
        re.st(adConfig);
        return true;
    }

    public boolean k() {
        if (this.eb == null) {
            this.eb = com.byazt.nt.ix.ix(TTAppContextHolder.getContext(), "sp_bidding_opt_libra", 0);
        }
        return this.eb.getInt("_use_pl_", 0) == 1;
    }

    @Override // com.byazt.ip.st
    public com.byazt.sm.l l() {
        return this.dm;
    }

    @Override // com.byazt.ip.st
    public void st(Result result) {
        super.st(result);
        re.st();
    }

    @Override // com.byazt.ip.st
    public void ix(Context context, final com.byazt.n.l lVar) {
        com.byazt.ip.re.l("_tt_ad_sdk_", "async init");
        this.k.ix("wait_asyn_cost");
        lg.st(TTAppContextHolder.getContext()).st(new EventListener() { // from class: com.byazt.nt.m.2
            @Override // com.bykv.vk.openvk.api.proto.EventListener
            public ValueSet onEvent(int i, Result result) {
                if (i == 0) {
                    if (!result.isSuccess() || m.this.l != null) {
                        com.byazt.ip.re.k("_tt_ad_sdk_", "failed event");
                        return null;
                    }
                    com.byazt.ip.re.k("_tt_ad_sdk_", "from event");
                    m.this.k.ix("wait_pl_install");
                    m mVar = m.this;
                    mVar.st(mVar.k, lVar);
                    return null;
                }
                if (i != 1 || !result.isSuccess() || m.this.l != null || lVar == null) {
                    return null;
                }
                m.this.k = mi.st("duration");
                lVar.st(1, SystemClock.elapsedRealtime());
                return null;
            }
        });
        if (!com.byazt.ee.l.ix() && !st(context)) {
            com.byazt.ip.re.k("_tt_ad_sdk_", "no pl");
        } else {
            com.byazt.ip.re.k("_tt_ad_sdk_", "start pl load");
            st(this.k, lVar);
        }
    }

    @Override // com.byazt.ip.st
    public boolean st(Context context, com.byazt.n.l lVar) {
        if (st(context) && k()) {
            com.byazt.ip.re.l("_tt_ad_sdk_", "use pl Init");
            return false;
        }
        if (com.byazt.ee.l.ix()) {
            com.byazt.ip.re.eb("_tt_ad_sdk_", "this device does not support arm64-v8a abi");
            return false;
        }
        if (this.ix != null) {
            this.re = true;
            st(this.ix.getManager(), false);
            this.ix.init(context, lVar.ix());
            return false;
        }
        ix(com.byazt.n.ix.st().st(false).st(4206).ix());
        return true;
    }

    @com.byazt.od.st(st = {0, 1, 1028, 1377})
    public class ix implements Function<SparseArray<Object>, Object> {
        private ix() {
        }

        public ValueSet st(int i, Result result) {
            com.byazt.ip.re.l("bstsdk", "Load p_init: " + result.code() + ", message: " + result.message());
            if (!result.isSuccess()) {
                re.st(result.code(), result.message(), true ^ m.this.re, null, null);
            } else if (m.this.l != null) {
                if (m.this.re && m.this.ix != null && m.this.ix.isInitSuccess()) {
                    m mVar = m.this;
                    mVar.st(mVar.ix.getManager(), result);
                }
                m mVar2 = m.this;
                mVar2.ix = mVar2.l;
                m mVar3 = m.this;
                mVar3.st(mVar3.ix.getManager(), true);
            }
            if (!m.this.re) {
                m.this.ix(result);
            }
            if (result.isSuccess()) {
                if (m.this.l != null) {
                    m.this.re();
                }
                eb.st();
            }
            return null;
        }

        @Override // java.util.function.Function
        /* renamed from: st, reason: merged with bridge method [inline-methods] */
        public Object apply(SparseArray<Object> sparseArray) {
            if (sparseArray == null) {
                return null;
            }
            ValueSet ix = com.byazt.n.l.st(sparseArray).ix();
            int intValue = ix.intValue(-99999987);
            SparseArray sparseArray2 = (SparseArray) ix.objectValue(-99999979, SparseArray.class);
            if (sparseArray2 != null) {
                ValueSet ix2 = com.byazt.n.l.st((SparseArray<Object>) sparseArray2).ix();
                st(intValue, com.byazt.n.ix.st().st(ix2.intValue(-999900)).st(ix2.stringValue(-999901)).st(ix2.booleanValue(-999903)).st(com.byazt.n.l.st((SparseArray<Object>) ix2.objectValue(-999902, SparseArray.class)).ix()).ix());
            }
            return null;
        }
    }

    @Override // com.byazt.ip.st
    public st.l ix() {
        return st;
    }

    @Override // com.byazt.ip.st
    public boolean st() {
        return (com.byazt.ip.eb.st() || this.ix == null || !this.ix.isInitSuccess()) ? false : true;
    }

    private boolean st(Context context) {
        return com.byazt.nt.ix.k(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Function<SparseArray<Object>, Object> st(int i) {
        if (i == 2) {
            return com.byazt.ux.l.st();
        }
        if (i == 3) {
            return com.byazt.iw.l.st(TTAppContextHolder.getContext());
        }
        if (i != 4) {
            return null;
        }
        return com.byazt.kq.st.st();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(mi miVar, com.byazt.n.l lVar) {
        if (this.l == null || !this.l.isInitSuccess()) {
            com.byazt.n.l st2 = com.byazt.n.l.st(lVar.ix().sparseArray());
            st2.st(15, new ix());
            try {
                if (this.l == null) {
                    synchronized (l.class) {
                        try {
                            if (this.l == null) {
                                Initializer st3 = l.st.st(miVar);
                                this.l = st3;
                                st(st3, miVar, st2);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } catch (Exception e) {
                re.st(e instanceof k ? ((k) e).st() : 4206, e.getMessage(), true, miVar, e);
                if (this.re) {
                    return;
                }
                ix(com.byazt.n.ix.st().st(false).st(4206).st(e.getMessage()).ix());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(Manager manager, Result result) {
        if (manager == null || !(manager instanceof com.byazt.ip.l)) {
            return;
        }
        Function<SparseArray<Object>, Object> st2 = ((com.byazt.ip.l) manager).st(1);
        if (st2 instanceof Function) {
            st2.apply(com.byazt.n.l.st(1).st(-99999987, 16).st(-99999985, Void.class).st(17, true).st(21, result.values() == null ? null : result.values().sparseArray()).ix().sparseArray());
        }
    }

    private <T> T st(Class<T> cls, int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("action", i);
        return (T) ix().getExtra(cls, bundle);
    }

    private static void st(Initializer initializer, mi miVar, com.byazt.n.l lVar) throws k {
        if (initializer != null) {
            try {
                miVar.st();
                JSONObject jSONObject = new JSONObject();
                miVar.st(jSONObject, 20L);
                jSONObject.put("zeus", lg.st(TTAppContextHolder.getContext()).st());
                lVar.st(17, com.byazt.gc.st.st().ix());
                v vVar = v.ix;
                lVar.st(20, vVar.lg());
                lVar.st(19, vVar.m());
                lVar.st(21, vVar.sl());
                lVar.st(22, new com.byazt.zx.l());
                initializer.init(TTAppContextHolder.getContext(), lVar.st(9, jSONObject).ix());
                if (TTAppContextHolder.getContext() != null) {
                    Zeus.hookHuaWeiVerifier((Application) TTAppContextHolder.getContext().getApplicationContext());
                }
                com.byazt.ip.re.ix("_tt_ad_sdk_", "Initialized done");
                return;
            } catch (Exception e) {
                Zeus.unInstallPlugin("com.byted.pangle");
                throw new k(4207, "Init error", e);
            }
        }
        throw new k(TTAdConstant.INIT_FAILED_CREATE_INITIALIZER_FAILED, "initializer null");
    }
}
