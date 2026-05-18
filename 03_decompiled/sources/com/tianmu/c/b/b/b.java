package com.tianmu.c.b.b;

import com.tianmu.ad.base.IBidding;
import com.tianmu.ad.bean.Image;
import com.tianmu.ad.bean.InterstitialAdInfo;
import com.tianmu.ad.bean.MaterialInfo;
import com.tianmu.ad.bean.NativeAdInfo;
import com.tianmu.ad.bean.NativeExpressAdInfo;
import com.tianmu.ad.bean.Video;
import com.tianmu.ad.error.TianmuError;
import com.tianmu.ad.listener.NativeVideoAdListener;
import com.tianmu.ad.listener.VideoListener;
import com.tianmu.ad.model.INativeAd;
import com.tianmu.apilib.utils.TianmuStateUtil;
import com.tianmu.biz.bean.AdOptBean;
import com.tianmu.biz.bean.ECPMBean;
import com.tianmu.biz.bean.VideoAutoPlayType;
import com.tianmu.biz.utils.c1;
import com.tianmu.biz.utils.f0;
import com.tianmu.biz.utils.o0;
import com.tianmu.c.j.i;
import com.tianmu.c.j.l;
import com.tianmu.c.p.n;
import com.tianmu.config.ErrorConfig;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class b implements IBidding {

    /* renamed from: a, reason: collision with root package name */
    protected com.tianmu.c.d.e f10497a;
    protected l b;
    protected boolean d;
    protected com.tianmu.c.r.a.e.a e;
    protected NativeVideoAdListener g;
    protected VideoListener h;
    private boolean j;
    private boolean k;
    private boolean l;
    private ECPMBean m;
    private com.tianmu.biz.listener.f o;
    private int p;
    private int q;
    private long r;
    private boolean s;
    protected MaterialInfo t;
    private String u;
    private String v;
    private AdOptBean w;
    private int c = 0;
    protected int f = VideoAutoPlayType.DEFAULT_PLAY;
    private int n = 1;
    private long i = c1.a();

    public b(com.tianmu.c.d.e eVar) {
        this.f10497a = eVar;
        if (eVar != null) {
            this.u = eVar.f();
            this.v = eVar.g();
            eVar.h();
        }
    }

    private void d(com.tianmu.c.j.c cVar) {
        if (cVar == null || cVar.M() == null) {
            return;
        }
        cVar.M().a(cVar);
    }

    private boolean f() {
        return this.n < 2;
    }

    public String a() {
        return null;
    }

    @Deprecated
    public NativeVideoAdListener b() {
        return this.g;
    }

    public VideoListener c() {
        return this.h;
    }

    public void dOpt() {
        AdOptBean adOptBean = getAdOptBean();
        if (adOptBean != null) {
            adOptBean.dOpt();
        }
    }

    public void deleteAdCatch() {
        l lVar = this.b;
        if (lVar != null) {
            lVar.b();
        }
    }

    public void e() {
        if (isReportBidWin()) {
            return;
        }
        if (isReportBidLoss()) {
            a(ErrorConfig.AD_REPORT_BID_LOSS_BAN_REPORT_WIN_ERROR, ErrorConfig.MSG_AD_REPORT_BID_LOSS_BAN_REPORT_WIN_ERROR);
            return;
        }
        this.j = true;
        if (d()) {
            this.m = new ECPMBean(this.b.c(), this.b.k(), getBidPrice());
            reportMultiBidWin();
        } else {
            a(getAdData(), getBidPrice());
        }
        com.tianmu.c.d.e eVar = this.f10497a;
        if (eVar != null) {
            eVar.s();
        }
    }

    public com.tianmu.c.j.c getAdData() {
        l lVar = this.b;
        if (lVar != null) {
            return lVar.a(getUseKey());
        }
        return null;
    }

    public com.tianmu.c.j.c getAdDataByAdId(String str) {
        l lVar = this.b;
        if (lVar == null || lVar.c() == null) {
            return null;
        }
        return this.b.c().get(str);
    }

    public com.tianmu.c.d.a getAdInfoStatus() {
        l lVar = this.b;
        if (lVar != null) {
            return lVar.b(getUseKey());
        }
        return null;
    }

    public AdOptBean getAdOptBean() {
        if (!isDOpt()) {
            return null;
        }
        if (this.w == null) {
            this.w = new AdOptBean(this.u, this.v, a(), getRenderType(), getCombineAd());
        }
        return this.w;
    }

    @Override // com.tianmu.ad.base.IBidding
    public int getBidFloor() {
        return this.q;
    }

    @Override // com.tianmu.ad.base.IBidding
    public int getBidPrice() {
        return this.p;
    }

    public l getCombineAd() {
        return this.b;
    }

    public String getCombineInfo() {
        l lVar = this.b;
        return lVar != null ? lVar.h() : "";
    }

    public int getDOptP() {
        if (!isDOpt() || this.b.e() == null) {
            return 0;
        }
        return this.b.e().n();
    }

    public long getExpireSeconds() {
        return this.r;
    }

    public long getFirstDisplayTime() {
        l lVar = this.b;
        if (lVar == null) {
            return 0L;
        }
        return (long) (lVar.j() * 1000.0d);
    }

    public String getKey() {
        return getUseKey();
    }

    public List<String> getKeys() {
        l lVar = this.b;
        if (lVar != null) {
            return lVar.k();
        }
        return null;
    }

    public MaterialInfo getMaterialInfo() {
        return this.t;
    }

    public String getNextKey() {
        int i = this.c + 1;
        if (getKeys() == null || i >= getKeys().size()) {
            return null;
        }
        this.c = i;
        this.n++;
        return getUseKey();
    }

    public int getRenderType() {
        return 1;
    }

    public String getUseKey() {
        l lVar = this.b;
        if (lVar != null) {
            return lVar.a(this.c);
        }
        return null;
    }

    public int getVideoAutoPlayType() {
        return this.f;
    }

    public com.tianmu.c.r.a.e.a getVideoStatusBean() {
        return this.e;
    }

    public List<String> getWinAdIds() {
        l lVar = this.b;
        return lVar != null ? lVar.m() : new ArrayList();
    }

    public boolean hasShow() {
        return this.l;
    }

    public void iDOpt() {
        AdOptBean adOptBean = getAdOptBean();
        if (adOptBean != null) {
            adOptBean.iDOpt();
        }
    }

    public boolean isAvailable() {
        int i;
        String str;
        if (this.f10497a != null) {
            if (hasShow()) {
                return true;
            }
            if (isReportBidLoss()) {
                i = ErrorConfig.AD_REPORT_BID_LOSS_BAN_SHOW_ERROR;
                str = ErrorConfig.MSG_AD_REPORT_BID_LOSS_BAN_SHOW_ERROR;
            } else {
                if (!isOvertime()) {
                    return true;
                }
                i = ErrorConfig.AD_SHOW_TIME_OUT_ERROR;
                str = ErrorConfig.MSG_AD_SHOW_TIME_OUT_ERROR;
            }
            a(i, str);
        }
        return false;
    }

    public boolean isDOpt() {
        if (TianmuStateUtil.checkPool()) {
            f0.a("抓包模式 : 开启");
            l lVar = this.b;
            if (lVar != null && lVar.o()) {
                return true;
            }
        } else {
            f0.a("抓包模式 : 关闭");
        }
        return false;
    }

    public boolean isExpose(String str) {
        if (getAdInfoStatus() != null) {
            com.tianmu.c.d.a adInfoStatus = getAdInfoStatus(str);
            if ((adInfoStatus.e() && adInfoStatus.c()) || adInfoStatus.a() || ((adInfoStatus.d() && adInfoStatus.e()) || (adInfoStatus.c() && adInfoStatus.b()))) {
                return true;
            }
        }
        return false;
    }

    public boolean isMute() {
        return this.d;
    }

    public boolean isOvertime() {
        return c1.a() - this.i > this.r;
    }

    public boolean isReportBidLoss() {
        return this.k;
    }

    public boolean isReportBidWin() {
        return this.j;
    }

    public void pOpt() {
        AdOptBean adOptBean = getAdOptBean();
        if (adOptBean != null) {
            adOptBean.pOpt();
        }
    }

    public void pause() {
    }

    public void release() {
        if (this.o != null) {
            this.o = null;
        }
        l lVar = this.b;
        if (lVar != null) {
            lVar.p();
        }
        AdOptBean adOptBean = this.w;
        if (adOptBean != null) {
            adOptBean.release();
        }
    }

    public void reportMultiBidWin() {
        if (d() && this.m != null) {
            try {
                com.tianmu.c.j.c cVar = this.b.c().get(this.b.k().get(0));
                com.tianmu.c.j.c cVar2 = this.b.c().get(this.b.k().get(1));
                a(cVar, this.m.getAdSettlementPrice1());
                a(cVar2, this.m.getAdSettlementPrice2());
            } catch (Exception unused) {
            }
        }
    }

    public void reportMultiExpose() {
        if (this.s) {
            return;
        }
        this.s = true;
        if (d()) {
            com.tianmu.c.j.c cVar = this.b.c().get(this.b.k().get(0));
            com.tianmu.c.j.c cVar2 = this.b.c().get(this.b.k().get(1));
            d(cVar);
            b(cVar2);
        }
    }

    public void resetKeyPosition() {
        this.c = 0;
    }

    public void resume() {
    }

    @Override // com.tianmu.ad.base.IBidding
    public void sendLossNotice(int i, int i2) {
        int i3;
        String str;
        if (isReportBidLoss()) {
            i3 = ErrorConfig.AD_ALREADY_REPORT_BID_LOSS_ERROR;
            str = ErrorConfig.MSG_AD_ALREADY_REPORT_BID_LOSS_ERROR;
        } else {
            if (!isReportBidWin()) {
                this.k = true;
                if ((c1.a() - this.i) - this.r >= 600) {
                    f0.a("The current ad has expired for more than 1 hour and cannot be reported as lost");
                    return;
                }
                boolean d = com.tianmu.c.p.a.d().d(a());
                l lVar = this.b;
                if (d) {
                    if (lVar != null) {
                        lVar.b(i, i2);
                    }
                } else if (lVar != null) {
                    lVar.a(i, i2);
                }
                com.tianmu.c.d.e eVar = this.f10497a;
                if (eVar != null) {
                    eVar.a(i, i2, d);
                    return;
                }
                return;
            }
            i3 = ErrorConfig.AD_REPORT_BID_WIN_BAN_REPORT_LOSS_ERROR;
            str = ErrorConfig.MSG_AD_REPORT_BID_WIN_BAN_REPORT_LOSS_ERROR;
        }
        a(i3, str);
    }

    @Override // com.tianmu.ad.base.IBidding
    public void sendWin() {
        e();
    }

    @Override // com.tianmu.ad.base.IBidding
    public void sendWinNotice(int i) {
        e();
    }

    public void setHasShow(boolean z) {
        this.l = z;
    }

    public void setMute(boolean z) {
        this.d = z;
    }

    public void setRenderListener(com.tianmu.biz.listener.f fVar) {
        this.o = fVar;
    }

    private void b(com.tianmu.c.j.c cVar) {
        if (cVar == null || cVar.M() == null) {
            return;
        }
        n.b().a(cVar.M().a((INativeAd) cVar));
    }

    private void c(com.tianmu.c.j.c cVar) {
        a(cVar);
        this.p = cVar.o();
        this.q = cVar.n();
    }

    private void e(com.tianmu.c.j.c cVar) {
        Video video;
        if (cVar == null) {
            return;
        }
        Image y = cVar.y();
        List<Image> z = cVar.z();
        if (cVar instanceof i) {
            i iVar = (i) cVar;
            String videoUrl = iVar.getVideoUrl();
            long n0 = iVar.n0();
            video = new Video(videoUrl, (int) n0, (int) iVar.o0(), iVar.E0(), iVar.s0());
        } else {
            video = null;
        }
        this.t = new MaterialInfo(y, z, video);
    }

    public void a(int i, String str) {
        if (i == -3014 && this.o != null) {
            l lVar = this.b;
            if (lVar == null || lVar.c() == null || this.b.c().size() <= 1) {
                if ((this.f10497a instanceof com.tianmu.c.o.b) && (this instanceof InterstitialAdInfo)) {
                    return;
                }
            } else if (f()) {
                this.o.a();
                return;
            } else if (this.n == 2) {
                this.o.b();
                return;
            }
        }
        com.tianmu.c.d.e eVar = this.f10497a;
        if (eVar != null) {
            if ((eVar instanceof com.tianmu.c.o.d) && (this instanceof NativeExpressAdInfo)) {
                ((com.tianmu.c.o.d) eVar).onRenderFailed((NativeExpressAdInfo) this, new TianmuError(i, str));
            } else if ((eVar instanceof com.tianmu.c.o.c) && (this instanceof NativeAdInfo)) {
                ((com.tianmu.c.o.c) eVar).onRenderFailed((NativeAdInfo) this, new TianmuError(i, str));
            } else {
                eVar.onAdFailed(new TianmuError(i, str));
            }
        }
    }

    public boolean d() {
        l lVar = this.b;
        if (lVar != null) {
            return lVar.n();
        }
        return false;
    }

    public com.tianmu.c.j.c getAdData(String str) {
        l lVar = this.b;
        if (lVar != null) {
            return lVar.a(str);
        }
        return null;
    }

    public com.tianmu.c.d.a getAdInfoStatus(String str) {
        l lVar = this.b;
        if (lVar != null) {
            return lVar.b(str);
        }
        return null;
    }

    public void a(com.tianmu.c.j.c cVar) {
        if (cVar == null) {
            return;
        }
        e(cVar);
    }

    private void a(com.tianmu.c.j.c cVar, int i) {
        if (cVar == null) {
            return;
        }
        cVar.d(i);
        cVar.a(i, getCombineInfo(), "", "");
    }

    public void a(l lVar) {
        this.b = lVar;
        this.r = lVar.l();
        com.tianmu.c.j.c a2 = this.b.a(getUseKey());
        if (a2 == null) {
            return;
        }
        if (!d()) {
            c(a2);
            return;
        }
        a(a2);
        this.p = this.b.g();
        this.q = o0.a(this.b.c(), this.b.k(), this.p);
    }
}
