package com.byazt.zng;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import com.alibaba.idst.nui.FileUtil;
import com.byazt.hd.ax;
import com.byazt.hd.e;
import com.byazt.hd.gi;
import com.byazt.hd.q;
import com.byazt.hd.re;
import com.byazt.hv.dm;
import com.byazt.hv.jf;
import com.byazt.hv.z;
import com.byazt.id.lg;
import com.byazt.id.mi;
import com.byazt.kl.m;
import com.byazt.kz.eb;
import com.byazt.nt.PluginConstants;
import com.byazt.tg.eb;
import com.byazt.tg.l;
import com.byazt.ze.ek;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.huawei.hms.ads.dynamicloader.b;
import com.qq.e.ads.nativ.NativeUnifiedADAppInfoImpl;
import com.tencent.smtt.sdk.TbsListener;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.FilenameFilter;
import java.io.IOException;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.function.Function;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 667, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l {
    public static long dm;
    public static final l eb;
    public static final String ix;
    public static final String l;
    public static long lg;
    public static final HashMap<String, String> mi;
    public static final String st;
    public FileOutputStream k;
    public Function<SparseArray<Object>, Object> re;

    @com.byazt.od.st(st = {0, 1, 667, 2217})
    public static final class k extends Exception {
        public final int st;

        public k(int i, String str) {
            super(str);
            this.st = i;
        }
    }

    @com.byazt.od.st(st = {0, 1, 667, 117})
    /* renamed from: com.byazt.zng.l$l, reason: collision with other inner class name */
    public static final class C0335l {
        public int dm;
        public String eb;
        public int ix;
        public String k;
        public String l;
        public int lg;
        public int m;
        public boolean mi;
        public String re;
        public String st;
        public String v;

        private C0335l() {
        }

        public boolean st() {
            return TextUtils.equals(this.st, "com.byted.mixed");
        }

        public String toString() {
            try {
                return new JSONObject().put("package_name", this.st).put("version_code", this.ix).put("sign", this.eb).put("max_version", this.lg).put("min_version", this.dm).put("is_revert", this.mi).put("md5", this.re).put("plugin_file", this.v).toString();
            } catch (JSONException unused) {
                return "";
            }
        }
    }

    static {
        StringBuilder sb = new StringBuilder();
        String str = File.separator;
        sb.append(str);
        sb.append("next");
        st = sb.toString();
        ix = str + "tmp";
        l = str + "conf";
        eb = new l();
        mi = new HashMap<>();
    }

    private l() {
    }

    private static File eb(Context context) {
        return new File(l(context), st);
    }

    private static File k(Context context) {
        return new File(l(context), ix);
    }

    private static File l(Context context) {
        return com.byazt.nt.ix.st(context, "tt_pangle_bykv_file", 0);
    }

    private static File re(Context context) {
        return new File(l(context), l);
    }

    @com.byazt.od.st(st = {0, 1, 667, 877})
    public static class ix {
        public int eb;
        public String ix;
        public boolean k;
        public boolean l;
        public int st;

        private ix() {
            this.st = 0;
            this.ix = "";
            this.l = false;
            this.k = false;
            this.eb = 0;
        }

        public synchronized boolean eb() {
            return this.k;
        }

        public synchronized void ix(boolean z) {
            this.k = z;
        }

        public synchronized boolean k() {
            return this.l;
        }

        public synchronized String l() {
            return this.ix;
        }

        public synchronized void st(int i) {
            this.st = i;
        }

        public synchronized void ix(int i) {
            this.eb = i;
        }

        public synchronized void st(String str) {
            this.ix = str;
        }

        public synchronized int ix() {
            return this.st;
        }

        public synchronized void st(boolean z) {
            this.l = z;
        }

        public synchronized int st() {
            return this.eb;
        }
    }

    private void ix(Context context) {
        FileOutputStream fileOutputStream = this.k;
        if (fileOutputStream != null) {
            try {
                fileOutputStream.close();
            } catch (Exception e) {
                ax.st(e);
            }
        }
        File k2 = k(context);
        if (k2.exists()) {
            for (File file : k2.listFiles()) {
                try {
                    if (!"update.lock".equals(file.getName())) {
                        file.delete();
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    private static int k(C0335l c0335l) {
        int ix2;
        if (st(c0335l)) {
            ix2 = 7421;
        } else {
            if (!dm.iy().ut().has(c0335l.st)) {
                return 0;
            }
            JSONObject optJSONObject = dm.iy().ut().optJSONObject(c0335l.st);
            ix2 = optJSONObject != null ? ix(optJSONObject.optString(PluginConstants.KEY_PLUGIN_VERSION)) : 0;
        }
        return ix2;
    }

    private static Pair<Boolean, Boolean> l(C0335l c0335l) {
        if (st(c0335l)) {
            return new Pair<>(Boolean.valueOf(7421 == c0335l.ix), Boolean.FALSE);
        }
        JSONObject optJSONObject = dm.iy().ut().optJSONObject(c0335l.st);
        int ix2 = optJSONObject != null ? ix(optJSONObject.optString(PluginConstants.KEY_PLUGIN_VERSION)) : 0;
        return new Pair<>(Boolean.valueOf(ix2 == c0335l.ix), Boolean.valueOf(ix2 != 0));
    }

    @com.byazt.od.st(st = {0, 1, 667, TbsListener.ErrorCode.INCR_UPDATE_FAIL})
    public static class st {
        public String ix;
        public int k;
        public boolean l;
        public int st;

        public st(int i, String str, boolean z, int i2) {
            this.st = i;
            this.ix = str;
            this.l = z;
            this.k = i2;
        }

        public st(int i) {
            this(i, "", false, 0);
        }
    }

    public static l st() {
        return eb;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static List<C0335l> l(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray == null) {
            return arrayList;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject optJSONObject = jSONArray.optJSONObject(i);
            if (optJSONObject != null) {
                C0335l c0335l = new C0335l();
                c0335l.st = st(optJSONObject.optString("package_name"));
                c0335l.ix = optJSONObject.optInt("version_code");
                c0335l.l = optJSONObject.optString(NativeUnifiedADAppInfoImpl.Keys.VERSION_NAME);
                c0335l.k = optJSONObject.optString("download_url");
                c0335l.eb = optJSONObject.optString("sign");
                c0335l.dm = ix(optJSONObject.optString("min_version"));
                c0335l.lg = ix(optJSONObject.optString("max_version"));
                c0335l.m = optJSONObject.optInt("plugin_update_network", -2);
                arrayList.add(c0335l);
            }
        }
        Collections.sort(arrayList, new Comparator<C0335l>() { // from class: com.byazt.zng.l.8
            @Override // java.util.Comparator
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public int compare(C0335l c0335l2, C0335l c0335l3) {
                if ("com.byted.pangle".equals(c0335l2.st)) {
                    return -1;
                }
                return "com.byted.pangle".equals(c0335l3.st) ? 1 : 0;
            }
        });
        return arrayList;
    }

    public void st(final JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return;
        }
        final Context applicationContext = jf.getContext().getApplicationContext();
        mi.ix(new lg("updatePlugin") { // from class: com.byazt.zng.l.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    l.this.st(applicationContext, (List<C0335l>) l.l(jSONArray));
                } catch (Throwable unused) {
                }
            }
        });
    }

    private boolean ix(C0335l c0335l, int i) {
        st(c0335l);
        return (i == 21 || i == 18) ? false : true;
    }

    private boolean st(Context context, int i, String str) {
        int st2 = dm.iy().dw().st(str);
        if (dm.iy().oj()) {
            return st(st2);
        }
        if (i != -1) {
            if (i != 1 && i != 2 && i != 3) {
                if (i == 4 || i == 5) {
                    return false;
                }
                if (st2 == 3) {
                    i = 1;
                }
            }
            return st(i);
        }
        i = st2;
        return st(i);
    }

    private boolean ix(String str, String str2) {
        File file = new File(str, str2 + ".temp");
        return file.exists() && file.length() > 0;
    }

    private static boolean ix(C0335l c0335l) {
        int ix2;
        JSONObject optJSONObject;
        if (st(c0335l)) {
            ix2 = z.k;
        } else {
            ix2 = (!dm.iy().ut().has(c0335l.st) || (optJSONObject = dm.iy().ut().optJSONObject(c0335l.st)) == null) ? 0 : ix(optJSONObject.optString("sdk_version"));
        }
        return ix2 >= c0335l.dm && ix2 <= c0335l.lg;
    }

    private boolean st(int i) {
        if (i != 1) {
            if (i == 3 || i == 4 || i == 5) {
                return false;
            }
        } else if (!e.k(jf.getContext())) {
            return false;
        }
        return true;
    }

    public void st(Function<SparseArray<Object>, Object> function) {
        this.re = function;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(final Context context, List<C0335l> list) {
        synchronized ("__tt_pl_up_lock__") {
            try {
                try {
                } catch (Exception e) {
                    com.byazt.vl.ax.st().st("", 7421, 0, "", 14, e.getMessage(), 0L, false, false, false, false, 0);
                    ax.ix("PluginUpdater", "Handle file error: " + e);
                }
                if (st(context)) {
                    final boolean l2 = l();
                    if (!l2 || q.st(context)) {
                        list.size();
                        final CountDownLatch countDownLatch = new CountDownLatch(list.size());
                        for (final C0335l c0335l : list) {
                            mi.ix(new lg("pl download") { // from class: com.byazt.zng.l.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    l.this.st(context, c0335l, false, l2);
                                    countDownLatch.countDown();
                                }
                            });
                        }
                        countDownLatch.await();
                        ek ekVar = (ek) com.byazt.zx.l.st("m_s");
                        if (ekVar != null) {
                            ekVar.setState(0, 64, false);
                        }
                    }
                }
            } finally {
                ix(context);
            }
        }
    }

    private static boolean ix(int i) {
        File st2 = com.byazt.nt.ix.st(jf.getContext());
        if (st2 == null) {
            return false;
        }
        return new File(st2.getParent() + "/pangle_p/com.byted.pangle/version-" + i).exists();
    }

    private boolean l() {
        JSONObject ph = jf.ix().ph();
        if (ph == null) {
            return false;
        }
        return ph.optBoolean("use_downloader", false);
    }

    public static String ix() {
        String str;
        String st2 = com.byazt.tg.ix.st();
        if ("arm64-v8a".equals(st2)) {
            str = "@64";
        } else if ("armeabi-v7a".equals(st2)) {
            str = "@32";
        } else if ("armeabi".equals(st2)) {
            str = "@armeabi";
        } else {
            str = "";
        }
        return "com.byted.live.lite" + str;
    }

    private static int ix(String str) {
        if (str != null) {
            try {
                return Integer.parseInt(str.replace(FileUtil.FILE_EXTENSION_SEPARATOR, ""));
            } catch (Exception unused) {
            }
        }
        return 0;
    }

    private boolean st(Context context) {
        try {
            File k2 = k(context);
            if (!k2.exists()) {
                k2.mkdirs();
            }
            File file = new File(k2, "update.lock");
            if (!file.exists()) {
                file.createNewFile();
            }
            if (!file.exists()) {
                ax.ix("PluginUpdater", "create lock file failed");
                return false;
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            this.k = fileOutputStream;
            FileLock tryLock = fileOutputStream.getChannel().tryLock();
            if (tryLock != null && tryLock.isValid()) {
                return true;
            }
            ax.ix("PluginUpdater", "Acquire file lock failed");
            this.k.close();
            return false;
        } catch (Throwable th) {
            FileOutputStream fileOutputStream2 = this.k;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException unused) {
                }
            }
            ax.ix("PluginUpdater", "Try get file lock failed:" + th);
            return false;
        }
    }

    private static boolean st(C0335l c0335l) {
        return "com.byted.pangle".equals(c0335l.st);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(Context context, C0335l c0335l, boolean z, boolean z2) {
        int i;
        String str;
        boolean z3;
        st stVar = new st(0);
        if (!st(context, c0335l.m, c0335l.st)) {
            str = dm.iy().dw() + ":" + c0335l.m;
            i = 20;
        } else {
            File k2 = k(context);
            if (z2) {
                stVar = st(context, k2, c0335l);
            } else {
                stVar = st(context, k2, c0335l, z, z2);
            }
            i = stVar.st;
            str = "";
        }
        String str2 = str;
        int i2 = i;
        if (i2 == 9 || i2 == 14) {
            st(c0335l.st, 1004);
            z3 = false;
        } else {
            z3 = true;
        }
        com.byazt.vl.ax.st().st(c0335l.st, st(c0335l) ? 7421 : 0, c0335l.ix, c0335l.k, i2, str2, lg - dm, z, ((Boolean) l(c0335l).second).booleanValue(), stVar.l, z2, stVar.k);
        if (z3) {
            st(c0335l, stVar.st);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(C0335l c0335l, int i) {
        SparseArray<Object> ix2;
        PluginValueSet pluginValueSet;
        if (this.re == null || !ix(c0335l, i)) {
            return;
        }
        SparseArray<Object> ix3 = com.byazt.kz.k.st().st(2, c0335l.toString()).st(3, c0335l.st).ix();
        boolean z = i == 6 || i == 10 || i == 16;
        SparseArray<Object> ix4 = eb.st().st(z).st(z ? 0 : 1004).st(ix3).ix();
        try {
            if (com.byazt.th.k.st(z.k)) {
                ix2 = com.byazt.kz.k.st(ix4).st(1).st(SparseArray.class).ix();
            } else {
                ix2 = com.byazt.kz.k.st().st(1).st(SparseArray.class).st(-99999979, ix4).ix();
            }
            Object apply = this.re.apply(ix2);
            if (apply instanceof SparseArray) {
                pluginValueSet = com.byazt.n.st.st((SparseArray<Object>) apply).ix();
            } else {
                pluginValueSet = (com.byazt.th.k.st(z.k) && (apply instanceof PluginValueSet)) ? (PluginValueSet) apply : null;
            }
            if (pluginValueSet == null || !pluginValueSet.booleanValue(4) || c0335l.v == null) {
                return;
            }
            HashMap<String, String> hashMap = mi;
            hashMap.put(c0335l.st, new File(c0335l.v).getName());
            st(c0335l.st, c0335l.l);
            hashMap.values();
        } catch (Exception e) {
            ax.l("PluginUpdater", "Download pl done, but install error:" + e.getMessage());
        }
    }

    private static void st(String str, String str2) {
        if (str == null) {
            return;
        }
        dm.iy().st(str, str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x020e A[Catch: Exception -> 0x001e, TryCatch #0 {Exception -> 0x001e, blocks: (B:7:0x0004, B:10:0x000e, B:12:0x0016, B:14:0x0021, B:16:0x0027, B:18:0x0037, B:20:0x003f, B:22:0x004d, B:24:0x0055, B:26:0x005f, B:28:0x0065, B:30:0x006b, B:32:0x0073, B:34:0x007d, B:35:0x0080, B:38:0x0089, B:40:0x008f, B:42:0x00da, B:44:0x00e2, B:46:0x00e8, B:48:0x00ee, B:50:0x0105, B:51:0x010b, B:53:0x012c, B:54:0x012f, B:57:0x013a, B:59:0x0154, B:61:0x0168, B:63:0x017a, B:65:0x0180, B:68:0x018b, B:71:0x01b6, B:74:0x01dc, B:77:0x01e7, B:78:0x0208, B:80:0x020e, B:81:0x0216, B:85:0x01f0, B:3:0x022c), top: B:6:0x0004 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.byazt.zng.l.st st(android.content.Context r24, java.io.File r25, final com.byazt.zng.l.C0335l r26) {
        /*
            Method dump skipped, instructions count: 605
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.zng.l.st(android.content.Context, java.io.File, com.byazt.zng.l$l):com.byazt.zng.l$st");
    }

    private st st(Context context, File file, C0335l c0335l, boolean z, boolean z2) {
        com.byazt.kf.ix st2;
        String str;
        if (c0335l != null) {
            try {
                if (!TextUtils.isEmpty(c0335l.k)) {
                    if (TextUtils.isEmpty(c0335l.st)) {
                        return new st(12);
                    }
                    if (!st(c0335l) && !dm.iy().ut().has(c0335l.st)) {
                        return new st(17);
                    }
                    Pair<Boolean, Boolean> l2 = l(c0335l);
                    if (((Boolean) l2.first).booleanValue()) {
                        return new st(18);
                    }
                    if (ix(c0335l.ix)) {
                        return new st(21);
                    }
                    if (!ix(c0335l)) {
                        return new st(19);
                    }
                    File re = re(context);
                    if (!re.exists()) {
                        re.mkdirs();
                    }
                    if (st(c0335l) && z.k >= c0335l.ix) {
                        String str2 = "-" + re.ix(c0335l.st) + "-" + z.k + "-" + z.k;
                        int i = z.k;
                        c0335l.lg = i;
                        c0335l.dm = i;
                        c0335l.mi = true;
                        st(new File(re, str2 + ".conf"), c0335l);
                        return new st(10);
                    }
                    if (TextUtils.isEmpty(c0335l.eb) && !c0335l.st()) {
                        return new st(1);
                    }
                    String ix2 = re.ix(c0335l.st);
                    StringBuilder sb = new StringBuilder();
                    String ix3 = re.ix(c0335l.eb);
                    if (!TextUtils.isEmpty(ix3)) {
                        sb.append(ix3);
                        sb.append("-");
                    }
                    sb.append(ix2);
                    sb.append("-");
                    sb.append(c0335l.dm);
                    sb.append("-");
                    sb.append(c0335l.lg);
                    String sb2 = sb.toString();
                    File eb2 = eb(context);
                    if (!eb2.exists()) {
                        eb2.mkdirs();
                    }
                    File file2 = new File(eb2, sb2 + (c0335l.st() ? ".dex.zip" : b.b));
                    if (file2.exists()) {
                        c0335l.re = re.st(file2);
                        c0335l.v = file2.getAbsolutePath();
                        return new st(16);
                    }
                    if (file2.getName().equals(mi.get(c0335l.st))) {
                        return new st(21);
                    }
                    int i2 = st(c0335l) ? 7421 : 0;
                    File file3 = new File(file, sb2);
                    dm = System.currentTimeMillis();
                    String absolutePath = file.getAbsolutePath();
                    boolean ix4 = ix(absolutePath, sb2);
                    com.byazt.vl.ax.st().st(c0335l.st, i2, c0335l.ix, c0335l.k, 7, "", 0L, z, ((Boolean) l2.second).booleanValue(), ix4, false, 0);
                    if (m.st(c0335l.st)) {
                        st2 = st(com.byazt.xn.eb.st().ix().st(c0335l.k, absolutePath, sb2), c0335l.st);
                    } else {
                        com.byazt.rf.ix k2 = com.byazt.xn.eb.st().ix().k();
                        k2.st(c0335l.k);
                        k2.st(absolutePath, sb2);
                        st2 = k2.st();
                    }
                    if (st2 != null && st2.lg()) {
                        return new st(st(file3, re, file2, eb2, ix2, c0335l), "", ix4, 0);
                    }
                    lg = System.currentTimeMillis();
                    if (st2 != null) {
                        str = st2.ix() + " : " + st2.l();
                    } else {
                        str = "no response";
                    }
                    return new st(9, str, ix4, 0);
                }
            } catch (Exception e) {
                ax.ix("PluginUpdater", "Download file error: " + e);
                if (!z2) {
                    st(context, c0335l);
                }
                String message = e.getMessage();
                try {
                    message = Log.getStackTraceString(e);
                } catch (Throwable th) {
                    ax.st(th);
                }
                return new st(14, message, false, 0);
            }
        }
        return new st(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int st(File file, File file2, File file3, File file4, String str, C0335l c0335l) {
        lg = System.currentTimeMillis();
        if (!file.exists()) {
            return 13;
        }
        st(file4, str);
        st(file2, str);
        if (!file.renameTo(file3)) {
            return 5;
        }
        File file5 = new File(file2, file.getName() + ".conf");
        c0335l.re = re.st(file3);
        c0335l.v = file3.getAbsolutePath();
        c0335l.mi = c0335l.ix < k(c0335l);
        return st(file5, c0335l) ? 6 : 15;
    }

    private static com.byazt.kf.ix st(final com.byazt.rf.ix ixVar, final String str) throws k {
        try {
            return (com.byazt.kf.ix) new eb.st(new Callable<com.byazt.kf.ix>() { // from class: com.byazt.zng.l.4
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.concurrent.Callable
                public com.byazt.kf.ix call() {
                    return ixVar.st();
                }
            }, new eb.ix<com.byazt.kf.ix>() { // from class: com.byazt.zng.l.5
                @Override // com.byazt.tg.eb.ix
                public boolean st(com.byazt.kf.ix ixVar2) {
                    if (gi.st(jf.getContext(), 0L) == 0 || ixVar2 == null) {
                        return false;
                    }
                    Throwable st2 = ixVar2.st();
                    return st2 != null ? com.byazt.tg.eb.st(st2) : com.byazt.tg.eb.st(ixVar2.ix());
                }

                @Override // com.byazt.tg.eb.ix
                public boolean st(Exception exc) {
                    if (gi.st(jf.getContext(), 0L) == 0) {
                        return false;
                    }
                    return exc instanceof NullPointerException;
                }
            }).st(m.ix(str)).st().st();
        } catch (Exception e) {
            String message = e.getMessage();
            try {
                message = Log.getStackTraceString(e);
            } catch (Throwable th) {
                ax.st(th);
            }
            throw new k(14, message);
        }
    }

    private void st(final Context context, final C0335l c0335l) {
        if (m.st(c0335l.st) && gi.st(jf.getContext(), 0L) == 0) {
            com.byazt.tg.l.st().st(new l.ix() { // from class: com.byazt.zng.l.6
                @Override // com.byazt.tg.l.ix
                public void st() throws Exception {
                    l.this.st(context, c0335l, true, false);
                }
            });
        }
    }

    private static boolean st(File file, C0335l c0335l) {
        try {
            FileWriter fileWriter = new FileWriter(file);
            fileWriter.write(c0335l.toString());
            fileWriter.close();
            return true;
        } catch (IOException unused) {
            ax.ix("PluginUpdater", "Write config failed;");
            return false;
        }
    }

    private static void st(File file, final String str) {
        file.listFiles(new FilenameFilter() { // from class: com.byazt.zng.l.7
            @Override // java.io.FilenameFilter
            public boolean accept(File file2, String str2) {
                if (str2 == null || !str2.contains(str)) {
                    return false;
                }
                new File(file2, str2).delete();
                ax.ix("PluginUpdater", "Delete file: ".concat(str2));
                return false;
            }
        });
    }

    public static String st(String str) {
        return ("com.byted.live.lite@64".equals(str) || "com.byted.live.lite@32".equals(str) || "com.byted.live.lite@armeabi".equals(str)) ? "com.byted.live.lite" : str;
    }

    public void st(String str, int i) {
        SparseArray<Object> ix2;
        if (this.re == null) {
            return;
        }
        SparseArray<Object> ix3 = com.byazt.kz.eb.st().st(false).st(i).st(com.byazt.kz.k.st().st(3, str).ix()).ix();
        int i2 = z.k;
        if (i2 < 7000 && i2 >= 6800) {
            ix2 = com.byazt.kz.k.st(ix3).st(1).st(Void.class).ix();
        } else {
            ix2 = com.byazt.kz.k.st().st(1).st(Void.class).st(-99999979, ix3).ix();
        }
        this.re.apply(ix2);
    }
}
