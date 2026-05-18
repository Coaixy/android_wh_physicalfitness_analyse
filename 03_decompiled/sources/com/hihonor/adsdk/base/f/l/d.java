package com.hihonor.adsdk.base.f.l;

import android.text.TextUtils;
import com.hihonor.adsdk.base.ErrorCode;
import com.hihonor.adsdk.base.HnAds;
import com.hihonor.adsdk.base.R;
import com.hihonor.adsdk.base.api.BaseAd;
import com.hihonor.adsdk.base.f.a;
import com.hihonor.adsdk.base.g.j.d.j;
import com.hihonor.adsdk.base.init.HnAdConfig;
import com.tencent.mm.opensdk.modelbase.BaseReq;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;
import java.util.Locale;
import java.util.Objects;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public abstract class d extends c {
    private static final String hnadsg = "BaseWeChatHandler";
    protected final com.hihonor.adsdk.base.g.j.d.h1.b hnadsf;

    public d(BaseAd baseAd) {
        super(baseAd);
        com.hihonor.adsdk.base.g.j.d.h1.b bVar = new com.hihonor.adsdk.base.g.j.d.h1.b();
        this.hnadsf = bVar;
        bVar.hnadsd(hnadsl());
        bVar.hnadsc(hnadsk());
    }

    public static int hnadsk() {
        return 638058496;
    }

    public static int hnadsl() {
        try {
            HnAdConfig cfg = HnAds.get().getCfg();
            if (cfg != null && !TextUtils.isEmpty(cfg.getWxOpenAppId())) {
                return WXAPIFactory.createWXAPI(HnAds.get().getContext(), cfg.getWxOpenAppId(), false).getWXAppSupportAPI();
            }
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsg, "getWxSupportApi hnAdConfig is null or wxOpenAppId is null", new Object[0]);
            return 0;
        } catch (Throwable th) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsg, "getWxSupportApi error msg = " + th.getMessage(), new Object[0]);
            return 0;
        }
    }

    private void hnadsm() {
        if (!hnadsc()) {
            com.hihonor.adsdk.common.b.b.hnadsc(hnadsa(), "Unable to call reportStartSuccess,Cause by BaseAd is null.", new Object[0]);
            return;
        }
        int hnadsa = com.hihonor.adsdk.base.j.f.hnadsa(this.hnadsa.getPromotionPurpose(), this.hnadsa.getMiniProgramType());
        com.hihonor.adsdk.common.b.b.hnadsc(hnadsa(), "WeChatHandler#reportStartSuccess dpType=" + hnadsa, new Object[0]);
        com.hihonor.adsdk.base.g.j.d.h1.a hnadsa2 = com.hihonor.adsdk.base.g.j.g.b.hnadsa(this.hnadsa);
        BaseAd baseAd = this.hnadsa;
        new j(baseAd, baseAd.getAdUnitId(), hnadsa2, this.hnadsa.getSequence(), hnadsa).hnadsa(-2).hnadsa(this.hnadsa.getDeeplinkUrl()).hnadsa(0L).hnadsb(this.hnadsa.getSequence()).hnadse();
        com.hihonor.adsdk.base.g.k.c.g gVar = new com.hihonor.adsdk.base.g.k.c.g(2, 0);
        BaseAd baseAd2 = this.hnadsa;
        gVar.hnadsa(baseAd2, baseAd2.getTrackUrl().getDpSuccess());
    }

    @Override // com.hihonor.adsdk.base.f.f
    public String hnadsa() {
        return hnadsg;
    }

    @Override // com.hihonor.adsdk.base.f.a
    public boolean hnadsd() {
        return false;
    }

    @Override // com.hihonor.adsdk.base.f.l.c
    public String hnadsf() {
        return HnAds.get().getContext().getString(R.string.ads_app_name_we_chat);
    }

    @Override // com.hihonor.adsdk.base.f.l.c
    public String hnadsg() {
        return (hnadsc() && !TextUtils.isEmpty(this.hnadsa.getAppPackage())) ? this.hnadsa.getAppPackage() : "com.tencent.mm";
    }

    public abstract BaseReq hnadsj();

    @Override // com.hihonor.adsdk.base.f.a
    public void hnadsa(a.b bVar) {
        com.hihonor.adsdk.common.b.b.hnadsc(hnadsa(), "start WeChat internal.", new Object[0]);
        if (!hnadsc()) {
            com.hihonor.adsdk.common.b.b.hnadsc(hnadsa(), "Unable to call startInternal, Cause by BaseAd is null.", new Object[0]);
            return;
        }
        new com.hihonor.adsdk.base.g.j.d.b(this.hnadsa.getSequence(), this.hnadsa.getAdUnitId(), com.hihonor.adsdk.base.g.j.g.b.hnadsa(this.hnadsa)).hnadsb(hnadsh()).hnadsa(-2).hnadsa(this.hnadsa.getDeeplinkUrl()).hnadse();
        if (!hnadsi()) {
            String format = String.format(Locale.ENGLISH, "startMiniAppFail#Start mini app fail. %s APP is not install", hnadsf());
            hnadsa(hnadsh(), -2, this.hnadsf);
            com.hihonor.adsdk.common.b.b.hnadsc(hnadsa(), format, new Object[0]);
            hnadsa(false, ErrorCode.c.hnadsa, 0, format, bVar);
            return;
        }
        HnAdConfig cfg = HnAds.get().getCfg();
        if (cfg != null && !TextUtils.isEmpty(cfg.getWxOpenAppId())) {
            hnadsa(cfg, bVar);
            return;
        }
        String format2 = String.format(Locale.ENGLISH, "startWeChatMiniApp#WeChat start mini app fail.case by:%s", cfg == null ? "hnAdConfig is null" : "wxOpenAppId is empty");
        hnadsa(format2, 1010, hnadsh(), -2, this.hnadsf);
        hnadsa(false, ErrorCode.c.hnadsa, 0, format2, bVar);
        com.hihonor.adsdk.common.b.b.hnadsc(hnadsa(), format2, new Object[0]);
    }

    private void hnadsa(HnAdConfig hnAdConfig, a.b bVar) {
        try {
            IWXAPI createWXAPI = WXAPIFactory.createWXAPI(HnAds.get().getContext(), hnAdConfig.getWxOpenAppId(), false);
            if (createWXAPI.getWXAppSupportAPI() >= 620823808) {
                BaseReq hnadsj = hnadsj();
                if (Objects.isNull(hnadsj)) {
                    hnadsa("startWeChatMiniApp#send request to WeChat,but baseReq is null", 1012, hnadsh(), -2, this.hnadsf);
                    hnadsa(false, ErrorCode.c.hnadsa, 0, "startWeChatMiniApp#send request to WeChat,but baseReq is null", bVar);
                    com.hihonor.adsdk.common.b.b.hnadse(hnadsa(), "startWeChatMiniApp#send request to WeChat,but baseReq is null", new Object[0]);
                    return;
                }
                boolean sendReq = createWXAPI.sendReq(hnadsj);
                com.hihonor.adsdk.common.b.b.hnadsc(hnadsa(), "WeChatHandler# call start wechat result =" + sendReq, new Object[0]);
                if (!sendReq) {
                    hnadsa("startWeChatMiniApp#send request to WeChat,but WeChat back fail.Result is false.", 1013, hnadsh(), -2, this.hnadsf);
                    hnadsa(false, ErrorCode.c.hnadsa, 0, "startWeChatMiniApp#send request to WeChat,but WeChat back fail.Result is false.", bVar);
                    com.hihonor.adsdk.common.b.b.hnadsc(hnadsa(), "startWeChatMiniApp#send request to WeChat,but WeChat back fail.Result is false.", new Object[0]);
                    return;
                } else {
                    hnadsm();
                    hnadsa(true, 0, 0, "WeChat Success", bVar);
                    return;
                }
            }
            String format = String.format(Locale.ENGLISH, "startWeChatMiniApp#WeChat unsupported start mini app.WX app support API is %s.", Integer.valueOf(createWXAPI.getWXAppSupportAPI()));
            hnadsa(format, 1011, hnadsh(), -2, this.hnadsf);
            hnadsa(false, ErrorCode.c.hnadsa, 0, format, bVar);
            com.hihonor.adsdk.common.b.b.hnadsc(hnadsa(), format, new Object[0]);
        } catch (Throwable th) {
            String format2 = String.format(Locale.ENGLISH, "startWeChatMiniApp#Media APP start mini app exception. msg = %s", th.getMessage());
            hnadsa(format2, 1014, hnadsh(), -2, this.hnadsf);
            hnadsa(false, ErrorCode.c.hnadsa, 0, format2, bVar);
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa(), format2, new Object[0]);
        }
    }
}
