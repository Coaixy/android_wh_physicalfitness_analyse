package com.tianmu.biz.utils;

import android.text.TextUtils;
import com.cdo.oaps.ad.OapsKey;
import com.heytap.msp.mobad.api.params.INativeAdvanceData;
import com.hihonor.updater.installsdk.api.TraceUrlData;
import com.huawei.hms.push.AttributionReporter;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.huawei.openalliance.ad.constant.ba;
import com.huawei.openalliance.ad.constant.br;
import com.opos.mobad.activity.VideoActivity;
import com.tencent.open.SocialConstants;
import com.tianmu.ad.bean.Image;
import com.tianmu.biz.bean.AdType;
import com.tianmu.c.j.a;
import com.tianmu.c.j.q;
import com.tianmu.c.j.r;
import com.yfanads.android.libs.net.UrlConst;
import com.zjwh.android_wh_physicalfitness.utils.CacheDataUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class s {
    private static com.tianmu.c.j.a a(JSONObject jSONObject) {
        return b(jSONObject);
    }

    private static com.tianmu.c.j.a b(JSONObject jSONObject) {
        try {
            JSONObject optJSONObject = jSONObject.optJSONObject("appPromotion");
            int optInt = jSONObject.optInt("downloadType", 0);
            if (optJSONObject != null) {
                String optString = optJSONObject.optString("appName");
                String optString2 = optJSONObject.optString(AttributionReporter.APP_VERSION);
                String optString3 = optJSONObject.optString("appIconUrl");
                String optString4 = optJSONObject.optString("advertiserName");
                String optString5 = optJSONObject.optString(ba.ad);
                String optString6 = optJSONObject.optString("privacyPolicyInfo");
                String optString7 = optJSONObject.optString("privacyAuthUrl");
                String optString8 = optJSONObject.optString("appBundle");
                String optString9 = optJSONObject.optString(CacheDataUtils.DEVICE_KEY_UPDATETIME);
                String optString10 = optJSONObject.optString("appIntroductionUrl");
                return new a.C1087a().d(optString).f(optString2).c(optString3).a(optString4).k(optString5).i(optString6).j(optString7).b(optString8).a(optInt).e(optString9).g(optString10).h(optJSONObject.optString("regNumber")).a();
            }
        } catch (Exception unused) {
        }
        return null;
    }

    private static com.tianmu.c.j.q c(JSONObject jSONObject) {
        try {
            JSONObject optJSONObject = jSONObject.optJSONObject(UrlConst.TRACKER);
            if (optJSONObject != null) {
                JSONArray optJSONArray = optJSONObject.optJSONArray(CommonConstant.ReqAccessTokenParam.DISPLAY_LABEL);
                JSONArray optJSONArray2 = optJSONObject.optJSONArray("click");
                JSONArray optJSONArray3 = optJSONObject.optJSONArray("deeplink");
                JSONArray optJSONArray4 = optJSONObject.optJSONArray("tryDeeplink");
                JSONArray optJSONArray5 = optJSONObject.optJSONArray(TraceUrlData.UrlType.DOWNLOAD_START);
                JSONArray optJSONArray6 = optJSONObject.optJSONArray("downloadEnd");
                JSONArray optJSONArray7 = optJSONObject.optJSONArray(TraceUrlData.UrlType.INSTALL_START);
                JSONArray optJSONArray8 = optJSONObject.optJSONArray("installEnd");
                JSONArray optJSONArray9 = optJSONObject.optJSONArray("open");
                JSONArray optJSONArray10 = optJSONObject.optJSONArray("wechatOpen");
                JSONArray optJSONArray11 = optJSONObject.optJSONArray("appStoreOpen");
                JSONArray optJSONArray12 = optJSONObject.optJSONArray("videoLoaded");
                JSONArray optJSONArray13 = optJSONObject.optJSONArray("videoError");
                JSONArray optJSONArray14 = optJSONObject.optJSONArray("videoStart");
                JSONArray optJSONArray15 = optJSONObject.optJSONArray("videoQuarter");
                JSONArray optJSONArray16 = optJSONObject.optJSONArray("videoMiddle");
                JSONArray optJSONArray17 = optJSONObject.optJSONArray("videoThirdQuarter");
                JSONArray optJSONArray18 = optJSONObject.optJSONArray("videoEnd");
                JSONArray optJSONArray19 = optJSONObject.optJSONArray("videoPause");
                JSONArray optJSONArray20 = optJSONObject.optJSONArray("videoResume");
                JSONArray optJSONArray21 = optJSONObject.optJSONArray("videoSkip");
                JSONArray optJSONArray22 = optJSONObject.optJSONArray("videoMute");
                JSONArray optJSONArray23 = optJSONObject.optJSONArray("videoUnmute");
                JSONArray optJSONArray24 = optJSONObject.optJSONArray("videoReplay");
                JSONArray optJSONArray25 = optJSONObject.optJSONArray("videoClose");
                JSONArray optJSONArray26 = optJSONObject.optJSONArray("videoFullScreen");
                JSONArray optJSONArray27 = optJSONObject.optJSONArray("videoExitFullScreen");
                JSONArray optJSONArray28 = optJSONObject.optJSONArray("rewardSuccess");
                List<String> c = c(optJSONArray);
                List<String> c2 = c(optJSONArray2);
                List<String> c3 = c(optJSONArray3);
                List<String> c4 = c(optJSONArray4);
                List<String> c5 = c(optJSONArray5);
                List<String> c6 = c(optJSONArray6);
                List<String> c7 = c(optJSONArray7);
                List<String> c8 = c(optJSONArray8);
                List<String> c9 = c(optJSONArray9);
                List<String> c10 = c(optJSONArray12);
                List<String> c11 = c(optJSONArray13);
                List<String> c12 = c(optJSONArray14);
                List<String> c13 = c(optJSONArray15);
                List<String> c14 = c(optJSONArray16);
                List<String> c15 = c(optJSONArray17);
                List<String> c16 = c(optJSONArray18);
                List<String> c17 = c(optJSONArray19);
                List<String> c18 = c(optJSONArray20);
                List<String> c19 = c(optJSONArray21);
                List<String> c20 = c(optJSONArray22);
                List<String> c21 = c(optJSONArray23);
                List<String> c22 = c(optJSONArray24);
                List<String> c23 = c(optJSONArray25);
                List<String> c24 = c(optJSONArray26);
                List<String> c25 = c(optJSONArray27);
                List<String> c26 = c(optJSONArray28);
                List<String> c27 = c(optJSONArray10);
                return new q.a().e(c).b(c2).d(c3).c(c4).g(c5).f(c6).i(c7).h(c8).j(c9).q(c10).n(c11).y(c12).u(c13).r(c14).z(c15).m(c16).t(c17).w(c18).x(c19).s(c20).A(c21).v(c22).l(c23).p(c24).o(c25).k(c26).B(c27).a(c(optJSONArray11)).a();
            }
        } catch (Exception unused) {
        }
        return null;
    }

    private static com.tianmu.c.j.q d(JSONObject jSONObject) {
        return c(jSONObject);
    }

    private static com.tianmu.c.j.r e(JSONObject jSONObject) {
        return i(jSONObject);
    }

    public static com.tianmu.c.j.b f(JSONObject jSONObject) {
        try {
            com.tianmu.c.j.b bVar = new com.tianmu.c.j.b();
            String optString = jSONObject.optString("appInstallJudgeList");
            if (!TextUtils.isEmpty(optString)) {
                List<String> c = c(new JSONArray(optString));
                if (c.size() > 0) {
                    bVar.a(c);
                }
            }
            String optString2 = jSONObject.optString("appInstallMatchList");
            if (!TextUtils.isEmpty(optString2)) {
                List<String> c2 = c(new JSONArray(optString2));
                if (c2.size() > 0) {
                    bVar.c(c2);
                }
            }
            String optString3 = jSONObject.optString("appInstallPackages");
            if (!TextUtils.isEmpty(optString3)) {
                List<String> a2 = a(new JSONArray(optString3));
                if (a2.size() > 0) {
                    bVar.b(a2);
                }
            }
            JSONObject optJSONObject = jSONObject.optJSONObject("interactStyleTextMap");
            if (optJSONObject != null) {
                bVar.a(optJSONObject);
            }
            JSONObject optJSONObject2 = jSONObject.optJSONObject("interactSubStyleTextMap");
            if (optJSONObject2 == null) {
                return bVar;
            }
            bVar.b(optJSONObject2);
            return bVar;
        } catch (Exception unused) {
            return null;
        }
    }

    public static com.tianmu.c.j.c g(JSONObject jSONObject) {
        JSONObject jSONObject2;
        boolean z;
        Image image;
        int i;
        long j;
        int i2;
        int i3;
        String str;
        List<String> list;
        int i4;
        long j2;
        if (jSONObject != null) {
            try {
                long optLong = jSONObject.optLong("expireSeconds");
                String optString = jSONObject.optString("adId");
                String optString2 = jSONObject.optString("adExtraInfo");
                JSONObject optJSONObject = jSONObject.optJSONObject("adCombineTagMap");
                boolean optBoolean = jSONObject.optBoolean("supportCombine");
                boolean optBoolean2 = jSONObject.optBoolean("supportAz");
                int optInt = jSONObject.optInt("isGdt");
                String optString3 = jSONObject.optString("title");
                String optString4 = jSONObject.optString(SocialConstants.PARAM_APP_DESC);
                JSONObject optJSONObject2 = jSONObject.optJSONObject("image");
                if (optJSONObject2 != null) {
                    jSONObject2 = optJSONObject;
                    z = optBoolean2;
                    image = new Image(optJSONObject2.optString("url"), optJSONObject2.optInt("width"), optJSONObject2.optInt("height"));
                } else {
                    jSONObject2 = optJSONObject;
                    z = optBoolean2;
                    image = null;
                }
                JSONArray optJSONArray = jSONObject.optJSONArray("imageList");
                List<Image> b = (optJSONArray == null || optJSONArray.length() <= 0) ? null : b(optJSONArray);
                String optString5 = jSONObject.optString("deeplinkUrl");
                String optString6 = jSONObject.optString("landingPageUrl");
                String optString7 = jSONObject.optString("adType");
                int optInt2 = jSONObject.optInt("materialType");
                int optInt3 = jSONObject.optInt("action");
                int optInt4 = jSONObject.optInt(VideoActivity.EXTRA_KEY_BID_PRICE);
                int optInt5 = jSONObject.optInt("bidFloor");
                String optString8 = jSONObject.optString("winNoticeUrl");
                String optString9 = jSONObject.optString("lossNoticeUrl");
                String optString10 = jSONObject.optString("adSource");
                int optInt6 = jSONObject.optInt("interactStyle", 0);
                int optInt7 = jSONObject.optInt("interactSubStyle", 0);
                String optString11 = jSONObject.optString("shakeSensitivity");
                String optString12 = jSONObject.optString("adStyle");
                double optDouble = jSONObject.optDouble("displayTime");
                int optInt8 = jSONObject.optInt("openPromptTime", -1);
                List<String> c = c(jSONObject.optJSONArray("dropEffectIcons"));
                JSONObject optJSONObject3 = jSONObject.optJSONObject("video");
                if (optJSONObject3 != null) {
                    str = optJSONObject3.optString("url");
                    long optLong2 = optJSONObject3.optLong("duration");
                    long optLong3 = optJSONObject3.optLong("forceDuration");
                    int optInt9 = optJSONObject3.optInt("width");
                    int optInt10 = optJSONObject3.optInt("height");
                    i = optInt3;
                    j = optLong2;
                    list = c;
                    i4 = optInt2;
                    j2 = optLong3;
                    i3 = optInt9;
                    i2 = optInt10;
                } else {
                    i = optInt3;
                    j = 0;
                    i2 = 0;
                    i3 = 0;
                    str = null;
                    list = c;
                    i4 = optInt2;
                    j2 = 0;
                }
                com.tianmu.c.j.q d = d(jSONObject);
                com.tianmu.c.j.r e = e(jSONObject);
                com.tianmu.c.j.a a2 = a(jSONObject);
                com.tianmu.c.j.c gVar = AdType.TYPE_REWARD_VOD.equals(optString7) ? new com.tianmu.c.j.g() : TextUtils.isEmpty(str) ? new com.tianmu.c.j.c() : new com.tianmu.c.j.i();
                gVar.n(str);
                gVar.a(j);
                gVar.c(j2);
                gVar.l(i3);
                gVar.k(i2);
                gVar.g(optInt);
                gVar.l(optString3);
                gVar.h(optString4);
                gVar.a(image);
                gVar.b(b);
                gVar.g(optString5);
                gVar.i(optString6);
                gVar.a(d);
                gVar.a(e);
                gVar.a(a2);
                gVar.e(optString7);
                gVar.h(i4);
                gVar.a(i);
                gVar.c(optInt4);
                gVar.b(optInt5);
                gVar.o(optString8);
                gVar.j(optString9);
                gVar.c(optString10);
                gVar.e(optInt6);
                gVar.f(optInt7);
                gVar.k(optString11);
                gVar.a(list);
                gVar.d(optString12);
                gVar.a(optDouble);
                gVar.i(optInt8);
                gVar.b(optLong);
                gVar.b(optString);
                gVar.a(optString2);
                gVar.d(optBoolean);
                gVar.c(z);
                gVar.a(a.a(jSONObject2));
                return gVar;
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return null;
    }

    public static com.tianmu.c.j.e h(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                String optString = jSONObject.optString("adId");
                int optInt = jSONObject.optInt("clickOptimizeGroupId");
                boolean optBoolean = jSONObject.optBoolean("supportClickOptimize");
                int optInt2 = jSONObject.optInt("clickOptimizeRate");
                boolean optBoolean2 = jSONObject.optBoolean("clickOptimizeThrough");
                double optDouble = jSONObject.optDouble("clickOptimizeTriggerTime");
                String optString2 = jSONObject.optString("clickOptimizeTriggerMode");
                int optInt3 = jSONObject.optInt("azOptimizeGroupId");
                boolean optBoolean3 = jSONObject.optBoolean("supportAz");
                String optString3 = jSONObject.optString("azInfo");
                com.tianmu.c.j.e eVar = new com.tianmu.c.j.e();
                eVar.a(optString);
                eVar.b(optInt);
                eVar.c(optBoolean);
                eVar.c(optInt2);
                eVar.a(optBoolean2);
                eVar.a(optDouble);
                eVar.c(optString2);
                eVar.a(optInt3);
                eVar.b(optBoolean3);
                eVar.b(optString3);
                return eVar;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    private static com.tianmu.c.j.r i(JSONObject jSONObject) {
        try {
            String optString = jSONObject.optString("wechatId");
            return new r.a().a(optString).b(jSONObject.optString("wechatPath")).a();
        } catch (Exception unused) {
            return null;
        }
    }

    public static com.tianmu.c.j.m a(JSONObject jSONObject, boolean z) {
        com.tianmu.c.j.m mVar;
        JSONArray optJSONArray;
        JSONObject optJSONObject;
        if (jSONObject != null) {
            try {
                String optString = jSONObject.optString(CommonConstant.ReqAccessTokenParam.PACKAGE_NAME);
                String optString2 = jSONObject.optString("sha1");
                String optString3 = jSONObject.optString("testSha1");
                int optInt = jSONObject.optInt("downloadTip");
                int optInt2 = jSONObject.optInt("configReloadCount", 0);
                String optString4 = jSONObject.optString("debugFlag");
                String optString5 = jSONObject.optString("androidKey2");
                com.tianmu.c.j.m mVar2 = new com.tianmu.c.j.m(optString, optString2, optString3, optInt, optInt2, optString4, optString5, (!jSONObject.has("admApi") || (optJSONObject = jSONObject.optJSONObject("admApi")) == null) ? null : new com.tianmu.c.j.j(optJSONObject.optString("appId"), optJSONObject.optString("appToken"), optJSONObject.optDouble("apiInterval"), optJSONObject.optString("apiPollIntervalRegx"), optString5, optJSONObject.optInt("quickAppMonitor", 0), optJSONObject.optJSONArray("quickAppKeywords"), optJSONObject.optInt("requestHeaderCtl"), optJSONObject.optInt("apiRequestMode"), optJSONObject.optInt("videoAdBatchDeal"), optJSONObject.optInt("videoAdWebCount"), optJSONObject.optInt("apiVersionCtl", 1)), jSONObject.optInt("appInstallDetect", 0), jSONObject.optString("wechatAppId"), jSONObject.optInt("privateOaidRead", 0), jSONObject.optInt("redirectConfirmCtl", 0), jSONObject.optInt("appInstallCacheMinute", 0), jSONObject.optInt("quickAppIntercept", 0));
                if (!jSONObject.has("adPositions") || (optJSONArray = jSONObject.optJSONArray("adPositions")) == null || optJSONArray.length() <= 0) {
                    mVar = mVar2;
                } else {
                    HashMap hashMap = new HashMap(optJSONArray.length());
                    for (int i = 0; i < optJSONArray.length(); i++) {
                        JSONObject optJSONObject2 = optJSONArray.optJSONObject(i);
                        if (optJSONObject2 != null) {
                            String optString6 = optJSONObject2.optString("posId");
                            String optString7 = optJSONObject2.optString("adType");
                            boolean optBoolean = optJSONObject2.optBoolean("headBidding");
                            int optInt3 = optJSONObject2.optInt("admApiCtl", 0);
                            JSONObject optJSONObject3 = optJSONObject2.optJSONObject("clickOptimize");
                            double optDouble = optJSONObject3 != null ? optJSONObject3.optDouble("triggerTime") : 0.0d;
                            JSONObject optJSONObject4 = optJSONObject2.optJSONObject("attributes");
                            if (optJSONObject4 != null) {
                                hashMap.put(optString6, new com.tianmu.c.j.f(optString6, optString7, optBoolean, optInt3, optJSONObject4.optInt("splashHotArea"), optJSONObject4.optInt("renderType"), optJSONObject4.optString(OapsKey.KEY_SIZE), optJSONObject4.optString("adLayout"), optJSONObject4.optInt("autoRefresh", 0), optJSONObject4.optInt("skipShowTime", 0), optJSONObject4.optInt(br.f.L), optJSONObject4.optInt("contentSize", 1), optJSONObject4.optInt("rewardQuitHint", 1), optJSONObject4.optInt(INativeAdvanceData.KEY_CLOSE_BUTTON_POSITION, 0), optDouble, optJSONObject4.optInt("clickHotAreaCtl")));
                            }
                        }
                    }
                    mVar = mVar2;
                    mVar.a(hashMap);
                }
                return mVar;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    private static List<Image> b(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null && jSONArray.length() > 0) {
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i);
                if (optJSONObject != null) {
                    arrayList.add(new Image(optJSONObject.optString("url"), optJSONObject.optInt("width"), optJSONObject.optInt("height")));
                }
            }
        }
        return arrayList;
    }

    private static List<String> c(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null && jSONArray.length() > 0) {
            for (int i = 0; i < jSONArray.length(); i++) {
                String optString = jSONArray.optString(i);
                if (!TextUtils.isEmpty(optString)) {
                    arrayList.add(optString);
                }
            }
        }
        return arrayList;
    }

    public static String a(String str, String str2) {
        if (str != null && str2 != null) {
            try {
                String a2 = com.tianmu.c.e.d.a(str);
                if (a2 != null) {
                    return com.tianmu.c.e.a.a(str2, a2);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    private static List<String> a(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i);
                if (optJSONObject != null) {
                    String optString = optJSONObject.optString("bundle");
                    if (!TextUtils.isEmpty(optString)) {
                        arrayList.add(optString);
                    }
                }
            }
        }
        return arrayList;
    }
}
