package com.byazt.qlw;

import android.os.SystemClock;
import android.text.TextUtils;
import com.byazt.aj.k;
import com.byazt.flx.l;
import com.byazt.ip.re;
import com.byazt.jcf.ix;
import com.byazt.qi.dm;
import com.byazt.qi.lg;
import com.byazt.qi.mi;
import com.byazt.qi.t;
import com.bytedance.pangle.PluginClassLoader;
import com.bytedance.pangle.ZeusPluginStateListener;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.pangle.plugin.Plugin;
import java.io.File;
import java.io.FileFilter;
import java.util.Arrays;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 1356, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    private static String ix(String str) {
        return (str == null || !str.endsWith(":")) ? str : str.substring(0, str.length() - 1);
    }

    public static int st(String str) {
        String st;
        File[] v;
        int i = -1;
        if (TextUtils.isEmpty(str) || (st = l.st(str)) == null) {
            return -1;
        }
        File[] listFiles = new File(st).listFiles(new FileFilter() { // from class: com.byazt.qlw.ix.1
            @Override // java.io.FileFilter
            public boolean accept(File file) {
                return file != null && file.getName().matches("^version-(\\d+)$");
            }
        });
        if (listFiles != null && listFiles.length > 0) {
            for (File file : listFiles) {
                int parseInt = Integer.parseInt(file.getName().split("-")[1]);
                if (parseInt > i && t.st().k(str, parseInt) && (v = l.v(str, parseInt)) != null && v.length > 0) {
                    i = parseInt;
                }
            }
        }
        return i;
    }

    public static void st(final String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String st = l.st(str);
        if (TextUtils.isEmpty(st)) {
            return;
        }
        final String concat = "version-".concat(String.valueOf(i));
        new File(st).listFiles(new FileFilter() { // from class: com.byazt.qlw.ix.2
            @Override // java.io.FileFilter
            public boolean accept(File file) {
                if (file != null && !concat.equals(file.getName())) {
                    mi.st(file.getAbsolutePath());
                    if (file.getName().matches("^version-(\\d+)$")) {
                        t.st().ix(str, Integer.parseInt(file.getName().split("-")[1]), false);
                    }
                }
                return false;
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0094, code lost:
    
        if (r5 == 0) goto L48;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0091  */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.byazt.qlw.st st(java.io.File r7, java.util.List<java.io.File> r8) throws java.io.IOException, org.json.JSONException {
        /*
            java.lang.String r0 = "Zeus/install_pangle"
            r1 = 0
            if (r7 == 0) goto La8
            if (r8 == 0) goto La8
            int r2 = r8.size()
            if (r2 <= 0) goto La8
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L79
            r2.<init>()     // Catch: java.lang.Throwable -> L79
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L79
            r3.<init>(r7)     // Catch: java.lang.Throwable -> L79
            java.io.InputStreamReader r4 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L75
            r4.<init>(r3)     // Catch: java.lang.Throwable -> L75
            java.io.BufferedReader r5 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L72
            r5.<init>(r4)     // Catch: java.lang.Throwable -> L72
        L21:
            java.lang.String r6 = r5.readLine()     // Catch: java.lang.Throwable -> L2b
            if (r6 == 0) goto L2d
            r2.append(r6)     // Catch: java.lang.Throwable -> L2b
            goto L21
        L2b:
            r7 = move-exception
            goto L7d
        L2d:
            com.byazt.cjq.m r6 = com.byazt.cjq.m.st()     // Catch: java.lang.Throwable -> L2b
            com.byazt.cjq.v r6 = r6.k()     // Catch: java.lang.Throwable -> L2b
            if (r6 == 0) goto L63
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L2b
            java.lang.String r2 = r6.st(r2)     // Catch: java.lang.Throwable -> L2b
            boolean r6 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> L2b
            if (r6 != 0) goto L5d
            org.json.JSONObject r6 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L2b
            r6.<init>(r2)     // Catch: java.lang.Throwable -> L2b
            java.lang.String r2 = "DexPluginUtils parse dex config json success"
            com.bytedance.pangle.log.ZeusLogger.i(r0, r2)     // Catch: java.lang.Throwable -> L2b
            com.byazt.qlw.st r7 = com.byazt.qlw.st.st(r6, r7, r8)     // Catch: java.lang.Throwable -> L2b
            r3.close()
            r4.close()
            r5.close()
            return r7
        L5d:
            java.lang.String r7 = "DexPluginUtils parse dex config fail decode content is empty"
            com.bytedance.pangle.log.ZeusLogger.w(r0, r7)     // Catch: java.lang.Throwable -> L2b
            goto L68
        L63:
            java.lang.String r7 = "DexPluginUtils parse dex config fail decode callback is null"
            com.bytedance.pangle.log.ZeusLogger.w(r0, r7)     // Catch: java.lang.Throwable -> L2b
        L68:
            r3.close()
            r4.close()
        L6e:
            r5.close()
            goto La8
        L72:
            r7 = move-exception
            r5 = r1
            goto L7d
        L75:
            r7 = move-exception
            r4 = r1
        L77:
            r5 = r4
            goto L7d
        L79:
            r7 = move-exception
            r3 = r1
            r4 = r3
            goto L77
        L7d:
            java.lang.String r8 = "DexPluginUtils parse dex config fail throw error "
            java.lang.String r7 = java.lang.String.valueOf(r7)     // Catch: java.lang.Throwable -> L97
            java.lang.String r7 = r8.concat(r7)     // Catch: java.lang.Throwable -> L97
            com.bytedance.pangle.log.ZeusLogger.w(r0, r7)     // Catch: java.lang.Throwable -> L97
            if (r3 == 0) goto L8f
            r3.close()
        L8f:
            if (r4 == 0) goto L94
            r4.close()
        L94:
            if (r5 == 0) goto La8
            goto L6e
        L97:
            r7 = move-exception
            if (r3 == 0) goto L9d
            r3.close()
        L9d:
            if (r4 == 0) goto La2
            r4.close()
        La2:
            if (r5 == 0) goto La7
            r5.close()
        La7:
            throw r7
        La8:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.qlw.ix.st(java.io.File, java.util.List):com.byazt.qlw.st");
    }

    public static boolean st(st stVar, long j) {
        List<File> list;
        File file;
        if (stVar != null) {
            list = stVar.k();
            file = stVar.eb();
        } else {
            list = null;
            file = null;
        }
        if (file == null || list == null || list.size() <= 0) {
            ZeusLogger.w(ZeusLogger.TAG_INSTALL, "DexPluginUtils install dex fail config is null");
        } else {
            int l = stVar.l();
            String ix = stVar.ix();
            ZeusPluginStateListener.postStateChange(ix, 11, new Object[0]);
            com.byazt.aj.l.st(com.byazt.jcf.ix.k, ix.st.f, ix, l, -1L, null);
            ZeusLogger.i(ZeusLogger.TAG_INSTALL, "DexPluginUtils install dex start packageName = " + ix + " version is " + l);
            String v = t.st().v(ix);
            if (!TextUtils.isEmpty(v) && st(v) >= l) {
                com.byazt.aj.l.st(com.byazt.jcf.ix.eb, ix.st.g, ix, l, -1L, "dex installed version more than download version can no install new dex zip");
                ZeusLogger.w(ZeusLogger.TAG_INSTALL, "DexPluginUtils ".concat("dex installed version more than download version can no install new dex zip"));
                return false;
            }
            String mi = TextUtils.isEmpty(stVar.mi()) ? ix : stVar.mi();
            if (!l.m(mi, l)) {
                try {
                    ZeusLogger.i(ZeusLogger.TAG_INSTALL, "DexPluginUtils install dex no dir need install packageName=" + ix + " version=" + l);
                    for (File file2 : list) {
                        if (file2.getName().endsWith(".dex")) {
                            String st = l.st(mi, l, file2.getName());
                            ZeusLogger.i(ZeusLogger.TAG_INSTALL, "DexPluginUtils install dex = " + file2.getName());
                            dm.st(file2.getAbsolutePath(), st);
                        }
                    }
                    if (file.getName().endsWith(".json")) {
                        String sl = l.sl(mi, l);
                        ZeusLogger.i(ZeusLogger.TAG_INSTALL, "DexPluginUtils install dex config = " + file.getName());
                        dm.st(file.getAbsolutePath(), sl);
                    }
                    if (l.m(mi, l)) {
                        ZeusLogger.i(ZeusLogger.TAG_INSTALL, "DexPluginUtils install dex success packageName = " + ix + " version = " + l);
                        ZeusPluginStateListener.postStateChange(ix, 12, new Object[0]);
                        com.byazt.aj.l.st(com.byazt.jcf.ix.eb, ix.st.q, ix, l, SystemClock.elapsedRealtime() - j, "install success");
                        t.st().ix(mi, l, true);
                        if (!TextUtils.isEmpty(stVar.mi())) {
                            t.st().l(ix, mi);
                            t.st().k(ix, v);
                        }
                        return true;
                    }
                    com.byazt.aj.l.st(com.byazt.jcf.ix.eb, ix.st.g, ix, l, -1L, "install dir not exists");
                    ZeusLogger.w(ZeusLogger.TAG_INSTALL, "DexPluginUtils ".concat("install dir not exists"));
                } catch (Exception e) {
                    com.byazt.aj.l.st(com.byazt.jcf.ix.eb, ix.st.g, ix, l, -1L, "throw exception: ".concat(String.valueOf(e)));
                    ZeusLogger.w(ZeusLogger.TAG_INSTALL, "DexPluginUtils install dex fail throw exception");
                    re.st(e);
                }
            } else {
                com.byazt.aj.l.st(com.byazt.jcf.ix.eb, ix.st.q, ix, l, SystemClock.elapsedRealtime() - j, "install success 已经安装完成");
                ZeusLogger.i(ZeusLogger.TAG_INSTALL, "DexPluginUtils install dex already install packageName = " + ix + " version = " + l);
                return true;
            }
        }
        return false;
    }

    public static boolean st(Plugin plugin, StringBuilder sb) {
        try {
            if (plugin == null) {
                sb.append("loadDexPlugin fail, plugin == null;");
                return false;
            }
            if (!plugin.isInstalled()) {
                sb.append("loadDexPlugin fail, plugin is not installed");
                return false;
            }
            if (!(plugin instanceof com.byazt.aj.st)) {
                sb.append("loadDexPlugin fail, plugin must be dexPlugin");
                return false;
            }
            String v = t.st().v(plugin.mPkgName);
            if (TextUtils.isEmpty(v)) {
                v = plugin.mPkgName;
            }
            int st = st(v);
            if (st == -1) {
                sb.append("loadDexPlugin fail, get Plugin version is -1");
                return false;
            }
            File[] v2 = l.v(v, st);
            if (v2 != null && v2.length != 0) {
                String sl = l.sl(v, st);
                if (TextUtils.isEmpty(sl)) {
                    sb.append("loadDexPlugin fail, configFileString is empty");
                    return false;
                }
                File file = new File(sl);
                if (file.exists() && file.isFile()) {
                    st st2 = st(file, (List<File>) Arrays.asList(v2));
                    ((com.byazt.aj.st) plugin).st(st2);
                    if (st2 == null) {
                        sb.append("loadDexPlugin fail, config is null");
                        return false;
                    }
                    if (!st2.st()) {
                        sb.append("loadDexPlugin fail, check dex fail");
                        return false;
                    }
                    StringBuilder sb2 = new StringBuilder();
                    for (File file2 : v2) {
                        if (file2.isFile()) {
                            sb2.append(file2.getAbsolutePath());
                            sb2.append(":");
                        }
                    }
                    String ix = ix(sb2.toString());
                    if (TextUtils.isEmpty(ix)) {
                        sb.append("loadDexPlugin fail, dexPath is empty");
                        return false;
                    }
                    sb.append("loadDexPlugin dexpath: ".concat(String.valueOf(ix)));
                    PluginClassLoader pluginClassLoader = plugin.mClassLoader;
                    if (pluginClassLoader == null) {
                        pluginClassLoader = k.st(plugin, v, sb);
                    }
                    if (pluginClassLoader != null) {
                        if (lg.v()) {
                            sb.append("loadDexPlugin addDexPath success dexPath=".concat(String.valueOf(ix)));
                            return k.st(pluginClassLoader, ix);
                        }
                    } else {
                        sb.append("loadDexPlugin makeDexPluginClassLoader fail: classLoader is null");
                    }
                    return false;
                }
                sb.append("loadDexPlugin fail, config file is not exists or is not file");
                return false;
            }
            sb.append("loadDexPlugin fail, get dex files is null or length is 0");
            return false;
        } catch (Throwable th) {
            sb.append("loadDexPlugin fail, throw error ");
            sb.append(th);
            return false;
        }
    }
}
