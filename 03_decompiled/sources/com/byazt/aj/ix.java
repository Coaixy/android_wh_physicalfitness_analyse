package com.byazt.aj;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.byazt.ip.re;
import com.byazt.jcf.ix;
import com.byazt.qi.mi;
import com.bytedance.pangle.ZeusPluginStateListener;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.pangle.plugin.Plugin;
import com.bytedance.pangle.plugin.PluginManager;
import com.huawei.hms.ads.dynamicloader.b;
import java.io.File;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1314, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix implements Runnable {
    public final String ix;
    public File st;

    public ix(String str, File file) {
        this.st = file;
        this.ix = str;
    }

    private void ix() {
        int i = 3;
        while (i > 0) {
            i--;
            try {
                File file = new File(this.st.getAbsolutePath() + "_unzip");
                if (file.exists()) {
                    file.delete();
                    file.mkdirs();
                }
                mi.ix(this.st.getAbsolutePath(), file.getAbsolutePath());
                File[] listFiles = file.listFiles();
                File file2 = this.st;
                if (listFiles != null && listFiles.length > 0) {
                    file2 = listFiles[0];
                }
                File st = st(file2);
                if (st != null && st.exists() && st.isFile()) {
                    this.st = st;
                    ZeusLogger.d("Plugin install : unZip count : " + (3 - i));
                    return;
                }
            } catch (Exception e) {
                ZeusLogger.errReport(ZeusLogger.TAG_INIT, "Plugin install : unZip file failed !!!", e);
                re.st(e);
            }
        }
    }

    private com.byazt.ehs.eb l() {
        com.byazt.qlw.st st;
        if (this.st == null) {
            return null;
        }
        try {
            File file = new File(this.st.getAbsolutePath() + "_unzip");
            if (file.exists()) {
                mi.st(file);
                file.mkdirs();
            }
            mi.ix(this.st.getAbsolutePath(), file.getAbsolutePath());
            File[] listFiles = file.listFiles();
            LinkedList linkedList = new LinkedList();
            File file2 = null;
            for (File file3 : listFiles) {
                if (file3.getName().equals("config.json")) {
                    file2 = file3;
                } else if (file3.getName().endsWith(".dex")) {
                    linkedList.add(file3);
                }
            }
            mi.st(this.st);
            ZeusLogger.i(ZeusLogger.TAG_INSTALL, "PluginInstallRunnable Dex deleting downloadFile apkFile=" + this.st);
            this.st = file;
            if (linkedList.size() > 0 && file2 != null && file2.isFile() && (st = com.byazt.qlw.ix.st(file2, linkedList)) != null) {
                return new com.byazt.ehs.eb(st);
            }
        } catch (Exception e) {
            re.st(e);
        }
        return null;
    }

    private File st(File file) {
        if (file.exists() || file.getParent() == null) {
            return file;
        }
        File[] listFiles = new File(file.getParent()).listFiles();
        if (listFiles == null || listFiles.length == 0) {
            return null;
        }
        for (File file2 : listFiles) {
            if (file2.exists() && file2.getName().endsWith(b.b)) {
                return file2;
            }
        }
        return file;
    }

    @Override // java.lang.Runnable
    public void run() {
        st();
    }

    private static void st(String str, int i, @NonNull String str2, int i2, long j, String str3) {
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
            re.st(e);
        }
        com.byazt.jcf.ix.st().st(str, jSONObject, jSONObject3, jSONObject2);
    }

    public boolean st() {
        com.byazt.ehs.eb st;
        File file = this.st;
        if (file != null && file.getName().endsWith(".dex.zip")) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            ZeusLogger.d("Plugin install : start unDexZip file ~~~~");
            st = l();
            if (st != null) {
                st(com.byazt.jcf.ix.mi, ix.st.q, this.ix, 0, SystemClock.elapsedRealtime() - elapsedRealtime, "");
                ZeusLogger.d("Plugin install : finish install from unDexZip success ~~~~");
            } else {
                ZeusLogger.d("Plugin install : finish install from unDexZip fail ~~~~");
            }
        } else {
            if (mi.ix(this.st)) {
                ZeusLogger.d("Plugin install : start unZip file ~~~~");
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                ix();
                st(com.byazt.jcf.ix.mi, ix.st.y, this.ix, 0, SystemClock.elapsedRealtime() - elapsedRealtime2, "");
                ZeusLogger.d("Plugin install : start install from unZip ~~~~");
            } else {
                ZeusLogger.d("Plugin install : start install without unZip ~~~~");
            }
            st = com.byazt.ehs.k.st(this.st);
        }
        if (st == null) {
            ZeusPluginStateListener.postStateChange(this.ix, 7, " read local file package info failed !!! pluginPkg = " + this.ix + " mApkFile.exists = " + this.st.exists());
            StringBuilder sb = new StringBuilder("PluginInstallRunnable read local file package info failed !!! pluginPkg = ");
            sb.append(this.ix);
            ZeusLogger.w(ZeusLogger.TAG_INSTALL, sb.toString());
            return false;
        }
        Plugin plugin = PluginManager.getInstance().getPlugin(st.st);
        if (plugin == null) {
            ZeusPluginStateListener.postStateChange(this.ix, 7, " plugin == null !!! pluginPkg = " + this.ix);
            ZeusLogger.w(ZeusLogger.TAG_INSTALL, "PluginInstallRunnable cannot query valid plugin !!! packageName = " + st.st);
            return false;
        }
        boolean install = plugin.install(this.st, st);
        if (install) {
            ZeusPluginStateListener.postStateChange(st.st, 6, new Object[0]);
        } else {
            ZeusPluginStateListener.postStateChange(st.st, 7, "Internal error.");
        }
        return install;
    }
}
