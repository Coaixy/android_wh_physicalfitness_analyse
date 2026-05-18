package com.byazt.ip;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Pair;
import android.util.SparseArray;
import com.byazt.gu.TTDownloadField;
import com.bykv.vk.openvk.api.proto.Loader;
import com.bykv.vk.openvk.api.proto.Manager;
import com.bykv.vk.openvk.api.proto.Result;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.AdConfig;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.ExitInstallListener;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.TTAdManager;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.sdk.openadsdk.TTAppContextHolder;
import com.bytedance.sdk.openadsdk.mediation.bridge.init.MediationInitCLassLoader;
import com.huawei.hms.ads.nativead.DetailedCreativeType;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1115, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class st {
    public TTAdSdk.InitCallback st;

    public interface ix<T> {
        void st(T t);
    }

    @com.byazt.od.st(st = {0, 1, 1115, 68})
    public class k implements Function<SparseArray<Object>, Object> {
        private k() {
        }

        @Override // java.util.function.Function
        /* renamed from: st, reason: merged with bridge method [inline-methods] */
        public Object apply(SparseArray<Object> sparseArray) {
            SparseArray sparseArray2;
            if (sparseArray == null || (sparseArray2 = (SparseArray) com.byazt.n.l.st(sparseArray).ix().objectValue(-99999979, SparseArray.class)) == null) {
                return null;
            }
            ValueSet ix = com.byazt.n.l.st((SparseArray<Object>) sparseArray2).ix();
            st.this.ix(com.byazt.n.ix.st().st(ix.intValue(-999900)).st(ix.stringValue(-999901)).st(ix.booleanValue(-999903)).st(com.byazt.n.l.st((SparseArray<Object>) ix.objectValue(-999902, SparseArray.class)).ix()).ix());
            return null;
        }
    }

    @com.byazt.od.st(st = {0, 1, 1115, 69})
    public static abstract class l implements TTAdManager {
        public volatile boolean ix;
        public Map<ix<Manager>, Object> k = new WeakHashMap();
        public volatile boolean l;
        public volatile Manager st;

        @com.byazt.od.st(st = {0, 1, 1115, TTAdConstant.VALUE_CLICK_AREA_SAAS_NORMAL})
        /* renamed from: com.byazt.ip.st$l$1, reason: invalid class name */
        public class AnonymousClass1 extends AbstractC0192st<Loader> {
            public final ix<Manager> ix;
            public final /* synthetic */ SoftReference l;
            public Loader st;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(SoftReference softReference) {
                super();
                this.l = softReference;
                this.ix = new ix<Manager>() { // from class: com.byazt.ip.st.l.1.1
                    @Override // com.byazt.ip.st.ix
                    public void st(Manager manager) {
                        AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                        anonymousClass1.st = manager.createLoader((Context) anonymousClass1.l.get());
                    }
                };
            }

            @Override // com.byazt.ip.st.AbstractC0192st
            public void st(final ix<Loader> ixVar, int i) {
                Loader loader = this.st;
                if (loader != null) {
                    ixVar.st(loader);
                } else {
                    l.this.call(new ix<Manager>() { // from class: com.byazt.ip.st.l.1.2
                        @Override // com.byazt.ip.st.ix
                        public void st(Manager manager) {
                            AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                            l.this.st(anonymousClass1.ix);
                            AnonymousClass1 anonymousClass12 = AnonymousClass1.this;
                            anonymousClass12.st = manager.createLoader((Context) anonymousClass12.l.get());
                            ixVar.st(AnonymousClass1.this.st);
                        }
                    }, i + 10000);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void call(final ix<Manager> ixVar, final int i) {
            if (com.byazt.ip.eb.st()) {
                return;
            }
            if (this.st == null) {
                if (!this.ix && i > 10000) {
                    throw new IllegalStateException("广告SDK未Ready, 请在load(请求广告）之前，先调用init and start方法，以避免无法请求广告");
                }
                com.byazt.gc.st.st().st(new Runnable() { // from class: com.byazt.ip.st.l.7
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            if (l.this.st != null) {
                                ixVar.st(l.this.st);
                                return;
                            }
                            re.k("_tt_ad_sdk_", "Not ready, no manager: " + i);
                        } catch (Throwable th) {
                            re.k("_tt_ad_sdk_", "Unexpected manager call error: " + th.getMessage());
                            l.this.st(th);
                        }
                    }
                });
                return;
            }
            try {
                ixVar.st(this.st);
            } catch (Throwable th) {
                re.k("_tt_ad_sdk_", "Unexpected manager call error: " + th.getMessage());
                st(th);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static <T> T ix(Manager manager, Class<T> cls, Bundle bundle) {
            Function<SparseArray<Object>, Object> st;
            if (com.byazt.ip.eb.st()) {
                return null;
            }
            SparseArray<Object> sparseArray = com.byazt.n.l.st(3).st(9, cls).st(10, bundle).st(-99999987, 6).st(-99999985, cls).ix().sparseArray();
            if (!(manager instanceof com.byazt.ip.l) || (st = ((com.byazt.ip.l) manager).st(1)) == null) {
                return null;
            }
            return (T) st.apply(sparseArray);
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdManager
        public TTAdNative createAdNative(Context context) {
            if (com.byazt.ip.eb.st()) {
                return null;
            }
            return new eb(new AnonymousClass1(new SoftReference(context))).st();
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdManager
        public String getBiddingToken(AdSlot adSlot) {
            return getBiddingToken(adSlot, false, adSlot.getAdType() > 0 ? adSlot.getAdType() : adSlot.getNativeAdType());
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdManager
        public <T> T getExtra(final Class<T> cls, final Bundle bundle) {
            if (com.byazt.ip.eb.st()) {
                return null;
            }
            if (this.st != null) {
                return (T) ix(this.st, cls, bundle);
            }
            call(new ix<Manager>() { // from class: com.byazt.ip.st.l.4
                @Override // com.byazt.ip.st.ix
                public void st(Manager manager) {
                    l.ix(l.this.st, cls, bundle);
                }
            }, 6);
            return null;
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdManager
        public String getPluginVersion() {
            return this.st != null ? this.st.values().stringValue(12) : "";
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdManager
        public String getSDKVersion() {
            return "7.4.2.1";
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdManager
        public int getThemeStatus() {
            if (this.st != null) {
                return this.st.values().intValue(11);
            }
            return 0;
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdManager
        public Bundle handleEvent(Bundle bundle) {
            Function<SparseArray<Object>, Object> st;
            ValueSet ix = com.byazt.n.l.st().st(20, bundle).st(-99999987, 19).st(-99999985, Bundle.class).ix();
            if ((this.st instanceof com.byazt.ip.l) && (st = ((com.byazt.ip.l) this.st).st(1)) != null) {
                Object apply = st.apply(ix.sparseArray());
                if (apply instanceof Bundle) {
                    return (Bundle) apply;
                }
            }
            return null;
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdManager
        public void register(final Object obj) {
            if (com.byazt.ip.eb.st()) {
                return;
            }
            call(new ix<Manager>() { // from class: com.byazt.ip.st.l.2
                @Override // com.byazt.ip.st.ix
                public void st(Manager manager) {
                    Function<SparseArray<Object>, Object> st;
                    SparseArray<Object> sparseArray = com.byazt.n.l.st(2).st(8, l.this.st(obj)).st(-99999987, 4).st(-99999985, Void.class).ix().sparseArray();
                    if (!(manager instanceof com.byazt.ip.l) || (st = ((com.byazt.ip.l) manager).st(1)) == null) {
                        return;
                    }
                    st.apply(sparseArray);
                }
            }, 4);
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdManager
        public void requestPermissionIfNecessary(final Context context) {
            if (com.byazt.ip.eb.st()) {
                return;
            }
            call(new ix<Manager>() { // from class: com.byazt.ip.st.l.5
                @Override // com.byazt.ip.st.ix
                public void st(Manager manager) {
                    Function<SparseArray<Object>, Object> st;
                    SparseArray<Object> sparseArray = com.byazt.n.l.st(2).st(7, context).st(-99999987, 3).st(-99999985, Void.class).ix().sparseArray();
                    if (!(manager instanceof com.byazt.ip.l) || (st = ((com.byazt.ip.l) manager).st(1)) == null) {
                        return;
                    }
                    st.apply(sparseArray);
                }
            }, 3);
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdManager
        public void setThemeStatus(final int i) {
            if (com.byazt.ip.eb.st()) {
                return;
            }
            call(new ix<Manager>() { // from class: com.byazt.ip.st.l.6
                @Override // com.byazt.ip.st.ix
                public void st(Manager manager) {
                    Function<SparseArray<Object>, Object> st;
                    ValueSet ix = com.byazt.n.l.st().st(11, i).st(-99999987, 1).st(-99999985, Void.class).ix();
                    if (!(manager instanceof com.byazt.ip.l) || (st = ((com.byazt.ip.l) manager).st(1)) == null) {
                        return;
                    }
                    st.apply(ix.sparseArray());
                }
            }, 1);
        }

        public Object st(Object obj) {
            return obj;
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdManager
        public boolean tryShowInstallDialogWhenExit(Activity activity, ExitInstallListener exitInstallListener) {
            if (com.byazt.ip.eb.st()) {
                return false;
            }
            HashMap hashMap = new HashMap();
            hashMap.put("activity", activity);
            hashMap.put(TTDownloadField.TT_EXIT_INSTALL_LISTENER, new com.byazt.hg.st(exitInstallListener));
            Object apply = com.byazt.iw.l.st(TTAppContextHolder.getContext()).apply(com.byazt.n.l.st(2).st(0, hashMap).st(-99999987, 0).st(-99999985, Boolean.class).ix().sparseArray());
            if (apply == null) {
                return false;
            }
            return ((Boolean) apply).booleanValue();
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdManager
        public void unregister(final Object obj) {
            if (com.byazt.ip.eb.st()) {
                return;
            }
            call(new ix<Manager>() { // from class: com.byazt.ip.st.l.3
                @Override // com.byazt.ip.st.ix
                public void st(Manager manager) {
                    Function<SparseArray<Object>, Object> st;
                    Object obj2 = obj;
                    if (com.byazt.pj.ix.st(obj2)) {
                        obj2 = new com.byazt.pj.ix(obj);
                    }
                    SparseArray<Object> sparseArray = com.byazt.n.l.st(2).st(8, obj2).st(-99999987, 5).st(-99999985, Void.class).ix().sparseArray();
                    if (!(manager instanceof com.byazt.ip.l) || (st = ((com.byazt.ip.l) manager).st(1)) == null) {
                        return;
                    }
                    st.apply(sparseArray);
                }
            }, 5);
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdManager
        public String getBiddingToken(AdSlot adSlot, boolean z, int i) {
            Function<SparseArray<Object>, Object> st;
            if (com.byazt.ip.eb.st()) {
                return null;
            }
            if (i <= 0) {
                i = adSlot.getAdType() > 0 ? adSlot.getAdType() : adSlot.getNativeAdType();
            }
            ValueSet ix = com.byazt.n.l.st(com.byazt.hl.ix.st(adSlot)).st(13, z).st(14, i).st(-99999987, 2).st(-99999985, String.class).ix();
            if ((this.st instanceof com.byazt.ip.l) && (st = ((com.byazt.ip.l) this.st).st(1)) != null) {
                Object apply = st.apply(ix.sparseArray());
                if (apply instanceof String) {
                    return (String) apply;
                }
            }
            return null;
        }

        public void st(Throwable th) {
        }

        public void st(boolean z) {
            this.ix = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void st(Manager manager, boolean z) {
            if (com.byazt.ip.eb.st()) {
                return;
            }
            this.l = z;
            this.st = manager;
            if (this.st == null || !z) {
                return;
            }
            try {
                Iterator<ix<Manager>> it = this.k.keySet().iterator();
                while (it.hasNext()) {
                    it.next().st(this.st);
                }
            } catch (Exception unused) {
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void st(ix<Manager> ixVar) {
            if (com.byazt.ip.eb.st() || this.l) {
                return;
            }
            this.k.put(ixVar, null);
        }
    }

    @com.byazt.od.st(st = {0, 1, 1115, 230})
    /* renamed from: com.byazt.ip.st$st, reason: collision with other inner class name */
    public static abstract class AbstractC0192st<T> {
        private AbstractC0192st() {
        }

        public abstract void st(ix<T> ixVar, int i);
    }

    public abstract l ix();

    public abstract void ix(Context context, com.byazt.n.l lVar);

    public boolean ix(Context context, AdConfig adConfig, TTAdSdk.InitCallback initCallback) {
        return false;
    }

    public abstract com.byazt.sm.l l();

    public void st(Result result) {
    }

    public abstract boolean st();

    public abstract boolean st(Context context, com.byazt.n.l lVar);

    @com.byazt.od.st(st = {0, 1, 1115, DetailedCreativeType.SMALL_IMG})
    public static class eb extends com.byazt.ia.st {
        public AbstractC0192st<Loader> st;

        public eb(AbstractC0192st<Loader> abstractC0192st) {
            this.st = abstractC0192st;
        }

        private void st(ix<Loader> ixVar, int i) {
            re.ix("_tt_ad_sdk_", "load ad slot type: ".concat(String.valueOf(i)));
            this.st.st(ixVar, i);
        }

        @Override // com.byazt.ia.st
        public void dm(final ValueSet valueSet, final Function<SparseArray<Object>, Object> function) {
            st(new ix<Loader>() { // from class: com.byazt.ip.st.eb.10
                @Override // com.byazt.ip.st.ix
                public void st(Loader loader) {
                    ValueSet valueSet2 = valueSet;
                    loader.load(9, com.byazt.n.l.st(valueSet2 != null ? valueSet2.sparseArray() : new SparseArray<>()).st(2, true).st(1, function).ix(), null);
                }
            }, 9);
        }

        @Override // com.byazt.ia.st
        public void eb(final ValueSet valueSet, final Function<SparseArray<Object>, Object> function) {
            st(new ix<Loader>() { // from class: com.byazt.ip.st.eb.7
                @Override // com.byazt.ip.st.ix
                public void st(Loader loader) {
                    ValueSet valueSet2 = valueSet;
                    loader.load(7, com.byazt.n.l.st(valueSet2 != null ? valueSet2.sparseArray() : new SparseArray<>()).st(1, function).ix(), null);
                }
            }, 7);
        }

        @Override // com.byazt.ia.st
        public void ix(final ValueSet valueSet, final Function<SparseArray<Object>, Object> function) {
            st(new ix<Loader>() { // from class: com.byazt.ip.st.eb.3
                @Override // com.byazt.ip.st.ix
                public void st(Loader loader) {
                    ValueSet valueSet2 = valueSet;
                    loader.load(6, com.byazt.n.l.st(valueSet2 != null ? valueSet2.sparseArray() : new SparseArray<>()).st(1, function).ix(), null);
                }
            }, 6);
        }

        @Override // com.byazt.ia.st
        public void k(final ValueSet valueSet, final Function<SparseArray<Object>, Object> function) {
            st(new ix<Loader>() { // from class: com.byazt.ip.st.eb.5
                @Override // com.byazt.ip.st.ix
                public void st(Loader loader) {
                    ValueSet valueSet2 = valueSet;
                    loader.load(1, com.byazt.n.l.st(valueSet2 != null ? valueSet2.sparseArray() : new SparseArray<>()).st(1, function).ix(), null);
                }
            }, 1);
        }

        @Override // com.byazt.ia.st
        public void l(final ValueSet valueSet, final Function<SparseArray<Object>, Object> function) {
            st(new ix<Loader>() { // from class: com.byazt.ip.st.eb.4
                @Override // com.byazt.ip.st.ix
                public void st(Loader loader) {
                    ValueSet valueSet2 = valueSet;
                    loader.load(9, com.byazt.n.l.st(valueSet2 != null ? valueSet2.sparseArray() : new SparseArray<>()).st(1, function).ix(), null);
                }
            }, 9);
        }

        @Override // com.byazt.ia.st
        public void lg(final ValueSet valueSet, final Function<SparseArray<Object>, Object> function) {
            st(new ix<Loader>() { // from class: com.byazt.ip.st.eb.2
                @Override // com.byazt.ip.st.ix
                public void st(Loader loader) {
                    ValueSet valueSet2 = valueSet;
                    loader.load(1, com.byazt.n.l.st(valueSet2 != null ? valueSet2.sparseArray() : new SparseArray<>()).st(2, true).st(1, function).ix(), null);
                }
            }, 1);
        }

        @Override // com.byazt.ia.st
        public void mi(final ValueSet valueSet, final Function<SparseArray<Object>, Object> function) {
            st(new ix<Loader>() { // from class: com.byazt.ip.st.eb.9
                @Override // com.byazt.ip.st.ix
                public void st(Loader loader) {
                    ValueSet valueSet2 = valueSet;
                    loader.load(5, com.byazt.n.l.st(valueSet2 != null ? valueSet2.sparseArray() : new SparseArray<>()).st(2, true).st(1, function).ix(), null);
                }
            }, 5);
        }

        @Override // com.byazt.ia.st
        public void re(final ValueSet valueSet, final Function<SparseArray<Object>, Object> function) {
            st(new ix<Loader>() { // from class: com.byazt.ip.st.eb.8
                @Override // com.byazt.ip.st.ix
                public void st(Loader loader) {
                    ValueSet valueSet2 = valueSet;
                    loader.load(8, com.byazt.n.l.st(valueSet2 != null ? valueSet2.sparseArray() : new SparseArray<>()).st(1, function).ix(), null);
                }
            }, 8);
        }

        @Override // com.byazt.ia.st
        public void st(final ValueSet valueSet, final Function<SparseArray<Object>, Object> function) {
            st(new ix<Loader>() { // from class: com.byazt.ip.st.eb.1
                @Override // com.byazt.ip.st.ix
                public void st(Loader loader) {
                    ValueSet valueSet2 = valueSet;
                    loader.load(5, com.byazt.n.l.st(valueSet2 != null ? valueSet2.sparseArray() : new SparseArray<>()).st(1, function).ix(), null);
                }
            }, 5);
        }

        @Override // com.byazt.ia.st
        public void st(final ValueSet valueSet, final Function<SparseArray<Object>, Object> function, final int i) {
            st(new ix<Loader>() { // from class: com.byazt.ip.st.eb.6
                @Override // com.byazt.ip.st.ix
                public void st(Loader loader) {
                    ValueSet valueSet2 = valueSet;
                    loader.load(3, com.byazt.n.l.st(valueSet2 != null ? valueSet2.sparseArray() : new SparseArray<>()).st(3, i).st(1, function).ix(), null);
                }
            }, 3);
        }

        @Override // com.byazt.ia.st
        public Pair<Integer, String> st(Exception exc) {
            re.k("_tt_ad_sdk_", "Load ad failed: " + exc.getMessage());
            if ((exc instanceof IllegalStateException) && "广告SDK未Ready, 请在load(请求广告）之前，先调用init and start方法，以避免无法请求广告".equals(exc.getMessage())) {
                return new Pair<>(4208, exc.getMessage());
            }
            return new Pair<>(Integer.valueOf(TTAdConstant.INIT_FAILED_CREATE_INVOKE_FAILED), "Load ad failed: " + exc.getMessage());
        }
    }

    public void ix(Result result) {
        st(result);
        if (result.isSuccess()) {
            re.ix("_tt_ad_sdk_", "init sdk success ");
            TTAdSdk.InitCallback initCallback = this.st;
            if (initCallback != null) {
                initCallback.success();
            }
        } else {
            re.eb("_tt_ad_sdk_", "int sdk failed, code: " + result.code() + ", message: " + result.message());
            TTAdSdk.InitCallback initCallback2 = this.st;
            if (initCallback2 != null) {
                initCallback2.fail(result.code(), result.message() != null ? result.message() : "");
            }
        }
        this.st = null;
    }

    public void st(final Context context, AdConfig adConfig, TTAdSdk.InitCallback initCallback) {
        if (com.byazt.ip.eb.st()) {
            if (initCallback != null) {
                initCallback.fail(4209, "init csj sdk fail, that only support android os >= android 7.0（API-24）");
                return;
            }
            return;
        }
        com.byazt.sm.k.st().st(l());
        if (ix(context, adConfig, initCallback)) {
            this.st = initCallback;
            final com.byazt.n.l st = com.byazt.n.l.st(com.byazt.hl.st.st(adConfig));
            st.st(1, SystemClock.elapsedRealtime());
            st.st(5, "main");
            st.st(4, true);
            st.st(6, 999);
            st.st(10, 7421);
            st.st(11, "7.4.2.1");
            st.st(12, "com.byted.pangle");
            st.st(14, true);
            st.st(16, com.byazt.sm.k.st());
            st.st(17, com.byazt.gc.st.st().ix());
            Thread currentThread = Thread.currentThread();
            st.st(2, currentThread.getName());
            st.st(3, currentThread.getPriority());
            st.st(15, new k());
            st.st(8301, new MediationInitCLassLoader());
            if (!st(context, st)) {
                com.byazt.gc.st.st().st(new Runnable() { // from class: com.byazt.ip.st.1
                    @Override // java.lang.Runnable
                    public void run() {
                        st.this.ix(context, st);
                    }
                });
            }
            ix().st(true);
        }
    }

    public void st(Manager manager, boolean z) {
        re.ix("_tt_ad_sdk_", "update manager");
        ix().st(manager, z);
        ix().register(com.byazt.sm.k.st());
    }
}
