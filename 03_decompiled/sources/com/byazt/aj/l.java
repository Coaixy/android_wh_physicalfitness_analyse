package com.byazt.aj;

import android.content.pm.PackageInfo;
import android.util.Log;
import androidx.annotation.NonNull;
import com.byazt.cjq.m;
import com.byazt.hiw.mi;
import com.byazt.hiw.re;
import com.byazt.in.st;
import com.byazt.jcf.ix;
import com.byazt.qi.dm;
import com.byazt.qi.lg;
import com.byazt.qi.t;
import com.bytedance.pangle.GlobalParam;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.log.ZeusLogger;
import com.huawei.openalliance.ad.constant.ba;
import com.tencent.smtt.sdk.TbsListener;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.zip.ZipEntry;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1314, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l {
    public static final m st = m.st();

    /* JADX INFO: Access modifiers changed from: private */
    public static void dm(File file, String str, int i, StringBuffer stringBuffer) throws st {
        long currentTimeMillis = System.currentTimeMillis();
        try {
            try {
                PackageInfo packageInfo = Zeus.getAppApplication().getPackageManager().getPackageInfo(Zeus.getAppApplication().getPackageName(), 4096);
                PackageInfo packageArchiveInfo = Zeus.getAppApplication().getPackageManager().getPackageArchiveInfo(file.getAbsolutePath(), 4096);
                List asList = Arrays.asList(packageInfo.requestedPermissions);
                String[] strArr = packageArchiveInfo.requestedPermissions;
                if (strArr != null && strArr.length > 0) {
                    ArrayList arrayList = new ArrayList();
                    for (String str2 : packageArchiveInfo.requestedPermissions) {
                        if (!asList.contains(str2)) {
                            arrayList.add(str2);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        ZeusLogger.w("PluginInstaller", "The following permissions are declared in the plugin but not in the host: ".concat(String.valueOf(arrayList)));
                        if (GlobalParam.getInstance().checkPermission()) {
                            throw new st("The following permissions are declared in the plugin but not in the host: ".concat(String.valueOf(arrayList)));
                        }
                    }
                }
            } catch (Exception e) {
                st(com.byazt.jcf.ix.eb, ix.st.i, str, i, -1L, null);
                st.st(1100, -4, str, i, e);
                throw new st("安装包权限校验失败", e);
            }
        } finally {
            stringBuffer.append("checkPermissions cost:");
            stringBuffer.append(System.currentTimeMillis() - currentTimeMillis);
            stringBuffer.append(";");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String lg(File file, String str, int i, StringBuffer stringBuffer) throws st {
        long currentTimeMillis = System.currentTimeMillis();
        String ix = com.byazt.flx.l.ix(str, i);
        try {
            try {
                dm.st(file.getAbsolutePath(), ix);
                return ix;
            } catch (Exception e) {
                st(com.byazt.jcf.ix.eb, ix.st.p, str, i, -1L, null);
                st.st(1100, -6, str, i, e);
                throw new st("安装包拷贝失败", e);
            }
        } finally {
            stringBuffer.append("copyApk cost:");
            stringBuffer.append(System.currentTimeMillis() - currentTimeMillis);
            stringBuffer.append(";");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean m(File file, String str, int i, StringBuffer stringBuffer) throws st {
        long currentTimeMillis = System.currentTimeMillis();
        try {
            try {
                if (lg.l()) {
                    mi.st(file, str, i);
                    com.byazt.hiw.ix.st(Zeus.getAppApplication()).edit().putInt(str, i).apply();
                    re.st();
                } else if (lg.dm()) {
                    String l = com.byazt.flx.l.l(str, i);
                    String ix = com.byazt.flx.l.ix(str, i);
                    StringBuilder sb = new StringBuilder();
                    sb.append(l);
                    String str2 = File.separator;
                    sb.append(str2);
                    sb.append(com.byazt.hiw.ix.st(ix));
                    String sb2 = sb.toString();
                    if (com.byazt.hiw.ix.st(ix, l + str2 + com.byazt.hiw.ix.st(ix)) && com.byazt.hiw.ix.st(sb2)) {
                        stringBuffer.append("dexOpt1 cost:");
                        stringBuffer.append(System.currentTimeMillis() - currentTimeMillis);
                        stringBuffer.append(";");
                        return true;
                    }
                }
                stringBuffer.append("dexOpt1 cost:");
                stringBuffer.append(System.currentTimeMillis() - currentTimeMillis);
                stringBuffer.append(";");
                return false;
            } catch (Exception e) {
                st(com.byazt.jcf.ix.eb, ix.st.dw, str, i, -1L, null);
                throw new st("dexOpt1失败", e);
            }
        } catch (Throwable th) {
            stringBuffer.append("dexOpt1 cost:");
            stringBuffer.append(System.currentTimeMillis() - currentTimeMillis);
            stringBuffer.append(";");
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Map<String, List<ZipEntry>> mi(File file, String str, int i, StringBuffer stringBuffer) throws st {
        String str2 = "插件包包含so不符合宿主ABI类型";
        if (!GlobalParam.getInstance().checkMatchHostAbi()) {
            return null;
        }
        long currentTimeMillis = System.currentTimeMillis();
        try {
            try {
                com.byazt.qi.eb<Boolean, Map<String, List<ZipEntry>>> st2 = com.byazt.flx.ix.st(file);
                boolean booleanValue = st2.st.booleanValue();
                Map<String, List<ZipEntry>> map = st2.ix;
                if (booleanValue) {
                    return map;
                }
                throw new st(str2);
            } catch (Exception e) {
                st(com.byazt.jcf.ix.eb, ix.st.gi, str, i, -1L, null);
                st.st(1100, -5, str, i, e);
                throw new st(str2, e);
            }
        } finally {
            stringBuffer.append("checkMatchHostAbi cost:");
            stringBuffer.append(System.currentTimeMillis() - currentTimeMillis);
            stringBuffer.append(";");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void re(File file, String str, int i, StringBuffer stringBuffer) throws st {
        long currentTimeMillis = System.currentTimeMillis();
        try {
            try {
                StringBuilder sb = new StringBuilder();
                if (com.byazt.alo.eb.st(file.getAbsolutePath(), str, sb)) {
                } else {
                    throw new RuntimeException("安装包签名校验失败[1]:".concat(String.valueOf(sb)));
                }
            } catch (Exception e) {
                st(com.byazt.jcf.ix.eb, ix.st.jf, str, i, -1L, Log.getStackTraceString(e));
                st.st(1100, -3, str, i, e);
                throw new st(e.getMessage(), e);
            }
        } finally {
            stringBuffer.append("checkSignature cost:");
            stringBuffer.append(System.currentTimeMillis() - currentTimeMillis);
            stringBuffer.append(";");
        }
    }

    @com.byazt.od.st(st = {0, 1, 1314, TbsListener.ErrorCode.INCR_UPDATE_FAIL})
    public static class st extends IOException {
        private st(String str) {
            super(str);
        }

        private st(String str, Throwable th) {
            super(str, th);
        }
    }

    private static void ix(String str, int i) {
        int ix = t.st().ix(str, i, ba.ah);
        int ix2 = t.st().ix(str, i, "load");
        int removeApkEntryFlag = GlobalParam.getInstance().getRemoveApkEntryFlag(str);
        if (ix > 3 || ix2 > 3) {
            removeApkEntryFlag = 0;
        }
        t.st().st(str, i, removeApkEntryFlag);
        t.st().k(str, i, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void l(String str, int i) throws st {
        try {
            if (!lg.mi() && !lg.lg()) {
                return;
            }
            t.st().l(str, i, false);
            com.byazt.hiw.ix.st(Zeus.getAppApplication()).edit().putInt(str, i).apply();
            re.st();
        } catch (Exception e) {
            st(com.byazt.jcf.ix.eb, ix.st.dw, str, i, -1L, null);
            throw new st("dexOpt2失败", e);
        }
    }

    public static boolean st(final File file, final String str, final int i) {
        final StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("useOpt;");
        final boolean[] zArr = {false};
        try {
            m mVar = st;
            mVar.st(1000, 0, str, i, null);
            com.byazt.xl.ix st2 = com.byazt.xl.ix.st(ZeusLogger.TAG_INSTALL, "PluginInstaller", "install:".concat(String.valueOf(str)));
            st(com.byazt.jcf.ix.k, ix.st.f, str, i, -1L, null);
            ix(str, i);
            com.byazt.qi.mi.st(com.byazt.flx.l.st(str, i));
            com.byazt.in.st.st(false, new st.InterfaceC0190st() { // from class: com.byazt.aj.l.1
                @Override // com.byazt.in.st.InterfaceC0190st
                public void st() throws Throwable {
                    l.re(file, str, i, stringBuffer);
                }
            }, new st.InterfaceC0190st() { // from class: com.byazt.aj.l.2
                @Override // com.byazt.in.st.InterfaceC0190st
                public void st() throws Throwable {
                    final Map mi = l.mi(file, str, i, stringBuffer);
                    l.dm(file, str, i, stringBuffer);
                    l.ix(l.lg(file, str, i, stringBuffer), str, i, stringBuffer);
                    if (lg.dm() || lg.l()) {
                        final boolean[] zArr2 = {false};
                        com.byazt.in.st.st(false, new st.InterfaceC0190st() { // from class: com.byazt.aj.l.2.1
                            @Override // com.byazt.in.st.InterfaceC0190st
                            public void st() throws Throwable {
                                AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                l.ix(str, i, (Map<String, List<ZipEntry>>) mi, stringBuffer);
                            }
                        }, new st.InterfaceC0190st() { // from class: com.byazt.aj.l.2.2
                            @Override // com.byazt.in.st.InterfaceC0190st
                            public void st() throws Throwable {
                                boolean[] zArr3 = zArr2;
                                AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                zArr3[0] = l.m(file, str, i, stringBuffer);
                            }
                        });
                        zArr[0] = l.ix(str, i, zArr2[0], stringBuffer);
                    } else {
                        l.ix(str, i, (Map<String, List<ZipEntry>>) mi, stringBuffer);
                        zArr[0] = l.ix(str, i, false, stringBuffer);
                        l.l(str, i);
                    }
                }
            });
            com.byazt.qi.mi.st(file);
            st(com.byazt.jcf.ix.eb, ix.st.q, str, i, st2.st(), stringBuffer.toString());
            st2.st("success");
            mVar.st(1100, 0, str, i, null);
            return true;
        } catch (Throwable th) {
            if (th instanceof st) {
                ZeusLogger.w(ZeusLogger.TAG_INSTALL, "PluginInstaller " + str + " install failed.", th);
            } else {
                ZeusLogger.w(ZeusLogger.TAG_INSTALL, "PluginInstaller " + str + " install failed unknown error.", th);
                st(com.byazt.jcf.ix.eb, ix.st.g, str, i, -1L, stringBuffer.toString());
                st.st(1100, -1, str, i, th);
            }
            if (zArr[0]) {
                t.st().st(str, i, ba.ah);
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean ix(String str, int i, boolean z, StringBuffer stringBuffer) {
        int lg = t.st().lg(str, i);
        boolean z2 = (lg & 1) != 0;
        boolean z3 = (lg & 2) != 0;
        if (!z2 && !z3) {
            stringBuffer.append("removeEntry skip;");
            return false;
        }
        boolean z4 = z && z2;
        String ix = com.byazt.flx.l.ix(str, i);
        long currentTimeMillis = System.currentTimeMillis();
        boolean st2 = com.byazt.yfq.ix.st(ix, z4, z3, str, i, 1);
        stringBuffer.append("removeEntry cost:");
        stringBuffer.append(System.currentTimeMillis() - currentTimeMillis);
        stringBuffer.append(";");
        return st2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ix(String str, String str2, int i, StringBuffer stringBuffer) throws st {
        long currentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = new StringBuilder();
        int st2 = new com.byazt.wuy.l().st(new File(str), false, sb);
        stringBuffer.append(st2 == 100 ? "modifyRes" : "noModifyRes");
        stringBuffer.append(" cost:");
        stringBuffer.append(System.currentTimeMillis() - currentTimeMillis);
        stringBuffer.append(";");
        if (st2 == 100 || st2 == 200) {
            return;
        }
        String sb2 = sb.toString();
        st(com.byazt.jcf.ix.eb, ix.st.qj, str2, i, -1L, sb2);
        st.st(1100, -2, str2, i, null);
        throw new st("modifyRes failed. result = " + st2 + ", errorLog = " + sb2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ix(String str, int i, Map<String, List<ZipEntry>> map, StringBuffer stringBuffer) throws st {
        long currentTimeMillis = System.currentTimeMillis();
        try {
            try {
                com.byazt.flx.ix.st(new File(com.byazt.flx.l.ix(str, i)), new File(com.byazt.flx.l.k(str, i)), str, map);
            } catch (Exception e) {
                st(com.byazt.jcf.ix.eb, ix.st.x, str, i, -1L, com.byazt.xl.l.st((Object) e));
                st.st(1100, -7, str, i, e);
                throw new st("安装包动态库拷贝失败", e);
            }
        } finally {
            stringBuffer.append("copySo cost:");
            stringBuffer.append(System.currentTimeMillis() - currentTimeMillis);
            stringBuffer.append(";");
        }
    }

    public static void st(String str, int i, @NonNull String str2, int i2, long j, String str3) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject.putOpt("status_code", com.byazt.xl.l.st(Integer.valueOf(i)));
            jSONObject.putOpt("plugin_package_name", com.byazt.xl.l.st(str2));
            jSONObject.putOpt("version_code", com.byazt.xl.l.st(Integer.valueOf(i2)));
            jSONObject3.putOpt("duration", Integer.valueOf(com.byazt.xl.l.ix(Long.valueOf(j))));
            jSONObject2.putOpt("message", com.byazt.xl.l.st(str3));
        } catch (JSONException e) {
            com.byazt.ip.re.st(e);
        }
        com.byazt.jcf.ix.st().st(str, jSONObject, jSONObject3, jSONObject2);
    }
}
