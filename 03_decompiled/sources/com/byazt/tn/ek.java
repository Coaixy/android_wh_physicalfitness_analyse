package com.byazt.tn;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.text.TextUtils;
import android.widget.Toast;
import com.byazt.bgw.gi;
import com.byazt.bk.IDownloadHttpService;
import com.byazt.hv.z;
import com.byazt.iv.uh;
import com.byazt.juy.DownloaderBuilder;
import com.byazt.lkz.ix;
import com.byazt.qjk.DownloadController;
import com.byazt.qjk.DownloadEventConfig;
import com.byazt.qjk.DownloadModel;
import com.byazt.suh.IDownloadButtonClickListener;
import com.byazt.suh.jf;
import com.byazt.suh.q;
import com.byazt.tn.ax;
import com.byazt.tn.l;
import com.byazt.vr.st;
import com.byazt.yon.DownloadInfo;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.huawei.hms.framework.common.BundleUtil;
import com.huawei.openalliance.ad.constant.ba;
import com.huawei.openalliance.ad.constant.x;
import com.umeng.commonsdk.framework.UMModuleRegister;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 290, 185})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ek {
    public static com.byazt.pll.ix dm;
    public static com.byazt.tn.k l;
    public static final com.byazt.ajn.st lg;
    public static Map<Integer, l.st> mi;
    public static Context re;
    public static volatile String st;
    public static final AtomicBoolean k = new AtomicBoolean(false);
    public static final AtomicBoolean eb = new AtomicBoolean(false);
    public static boolean ix = true;

    @com.byazt.od.st(st = {0, 1, 290, 588})
    public static class ix implements com.byazt.suh.mi {
        private void l(com.byazt.lkz.l lVar) {
            if (lVar == null) {
                return;
            }
            Object sl = lVar.sl();
            dm ix = dm.st().st(lVar.ix()).ix(lVar.dm()).st(sl instanceof JSONObject ? (JSONObject) sl : null).ix(lVar.l());
            boolean z = "download_notification".equals(lVar.ix()) || "landing_h5_download_ad_button".equals(lVar.ix());
            if (ek.mi() != null) {
                ek.mi().st(ix, z);
            }
        }

        @Override // com.byazt.suh.mi
        public void ix(com.byazt.lkz.l lVar) {
            st(lVar, false);
            l(lVar);
        }

        @Override // com.byazt.suh.mi
        public void st(com.byazt.lkz.l lVar) {
            st(lVar, true);
        }

        private void st(com.byazt.lkz.l lVar, boolean z) {
            mi ix;
            if (ek.mi() == null || (ix = ek.mi().ix()) == null || lVar == null) {
                return;
            }
            if (ix.st() && ek.mi().st(lVar.toString())) {
                return;
            }
            if (z) {
                ek.ix(lVar);
            } else {
                ek.ix(lVar);
            }
        }
    }

    @com.byazt.od.st(st = {0, 1, 290, 2332})
    public static class k implements com.byazt.suh.lg {
        @Override // com.byazt.suh.lg
        public void st(Activity activity, int i, String[] strArr, int[] iArr) {
        }

        @Override // com.byazt.suh.lg
        public void st(Activity activity, String[] strArr, final jf jfVar) {
            if (ek.mi() != null) {
                ek.mi().st(activity, strArr, new com.byazt.tn.re() { // from class: com.byazt.tn.ek.k.1
                    @Override // com.byazt.tn.re
                    public void st() {
                        jf jfVar2 = jfVar;
                        if (jfVar2 != null) {
                            jfVar2.st();
                        }
                    }

                    @Override // com.byazt.tn.re
                    public void st(String str) {
                        jf jfVar2 = jfVar;
                        if (jfVar2 != null) {
                            jfVar2.st(str);
                        }
                    }
                });
            }
        }

        @Override // com.byazt.suh.lg
        public boolean st(Context context, String str) {
            if (ek.mi() != null) {
                return ek.mi().st(context, str);
            }
            return false;
        }
    }

    @com.byazt.od.st(st = {0, 1, 290, 661})
    public static class re implements IDownloadHttpService {
        @Override // com.byazt.bk.IDownloadHttpService
        public com.byazt.bk.lg downloadWithConnection(int i, String str, List<com.byazt.yon.l> list) throws IOException {
            final ax.st st = ax.st(str, list);
            if (st != null) {
                return new com.byazt.bk.lg() { // from class: com.byazt.tn.ek.re.1
                    @Override // com.byazt.bk.mi
                    public int ix() {
                        return st.l;
                    }

                    @Override // com.byazt.bk.lg
                    public void k() {
                        try {
                            st.k.disconnect();
                        } catch (Exception unused) {
                        }
                    }

                    @Override // com.byazt.bk.mi
                    public void l() {
                    }

                    @Override // com.byazt.bk.lg
                    public InputStream st() {
                        return st.st;
                    }

                    @Override // com.byazt.bk.mi
                    public String st(String str2) {
                        Map<String, String> map = st.ix;
                        if (map != null) {
                            return map.get(str2);
                        }
                        return null;
                    }
                };
            }
            return null;
        }
    }

    static {
        try {
            st = com.byazt.nt.ix.st(getContext(), Environment.DIRECTORY_DOWNLOADS).getPath();
        } catch (Throwable unused) {
        }
        lg = new com.byazt.ajn.st() { // from class: com.byazt.tn.ek.8
            @Override // com.byazt.ajn.st
            public void st(DownloadInfo downloadInfo, String str) {
                ek.l(str);
            }
        };
    }

    private static boolean dm() {
        return UMModuleRegister.INNER.equals(z.dm);
    }

    private static Context getContext() {
        Context context = re;
        return context == null ? com.byazt.hv.jf.getContext() : context;
    }

    public static Map<Integer, l.st> k() {
        return mi;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void l(String str) {
        com.byazt.js.ix st2;
        JSONObject mi2;
        if (TextUtils.isEmpty(str) || (st2 = com.byazt.bgu.re.st().st(str)) == null || (mi2 = st2.mi()) == null || mi() == null) {
            return;
        }
        mi().st(mi2, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static JSONObject lg() {
        try {
            com.byazt.tn.k mi2 = mi();
            if (mi2 != null) {
                JSONObject st2 = mi2.st();
                if (st2.optInt("enable_app_install_receiver", 1) == 0) {
                    st2.put("enable_app_install_receiver", 0);
                }
                return st2;
            }
        } catch (Exception unused) {
        }
        return new JSONObject();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.byazt.tn.k mi() {
        if (l == null) {
            l = t.k();
        }
        return l;
    }

    @com.byazt.od.st(st = {0, 1, 290, 672})
    public static class st implements com.byazt.suh.m {
        private st() {
        }

        @Override // com.byazt.suh.m
        public boolean ix(DownloadModel downloadModel, DownloadInfo downloadInfo) {
            com.byazt.tn.k mi = ek.mi();
            if (mi != null) {
                return mi.ix(downloadModel, downloadInfo);
            }
            return false;
        }

        @Override // com.byazt.suh.m
        public boolean st(DownloadModel downloadModel, DownloadInfo downloadInfo) {
            com.byazt.tn.k mi = ek.mi();
            if (mi != null) {
                return mi.st(downloadModel, downloadInfo);
            }
            return false;
        }

        @Override // com.byazt.suh.m
        public boolean st(DownloadModel downloadModel) {
            com.byazt.tn.k mi = ek.mi();
            if (mi != null) {
                return mi.st(downloadModel);
            }
            return false;
        }
    }

    public static com.byazt.mk.m ix() {
        st(getContext());
        return com.byazt.mk.m.st(getContext());
    }

    public static void st(com.byazt.pll.ix ixVar) {
        dm = ixVar;
    }

    @com.byazt.od.st(st = {0, 1, 290, 2331})
    public static class l implements com.byazt.suh.dm {
        private l() {
        }

        @Override // com.byazt.suh.dm
        public void st(String str, String str2, Map<String, Object> map, final q qVar) {
            str.hashCode();
            int i = 0;
            if (!str.equals("GET") && str.equals("POST")) {
                i = 1;
            }
            if (ek.mi() != null) {
                ek.mi().st(i, str2, map, new com.byazt.tn.eb() { // from class: com.byazt.tn.ek.l.1
                    @Override // com.byazt.tn.eb
                    public void st(String str3) {
                        q qVar2 = qVar;
                        if (qVar2 != null) {
                            qVar2.st(str3);
                        }
                    }

                    @Override // com.byazt.tn.eb
                    public void st(Throwable th) {
                        q qVar2 = qVar;
                        if (qVar2 != null) {
                            qVar2.st(th);
                        }
                    }
                });
            }
        }

        @Override // com.byazt.suh.dm
        public void st(String str, byte[] bArr, String str2, int i, final q qVar) {
            if (ek.mi() != null) {
                ek.mi().st(str, bArr, str2, new com.byazt.tn.eb() { // from class: com.byazt.tn.ek.l.2
                    @Override // com.byazt.tn.eb
                    public void st(String str3) {
                        q qVar2 = qVar;
                        if (qVar2 != null) {
                            qVar2.st(str3);
                        }
                    }

                    @Override // com.byazt.tn.eb
                    public void st(Throwable th) {
                        q qVar2 = qVar;
                        if (qVar2 != null) {
                            qVar2.st(th);
                        }
                    }
                });
            }
        }
    }

    public static com.byazt.pll.ix st() {
        return dm;
    }

    @com.byazt.od.st(st = {0, 1, 290, MediaPlayer.MEDIA_PLAYER_OPTION_NETWORK_RECONNECT_COUNT})
    public static class eb implements com.byazt.suh.t {
        public final WeakReference<Context> st;

        public eb(Context context) {
            this.st = new WeakReference<>(context);
        }

        private com.byazt.tn.st l(final com.byazt.lkz.ix ixVar) {
            return com.byazt.tn.st.st().st(ixVar.ix).ix(ixVar.l).k(ixVar.eb).l(ixVar.k).st(ixVar.mi).st(new com.byazt.tn.ix() { // from class: com.byazt.tn.ek.eb.2
                @Override // com.byazt.tn.ix
                public void ix(DialogInterface dialogInterface) {
                    ix.InterfaceC0206ix interfaceC0206ix = ixVar.dm;
                    if (interfaceC0206ix != null) {
                        try {
                            interfaceC0206ix.ix(dialogInterface);
                        } catch (Exception e) {
                            com.byazt.hd.ax.st(e);
                        }
                    }
                }

                @Override // com.byazt.tn.ix
                public void l(DialogInterface dialogInterface) {
                    ix.InterfaceC0206ix interfaceC0206ix = ixVar.dm;
                    if (interfaceC0206ix != null) {
                        interfaceC0206ix.l(dialogInterface);
                    }
                }

                @Override // com.byazt.tn.ix
                public void st(DialogInterface dialogInterface) {
                    ix.InterfaceC0206ix interfaceC0206ix = ixVar.dm;
                    if (interfaceC0206ix != null) {
                        interfaceC0206ix.st(dialogInterface);
                    }
                }
            });
        }

        @Override // com.byazt.suh.t
        public void st(int i, final Context context, DownloadModel downloadModel, final String str, Drawable drawable, int i2) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            try {
                com.byazt.nf.mi.st((Runnable) new com.byazt.id.lg("tt_download_toast") { // from class: com.byazt.tn.ek.eb.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Toast.makeText(context, str, 0).show();
                    }
                });
            } catch (Exception e) {
                com.byazt.hd.ax.k("LibUIFactory", "showToastWithDuration e " + e.getMessage());
            }
        }

        @Override // com.byazt.suh.t
        /* renamed from: st, reason: merged with bridge method [inline-methods] */
        public AlertDialog ix(com.byazt.lkz.ix ixVar) {
            if (ixVar != null && ek.mi() != null) {
                Context context = ixVar.st;
                if (context != null && (context instanceof Activity)) {
                    return ek.mi().st((Activity) ixVar.st, ixVar.m == 1, l(ixVar));
                }
                ek.mi().st(this.st, ixVar.m == 1, l(ixVar));
            }
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean ix(final android.content.Context r6) {
        /*
            r0 = 0
            if (r6 != 0) goto L4
            return r0
        L4:
            android.content.Context r1 = r6.getApplicationContext()
            java.lang.String r2 = r1.getPackageName()
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            if (r3 == 0) goto L14
            java.lang.String r2 = ""
        L14:
            boolean r3 = dm()
            if (r3 == 0) goto L25
            com.byazt.mk.m r3 = com.byazt.mk.m.st(r1)     // Catch: java.lang.Throwable -> L25
            java.lang.String r4 = "pangolin"
            com.byazt.lsb.st r3 = r3.st(r4)     // Catch: java.lang.Throwable -> L25
            goto L2d
        L25:
            com.byazt.mk.m r3 = com.byazt.mk.m.st(r1)
            com.byazt.lsb.st r3 = r3.st()
        L2d:
            if (r3 != 0) goto L30
            return r0
        L30:
            com.byazt.lkz.st$st r0 = new com.byazt.lkz.st$st
            r0.<init>()
            java.lang.String r4 = "143"
            com.byazt.lkz.st$st r0 = r0.ix(r4)
            java.lang.String r4 = "open_news"
            com.byazt.lkz.st$st r0 = r0.st(r4)
            java.lang.String r4 = com.byazt.hv.z.eb
            com.byazt.lkz.st$st r0 = r0.l(r4)
            int r4 = com.byazt.hv.z.k
            java.lang.String r4 = java.lang.String.valueOf(r4)
            com.byazt.lkz.st$st r0 = r0.k(r4)
            com.byazt.lkz.st r0 = r0.st()
            com.byazt.tn.ek$k r4 = new com.byazt.tn.ek$k
            r4.<init>()
            com.byazt.lsb.st r3 = r3.st(r4)
            com.byazt.tn.ek$ix r4 = new com.byazt.tn.ek$ix
            r4.<init>()
            com.byazt.lsb.st r3 = r3.st(r4)
            com.byazt.tn.ek$eb r4 = new com.byazt.tn.ek$eb
            r4.<init>(r1)
            com.byazt.lsb.st r3 = r3.st(r4)
            com.byazt.tn.ek$l r4 = new com.byazt.tn.ek$l
            r5 = 0
            r4.<init>()
            com.byazt.lsb.st r3 = r3.st(r4)
            com.byazt.tn.ek$5 r4 = new com.byazt.tn.ek$5
            r4.<init>()
            com.byazt.lsb.st r3 = r3.st(r4)
            com.byazt.tn.ek$4 r4 = new com.byazt.tn.ek$4
            r4.<init>()
            com.byazt.lsb.st r6 = r3.st(r4)
            com.byazt.tn.ek$3 r3 = new com.byazt.tn.ek$3
            r3.<init>()
            com.byazt.lsb.st r6 = r6.st(r3)
            com.byazt.tn.ek$st r3 = new com.byazt.tn.ek$st
            r3.<init>()
            com.byazt.lsb.st r6 = r6.st(r3)
            com.byazt.tn.ek$2 r3 = new com.byazt.tn.ek$2
            r3.<init>()
            com.byazt.lsb.st r6 = r6.st(r3)
            com.byazt.lsb.st r6 = r6.st(r0)
            com.byazt.tn.ek$1 r0 = new com.byazt.tn.ek$1
            r0.<init>()
            com.byazt.lsb.st r6 = r6.st(r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r2)
            java.lang.String r2 = ".TTFileProvider"
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            com.byazt.lsb.st r6 = r6.st(r0)
            org.json.JSONObject r0 = lg()
            com.byazt.juy.DownloaderBuilder r0 = st(r1, r0)
            com.byazt.lsb.st r6 = r6.st(r0)
            r6.st()
            com.byazt.cvx.st.st()
            java.lang.String r6 = com.byazt.hv.z.dm
            java.lang.String r0 = "internal"
            boolean r6 = r6.equals(r0)
            r0 = 1
            if (r6 != 0) goto L106
            com.byazt.mk.m r6 = com.byazt.mk.m.st(r1)
            com.byazt.etv.st r6 = r6.k()
            r6.st(r0)
            com.byazt.mk.m r6 = com.byazt.mk.m.st(r1)
            com.byazt.ajn.st r1 = com.byazt.tn.ek.lg
            r6.st(r1)
            com.byazt.hx.k r6 = com.byazt.hx.k.v()
            com.byazt.tn.ek$6 r1 = new com.byazt.tn.ek$6
            r1.<init>()
            r6.st(r1)
        L106:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.tn.ek.ix(android.content.Context):boolean");
    }

    public static void st(Context context) {
        if (context == null) {
            context = com.byazt.hv.jf.getContext();
        }
        if (context == null) {
            return;
        }
        String ix2 = com.byazt.hd.q.ix(context);
        if (ix2 != null && ix2.contains(":downloader") && z.k >= 7000) {
            com.byazt.juy.l.st(new re());
        }
        AtomicBoolean atomicBoolean = k;
        if (!atomicBoolean.get()) {
            synchronized (ek.class) {
                try {
                    if (!atomicBoolean.get()) {
                        re = context.getApplicationContext();
                        if (mi() != null) {
                            String st2 = mi().st(ix);
                            if (!TextUtils.isEmpty(st2)) {
                                st = st2;
                            }
                        }
                        atomicBoolean.set(ix(re));
                    }
                } finally {
                }
            }
        }
        if (atomicBoolean.get()) {
            AtomicBoolean atomicBoolean2 = eb;
            if (atomicBoolean2.compareAndSet(false, true)) {
                if ((mi() != null ? mi().ix() : null) == null) {
                    atomicBoolean2.set(false);
                }
            }
        }
    }

    public static void l() {
        ix().mi();
        if (mi() != null) {
            mi().ix(st);
        }
    }

    public static void st(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        st = str;
    }

    public static boolean st(Context context, Uri uri, DownloadModel downloadModel, DownloadEventConfig downloadEventConfig, DownloadController downloadController, IDownloadButtonClickListener iDownloadButtonClickListener) {
        return ix().eb().st(context, uri, downloadModel, downloadEventConfig, downloadController, iDownloadButtonClickListener);
    }

    public static boolean st(Context context, Uri uri, DownloadModel downloadModel, DownloadEventConfig downloadEventConfig, DownloadController downloadController) {
        return ix().eb().st(context, uri, downloadModel, downloadEventConfig, downloadController);
    }

    public static boolean st(Uri uri) {
        return com.byazt.ht.m.st(uri);
    }

    public static void st(int i) {
        Map<Integer, l.st> map = mi;
        if (map != null) {
            map.remove(Integer.valueOf(i));
        }
    }

    public static void st(int i, l.st stVar) {
        if (stVar != null) {
            if (mi == null) {
                mi = Collections.synchronizedMap(new WeakHashMap());
            }
            mi.put(Integer.valueOf(i), stVar);
        }
    }

    public static boolean st(String str, String str2, JSONObject jSONObject, Object obj) {
        Map<Integer, l.st> k2;
        boolean z = false;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && jSONObject != null && (k2 = k()) != null) {
            for (Map.Entry<Integer, l.st> entry : k2.entrySet()) {
                int intValue = entry.getKey().intValue();
                l.st value = entry.getValue();
                if (value != null) {
                    boolean st2 = value.st(intValue, jSONObject.toString(), str, str2, obj);
                    if (!z && !st2) {
                        z = true;
                    }
                }
            }
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static JSONObject ix(com.byazt.lkz.l lVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(x.cy, lVar.st());
            jSONObject.put("tag", lVar.ix());
            jSONObject.put("label", lVar.l());
            jSONObject.put("isAd", lVar.k());
            jSONObject.put("adId", lVar.eb());
            jSONObject.put("logExtra", lVar.re());
            jSONObject.put("extValue", lVar.mi());
            jSONObject.put("extJson", lVar.dm());
            jSONObject.put("paramsJson", lVar.lg());
            jSONObject.put("eventSource", lVar.v());
            jSONObject.put("extraObject", lVar.sl());
            jSONObject.put("clickTrackUrl", lVar.m());
            jSONObject.put("isV3", lVar.t());
            jSONObject.put("V3EventName", lVar.ax());
            jSONObject.put("V3EventParams", lVar.ek());
        } catch (JSONException e) {
            com.byazt.hd.ax.st(e);
        }
        return jSONObject;
    }

    private static DownloaderBuilder st(Context context, JSONObject jSONObject) {
        return new DownloaderBuilder(context).downloadSetting(new gi() { // from class: com.byazt.tn.ek.7
            @Override // com.byazt.bgw.gi
            public JSONObject st() {
                return ek.lg();
            }
        }).httpService(new re());
    }

    public static boolean st(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            List<DownloadInfo> ix2 = com.byazt.hx.k.v().ix(context);
            if (!ix2.isEmpty()) {
                for (DownloadInfo downloadInfo : ix2) {
                    if (downloadInfo != null && str.equals(downloadInfo.getUrl())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static Bundle st(com.byazt.uo.st stVar, int i) {
        String str;
        boolean z;
        String str2;
        Bundle bundle = new Bundle();
        try {
            if (i == 101) {
                boolean st2 = uh.st(stVar.l());
                String str3 = st2 ? "open" : ba.ah;
                if (st2) {
                    com.byazt.bgu.mi st3 = com.byazt.cvx.lg.st(stVar.l());
                    str2 = st3.getType() + BundleUtil.UNDERLINE_TAG + st3.st() + BundleUtil.UNDERLINE_TAG + st3.ix();
                    bundle.putString("msg", "open ".concat(String.valueOf(str2)));
                    z = true;
                } else {
                    boolean st4 = com.byazt.hx.k.st(re, stVar.k());
                    if (!st4) {
                        str = "cache install";
                        st4 = com.byazt.hx.k.st(re, st(stVar.m(), stVar.lg()));
                    } else {
                        str = "mem install";
                    }
                    String str4 = str;
                    z = st4;
                    str2 = str4;
                    bundle.putString("msg", "install ".concat(String.valueOf(z)));
                }
                com.byazt.ln.eb.st(stVar.mi(), stVar, str3, "media_install", str2, z ? "success" : "failure");
            } else {
                bundle.putString("msg", "event_type:" + i + " not support");
                com.byazt.ln.eb.st(stVar.mi(), stVar, "notSupport_".concat(String.valueOf(i)), "media_install", "error", "failure");
            }
        } catch (Exception e) {
            bundle.putString("msg", e.getMessage());
        }
        return bundle;
    }

    private static int st(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return 0;
        }
        String eb2 = com.byazt.eox.re.eb(String.format("%s_%s", str, str2));
        if (TextUtils.isEmpty(eb2)) {
            return 0;
        }
        return eb2.hashCode();
    }

    public static boolean st(Activity activity, final com.byazt.pll.st stVar) {
        return com.byazt.vr.st.st().st(activity, false, new st.InterfaceC0298st() { // from class: com.byazt.tn.ek.9
            @Override // com.byazt.vr.st.InterfaceC0298st
            public void st() {
                com.byazt.pll.st stVar2 = com.byazt.pll.st.this;
                if (stVar2 != null) {
                    stVar2.st();
                }
            }
        });
    }
}
