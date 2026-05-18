package com.kwad.sdk;

import com.kwad.sdk.components.DevelopMangerComponents;
import com.tianmu.http.constant.HttpConstant;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class h {
    public static String EH() {
        String str = HttpConstant.HTTPS + com.kwad.sdk.core.network.idc.a.Mh().Y("api", "open.e.kuaishou.com");
        com.kwad.sdk.components.d.f(DevelopMangerComponents.class);
        return str;
    }

    private static String EI() {
        return HttpConstant.HTTPS + com.kwad.sdk.core.network.idc.a.Mh().Y("eapi", "api.e.kuaishou.com");
    }

    public static String EJ() {
        return EH() + "/rest/e/v3/open/univ";
    }

    public static String EK() {
        return EH() + "/rest/e/v4/open/univ";
    }

    public static String EL() {
        return EH() + "/rest/e/open/user/follow";
    }

    public static String EM() {
        return EI() + "/rest/e/v1/x7coupon/receive";
    }

    public static String EN() {
        return EH() + "/rest/e/v4/open/univ/bidding";
    }

    public static String EO() {
        return EH() + "/rest/e/v4/open/univ/getMaterial";
    }

    public static String EP() {
        return EH() + "/rest/e/v3/open/logBatch";
    }

    public static String EQ() {
        return EH() + "/rest/e/v3/open/config";
    }

    public static String ER() {
        return EH() + "/rest/e/v3/open/callback";
    }

    public static String ES() {
        return EH() + "/rest/e/v3/open/crashLog";
    }

    public static String ET() {
        return EH() + "/rest/e/v3/open/appCheck";
    }

    public static String EU() {
        return EH() + "/rest/e/v3/open/collect";
    }

    public static String EV() {
        return EH() + "/rest/e/v3/open/checkReward";
    }

    public static String EW() {
        return EH() + "/rest/e/v3/open/rewardFraudVerify";
    }

    public static String EX() {
        return EH() + "/rest/e/v3/open/kwaiGeoLocation";
    }

    public static String EY() {
        return EH() + "/rest/e/v3/open/getMiMarketUrl";
    }

    public static String EZ() {
        return EH() + "/rest/e/v3/open/user/auth";
    }

    public static String Fa() {
        return "https://style-browse-openapi.test.gifshow.com//rest/e/internal/adBrowse";
    }

    public static String Fb() {
        return EH() + "/rest/e/v3/open/conversionStatus";
    }

    public static String Fc() {
        return EH() + "/rest/e/v3/open/uaid";
    }

    public static String Fd() {
        return "https://msg.cmpassport.com/h5/uaidAdGetMobile";
    }

    public static String Fe() {
        return EH() + "/rest/e/v3/open/sdk/warmup";
    }

    public static String Ff() {
        return EH() + "/rest/e/open/live/like/send";
    }

    public static String Fg() {
        return EH() + "/rest/e/open/live/comment/history";
    }

    public static String Fh() {
        return EH() + "/rest/e/open/live/comment/send";
    }

    public static String Fi() {
        return EH() + "/rest/e/open/live/startPlay";
    }

    public static String Fj() {
        return EH() + "/rest/e/open/live/stop";
    }

    public static String Fk() {
        return EH() + "/rest/e/open/live/newPlayurl";
    }

    public static String Fl() {
        return EH() + "/rest/e/open/emotion/package";
    }

    public static String cL(String str) {
        return str + "/rest/e/system/speed";
    }
}
