package com.kwad.components.ad.reward.model;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.kwad.components.ad.reward.n.r;
import com.kwad.sdk.core.response.b.e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdMatrixInfo;
import com.kwad.sdk.core.response.model.AdProductInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.CouponInfo;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {
    private String liveStartTime;

    @Nullable
    private com.kwad.components.core.e.d.d mApkDownloadHelper;
    private String originPrice;
    private int playableStyle;
    private String price;
    private String title;
    private String tw;
    private String tx;
    private List<String> vp;
    private String vq;
    private String vr;
    private String vs;
    private boolean vt;
    private String vu;
    private String vv = "查看详情";
    private String vw = "立即预约";
    private List<String> vx;

    @Nullable
    private AdTemplate vy;

    @Nullable
    public static a R(AdTemplate adTemplate) {
        CouponInfo firstCouponList;
        if (adTemplate == null) {
            return null;
        }
        AdInfo eM = e.eM(adTemplate);
        AdProductInfo da = com.kwad.sdk.core.response.b.a.da(eM);
        a aVar = new a();
        String name = da.getName();
        aVar.title = name;
        if (TextUtils.isEmpty(name)) {
            aVar.title = com.kwad.sdk.core.response.b.a.aB(eM);
        }
        aVar.tw = da.getIcon();
        aVar.tx = com.kwad.sdk.core.response.b.a.ay(eM);
        aVar.price = da.getPrice();
        aVar.originPrice = da.getOriginPrice();
        if (!da.isCouponListEmpty() && (firstCouponList = da.getFirstCouponList()) != null) {
            aVar.S(CouponInfo.jinniuFormatCoupon(firstCouponList));
            aVar.R(firstCouponList.getFormattedJinniuPrefix());
        }
        return aVar;
    }

    @Nullable
    public static a S(AdTemplate adTemplate) {
        AdMatrixInfo.MerchantLiveReservationInfo dP = com.kwad.sdk.core.response.b.b.dP(adTemplate);
        a aVar = new a();
        aVar.tw = dP.userHeadUrl;
        aVar.liveStartTime = dP.liveStartTime;
        aVar.title = dP.title;
        aVar.vt = dP.needShowSubscriberCount();
        aVar.vu = dP.getFormattedLiveSubscribeCount();
        aVar.vx = dP.bookUserUrlList;
        AdMatrixInfo.MerchantLiveReservationInfo.LiveReservationPlayEndInfo liveReservationPlayEndInfo = dP.playEndCard;
        aVar.vv = liveReservationPlayEndInfo.detailBtnTitle;
        aVar.vw = liveReservationPlayEndInfo.reservationBtnTitle;
        aVar.vy = adTemplate;
        return aVar;
    }

    @Nullable
    public static a a(r rVar, boolean z) {
        AdTemplate adTemplate;
        if (rVar == null || (adTemplate = rVar.getAdTemplate()) == null) {
            return null;
        }
        AdInfo eM = e.eM(adTemplate);
        a aVar = new a();
        aVar.title = com.kwad.sdk.core.response.b.a.cq(eM);
        aVar.tw = com.kwad.sdk.core.response.b.a.ct(eM);
        aVar.tx = com.kwad.sdk.core.response.b.a.ay(eM);
        aVar.vp = com.kwad.sdk.core.response.b.d.eD(adTemplate);
        aVar.vq = com.kwad.sdk.core.response.b.a.aI(eM);
        aVar.playableStyle = e.n(adTemplate, z);
        aVar.vy = adTemplate;
        aVar.mApkDownloadHelper = rVar.iq();
        return aVar;
    }

    public final String getOriginPrice() {
        return this.originPrice;
    }

    public final String getPrice() {
        return this.price;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String hv() {
        return this.tw;
    }

    public final String hw() {
        return this.tx;
    }

    public final String in() {
        return this.vs;
    }

    public final String io() {
        return this.vr;
    }

    @Nullable
    public final AdTemplate ip() {
        return this.vy;
    }

    @Nullable
    public final com.kwad.components.core.e.d.d iq() {
        return this.mApkDownloadHelper;
    }

    public final List<String> ir() {
        return this.vp;
    }

    public final boolean is() {
        List<String> list = this.vp;
        return list == null || list.size() == 0;
    }

    public final int it() {
        return this.playableStyle;
    }

    public final String iu() {
        return this.vu;
    }

    public final String iv() {
        return this.vw;
    }

    public final boolean iw() {
        return this.vt;
    }

    public final List<String> ix() {
        return this.vx;
    }

    public final String iy() {
        return this.liveStartTime;
    }

    private void S(String str) {
        this.vs = str;
    }

    private void R(String str) {
        this.vr = str;
    }
}
