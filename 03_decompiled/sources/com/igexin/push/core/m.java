package com.igexin.push.core;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import com.huawei.openalliance.ad.constant.ba;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.igexin.assist.sdk.AssistPushManager;
import com.igexin.assist.util.AssistUtils;
import com.igexin.push.config.a.AnonymousClass3;
import com.igexin.push.config.a.AnonymousClass4;
import com.igexin.push.core.d;
import com.igexin.push.core.e.f.AnonymousClass27;
import com.igexin.push.core.e.f.AnonymousClass28;
import com.igexin.push.d.c.o;
import com.igexin.push.extension.mod.PushTaskBean;
import com.igexin.push.g.s;
import com.igexin.sdk.PushConsts;
import com.igexin.sdk.main.FeedbackImpl;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.umeng.analytics.pro.bm;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    private static final String f6226a = "PushController";
    private static m b;

    private m() {
    }

    public static m a() {
        if (b == null) {
            b = new m();
        }
        return b;
    }

    private static void b(int i) {
        com.igexin.push.config.d.f = i;
        com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) com.igexin.push.config.a.a().new AnonymousClass4(), false, true);
    }

    private static void a(int i) {
        com.igexin.push.config.d.e = i;
        com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) com.igexin.push.config.a.a().new AnonymousClass3(), false, true);
        if (e.u) {
            System.currentTimeMillis();
            com.igexin.c.a.c.a.a("setHeartbeatInterval heartbeatReq", new Object[0]);
            if (System.currentTimeMillis() - e.Y > 5000) {
                e.Y = System.currentTimeMillis();
                com.igexin.push.core.a.b.d();
                com.igexin.push.core.a.b.f();
            }
        }
    }

    private static void b(String str) {
        if (TextUtils.isEmpty(e.A)) {
            return;
        }
        if (System.currentTimeMillis() - e.c < com.igexin.push.config.d.f6051a * 1000 && e.d != null) {
            com.igexin.c.a.c.a.a("PushController|query tag already cache, tag = " + e.d, new Object[0]);
            l.a().a(str, "0", e.d);
            return;
        }
        try {
            long currentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("action", "query_tag");
                jSONObject.put("id", String.valueOf(currentTimeMillis));
                jSONObject.put(ba.D, e.A);
                jSONObject.put("appid", e.f6143a);
                jSONObject.put("sn", str);
            } catch (Exception e) {
                com.igexin.c.a.c.a.a(e);
            }
            String jSONObject2 = jSONObject.toString();
            com.igexin.push.core.e.e.a().b(new com.igexin.push.core.b.n(currentTimeMillis, jSONObject2, (byte) 11, currentTimeMillis));
            o oVar = new o();
            oVar.c = 128;
            oVar.e = b.O;
            oVar.f = jSONObject2;
            d.a.f6125a.h.a("C-" + e.A, oVar, false);
            com.igexin.push.core.e.f a2 = com.igexin.push.core.e.f.a();
            if (e.c != currentTimeMillis) {
                e.c = currentTimeMillis;
                com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) a2.new AnonymousClass28(), false, true);
            }
            com.igexin.c.a.c.a.a("PushController｜queryTag", new Object[0]);
        } catch (Exception e2) {
            com.igexin.c.a.c.a.a(e2);
        }
    }

    public static void a(int i, int i2) {
        com.igexin.push.config.d.b = i;
        com.igexin.push.config.d.c = i2;
        com.igexin.push.config.a.a().b();
        com.igexin.push.f.f.a().c();
        com.igexin.c.a.c.a.d.a().a("[PushController] setSilentTime success");
    }

    private static void b(String str, String str2) {
        if (TextUtils.isEmpty(e.A)) {
            com.igexin.c.a.c.a.d.a().a("bindAlias : " + str + ", failed, has not get clientid");
            l.a().b(str2, "30005");
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - e.aa <= 1000) {
            com.igexin.c.a.c.a.a("PushController|bindAlias frequently called", new Object[0]);
            return;
        }
        String format = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date(currentTimeMillis));
        if (!format.equals(e.Z)) {
            com.igexin.push.core.e.f.a().d(format);
            com.igexin.push.core.e.f.a().a(0);
        }
        int i = e.ab;
        com.igexin.c.a.c.a.a("-> CoreRuntimeInfo.opAliasTimes:" + e.ab, new Object[0]);
        if (e.ab < 100) {
            com.igexin.c.a.c.a.a("start bindAlias ###", new Object[0]);
            e.aa = currentTimeMillis;
            com.igexin.push.core.e.f.a().a(e.ab + 1);
            a(str, str2, false, true);
            return;
        }
        com.igexin.c.a.c.a.a("PushController|bindAlias times exceed", new Object[0]);
        com.igexin.c.a.c.a.d.a().a("bindAlias : " + str + ", failed, , the number of calls per day cannot exceed 100");
        l.a().b(str2, "30003");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v53 */
    /* JADX WARN: Type inference failed for: r8v56 */
    private static void a(Bundle bundle) {
        String str;
        char c;
        int i;
        int i2;
        String string = bundle.getString("action");
        com.igexin.c.a.c.a.a("PushController|action pushmanager action = ".concat(String.valueOf(string)), new Object[0]);
        if (TextUtils.isEmpty(string)) {
        }
        string.hashCode();
        char c2 = 65535;
        switch (string.hashCode()) {
            case -1710807787:
                str = "yyyy-MM-dd";
                if (string.equals("queryPushOnLine")) {
                    c2 = 0;
                    break;
                }
                break;
            case -1673882831:
                str = "yyyy-MM-dd";
                if (string.equals("setVivoBadgeNum")) {
                    c2 = 1;
                    break;
                }
                break;
            case -1411528570:
                str = "yyyy-MM-dd";
                if (string.equals("setNotificationIcon")) {
                    c = 2;
                    c2 = c;
                    break;
                }
                break;
            case -1166665294:
                str = "yyyy-MM-dd";
                if (string.equals(PushConsts.QUERY_TAG)) {
                    c = 3;
                    c2 = c;
                    break;
                }
                break;
            case -1092138459:
                str = "yyyy-MM-dd";
                if (string.equals("setOppoBadgeNum")) {
                    c = 4;
                    c2 = c;
                    break;
                }
                break;
            case -957964269:
                str = "yyyy-MM-dd";
                if (string.equals("bindAlias")) {
                    c = 5;
                    c2 = c;
                    break;
                }
                break;
            case -908867308:
                str = "yyyy-MM-dd";
                if (string.equals("setHwBadgeNum")) {
                    c = 6;
                    c2 = c;
                    break;
                }
                break;
            case -905799720:
                str = "yyyy-MM-dd";
                if (string.equals("setTag")) {
                    c = 7;
                    c2 = c;
                    break;
                }
                break;
            case -889524838:
                str = "yyyy-MM-dd";
                if (string.equals("unbindAlias")) {
                    c = '\b';
                    c2 = c;
                    break;
                }
                break;
            case -850755092:
                str = "yyyy-MM-dd";
                if (string.equals("turnOffPush")) {
                    c = '\t';
                    c2 = c;
                    break;
                }
                break;
            case -479268212:
                str = "yyyy-MM-dd";
                if (string.equals("registerPushActivity")) {
                    c = '\n';
                    c2 = c;
                    break;
                }
                break;
            case -344351336:
                str = "yyyy-MM-dd";
                if (string.equals("sendApplinkFeedback")) {
                    c = 11;
                    c2 = c;
                    break;
                }
                break;
            case -159289499:
                str = "yyyy-MM-dd";
                if (string.equals("setBadgeNum")) {
                    c = '\f';
                    c2 = c;
                    break;
                }
                break;
            case -101965284:
                str = "yyyy-MM-dd";
                if (string.equals("setLinkMerge")) {
                    c = '\r';
                    c2 = c;
                    break;
                }
                break;
            case -12797509:
                str = "yyyy-MM-dd";
                if (string.equals("setGuardOptions")) {
                    c = 14;
                    c2 = c;
                    break;
                }
                break;
            case 329771905:
                str = "yyyy-MM-dd";
                if (string.equals("setDeviceToken")) {
                    c = 15;
                    c2 = c;
                    break;
                }
                break;
            case 495464132:
                str = "yyyy-MM-dd";
                if (string.equals("setSilentTime")) {
                    c = 16;
                    c2 = c;
                    break;
                }
                break;
            case 539767084:
                str = "yyyy-MM-dd";
                if (string.equals("setSocketTimeout")) {
                    c = 17;
                    c2 = c;
                    break;
                }
                break;
            case 556182983:
                str = "yyyy-MM-dd";
                if (string.equals("registerUserService")) {
                    c = 18;
                    c2 = c;
                    break;
                }
                break;
            case 691453791:
                str = "yyyy-MM-dd";
                if (string.equals("sendMessage")) {
                    c = 19;
                    c2 = c;
                    break;
                }
                break;
            case 999002527:
                str = "yyyy-MM-dd";
                if (string.equals("setHeartbeatInterval")) {
                    c = 20;
                    c2 = c;
                    break;
                }
                break;
            case 1809534414:
                str = "yyyy-MM-dd";
                if (string.equals("setFenceLabels")) {
                    c = 21;
                    c2 = c;
                    break;
                }
                break;
            case 1841202202:
                str = "yyyy-MM-dd";
                if (string.equals("sendFeedbackMessage")) {
                    c = 22;
                    c2 = c;
                    break;
                }
                break;
            default:
                str = "yyyy-MM-dd";
                break;
        }
        switch (c2) {
            case 0:
                l.a().b();
                break;
            case 1:
                com.igexin.push.g.d.b(bundle.getInt("badgeNum"), true);
                break;
            case 2:
                e.aK = bundle.getString("smallIcon", "");
                e.aL = bundle.getString("largeIcon", "");
                com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) com.igexin.push.core.e.f.a().new AnonymousClass27(e.aK, e.aL), false, true);
                com.igexin.c.a.c.a.d.a().a("[PushController] setNotificationIcon success");
                break;
            case 3:
                String string2 = bundle.getString("sn");
                if (!TextUtils.isEmpty(e.A)) {
                    if (System.currentTimeMillis() - e.c < com.igexin.push.config.d.f6051a * 1000 && e.d != null) {
                        com.igexin.c.a.c.a.a("PushController|query tag already cache, tag = " + e.d, new Object[0]);
                        l.a().a(string2, "0", e.d);
                        break;
                    } else {
                        try {
                            long currentTimeMillis = System.currentTimeMillis();
                            JSONObject jSONObject = new JSONObject();
                            try {
                                jSONObject.put("action", "query_tag");
                                jSONObject.put("id", String.valueOf(currentTimeMillis));
                                jSONObject.put(ba.D, e.A);
                                jSONObject.put("appid", e.f6143a);
                                jSONObject.put("sn", string2);
                            } catch (Exception e) {
                                com.igexin.c.a.c.a.a(e);
                            }
                            String jSONObject2 = jSONObject.toString();
                            com.igexin.push.core.e.e.a().b(new com.igexin.push.core.b.n(currentTimeMillis, jSONObject2, (byte) 11, currentTimeMillis));
                            o oVar = new o();
                            oVar.c = 128;
                            oVar.e = b.O;
                            oVar.f = jSONObject2;
                            d.a.f6125a.h.a("C-" + e.A, oVar, false);
                            com.igexin.push.core.e.f a2 = com.igexin.push.core.e.f.a();
                            if (e.c != currentTimeMillis) {
                                e.c = currentTimeMillis;
                                com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) a2.new AnonymousClass28(), false, true);
                            }
                            com.igexin.c.a.c.a.a("PushController｜queryTag", new Object[0]);
                            break;
                        } catch (Exception e2) {
                            com.igexin.c.a.c.a.a(e2);
                            return;
                        }
                    }
                }
                break;
            case 4:
                com.igexin.push.g.d.c(bundle.getInt("badgeNum"), true);
                break;
            case 5:
                String str2 = str;
                String string3 = bundle.getString(PushConstants.SUB_ALIAS_STATUS_NAME);
                String string4 = bundle.getString("sn");
                com.igexin.c.a.c.a.a("PushController|onPushManagerMessage bindAlias...", new Object[0]);
                if (!TextUtils.isEmpty(e.A)) {
                    long currentTimeMillis2 = System.currentTimeMillis();
                    if (currentTimeMillis2 - e.aa <= 1000) {
                        com.igexin.c.a.c.a.a("PushController|bindAlias frequently called", new Object[0]);
                        break;
                    } else {
                        String format = new SimpleDateFormat(str2, Locale.getDefault()).format(new Date(currentTimeMillis2));
                        if (format.equals(e.Z)) {
                            i = 0;
                        } else {
                            com.igexin.push.core.e.f.a().d(format);
                            i = 0;
                            com.igexin.push.core.e.f.a().a(0);
                        }
                        int i3 = e.ab;
                        com.igexin.c.a.c.a.a("-> CoreRuntimeInfo.opAliasTimes:" + e.ab, new Object[i]);
                        if (e.ab >= 100) {
                            com.igexin.c.a.c.a.a("PushController|bindAlias times exceed", new Object[i]);
                            com.igexin.c.a.c.a.d.a().a("bindAlias : " + string3 + ", failed, , the number of calls per day cannot exceed 100");
                            l.a().b(string4, "30003");
                            break;
                        } else {
                            com.igexin.c.a.c.a.a("start bindAlias ###", new Object[i]);
                            e.aa = currentTimeMillis2;
                            com.igexin.push.core.e.f.a().a(e.ab + 1);
                            a(string3, string4, i, true);
                            break;
                        }
                    }
                } else {
                    com.igexin.c.a.c.a.d.a().a("bindAlias : " + string3 + ", failed, has not get clientid");
                    l.a().b(string4, "30005");
                    break;
                }
            case 6:
                com.igexin.push.g.d.a(bundle.getInt("badgeNum"), true);
                break;
            case 7:
                if (com.igexin.push.config.d.k) {
                    String string5 = bundle.getString("tags");
                    String string6 = bundle.getString("sn");
                    if (TextUtils.isEmpty(e.A)) {
                        com.igexin.c.a.c.a.d.a().a("setTag : " + string5 + ", failed, has not get clientid");
                        l.a().a(string6, "20008");
                        break;
                    } else {
                        try {
                            long currentTimeMillis3 = System.currentTimeMillis();
                            JSONObject jSONObject3 = new JSONObject();
                            try {
                                jSONObject3.put("action", "set_tag");
                                jSONObject3.put("id", String.valueOf(currentTimeMillis3));
                                jSONObject3.put(ba.D, e.A);
                                jSONObject3.put("appid", e.f6143a);
                                jSONObject3.put("tags", URLEncoder.encode(string5, s.b));
                                jSONObject3.put("sn", string6);
                            } catch (Exception e3) {
                                com.igexin.c.a.c.a.a(e3);
                            }
                            e.e = string5.replaceAll(",", PPSLabelView.Code);
                            String jSONObject4 = jSONObject3.toString();
                            com.igexin.push.core.e.e.a().b(new com.igexin.push.core.b.n(currentTimeMillis3, jSONObject4, (byte) 2, e.u ? currentTimeMillis3 : 0L));
                            o oVar2 = new o();
                            oVar2.c = 128;
                            oVar2.e = b.O;
                            oVar2.f = jSONObject4;
                            d.a.f6125a.h.a("C-" + e.A, oVar2, false);
                            com.igexin.c.a.c.a.a("settag", new Object[0]);
                            break;
                        } catch (Exception e4) {
                            com.igexin.c.a.c.a.a(e4);
                            return;
                        }
                    }
                }
                break;
            case '\b':
                String string7 = bundle.getString(PushConstants.SUB_ALIAS_STATUS_NAME);
                String string8 = bundle.getString("sn");
                boolean z = bundle.getBoolean("isSeft");
                com.igexin.c.a.c.a.a("PushController|onPushManagerMessage unbindAlias...", new Object[0]);
                if (!TextUtils.isEmpty(e.A)) {
                    if (!z || !TextUtils.isEmpty(e.A)) {
                        long currentTimeMillis4 = System.currentTimeMillis();
                        if (currentTimeMillis4 - e.aa <= 1000) {
                            com.igexin.c.a.c.a.a("PushController|unbindAlias frequently called", new Object[0]);
                            break;
                        } else {
                            String format2 = new SimpleDateFormat(str, Locale.getDefault()).format(new Date(currentTimeMillis4));
                            if (format2.equals(e.Z)) {
                                i2 = 0;
                            } else {
                                com.igexin.push.core.e.f.a().d(format2);
                                i2 = 0;
                                com.igexin.push.core.e.f.a().a(0);
                            }
                            if (e.ab >= 100) {
                                com.igexin.c.a.c.a.a("PushController|unbindAlias times exceed", new Object[i2]);
                                com.igexin.c.a.c.a.d.a().a("unbindAlias : " + string7 + ", failed, , the number of calls per day cannot exceed 100");
                                l.a().c(string8, "30003");
                                break;
                            } else {
                                com.igexin.c.a.c.a.a("start unbindAlias ###", new Object[i2]);
                                e.aa = currentTimeMillis4;
                                com.igexin.push.core.e.f.a().a(e.ab + 1);
                                a(string7, string8, true, z);
                                break;
                            }
                        }
                    }
                } else {
                    com.igexin.c.a.c.a.d.a().a("unbindAlias : " + string7 + ", failed, has not get clientid");
                    l.a().c(string8, "30005");
                    break;
                }
                break;
            case '\t':
                d dVar = d.a.f6125a;
                if (e.l != null) {
                    com.igexin.push.core.d.d.a().a("p", Boolean.FALSE);
                    e.s = false;
                    e.v = false;
                    dVar.h.b();
                }
                AssistPushManager.getInstance().turnOffPush(e.l);
                break;
            case '\n':
            case 18:
                e.a();
                break;
            case 11:
                String string9 = bundle.getString("url");
                boolean z2 = com.igexin.push.config.d.E;
                if (!TextUtils.isEmpty(string9)) {
                    try {
                        Uri parse = Uri.parse(string9);
                        String host = parse.getHost();
                        String queryParameter = parse.getQueryParameter("p");
                        if (!TextUtils.isEmpty(host) && !TextUtils.isEmpty(queryParameter)) {
                            if (!com.igexin.push.config.d.E) {
                                com.igexin.c.a.c.a.a("PushController|isApplinkFeedback is false, not feedback", new Object[0]);
                                break;
                            } else if (!com.igexin.push.g.c.c(host)) {
                                com.igexin.c.a.c.a.a("PushController|checkIsWhiteApplinkDomain is false, not feedback", new Object[0]);
                                break;
                            } else {
                                com.igexin.c.a.c.a.a("PushController|isApplinkFeedback is true and checkIsWhiteApplinkDomain is true, to feedback", new Object[0]);
                                PushTaskBean pushTaskBean = new PushTaskBean();
                                pushTaskBean.setTaskId("getuiapplinkup");
                                pushTaskBean.setMessageId(queryParameter);
                                pushTaskBean.setAppid(e.f6143a);
                                FeedbackImpl.getInstance().feedbackMessageAction(pushTaskBean, "20000");
                                break;
                            }
                        }
                        com.igexin.c.a.c.a.a("PushController|url " + string9 + " is invalid", new Object[0]);
                    } catch (Exception e5) {
                        com.igexin.c.a.c.a.a(e5);
                        com.igexin.c.a.c.a.a("PushController|" + e5.toString(), new Object[0]);
                        return;
                    }
                }
                break;
            case '\f':
                if (!com.igexin.push.g.o.d().equalsIgnoreCase(AssistUtils.BRAND_HW) && !com.igexin.push.g.o.d().equalsIgnoreCase(AssistUtils.BRAND_HON)) {
                    if (!com.igexin.push.g.o.d().equalsIgnoreCase(AssistUtils.BRAND_OPPO)) {
                        if (com.igexin.push.g.o.d().equalsIgnoreCase(AssistUtils.BRAND_VIVO)) {
                            com.igexin.push.g.d.b(bundle.getInt("badgeNum"), true);
                            break;
                        }
                    } else {
                        com.igexin.push.g.d.c(bundle.getInt("badgeNum"), true);
                        break;
                    }
                } else {
                    com.igexin.push.g.d.a(bundle.getInt("badgeNum"), true);
                    break;
                }
                break;
            case '\r':
                boolean z3 = bundle.getBoolean("enable", true);
                com.igexin.push.config.e.a(z3, z3);
                e.a();
                com.igexin.c.a.c.a.d.a().a("[PushController] setLinkMerge success");
                break;
            case 14:
                com.igexin.push.config.e.a(bundle.getBoolean("guardMe", true), bundle.getBoolean("guardOthers", true));
                e.a();
                com.igexin.c.a.c.a.d.a().a("[PushController] setGuardOptions success");
                break;
            case 15:
                try {
                    String string10 = bundle.getString("token", "");
                    if (!TextUtils.isEmpty(string10) && e.b().booleanValue() && !string10.equals(e.I)) {
                        com.igexin.push.core.e.f.a().b(string10);
                        if (e.u) {
                            com.igexin.c.a.c.a.b(f6226a, "online, send addphoneinfo");
                            com.igexin.push.core.a.b.d().i();
                        }
                    }
                    com.igexin.c.a.c.a.d.a().a("[PushController] setDeviceToken success ".concat(String.valueOf(string10)));
                    break;
                } catch (Throwable th) {
                    com.igexin.c.a.c.a.a(th);
                    return;
                }
            case 16:
                if (com.igexin.push.config.d.l) {
                    int i4 = bundle.getInt("beginHour", 0);
                    int i5 = bundle.getInt("duration", 0);
                    e.l.getPackageName();
                    a(i4, i5);
                    AssistPushManager.getInstance().setSilentTime(e.l, i4, i5);
                    break;
                }
                break;
            case 17:
                if (com.igexin.push.config.d.n) {
                    int i6 = bundle.getInt("submitTimeoutEvent", 0);
                    e.l.getPackageName();
                    com.igexin.push.config.d.f = i6;
                    com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) com.igexin.push.config.a.a().new AnonymousClass4(), false, true);
                    break;
                }
                break;
            case 19:
                boolean z4 = com.igexin.push.config.d.j;
                com.igexin.c.a.c.a.a("PushController onPushManagerMessage recevie action : sendMessage", new Object[0]);
                if (com.igexin.push.config.d.j) {
                    String string11 = bundle.getString("taskid");
                    byte[] byteArray = bundle.getByteArray("extraData");
                    com.igexin.c.a.c.a.a("PushController receive broadcast msg data , task id : " + string11 + " ######@##@@@#", new Object[0]);
                    if (e.A != null) {
                        JSONObject jSONObject5 = new JSONObject();
                        long currentTimeMillis5 = System.currentTimeMillis();
                        try {
                            jSONObject5.put("action", "sendmessage");
                            jSONObject5.put("id", String.valueOf(currentTimeMillis5));
                            jSONObject5.put(ba.D, e.A);
                            jSONObject5.put("appid", e.f6143a);
                            jSONObject5.put("taskid", string11);
                            jSONObject5.put("extraData", Base64.encodeToString(byteArray, 0));
                            String jSONObject6 = jSONObject5.toString();
                            com.igexin.push.core.e.e.a().b(new com.igexin.push.core.b.n(currentTimeMillis5, jSONObject6, (byte) 6, currentTimeMillis5));
                            com.igexin.push.d.c.b bVar = new com.igexin.push.d.c.b();
                            bVar.c = 128;
                            bVar.b = (int) currentTimeMillis5;
                            String str3 = e.A;
                            bVar.e = str3;
                            bVar.f = jSONObject6;
                            bVar.g = byteArray;
                            bVar.h = str3;
                            d.a.f6125a.h.a("C-" + e.A, bVar, false);
                            if (string11 != null && string11.startsWith("4T5@S_")) {
                                com.igexin.c.a.c.a.a("PushController sending lbs report message : ".concat(String.valueOf(jSONObject6)), new Object[0]);
                                break;
                            }
                        } catch (Throwable th2) {
                            com.igexin.c.a.c.a.a(th2);
                            return;
                        }
                    }
                }
                break;
            case 20:
                if (com.igexin.push.config.d.m) {
                    int i7 = bundle.getInt(bm.aY, 0);
                    e.l.getPackageName();
                    com.igexin.push.config.d.e = i7;
                    com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) com.igexin.push.config.a.a().new AnonymousClass3(), false, true);
                    if (e.u) {
                        System.currentTimeMillis();
                        com.igexin.c.a.c.a.a("setHeartbeatInterval heartbeatReq", new Object[0]);
                        if (System.currentTimeMillis() - e.Y > 5000) {
                            e.Y = System.currentTimeMillis();
                            com.igexin.push.core.a.b.d();
                            com.igexin.push.core.a.b.f();
                            break;
                        }
                    }
                }
                break;
            case 21:
                if (!TextUtils.isEmpty(e.A)) {
                    com.igexin.push.g.i.a(e.l, e.g, e.aO, bundle.getString("labels"));
                    break;
                } else {
                    com.igexin.c.a.c.a.d.a().a("set fence labels failed, has not get clientid");
                    l.a().b("40008");
                    break;
                }
            case 22:
                boolean z5 = com.igexin.push.config.d.o;
                int i8 = e.am;
                if (com.igexin.push.config.d.o && e.am <= 200) {
                    String string12 = bundle.getString("taskid");
                    String string13 = bundle.getString("messageid");
                    String string14 = bundle.getString("actionid");
                    String str4 = string12 + ":" + string13 + ":" + string14;
                    if (e.al.get(str4) == null) {
                        long currentTimeMillis6 = System.currentTimeMillis();
                        PushTaskBean pushTaskBean2 = new PushTaskBean();
                        pushTaskBean2.setTaskId(string12);
                        pushTaskBean2.setMessageId(string13);
                        pushTaskBean2.setAppid(e.f6143a);
                        FeedbackImpl.getInstance().feedbackMessageAction(pushTaskBean2, string14);
                        e.am++;
                        e.al.put(str4, Long.valueOf(currentTimeMillis6));
                        break;
                    }
                }
                break;
        }
    }

    private static void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            Uri parse = Uri.parse(str);
            String host = parse.getHost();
            String queryParameter = parse.getQueryParameter("p");
            if (!TextUtils.isEmpty(host) && !TextUtils.isEmpty(queryParameter)) {
                if (!com.igexin.push.config.d.E) {
                    com.igexin.c.a.c.a.a("PushController|isApplinkFeedback is false, not feedback", new Object[0]);
                    return;
                }
                if (!com.igexin.push.g.c.c(host)) {
                    com.igexin.c.a.c.a.a("PushController|checkIsWhiteApplinkDomain is false, not feedback", new Object[0]);
                    return;
                }
                com.igexin.c.a.c.a.a("PushController|isApplinkFeedback is true and checkIsWhiteApplinkDomain is true, to feedback", new Object[0]);
                PushTaskBean pushTaskBean = new PushTaskBean();
                pushTaskBean.setTaskId("getuiapplinkup");
                pushTaskBean.setMessageId(queryParameter);
                pushTaskBean.setAppid(e.f6143a);
                FeedbackImpl.getInstance().feedbackMessageAction(pushTaskBean, "20000");
                return;
            }
            com.igexin.c.a.c.a.a("PushController|url " + str + " is invalid", new Object[0]);
        } catch (Exception e) {
            com.igexin.c.a.c.a.a(e);
            com.igexin.c.a.c.a.a("PushController|" + e.toString(), new Object[0]);
        }
    }

    private static void a(String str, String str2) {
        if (TextUtils.isEmpty(e.A)) {
            com.igexin.c.a.c.a.d.a().a("setTag : " + str + ", failed, has not get clientid");
            l.a().a(str2, "20008");
            return;
        }
        try {
            long currentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("action", "set_tag");
                jSONObject.put("id", String.valueOf(currentTimeMillis));
                jSONObject.put(ba.D, e.A);
                jSONObject.put("appid", e.f6143a);
                jSONObject.put("tags", URLEncoder.encode(str, s.b));
                jSONObject.put("sn", str2);
            } catch (Exception e) {
                com.igexin.c.a.c.a.a(e);
            }
            e.e = str.replaceAll(",", PPSLabelView.Code);
            String jSONObject2 = jSONObject.toString();
            com.igexin.push.core.e.e.a().b(new com.igexin.push.core.b.n(currentTimeMillis, jSONObject2, (byte) 2, e.u ? currentTimeMillis : 0L));
            o oVar = new o();
            oVar.c = 128;
            oVar.e = b.O;
            oVar.f = jSONObject2;
            d.a.f6125a.h.a("C-" + e.A, oVar, false);
            com.igexin.c.a.c.a.a("settag", new Object[0]);
        } catch (Exception e2) {
            com.igexin.c.a.c.a.a(e2);
        }
    }

    private static void a(String str, String str2, boolean z) {
        if (TextUtils.isEmpty(e.A)) {
            com.igexin.c.a.c.a.d.a().a("unbindAlias : " + str + ", failed, has not get clientid");
            l.a().c(str2, "30005");
            return;
        }
        if (z && TextUtils.isEmpty(e.A)) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - e.aa <= 1000) {
            com.igexin.c.a.c.a.a("PushController|unbindAlias frequently called", new Object[0]);
            return;
        }
        String format = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date(currentTimeMillis));
        if (!format.equals(e.Z)) {
            com.igexin.push.core.e.f.a().d(format);
            com.igexin.push.core.e.f.a().a(0);
        }
        if (e.ab < 100) {
            com.igexin.c.a.c.a.a("start unbindAlias ###", new Object[0]);
            e.aa = currentTimeMillis;
            com.igexin.push.core.e.f.a().a(e.ab + 1);
            a(str, str2, true, z);
            return;
        }
        com.igexin.c.a.c.a.a("PushController|unbindAlias times exceed", new Object[0]);
        com.igexin.c.a.c.a.d.a().a("unbindAlias : " + str + ", failed, , the number of calls per day cannot exceed 100");
        l.a().c(str2, "30003");
    }

    public static void a(String str, String str2, boolean z, boolean z2) {
        if (TextUtils.isEmpty(e.A)) {
            return;
        }
        try {
            long currentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            String str3 = z ? "unbind_alias" : "bind_alias";
            byte b2 = z ? (byte) 8 : (byte) 7;
            try {
                jSONObject.put("action", str3);
                jSONObject.put("id", String.valueOf(currentTimeMillis));
                jSONObject.put(ba.D, e.A);
                jSONObject.put("appid", e.f6143a);
                jSONObject.put(PushConstants.SUB_ALIAS_STATUS_NAME, str);
                jSONObject.put("sn", str2);
                if (z) {
                    jSONObject.put("is_self", z2);
                }
            } catch (Exception e) {
                com.igexin.c.a.c.a.a(e);
            }
            String jSONObject2 = jSONObject.toString();
            com.igexin.push.core.e.e.a().b(new com.igexin.push.core.b.n(currentTimeMillis, jSONObject2, b2, e.u ? currentTimeMillis : 0L));
            o oVar = new o();
            oVar.c = 128;
            oVar.e = b.O;
            oVar.f = jSONObject2;
            d.a.f6125a.h.a("C-" + e.A, oVar, false);
            com.igexin.c.a.c.a.a(str3 + " = " + jSONObject2, new Object[0]);
        } catch (Exception e2) {
            com.igexin.c.a.c.a.a(e2);
        }
    }

    private static void a(String str, byte[] bArr) {
        if (e.A != null) {
            JSONObject jSONObject = new JSONObject();
            long currentTimeMillis = System.currentTimeMillis();
            try {
                jSONObject.put("action", "sendmessage");
                jSONObject.put("id", String.valueOf(currentTimeMillis));
                jSONObject.put(ba.D, e.A);
                jSONObject.put("appid", e.f6143a);
                jSONObject.put("taskid", str);
                jSONObject.put("extraData", Base64.encodeToString(bArr, 0));
                String jSONObject2 = jSONObject.toString();
                com.igexin.push.core.e.e.a().b(new com.igexin.push.core.b.n(currentTimeMillis, jSONObject2, (byte) 6, currentTimeMillis));
                com.igexin.push.d.c.b bVar = new com.igexin.push.d.c.b();
                bVar.c = 128;
                bVar.b = (int) currentTimeMillis;
                String str2 = e.A;
                bVar.e = str2;
                bVar.f = jSONObject2;
                bVar.g = bArr;
                bVar.h = str2;
                d.a.f6125a.h.a("C-" + e.A, bVar, false);
                if (str == null || !str.startsWith("4T5@S_")) {
                    return;
                }
                com.igexin.c.a.c.a.a("PushController sending lbs report message : ".concat(String.valueOf(jSONObject2)), new Object[0]);
            } catch (Throwable th) {
                com.igexin.c.a.c.a.a(th);
            }
        }
    }
}
