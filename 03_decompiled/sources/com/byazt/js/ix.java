package com.byazt.js;

import com.byazt.gf.AdDownloadController;
import com.byazt.gf.AdDownloadEventConfig;
import com.byazt.gf.AdDownloadModel;
import com.byazt.lkz.DeepLink;
import com.byazt.qjk.DownloadController;
import com.byazt.qjk.DownloadEventConfig;
import com.byazt.qjk.DownloadModel;
import com.byazt.wmm.AdBaseConstants;
import com.byazt.yyx.sl;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1382, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix implements st {

    /* renamed from: a, reason: collision with root package name */
    public boolean f3793a;
    public boolean aa;
    public long ab;
    public long an;
    public boolean au;
    public int ax;
    public long b;
    public boolean by;
    public boolean c;
    public transient boolean d;
    public String dm;
    public long ds;
    public int dw;
    public int e;
    public final AtomicBoolean eb;
    public int ek;
    public String f;
    public String g;
    public int gi;
    public boolean gu;
    public long i;
    public boolean ix;
    public int iy;
    public boolean j;
    public boolean ja;
    public boolean jf;
    public long jz;
    public final AtomicBoolean k;
    public final AtomicBoolean l;
    public int lg;
    public String m;
    public long mi;
    public int mp;
    public boolean n;
    public long nh;
    public boolean o;

    @AdBaseConstants.FunnelType
    public int oj;
    public boolean oy;
    public JSONObject p;
    public boolean px;
    public String q;
    public long qj;
    public boolean qm;
    public long re;
    public int rt;
    public String s;
    public String sl;
    public boolean sp;
    public boolean st;
    public String t;
    public boolean tf;
    public String tp;
    public String uh;
    public String ut;
    public String v;
    public boolean vr;
    public String vz;
    public long wg;
    public int wy;
    public int x;
    public String y;
    public boolean yq;
    public long z;
    public boolean zw;

    private ix() {
        this.lg = 1;
        this.jf = true;
        this.c = false;
        this.dw = 0;
        this.gi = 0;
        this.vr = false;
        this.by = false;
        this.j = true;
        this.yq = true;
        this.st = true;
        this.ix = true;
        this.l = new AtomicBoolean(false);
        this.k = new AtomicBoolean(false);
        this.eb = new AtomicBoolean(false);
        this.oj = 1;
        this.f3793a = true;
        this.ds = -1L;
    }

    public long a() {
        return this.b;
    }

    public String aa() {
        return this.vz;
    }

    public int ab() {
        return this.wy;
    }

    public String an() {
        return this.ut;
    }

    public boolean au() {
        return this.aa;
    }

    @Override // com.byazt.js.st
    public List<String> ax() {
        return null;
    }

    public long b() {
        return this.jz;
    }

    public String by() {
        return this.f;
    }

    public synchronized void c() {
        this.dw++;
    }

    public boolean d() {
        return this.oy;
    }

    public void dm(int i) {
        this.rt = i;
    }

    public boolean ds() {
        return this.tf;
    }

    public int dw() {
        return this.gi;
    }

    @Override // com.byazt.js.st
    public JSONObject e() {
        return null;
    }

    public void eb(long j) {
        this.mi = j;
    }

    @Override // com.byazt.js.st
    public Object ek() {
        return null;
    }

    @Override // com.byazt.js.st
    public JSONObject f() {
        return null;
    }

    @Override // com.byazt.js.st
    public int g() {
        return -1;
    }

    public synchronized void gi() {
        this.gi++;
    }

    public String gu() {
        return this.s;
    }

    public void i(boolean z) {
        this.qm = z;
    }

    public void ix(int i) {
        this.gi = i;
    }

    public void iy(boolean z) {
        this.ja = z;
    }

    public int j() {
        return this.rt;
    }

    public boolean ja() {
        return this.vr;
    }

    public void jf(boolean z) {
        this.ix = z;
    }

    public boolean jz() {
        return this.au;
    }

    public void k(int i) {
        this.mp = i;
    }

    public void l(long j) {
        this.ab = j;
    }

    public void lg(int i) {
        this.oj = i;
    }

    @Override // com.byazt.js.st
    public String m() {
        return this.uh;
    }

    @Override // com.byazt.js.st
    public JSONObject mi() {
        return this.p;
    }

    public String mp() {
        return this.y;
    }

    public long n() {
        return this.wg;
    }

    public boolean nh() {
        return this.by;
    }

    public boolean o() {
        return this.qm;
    }

    public boolean oj() {
        return this.gu;
    }

    public AdDownloadModel oy() {
        return new AdDownloadModel.Builder().setAdId(this.re).setExtraValue(this.mi).setLogExtra(this.dm).setPackageName(this.m).setExtra(this.p).setIsAd(this.jf).setVersionCode(this.iy).setVersionName(this.f).setDownloadUrl(this.v).setModelType(this.ax).setMimeType(this.ut).setAppName(this.q).setAppIcon(this.g).setTaskKey(this.vz).setDeepLink(new DeepLink(this.sl, this.t, null)).build();
    }

    @Override // com.byazt.js.st
    public DownloadController p() {
        return vz();
    }

    public boolean px() {
        return this.n;
    }

    @Override // com.byazt.js.st
    public int q() {
        return this.x;
    }

    public long qj() {
        long j = this.qj;
        return j == 0 ? this.i : j;
    }

    public AdDownloadEventConfig qm() {
        return new AdDownloadEventConfig.Builder().setClickButtonTag(this.uh).setRefer(this.tp).setIsEnableV3Event(this.zw).build();
    }

    public void re(long j) {
        if (j > 0) {
            this.i = j;
        }
    }

    public boolean rt() {
        return this.px;
    }

    public boolean s() {
        return this.d;
    }

    @Override // com.byazt.js.st
    public long sl() {
        return this.mi;
    }

    public boolean sp() {
        return this.o;
    }

    public void st(int i) {
        this.dw = i;
    }

    @Override // com.byazt.js.st
    public boolean t() {
        return this.zw;
    }

    public JSONObject tf() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mId", this.re);
            jSONObject.put("mExtValue", this.mi);
            jSONObject.put("mLogExtra", this.dm);
            jSONObject.put("mDownloadStatus", this.lg);
            jSONObject.put("mPackageName", this.m);
            jSONObject.put("mIsAd", this.jf);
            jSONObject.put("mTimeStamp", this.i);
            jSONObject.put("mExtras", this.p);
            jSONObject.put("mVersionCode", this.iy);
            jSONObject.put("mVersionName", this.f);
            jSONObject.put("mDownloadId", this.x);
            jSONObject.put("mIsV3Event", this.zw);
            jSONObject.put("mScene", this.rt);
            jSONObject.put("mEventTag", this.uh);
            jSONObject.put("mEventRefer", this.tp);
            jSONObject.put("mDownloadUrl", this.v);
            jSONObject.put("mEnableBackDialog", this.c);
            jSONObject.put("hasSendInstallFinish", this.l.get());
            jSONObject.put("hasSendDownloadFailedFinally", this.k.get());
            jSONObject.put("hasDoRebootMarketInstallFinishCheck", this.eb.get());
            jSONObject.put("mLastFailedErrCode", this.mp);
            jSONObject.put("mLastFailedErrMsg", this.y);
            jSONObject.put("mOpenUrl", this.sl);
            jSONObject.put("mLinkMode", this.ek);
            jSONObject.put("mDownloadMode", this.e);
            jSONObject.put("mModelType", this.ax);
            jSONObject.put("mAppName", this.q);
            jSONObject.put("mAppIcon", this.g);
            jSONObject.put("mDownloadFailedTimes", this.dw);
            long j = this.qj;
            if (j == 0) {
                j = this.i;
            }
            jSONObject.put("mRecentDownloadResumeTime", j);
            jSONObject.put("mClickPauseTimes", this.gi);
            jSONObject.put("mJumpInstallTime", this.z);
            jSONObject.put("mCancelInstallTime", this.ab);
            jSONObject.put("mLastFailedResumeCount", this.wy);
            jSONObject.put("mIsUpdateDownload", this.vr);
            jSONObject.put("mOriginMimeType", this.ut);
            jSONObject.put("mIsPatchApplyHandled", this.by);
            jSONObject.put("downloadFinishReason", this.s);
            jSONObject.put("clickDownloadTime", this.jz);
            jSONObject.put("clickDownloadSize", this.b);
            jSONObject.put("installAfterCleanSpace", this.gu);
            jSONObject.put("funnelType", this.oj);
            jSONObject.put("webUrl", this.t);
            jSONObject.put("enableShowComplianceDialog", this.f3793a);
            jSONObject.put("isAutoDownloadOnCardShow", this.ja);
            jSONObject.put("enable_new_activity", this.j ? 1 : 0);
            jSONObject.put("enable_pause", this.yq ? 1 : 0);
            jSONObject.put("enable_ah", this.st ? 1 : 0);
            jSONObject.put("enable_am", this.ix ? 1 : 0);
            jSONObject.putOpt("intent_jump_browser_success", Boolean.valueOf(this.qm));
            jSONObject.put("task_key", this.vz);
            jSONObject.putOpt("market_install_finish_check_start_timestamp", Long.valueOf(this.wg));
            jSONObject.putOpt("download_pause_timestamp", Long.valueOf(this.an));
            jSONObject.putOpt("download_finish_timestamp", Long.valueOf(this.nh));
        } catch (Exception e) {
            sl.g().st(e, "NativeDownloadModel toJson");
        }
        return jSONObject;
    }

    public String tp() {
        return this.q;
    }

    public long uh() {
        return this.ds;
    }

    public int ut() {
        return this.iy;
    }

    @Override // com.byazt.js.st
    public JSONObject v() {
        return null;
    }

    public long vr() {
        return this.i;
    }

    public AdDownloadController vz() {
        return new AdDownloadController.Builder().setIsEnableBackDialog(this.c).setLinkMode(this.ek).setDownloadMode(this.e).setEnableShowComplianceDialog(this.f3793a).setEnableAH(this.st).setEnableAM(this.ix).build();
    }

    public int wy() {
        return this.mp;
    }

    public int x() {
        return this.dw;
    }

    public int y() {
        return this.lg;
    }

    public boolean yq() {
        return this.c;
    }

    public long z() {
        return this.z;
    }

    public int zw() {
        return this.ek;
    }

    public void ax(boolean z) {
        this.tf = z;
    }

    @Override // com.byazt.js.st
    public int dm() {
        return this.oj;
    }

    public void e(boolean z) {
        this.f3793a = z;
    }

    public void eb(int i) {
        this.lg = i;
    }

    public void ek(boolean z) {
        this.oy = z;
    }

    public void f(boolean z) {
        this.j = z;
    }

    public void g(boolean z) {
        this.st = z;
    }

    @Override // com.byazt.js.st
    public DownloadEventConfig i() {
        return qm();
    }

    public void ix(long j) {
        this.z = j;
    }

    @Override // com.byazt.js.st
    public boolean iy() {
        return this.j;
    }

    @Override // com.byazt.js.st
    public DownloadModel jf() {
        return oy();
    }

    public void k(long j) {
        this.re = j;
    }

    public void l(int i) {
        this.wy = i;
    }

    @Override // com.byazt.js.st
    public String lg() {
        return this.tp;
    }

    public void m(String str) {
        this.q = str;
    }

    public void mi(int i) {
        this.x = i;
    }

    public void q(boolean z) {
        this.yq = z;
    }

    public void re(int i) {
        this.iy = i;
    }

    public void sl(int i) {
        this.ax = i;
    }

    public void st(long j) {
        this.qj = j;
    }

    public void t(String str) {
        this.ut = str;
    }

    public void v(String str) {
        this.g = str;
    }

    public void ax(String str) {
        this.vz = str;
    }

    public void dm(String str) {
        this.v = str;
    }

    @Override // com.byazt.js.st
    public String eb() {
        return this.m;
    }

    @Override // com.byazt.js.st
    public long ix() {
        return this.re;
    }

    @Override // com.byazt.js.st
    public String k() {
        return this.dm;
    }

    public void l(String str) {
        this.dm = str;
    }

    public void lg(String str) {
        this.sl = str;
    }

    public void m(int i) {
        this.ek = i;
    }

    public void mi(String str) {
        this.tp = str;
    }

    public void re(String str) {
        this.uh = str;
    }

    public void sl(String str) {
        this.s = str;
    }

    public void st(String str) {
        this.y = str;
    }

    public void t(boolean z) {
        this.aa = z;
    }

    public void v(int i) {
        this.e = i;
    }

    public void dm(long j) {
        this.jz = j;
    }

    public void eb(String str) {
        this.t = str;
    }

    public void ix(String str) {
        this.m = str;
    }

    public void k(String str) {
        this.f = str;
    }

    @Override // com.byazt.js.st
    public boolean l() {
        return this.jf;
    }

    public void lg(long j) {
        this.b = j;
    }

    public void m(boolean z) {
        this.d = z;
    }

    public void mi(long j) {
        this.ds = j;
    }

    @Override // com.byazt.js.st
    public String re() {
        return this.sl;
    }

    public void sl(boolean z) {
        this.n = z;
    }

    public void st(boolean z) {
        this.jf = z;
    }

    public void v(boolean z) {
        this.o = z;
    }

    public void dm(boolean z) {
        this.vr = z;
    }

    public void eb(boolean z) {
        this.px = z;
    }

    public void ix(boolean z) {
        this.zw = z;
    }

    public void k(boolean z) {
        this.sp = z;
    }

    public void l(boolean z) {
        this.c = z;
    }

    public void lg(boolean z) {
        this.by = z;
    }

    public void m(long j) {
        this.wg = j;
    }

    public void mi(boolean z) {
        this.au = z;
    }

    public void re(boolean z) {
        this.gu = z;
    }

    public void sl(long j) {
        this.nh = j;
    }

    public void st(JSONObject jSONObject) {
        this.p = jSONObject;
    }

    public void v(long j) {
        this.an = j;
    }

    public static ix ix(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        ix ixVar = new ix();
        try {
            ixVar.k(com.byazt.lfu.ix.st(jSONObject, "mId"));
            ixVar.eb(com.byazt.lfu.ix.st(jSONObject, "mExtValue"));
            ixVar.l(jSONObject.optString("mLogExtra"));
            ixVar.eb(jSONObject.optInt("mDownloadStatus"));
            ixVar.ix(jSONObject.optString("mPackageName"));
            boolean z = true;
            ixVar.st(jSONObject.optBoolean("mIsAd", true));
            ixVar.re(com.byazt.lfu.ix.st(jSONObject, "mTimeStamp"));
            ixVar.re(jSONObject.optInt("mVersionCode"));
            ixVar.k(jSONObject.optString("mVersionName"));
            ixVar.mi(jSONObject.optInt("mDownloadId"));
            ixVar.ix(jSONObject.optBoolean("mIsV3Event"));
            ixVar.dm(jSONObject.optInt("mScene"));
            ixVar.re(jSONObject.optString("mEventTag"));
            ixVar.mi(jSONObject.optString("mEventRefer"));
            ixVar.dm(jSONObject.optString("mDownloadUrl"));
            ixVar.l(jSONObject.optBoolean("mEnableBackDialog"));
            ixVar.l.set(jSONObject.optBoolean("hasSendInstallFinish"));
            ixVar.k.set(jSONObject.optBoolean("hasSendDownloadFailedFinally"));
            ixVar.eb.set(jSONObject.optBoolean("hasDoRebootMarketInstallFinishCheck"));
            ixVar.k(jSONObject.optInt("mLastFailedErrCode"));
            ixVar.st(jSONObject.optString("mLastFailedErrMsg"));
            ixVar.lg(jSONObject.optString("mOpenUrl"));
            ixVar.m(jSONObject.optInt("mLinkMode"));
            ixVar.v(jSONObject.optInt("mDownloadMode"));
            ixVar.sl(jSONObject.optInt("mModelType"));
            ixVar.m(jSONObject.optString("mAppName"));
            ixVar.v(jSONObject.optString("mAppIcon"));
            ixVar.st(jSONObject.optInt("mDownloadFailedTimes", 0));
            ixVar.st(com.byazt.lfu.ix.st(jSONObject, "mRecentDownloadResumeTime"));
            ixVar.ix(jSONObject.optInt("mClickPauseTimes"));
            ixVar.ix(com.byazt.lfu.ix.st(jSONObject, "mJumpInstallTime"));
            ixVar.l(com.byazt.lfu.ix.st(jSONObject, "mCancelInstallTime"));
            ixVar.l(jSONObject.optInt("mLastFailedResumeCount"));
            ixVar.sl(jSONObject.optString("downloadFinishReason"));
            ixVar.lg(jSONObject.optLong("clickDownloadSize"));
            ixVar.dm(jSONObject.optLong("clickDownloadTime"));
            ixVar.dm(jSONObject.optBoolean("mIsUpdateDownload"));
            ixVar.t(jSONObject.optString("mOriginMimeType"));
            ixVar.lg(jSONObject.optBoolean("mIsPatchApplyHandled"));
            ixVar.re(jSONObject.optBoolean("installAfterCleanSpace"));
            ixVar.lg(jSONObject.optInt("funnelType", 1));
            ixVar.eb(jSONObject.optString("webUrl"));
            ixVar.e(jSONObject.optBoolean("enableShowComplianceDialog", true));
            ixVar.iy(jSONObject.optBoolean("isAutoDownloadOnCardShow"));
            ixVar.f(jSONObject.optInt("enable_new_activity", 1) == 1);
            ixVar.q(jSONObject.optInt("enable_pause", 1) == 1);
            ixVar.g(jSONObject.optInt("enable_ah", 1) == 1);
            if (jSONObject.optInt("enable_am", 1) != 1) {
                z = false;
            }
            ixVar.jf(z);
            ixVar.st(jSONObject.optJSONObject("mExtras"));
            ixVar.i(jSONObject.optBoolean("intent_jump_browser_success"));
            ixVar.ax(jSONObject.optString("task_key"));
            ixVar.m(jSONObject.optLong("market_install_finish_check_start_timestamp"));
            ixVar.v(jSONObject.optLong("download_pause_timestamp", 0L));
            ixVar.sl(jSONObject.optLong("download_finish_timestamp", 0L));
        } catch (Exception e) {
            sl.g().st(e, "NativeDownloadModel fromJson");
        }
        return ixVar;
    }

    @Override // com.byazt.js.st
    public String st() {
        return this.v;
    }

    public ix(DownloadModel downloadModel, DownloadEventConfig downloadEventConfig, DownloadController downloadController) {
        this(downloadModel, downloadEventConfig, downloadController, 0);
    }

    public ix(DownloadModel downloadModel, DownloadEventConfig downloadEventConfig, DownloadController downloadController, int i) {
        this.lg = 1;
        this.jf = true;
        this.c = false;
        this.dw = 0;
        this.gi = 0;
        this.vr = false;
        this.by = false;
        this.j = true;
        this.yq = true;
        this.st = true;
        this.ix = true;
        this.l = new AtomicBoolean(false);
        this.k = new AtomicBoolean(false);
        this.eb = new AtomicBoolean(false);
        this.oj = 1;
        this.f3793a = true;
        this.ds = -1L;
        this.re = downloadModel.getId();
        this.mi = downloadModel.getExtraValue();
        this.dm = downloadModel.getLogExtra();
        this.m = downloadModel.getPackageName();
        this.p = downloadModel.getExtra();
        this.jf = downloadModel.isAd();
        this.iy = downloadModel.getVersionCode();
        this.f = downloadModel.getVersionName();
        this.v = downloadModel.getDownloadUrl();
        if (downloadModel.getDeepLink() != null) {
            this.sl = downloadModel.getDeepLink().getOpenUrl();
            this.t = downloadModel.getDeepLink().getWebUrl();
        }
        this.ax = downloadModel.getModelType();
        this.q = downloadModel.getName();
        this.g = downloadModel.getAppIcon();
        this.ut = downloadModel.getMimeType();
        this.uh = downloadEventConfig.getClickButtonTag();
        this.tp = downloadEventConfig.getRefer();
        this.zw = downloadEventConfig.isEnableV3Event();
        this.c = downloadController.isEnableBackDialog();
        this.ek = downloadController.getLinkMode();
        this.e = downloadController.getDownloadMode();
        this.f3793a = downloadController.enableShowComplianceDialog();
        this.ja = downloadController.isAutoDownloadOnCardShow();
        this.j = downloadController.enableNewActivity();
        this.st = downloadController.enableAH();
        this.ix = downloadController.enableAM();
        this.x = i;
        long currentTimeMillis = System.currentTimeMillis();
        this.i = currentTimeMillis;
        this.qj = currentTimeMillis;
        this.by = downloadModel.shouldDownloadWithPatchApply();
        if (downloadModel instanceof AdDownloadModel) {
            this.vz = ((AdDownloadModel) downloadModel).getTaskKey();
        }
    }
}
