package com.byazt.aj;

import android.os.SystemClock;
import android.text.TextUtils;
import com.byazt.ip.re;
import com.byazt.qi.mi;
import com.byazt.qi.t;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.pangle.plugin.Plugin;
import java.io.File;
import java.util.Arrays;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1314, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st extends Plugin {
    public com.byazt.qlw.st st;

    public st(JSONObject jSONObject) throws JSONException {
        super(jSONObject);
    }

    private void ix() {
        List<String> t = t.st().t(this.mPkgName);
        if (t == null || t.size() <= 0) {
            return;
        }
        for (String str : t) {
            if (!TextUtils.isEmpty(str)) {
                int st = com.byazt.qlw.ix.st(str);
                if (st != -1) {
                    t.st().ix(str, st, false);
                }
                mi.st(com.byazt.flx.l.st(str));
            }
        }
        t.st().ax(this.mPkgName);
        ZeusLogger.w(ZeusLogger.TAG_INIT, "DexPlugin deleteAliasLastTimePackageName list=".concat(String.valueOf(t)));
    }

    private void l() {
        String v = t.st().v(this.mPkgName);
        if (TextUtils.isEmpty(v)) {
            return;
        }
        String st = com.byazt.flx.l.st(v);
        mi.st(st);
        t.st().sl(this.mPkgName);
        ZeusLogger.w(ZeusLogger.TAG_INIT, "DexPlugin deleteA_PackageName dir=".concat(String.valueOf(st)));
    }

    @Override // com.bytedance.pangle.plugin.Plugin
    public void deleteIfNeeded() {
        if (com.byazt.flx.k.ix(Zeus.getAppApplication()) && t.st().lg(this.mPkgName)) {
            t.st().dm(this.mPkgName);
            String st = com.byazt.flx.l.st(this.mPkgName);
            mi.st(st);
            ZeusLogger.w(ZeusLogger.TAG_INIT, "DexPlugin deleteIfNeeded " + this.mPkgName + " dir=" + st);
            ix();
            l();
        }
    }

    @Override // com.bytedance.pangle.plugin.Plugin
    public JSONObject getJsonConfig() {
        com.byazt.qlw.st stVar = this.st;
        if (stVar == null) {
            return null;
        }
        return stVar.re();
    }

    @Override // com.bytedance.pangle.plugin.Plugin
    public void init() {
        com.byazt.qlw.st stVar;
        if (this.mInitialized) {
            return;
        }
        synchronized (this.initializeLock) {
            try {
                if (this.mInitialized) {
                    return;
                }
                if (com.byazt.flx.k.ix(Zeus.getAppApplication())) {
                    deleteIfNeeded();
                    String v = t.st().v(this.mPkgName);
                    if (TextUtils.isEmpty(v)) {
                        v = this.mPkgName;
                    }
                    int st = com.byazt.qlw.ix.st(v);
                    if (st != -1) {
                        File[] v2 = com.byazt.flx.l.v(v, st);
                        File file = new File(com.byazt.flx.l.sl(v, st));
                        if (v2 != null) {
                            try {
                            } catch (Exception e) {
                                ZeusLogger.w(ZeusLogger.TAG_INSTALL, "DexPlugin initDexPlugins fail throw exception ".concat(String.valueOf(e)));
                                re.st(e);
                            }
                            if (v2.length > 0) {
                                this.st = com.byazt.qlw.ix.st(file, (List<File>) Arrays.asList(v2));
                                if (v2 == null && v2.length > 0 && file.isFile() && (stVar = this.st) != null && stVar.st()) {
                                    updateToInstalled(st);
                                } else {
                                    st = 0;
                                }
                                st(st);
                                ZeusLogger.i(ZeusLogger.TAG_INIT, "DexPlugin initDexPlugins result=".concat(String.valueOf(this)));
                                t.st().st(this.mPkgName);
                                t.st().k(this.mPkgName);
                                t.st().st(this.mPkgName, com.byazt.qi.ix.st(Zeus.getAppApplication()));
                                t.st().st(this.mPkgName, this.mApiVersionCode);
                            }
                        }
                        ZeusLogger.w(ZeusLogger.TAG_INSTALL, "DexPlugin initDexPlugins unDexZip fail throw exception");
                        if (v2 == null) {
                        }
                        st = 0;
                        st(st);
                        ZeusLogger.i(ZeusLogger.TAG_INIT, "DexPlugin initDexPlugins result=".concat(String.valueOf(this)));
                        t.st().st(this.mPkgName);
                        t.st().k(this.mPkgName);
                        t.st().st(this.mPkgName, com.byazt.qi.ix.st(Zeus.getAppApplication()));
                        t.st().st(this.mPkgName, this.mApiVersionCode);
                    }
                    st();
                } else {
                    updateInstallStateFromMainProcess();
                }
                this.mInitialized = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bytedance.pangle.plugin.Plugin
    public boolean install(File file, com.byazt.ehs.eb ebVar) {
        boolean z = false;
        if (ebVar != null) {
            try {
                com.byazt.qlw.st stVar = ebVar.l;
                if (stVar != null) {
                    ZeusLogger.i(ZeusLogger.TAG_INSTALL, "DexPlugin thread name=" + Thread.currentThread().getName() + " install dex from config " + stVar);
                    String ix = stVar.ix();
                    int l = stVar.l();
                    synchronized (this.installLock) {
                        try {
                            ZeusLogger.i(ZeusLogger.TAG_INSTALL, "DexPlugin synchronized begin, packageName=" + ix + " plugin=" + this);
                            boolean st = stVar.st();
                            if (st && (z = com.byazt.qlw.ix.st(stVar, SystemClock.elapsedRealtime()))) {
                                ZeusLogger.i(ZeusLogger.TAG_INSTALL, "DexPlugin markPluginInstalled, packageName=" + ix + " version=" + l);
                            }
                            synchronized (this) {
                                try {
                                    if (!st) {
                                        ZeusLogger.w(ZeusLogger.TAG_INSTALL, "DexPlugin Dex invalid " + ix + ":" + l);
                                    } else if (this.mLifeCycle == 3) {
                                        ZeusLogger.w(ZeusLogger.TAG_INSTALL, "DexPlugin Dex LIFE_LOADED " + ix + ":" + this.mVersionCode);
                                    } else if (z) {
                                        updateToInstalled(l);
                                        ZeusLogger.i(ZeusLogger.TAG_INSTALL, "DexPlugin Dex INSTALLED_SUCCESS " + ix + ":" + l);
                                    } else {
                                        ZeusLogger.w(ZeusLogger.TAG_INSTALL, "DexPlugin Dex INSTALL_FAILED " + ix + ":" + l);
                                    }
                                    mi.st(file);
                                    ZeusLogger.i(ZeusLogger.TAG_INSTALL, "DexPlugin Dex deleting unDexZip pkgName=" + ix + " version=" + l + " apkFile=" + file);
                                } finally {
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } catch (Throwable th2) {
                ZeusLogger.errReport(ZeusLogger.TAG_INSTALL, "DexPlugin DEX ZIP IMPOSSIBLE!!!", th2);
            }
        }
        return z;
    }

    public void st(com.byazt.qlw.st stVar) {
        this.st = stVar;
    }

    @Override // com.bytedance.pangle.plugin.Plugin
    public String toString() {
        return "DexPlugin{pkg=" + this.mPkgName + ", ver=" + this.mVersionCode + ", life=" + this.mLifeCycle + '}';
    }

    private void st(int i) {
        if (com.byazt.flx.k.ix(Zeus.getAppApplication())) {
            ix();
            String v = t.st().v(this.mPkgName);
            if (TextUtils.isEmpty(v)) {
                com.byazt.qlw.ix.st(this.mPkgName, i);
            } else {
                com.byazt.qlw.ix.st(v, i);
            }
        }
    }

    public void st() {
        String st = com.byazt.flx.l.st(this.mPkgName);
        if (TextUtils.isEmpty(st)) {
            return;
        }
        File[] listFiles = new File(st).listFiles();
        if (listFiles == null || listFiles.length == 0) {
            ZeusLogger.d(ZeusLogger.TAG_LOAD, "DexPlugin clear install file, packageName=" + this.mPkgName + " no children files,need delete dir=" + st);
            mi.st(st);
        }
    }
}
