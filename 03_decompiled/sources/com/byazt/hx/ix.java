package com.byazt.hx;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.provider.Settings;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.provider.FontsContractCompat;
import com.byazt.hd.ax;
import com.byazt.juy.Downloader;
import com.byazt.mg.JumpUnknownSourceActivity;
import com.byazt.pw.BaseConstants;
import com.byazt.yah.st;
import com.byazt.yon.DownloadInfo;
import com.byazt.zrc.dm;
import com.hihonor.adsdk.base.g.j.e.a;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.igexin.push.core.b;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import org.json.JSONArray;
import org.json.JSONObject;
import org.videolan.libvlc.RendererDiscoverer;

@com.byazt.od.st(st = {0, 1, 108, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public static l ix = null;
    public static st l = null;
    public static final String st = "ix";

    @com.byazt.od.st(st = {0, 1, 108, 81})
    /* renamed from: com.byazt.hx.ix$1, reason: invalid class name */
    public static class AnonymousClass1 implements InterfaceC0186ix {
        @Override // com.byazt.hx.ix.InterfaceC0186ix
        public boolean st(@NonNull Context context) {
            return ix.k(context);
        }
    }

    @com.byazt.od.st(st = {0, 1, 108, 1306})
    public static class eb implements dm.st {
        public static int ix;
        public static int st;
        public Future<Boolean> dm;
        public final InterfaceC0186ix eb;
        public final Intent k;
        public final Context l;
        public boolean lg = false;
        public final long mi;
        public final Handler re;

        public eb(Context context, Intent intent, int i, InterfaceC0186ix interfaceC0186ix, long j) {
            this.l = context;
            this.k = intent;
            ix = i;
            this.eb = interfaceC0186ix;
            this.re = new com.byazt.zrc.dm(Looper.getMainLooper(), this);
            this.mi = j;
        }

        @Override // com.byazt.zrc.dm.st
        public void st(Message message) {
            if (message != null) {
                int i = message.what;
                if (i == 1) {
                    long j = this.mi;
                    if (j <= 0 || j > 10000) {
                        return;
                    }
                    st = 1;
                    this.dm = com.byazt.juy.l.sl().submit(new k(this.re, this.l, this.eb, this.mi));
                    return;
                }
                if (i == 2) {
                    st = 2;
                    this.re.removeMessages(2);
                    this.re.removeMessages(1);
                    Future<Boolean> future = this.dm;
                    if (future != null) {
                        future.cancel(true);
                    }
                    if (!this.lg && (Build.VERSION.SDK_INT < 29 || com.byazt.yah.st.st().ix())) {
                        Intent intent = this.k;
                        if (intent != null) {
                            ix.ix(this.l, intent);
                        } else {
                            DownloadInfo downloadInfo = Downloader.getInstance(this.l).getDownloadInfo(ix);
                            if (downloadInfo != null && downloadInfo.isDownloadOverStatus()) {
                                com.byazt.hx.l.ix(this.l, ix, false);
                            }
                        }
                        this.lg = true;
                    }
                    ix.ix(ix, this.k == null, ix.st(this.l));
                }
            }
        }
    }

    /* renamed from: com.byazt.hx.ix$ix, reason: collision with other inner class name */
    public interface InterfaceC0186ix {
        boolean st(@NonNull Context context);
    }

    @com.byazt.od.st(st = {0, 1, 108, RendererDiscoverer.Event.ItemAdded})
    public static class k implements Callable<Boolean> {
        public final InterfaceC0186ix ix;
        public final long k;
        public final Handler l;
        public final Context st;

        public k(Handler handler, Context context, InterfaceC0186ix interfaceC0186ix, long j) {
            this.st = context;
            this.ix = interfaceC0186ix;
            this.l = handler;
            this.k = j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public Boolean call() throws Exception {
            InterfaceC0186ix interfaceC0186ix;
            try {
                interfaceC0186ix = this.ix;
            } catch (Throwable unused) {
            }
            if (interfaceC0186ix != null) {
                long j = this.k;
                if (j > 0 && j <= 10000) {
                    Context context = this.st;
                    boolean st = context != null ? interfaceC0186ix.st(context) : false;
                    Message obtain = Message.obtain();
                    if (st) {
                        obtain.what = 2;
                        this.l.sendMessage(obtain);
                    } else {
                        obtain.what = 1;
                        this.l.sendMessageDelayed(obtain, this.k);
                    }
                    return Boolean.FALSE;
                }
            }
            return Boolean.FALSE;
        }
    }

    public interface l {
        void st(DownloadInfo downloadInfo, com.byazt.hx.st stVar);
    }

    @com.byazt.od.st(st = {0, 1, 108, 29})
    public static class st implements st.InterfaceC0315st {
        public final int ix;
        public JSONObject l;
        public final eb st;

        public st(Context context, Intent intent, int i, JSONObject jSONObject, InterfaceC0186ix interfaceC0186ix) {
            this.l = jSONObject;
            int optInt = jSONObject.optInt("query_interval", 1000);
            this.ix = optInt;
            this.st = new eb(context, intent, i, interfaceC0186ix, optInt);
        }

        @Override // com.byazt.yah.st.InterfaceC0315st
        public void ix() {
            if (!this.st.lg) {
                Message obtain = Message.obtain();
                obtain.what = 2;
                this.st.re.sendMessage(obtain);
            }
            com.byazt.yah.st.st().ix(this);
            st unused = ix.l = null;
        }

        @Override // com.byazt.yah.st.InterfaceC0315st
        public void l() {
            int optInt = this.l.optInt("time_out_second", 20);
            Message obtain = Message.obtain();
            obtain.what = 1;
            this.st.re.sendMessage(obtain);
            if (optInt <= 0 || optInt >= 60) {
                return;
            }
            Message obtain2 = Message.obtain();
            obtain2.what = 2;
            this.st.re.sendMessageDelayed(obtain2, optInt * 1000);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @RequiresApi(api = 26)
    public static boolean eb(Context context) {
        if (context == null) {
            return true;
        }
        try {
            return context.getPackageManager().canRequestPackageInstalls();
        } catch (Throwable unused) {
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean k(Context context) {
        if (context == null) {
            return true;
        }
        try {
            return Settings.Secure.getInt(context.getContentResolver(), "install_non_market_apps", 1) > 0;
        } catch (Throwable unused) {
            return true;
        }
    }

    private static boolean ix(Context context, @NonNull DownloadInfo downloadInfo, JSONObject jSONObject, @NonNull com.byazt.hx.st stVar) {
        if (context != null && jSONObject != null) {
            String savePath = downloadInfo.getSavePath();
            if (TextUtils.isEmpty(savePath)) {
                return false;
            }
            stVar.k = "custom";
            com.byazt.sl.st st2 = com.byazt.sl.k.st(context, "custom", jSONObject, downloadInfo);
            if (st2 != null && st2.st()) {
                Intent ix2 = st2.ix();
                if (ix2 == null) {
                    return false;
                }
                if (!st(new File(savePath), downloadInfo, jSONObject)) {
                    stVar.ix = 6;
                } else {
                    if (ix(context, ix2)) {
                        stVar.ix = 0;
                        return true;
                    }
                    stVar.ix = 1;
                }
                return false;
            }
            stVar.ix = 3;
        }
        return false;
    }

    private static void k(int i, JSONObject jSONObject) {
        int i2 = 1;
        boolean z = jSONObject.optInt("show_unknown_source_on_startup") == 1;
        JSONObject jSONObject2 = new JSONObject();
        if (!z) {
            i2 = 2;
        }
        try {
            jSONObject2.put(a.InterfaceC0463a.hnadsd, i2);
        } catch (Exception e) {
            ax.st(e);
        }
        com.byazt.juy.l.rt().ix(i, "guide_auth_dialog_show", jSONObject2);
    }

    public static void l(int i, JSONObject jSONObject) {
        int i2 = 1;
        boolean z = jSONObject.optInt("show_unknown_source_on_startup") == 1;
        JSONObject jSONObject2 = new JSONObject();
        if (!z) {
            i2 = 2;
        }
        try {
            jSONObject2.put(a.InterfaceC0463a.hnadsd, i2);
        } catch (Exception e) {
            ax.st(e);
        }
        com.byazt.juy.l.rt().ix(i, "guide_auth_open_setting", jSONObject2);
    }

    public static boolean st(Context context, DownloadInfo downloadInfo, Intent intent, boolean z) {
        JSONArray eb2 = com.byazt.ytr.st.st(downloadInfo.getId()).eb("ah_plans");
        if (eb2 == null) {
            return false;
        }
        int length = eb2.length();
        for (int i = 0; i < length; i++) {
            JSONObject optJSONObject = eb2.optJSONObject(i);
            if (com.byazt.ho.st.st(optJSONObject) && st(context, downloadInfo, intent, optJSONObject, z)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:20:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x015d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean st(android.content.Context r11, com.byazt.yon.DownloadInfo r12, android.content.Intent r13, org.json.JSONObject r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 456
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.hx.ix.st(android.content.Context, com.byazt.yon.DownloadInfo, android.content.Intent, org.json.JSONObject, boolean):boolean");
    }

    public static com.byazt.hx.st ix(JSONObject jSONObject, com.byazt.ytr.st stVar) {
        com.byazt.hx.st stVar2 = new com.byazt.hx.st();
        if (jSONObject == null) {
            return stVar2;
        }
        stVar2.st = jSONObject.optString("type");
        stVar2.eb = "vbi";
        if (com.byazt.sl.k.st(com.byazt.juy.l.zw(), "vbi", jSONObject, stVar)) {
            stVar2.ix = 0;
        } else {
            st(stVar2, 3);
        }
        return stVar2;
    }

    public static void ix(int i, JSONObject jSONObject) {
        int i2 = 1;
        boolean z = jSONObject.optInt("show_unknown_source_on_startup") == 1;
        JSONObject jSONObject2 = new JSONObject();
        if (!z) {
            i2 = 2;
        }
        try {
            jSONObject2.put(a.InterfaceC0463a.hnadsd, i2);
        } catch (Exception e) {
            ax.st(e);
        }
        com.byazt.juy.l.rt().ix(i, "guide_auth_dialog_cancel", jSONObject2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ix(int i, boolean z, boolean z2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(a.InterfaceC0463a.hnadsd, z ? 1 : 2);
            jSONObject.put(FontsContractCompat.Columns.RESULT_CODE, z2 ? 1 : 2);
        } catch (Exception e) {
            ax.st(e);
        }
        com.byazt.juy.l.rt().ix(i, "guide_auth_result", jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean ix(Context context, Intent intent) {
        return st(context, intent, true);
    }

    private static boolean st(Context context, @NonNull DownloadInfo downloadInfo, JSONObject jSONObject, @NonNull com.byazt.hx.st stVar, com.byazt.ytr.st stVar2) {
        boolean z;
        String optString = jSONObject.optString("type");
        stVar.st = optString;
        Intent ix2 = com.byazt.sl.k.st(context, "vbi", jSONObject, downloadInfo).ix();
        StringBuilder sb = new StringBuilder();
        try {
            z = ix(context, ix2);
        } catch (Throwable th) {
            sb.append(optString);
            sb.append(" startActivity failed : ");
            sb.append(st(th));
            st(stVar, 1);
            z = false;
        }
        if (!z) {
            stVar.l = sb.toString();
        } else {
            stVar.ix = 0;
        }
        return true;
    }

    private static boolean st(Context context, DownloadInfo downloadInfo, JSONObject jSONObject, com.byazt.hx.st stVar) {
        String str;
        boolean z;
        if (context != null && jSONObject != null) {
            String optString = jSONObject.optString("device_plans");
            stVar.eb = optString;
            if (!TextUtils.isEmpty(optString)) {
                String[] split = optString.split(",");
                String savePath = downloadInfo.getSavePath();
                if (TextUtils.isEmpty(savePath)) {
                    return false;
                }
                File file = new File(savePath);
                StringBuilder sb = new StringBuilder();
                int length = split.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        str = null;
                        z = false;
                        break;
                    }
                    str = split[i];
                    com.byazt.sl.st st2 = com.byazt.sl.k.st(context, str, jSONObject, downloadInfo);
                    if (st2 != null) {
                        Intent ix2 = st2.ix();
                        if (ix2 != null) {
                            if (st(file, downloadInfo, jSONObject)) {
                                z = true;
                                try {
                                    st(context, ix2, false);
                                    break;
                                } catch (Throwable th) {
                                    sb.append(str);
                                    sb.append(" startActivity failed : ");
                                    sb.append(st(th));
                                    st(stVar, 1);
                                }
                            } else {
                                st(stVar, 6);
                                sb.append(str);
                                sb.append(" createDescFile failed! ");
                            }
                        } else {
                            st(stVar, 3);
                            sb.append(str);
                            sb.append(" resolveActivity failed! ");
                        }
                    }
                    sb.append("  ");
                    i++;
                }
                if (!z) {
                    stVar.l = sb.toString();
                } else {
                    stVar.k = str;
                    stVar.ix = 0;
                }
                return z;
            }
        }
        return false;
    }

    public static int st(@NonNull com.byazt.ytr.st stVar) {
        if (!(stVar.k("download_dir") != null ? !TextUtils.isEmpty(r0.optString("dir_name")) : false)) {
            return 5;
        }
        if (!com.byazt.ytr.st.l().st("get_download_info_by_list")) {
            return 4;
        }
        JSONArray eb2 = stVar.eb("ah_plans");
        int i = -1;
        if (eb2 != null) {
            int length = eb2.length();
            for (int i2 = 0; i2 < length; i2++) {
                JSONObject optJSONObject = eb2.optJSONObject(i2);
                if (com.byazt.ho.st.st(optJSONObject)) {
                    String optString = optJSONObject.optString("type");
                    if (!"plan_a".equals(optString) && !"plan_b".equals(optString) && !"plan_e".equals(optString) && !"plan_f".equals(optString)) {
                        if ("plan_d".equalsIgnoreCase(optString) || "plan_h".equalsIgnoreCase(optString) || ("plan_g".equalsIgnoreCase(optString) && (i = ix(optJSONObject, stVar).ix) == 0)) {
                            return 0;
                        }
                    } else {
                        i = st(optJSONObject, stVar).ix;
                        if (i == 0) {
                            return 0;
                        }
                    }
                }
            }
        }
        return i;
    }

    @NonNull
    public static com.byazt.hx.st st(JSONObject jSONObject, com.byazt.ytr.st stVar) {
        com.byazt.hx.st stVar2 = new com.byazt.hx.st();
        if (jSONObject == null) {
            return stVar2;
        }
        String optString = jSONObject.optString("type");
        stVar2.st = optString;
        if ("plan_b".equals(optString)) {
            stVar2.eb = "custom";
            if (com.byazt.sl.k.st(com.byazt.juy.l.zw(), "custom", jSONObject, stVar)) {
                stVar2.ix = 0;
                return stVar2;
            }
            st(stVar2, 3);
        } else {
            String optString2 = jSONObject.optString("device_plans");
            stVar2.eb = optString2;
            if (!TextUtils.isEmpty(optString2)) {
                for (String str : optString2.split(",")) {
                    if (com.byazt.sl.k.st(com.byazt.juy.l.zw(), str, jSONObject, stVar)) {
                        stVar2.ix = 0;
                        return stVar2;
                    }
                    st(stVar2, 3);
                }
            }
        }
        return stVar2;
    }

    public static com.byazt.hx.st st(JSONObject jSONObject, String str, Context context, com.byazt.ytr.st stVar) {
        com.byazt.hx.st stVar2 = new com.byazt.hx.st();
        if (jSONObject != null && com.byazt.ho.eb.l()) {
            stVar2.st = jSONObject.optString("type");
            if (stVar.st(b.ac, 0) == 1) {
                stVar2.ix = 0;
                return stVar2;
            }
            if (st(context)) {
                stVar2.ix = 2;
            } else if (com.byazt.ho.st.st(str) != null) {
                stVar2.ix = 0;
            } else {
                stVar2.ix = 9;
            }
        }
        return stVar2;
    }

    private static void st(com.byazt.hx.st stVar, int i) {
        int i2 = stVar.ix;
        if (i2 != -1) {
            stVar.ix = (i2 * 10) + i;
        } else {
            stVar.ix = i;
        }
    }

    private static boolean st(File file, DownloadInfo downloadInfo, @NonNull JSONObject jSONObject) {
        if (file == null) {
            return false;
        }
        String path = file.getPath();
        JSONObject k2 = com.byazt.ytr.st.st(downloadInfo.getId()).k("download_dir");
        File file2 = null;
        String optString = k2 != null ? k2.optString("ins_desc") : null;
        if (!TextUtils.isEmpty(optString) && !TextUtils.isEmpty(optString)) {
            file2 = new File(path + File.separator + optString);
        }
        if (file2 == null) {
            return true;
        }
        try {
            if (!file2.createNewFile()) {
                return true;
            }
            file2.deleteOnExit();
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    public static boolean st(Context context, @Nullable Intent intent, JSONObject jSONObject, int i, @Nullable com.byazt.hx.st stVar) {
        if (context != null && jSONObject != null) {
            long optLong = jSONObject.optLong("jump_interval", 0L);
            if (optLong <= 0) {
                return false;
            }
            SharedPreferences ix2 = com.byazt.nt.ix.ix(context, "sp_ah_config", 0);
            if ((System.currentTimeMillis() - ix2.getLong("last_jump_unknown_source_time", 0L)) / 60000 >= optLong && !st(context)) {
                ix2.edit().putLong("last_jump_unknown_source_time", System.currentTimeMillis()).apply();
                if (jSONObject.optInt("show_unknown_source_dialog", 0) == 1) {
                    Intent intent2 = new Intent(context, (Class<?>) JumpUnknownSourceActivity.class);
                    intent2.addFlags(268435456);
                    intent2.putExtra(CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, intent);
                    intent2.putExtra(b.X, jSONObject.toString());
                    intent2.putExtra("id", i);
                    try {
                        if (st(context, intent2, false)) {
                            k(i, jSONObject);
                        }
                        return true;
                    } catch (Throwable th) {
                        if (stVar != null) {
                            stVar.ix = 1;
                            stVar.l = "tryShowUnknownSourceDialog" + st(th);
                        }
                        return false;
                    }
                }
                if (st(context, intent, i, jSONObject)) {
                    l(i, jSONObject);
                }
                return true;
            }
        }
        return false;
    }

    public static boolean st(Context context, @Nullable Intent intent, int i, JSONObject jSONObject) {
        try {
            com.byazt.ho.eb.l();
            if (context.getApplicationInfo().targetSdkVersion >= 26 && !eb(context)) {
                com.byazt.sl.ix ixVar = new com.byazt.sl.ix(context);
                if (ixVar.st()) {
                    st(context, intent, i, jSONObject, new InterfaceC0186ix() { // from class: com.byazt.hx.ix.2
                        @Override // com.byazt.hx.ix.InterfaceC0186ix
                        public boolean st(@NonNull Context context2) {
                            return ix.eb(context2);
                        }
                    });
                    return ix(context, ixVar.ix());
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static boolean st(Context context) {
        if (context == null) {
            return true;
        }
        try {
            com.byazt.ho.eb.l();
            if (context.getApplicationInfo().targetSdkVersion >= 26) {
                return eb(context);
            }
        } catch (Throwable unused) {
        }
        return true;
    }

    public static boolean st() {
        return eb.st == 1;
    }

    public static void st(int i, JSONObject jSONObject) {
        int i2 = 1;
        boolean z = jSONObject.optInt("show_unknown_source_on_startup") == 1;
        JSONObject jSONObject2 = new JSONObject();
        if (!z) {
            i2 = 2;
        }
        try {
            jSONObject2.put(a.InterfaceC0463a.hnadsd, i2);
        } catch (Exception e) {
            ax.st(e);
        }
        com.byazt.juy.l.rt().ix(i, "guide_auth_dialog_confirm", jSONObject2);
    }

    private static void st(Context context, Intent intent, int i, JSONObject jSONObject, InterfaceC0186ix interfaceC0186ix) {
        if (l != null) {
            com.byazt.yah.st.st().ix(l);
            l = null;
        }
        l = new st(context, intent, i, jSONObject, interfaceC0186ix);
        com.byazt.yah.st.st().st(l);
    }

    public static boolean st(Context context, Intent intent, boolean z) {
        if (context == null || intent == null) {
            return false;
        }
        if (z) {
            try {
                intent.putExtra(BaseConstants.START_ONLY_FOR_ANDROID, true);
                context.startActivity(intent);
                return true;
            } catch (Throwable unused) {
                return false;
            }
        }
        intent.putExtra(BaseConstants.START_ONLY_FOR_ANDROID, true);
        context.startActivity(intent);
        return true;
    }

    public static String st(Throwable th) {
        String th2 = th.toString();
        return th2.length() > 800 ? th2.substring(0, 500) : th2;
    }

    public static void st(l lVar) {
        ix = lVar;
    }
}
