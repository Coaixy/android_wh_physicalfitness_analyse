package com.igexin.push.core.a;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.SparseArray;
import com.byazt.pw.BaseConstants;
import com.cdo.oaps.ad.OapsKey;
import com.google.android.exoplayer2.audio.SilenceSkippingAudioProcessor;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.openalliance.ad.constant.ba;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.igexin.assist.sdk.AssistPushManager;
import com.igexin.assist.util.AssistUtils;
import com.igexin.push.config.a.AnonymousClass3;
import com.igexin.push.config.a.AnonymousClass4;
import com.igexin.push.core.ServiceManager;
import com.igexin.push.core.a.a.c;
import com.igexin.push.core.a.a.d;
import com.igexin.push.core.a.a.e;
import com.igexin.push.core.a.a.f;
import com.igexin.push.core.d;
import com.igexin.push.core.e.e.AnonymousClass3;
import com.igexin.push.core.e.f.AnonymousClass27;
import com.igexin.push.core.e.f.AnonymousClass28;
import com.igexin.push.core.j;
import com.igexin.push.core.l;
import com.igexin.push.core.m;
import com.igexin.push.core.n;
import com.igexin.push.d.c.h;
import com.igexin.push.d.c.p;
import com.igexin.push.extension.mod.PushTaskBean;
import com.igexin.push.g.g;
import com.igexin.push.g.i;
import com.igexin.push.g.k;
import com.igexin.push.g.o;
import com.igexin.push.g.q;
import com.igexin.push.g.s;
import com.igexin.sdk.PushConsts;
import com.igexin.sdk.main.FeedbackImpl;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.umeng.analytics.pro.bm;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.io.File;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class b extends a implements com.igexin.push.e.b {
    private static final String b = "CoreAction";
    private static SparseArray<a> c;
    private static volatile b d;

    private b() {
        SparseArray<a> sparseArray = new SparseArray<>();
        c = sparseArray;
        sparseArray.put(0, new com.igexin.push.core.a.a.a());
        c.put(5, new c());
        c.put(37, new d());
        c.put(9, new f());
        c.put(20, new e());
        c.put(26, new com.igexin.push.core.a.b.d());
        c.put(97, new com.igexin.push.core.a.a.b());
    }

    public static Class a(Context context) {
        return ServiceManager.getInstance().b(context);
    }

    private static void c(Intent intent) {
        if (intent == null || intent.getAction() == null) {
            return;
        }
        try {
            String action = intent.getAction();
            if (PushConsts.ACTION_BROADCAST_NETWORK_CHANGE.equals(action)) {
                e();
                return;
            }
            if (com.igexin.push.core.b.L.equals(action)) {
                n.a().a(intent);
                return;
            }
            if (com.igexin.push.core.b.N.equals(action)) {
                if (com.igexin.push.config.d.c != 0) {
                    com.igexin.push.f.f.a().c();
                }
            } else if ("android.intent.action.SCREEN_ON".equals(action)) {
                com.igexin.push.core.e.y = 1;
                com.igexin.push.f.a.a().a(true);
                b("screen on");
            } else if ("android.intent.action.SCREEN_OFF".equals(action)) {
                com.igexin.push.core.e.y = 0;
            }
        } catch (Throwable th) {
            com.igexin.c.a.c.a.a(th);
        }
    }

    public static b d() {
        if (d == null) {
            synchronized (b.class) {
                try {
                    if (d == null) {
                        d = new b();
                    }
                } finally {
                }
            }
        }
        return d;
    }

    public static void e() {
        com.igexin.push.core.d unused = d.a.f6125a;
        com.igexin.push.e.a.c();
        com.igexin.c.a.c.a.a("CoreAction|network changed check condition status", new Object[0]);
        com.igexin.push.f.a.a().a(true);
    }

    public static int f() {
        com.igexin.c.a.c.a.a("CoreAction|send heart beat data ........", new Object[0]);
        return d.a.f6125a.h.a("H-" + com.igexin.push.core.e.A, new com.igexin.push.d.c.f(), true);
    }

    public static void g() {
        try {
            for (com.igexin.push.core.b.n nVar : com.igexin.push.core.e.e.a().f6149a) {
                if (nVar.e >= com.igexin.push.config.d.N - 1) {
                    com.igexin.c.a.c.a.a("CoreAction|data.getSendTimes=" + nVar.e + " id=" + nVar.f6107a, new Object[0]);
                } else if (nVar.d + SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US <= System.currentTimeMillis()) {
                    long currentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject(nVar.b);
                    com.igexin.push.d.c.b bVar = new com.igexin.push.d.c.b();
                    bVar.c = 128;
                    bVar.b = (int) currentTimeMillis;
                    bVar.e = com.igexin.push.core.b.O;
                    if (jSONObject.has("extraData")) {
                        bVar.g = Base64.decode(jSONObject.optString("extraData").getBytes(), 0);
                        jSONObject.remove("extraData");
                    }
                    bVar.f = nVar.b;
                    bVar.h = com.igexin.push.core.e.A;
                    com.igexin.c.a.c.a.a("freshral|" + nVar.b, new Object[0]);
                    com.igexin.push.core.e.e a2 = com.igexin.push.core.e.e.a();
                    long j = nVar.f6107a;
                    long currentTimeMillis2 = System.currentTimeMillis();
                    com.igexin.push.core.b.n a3 = a2.a(j);
                    if (a3 != null) {
                        a3.d = currentTimeMillis2;
                        a3.e++;
                        com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) a2.new AnonymousClass3(com.igexin.push.core.e.e.a(a3), j), true, true);
                    }
                    d.a.f6125a.h.a("C-" + com.igexin.push.core.e.A, bVar, false);
                    return;
                }
            }
        } catch (Throwable th) {
            com.igexin.c.a.c.a.a(th);
        }
    }

    public static void h() {
        long currentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("action", "request_deviceid");
            jSONObject.put("id", String.valueOf(currentTimeMillis));
        } catch (JSONException e) {
            com.igexin.c.a.c.a.a(e);
        }
        String jSONObject2 = jSONObject.toString();
        com.igexin.push.d.c.b bVar = new com.igexin.push.d.c.b();
        bVar.c = 128;
        bVar.b = (int) currentTimeMillis;
        bVar.e = com.igexin.push.core.b.O;
        bVar.f = jSONObject2;
        bVar.h = com.igexin.push.core.e.A;
        d.a.f6125a.h.a("C-" + com.igexin.push.core.e.A, bVar, false);
        com.igexin.c.a.c.a.a("CoreAction|deviceidReq", new Object[0]);
    }

    public static void j() {
        if (!com.igexin.push.core.e.W || com.igexin.push.core.e.X >= System.currentTimeMillis()) {
            return;
        }
        com.igexin.push.core.e.f.a().a(false);
    }

    public static void k() {
        if (!com.igexin.push.core.e.ae) {
            com.igexin.push.core.e.ae = com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) com.igexin.push.f.b.b.g(), false, true);
        }
        if (!com.igexin.push.core.e.af) {
            com.igexin.push.core.e.af = com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) com.igexin.push.f.b.e.g(), true, true);
        }
        if (com.igexin.push.core.e.ag) {
            return;
        }
        d.a.f6125a.b();
    }

    private static boolean l() {
        return false;
    }

    private static void m() {
        com.igexin.push.g.c.d();
    }

    @Override // com.igexin.push.core.a.a
    public final void b() {
    }

    public final void i() {
        try {
            if ((System.currentTimeMillis() - com.igexin.push.core.e.Q) - 86400000 > 0) {
                com.igexin.push.core.e.f.a().b(0);
                com.igexin.push.core.e.f.a().c(System.currentTimeMillis());
            }
            com.igexin.c.a.c.a.b(b, "sendAddphoneinfo.deviceToken" + com.igexin.push.core.e.I);
            if (com.igexin.push.core.e.aA <= 7) {
                com.igexin.push.core.e.f.a().b(com.igexin.push.core.e.aA + 1);
                com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) new com.igexin.push.f.d() { // from class: com.igexin.push.core.a.b.1
                    @Override // com.igexin.push.f.d
                    public final void b() {
                        o.m();
                        try {
                            com.igexin.push.core.b.a aVar = new com.igexin.push.core.b.a();
                            long j = aVar.n;
                            JSONObject jSONObject = new JSONObject();
                            String str = aVar.f6092a;
                            if (str == null) {
                                str = "";
                            }
                            jSONObject.put("model", str);
                            String str2 = aVar.b;
                            if (str2 == null) {
                                str2 = "";
                            }
                            jSONObject.put("sim", str2);
                            String str3 = aVar.c;
                            if (str3 == null) {
                                str3 = "";
                            }
                            jSONObject.put("imei", str3);
                            jSONObject.put(SocializeProtocolConstants.PROTOCOL_KEY_MAC, aVar.d == null ? "" : o.c());
                            String str4 = aVar.e;
                            if (str4 == null) {
                                str4 = "";
                            }
                            jSONObject.put("version", str4);
                            String str5 = aVar.f;
                            if (str5 == null) {
                                str5 = "";
                            }
                            jSONObject.put("channelid", str5);
                            jSONObject.put("type", "ANDROID");
                            String str6 = aVar.k;
                            if (str6 == null) {
                                str6 = "";
                            }
                            jSONObject.put("app", str6);
                            StringBuilder sb = new StringBuilder("ANDROID-");
                            String str7 = aVar.g;
                            if (str7 == null) {
                                str7 = "";
                            }
                            sb.append(str7);
                            jSONObject.put("deviceid", sb.toString());
                            String str8 = aVar.l;
                            if (str8 == null) {
                                str8 = "";
                            }
                            jSONObject.put(RemoteMessageConst.DEVICE_TOKEN, str8);
                            String str9 = aVar.m;
                            if (str9 == null) {
                                str9 = "";
                            }
                            jSONObject.put("brand", str9);
                            String str10 = aVar.j;
                            if (str10 == null) {
                                str10 = "";
                            }
                            jSONObject.put("system_version", str10);
                            String str11 = aVar.i;
                            if (str11 == null) {
                                str11 = "";
                            }
                            jSONObject.put("cell", str11);
                            jSONObject.put("aid", o.h());
                            jSONObject.put(OapsKey.KEY_ADID, o.i());
                            jSONObject.put("gtcid", TextUtils.isEmpty(aVar.o) ? "" : aVar.o);
                            String str12 = com.igexin.push.core.e.h;
                            if (str12 == null) {
                                str12 = "";
                            }
                            jSONObject.put(com.hihonor.adsdk.base.g.j.e.a.hnadsw, str12);
                            ServiceManager.getInstance();
                            String e = ServiceManager.e(com.igexin.push.core.e.l);
                            if (!com.igexin.push.core.b.ao.equals(e)) {
                                jSONObject.put(q.f6303a, e);
                            }
                            ServiceManager.getInstance();
                            jSONObject.put("ua", ServiceManager.d(com.igexin.push.core.e.l));
                            jSONObject.put("notification_enabled", com.igexin.push.g.c.b(com.igexin.push.core.e.l) ? 1 : 0);
                            jSONObject.put("installChannel", com.igexin.c.b.a.b(com.igexin.push.core.e.b, "").replaceAll("\\|", ""));
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("action", "addphoneinfo");
                            jSONObject2.put("id", String.valueOf(aVar.n));
                            jSONObject2.put("info", jSONObject);
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("guardMe", String.valueOf(com.igexin.push.config.e.b()));
                            jSONObject3.put("guardOthers", String.valueOf(com.igexin.push.config.e.c()));
                            jSONObject3.put("oneId", o.t());
                            jSONObject2.put(BaseConstants.EVENT_LABEL_EXTRA, jSONObject3);
                            String jSONObject4 = jSONObject2.toString();
                            com.igexin.c.a.c.a.a("addphoneinfo |  ".concat(String.valueOf(jSONObject4)), new Object[0]);
                            com.igexin.push.core.e.e a2 = com.igexin.push.core.e.e.a();
                            if (a2 != null) {
                                a2.b(new com.igexin.push.core.b.n(j, jSONObject4, (byte) 5, j));
                            }
                            com.igexin.push.d.c.b bVar = new com.igexin.push.d.c.b();
                            bVar.c = 128;
                            bVar.b = (int) j;
                            bVar.e = com.igexin.push.core.b.O;
                            bVar.f = jSONObject4;
                            bVar.h = com.igexin.push.core.e.A;
                            d.a.f6125a.h.a("C-" + com.igexin.push.core.e.A, bVar, false);
                            if (com.igexin.c.b.a.a(com.igexin.push.core.e.K, com.igexin.push.core.e.I)) {
                                return;
                            }
                            com.igexin.push.core.e.f.a().c(com.igexin.push.core.e.I);
                        } catch (Throwable th) {
                            com.igexin.c.a.c.a.a(th);
                        }
                    }
                }, false, true);
            }
        } catch (Throwable th) {
            com.igexin.c.a.c.a.a(th);
        }
    }

    public static String a(String str, String str2) {
        return str + ":" + str2;
    }

    public static void b(Intent intent) {
        if (intent == null || !intent.hasExtra("isSlave")) {
            return;
        }
        boolean booleanExtra = intent.getBooleanExtra("isSlave", false);
        com.igexin.c.a.c.a.a("CoreAction|onServiceInitializeForSlave isSlave =".concat(String.valueOf(booleanExtra)), new Object[0]);
        if (booleanExtra) {
            com.igexin.push.core.d unused = d.a.f6125a;
            com.igexin.push.core.d.a(true);
            com.igexin.push.core.e.N = intent.hasExtra("op_app") ? intent.getStringExtra("op_app") : "";
            if (com.igexin.push.core.e.u) {
                l.a().c();
            }
        }
    }

    public static void b(String str) {
        com.igexin.c.a.c.a.a("CoreAction|resetDelayTime from = ".concat(String.valueOf(str)), new Object[0]);
        if (com.igexin.push.core.e.u) {
            com.igexin.c.a.c.a.a("CoreAction|online ,sendHeartbeat ", new Object[0]);
            d();
            f();
            return;
        }
        long j = com.igexin.push.core.e.O;
        if (j <= 1500 && j != 0) {
            com.igexin.c.a.c.a.a("CoreAction|already reconnect  " + com.igexin.push.core.e.O, new Object[0]);
            return;
        }
        int random = (int) ((Math.random() * 100.0d) + 1000.0d);
        long j2 = com.igexin.push.core.e.O;
        com.igexin.c.a.c.a.a("CoreAction|reConnectDelayTime = " + com.igexin.push.core.e.O + ", reset = " + random, new Object[0]);
        com.igexin.push.f.b.e.g().a(str, (long) random);
    }

    @Override // com.igexin.push.core.a.a
    public final void a() {
    }

    public static void a(Intent intent) {
        com.igexin.c.a.c.a.a("CoreAction|onServiceInitialize ##", new Object[0]);
        if (intent == null) {
            return;
        }
        com.igexin.push.core.d unused = d.a.f6125a;
        com.igexin.push.core.d.a(false);
        com.igexin.push.core.e.N = intent.hasExtra("op_app") ? intent.getStringExtra("op_app") : "";
        com.igexin.push.core.e.v = false;
        if (com.igexin.push.core.e.u) {
            l.a().c();
            com.igexin.push.core.e.v = true;
        }
        if (!q.a(com.igexin.push.core.e.l) || k.d == null) {
            return;
        }
        ServiceManager.getInstance();
        String e = ServiceManager.e(com.igexin.push.core.e.l);
        if (!com.igexin.push.core.b.ao.equals(e)) {
            byte[] b2 = com.igexin.c.b.a.b(e.getBytes());
            if (b2 == null || !k.k()) {
                return;
            }
            k.a(b2, k.d);
            return;
        }
        if (k.k() && new File(k.d).delete()) {
            String str = k.d;
            com.igexin.c.a.c.a.a("del " + k.d + " success ~~~", new Object[0]);
        }
    }

    public static void a(Bundle bundle) {
        String string;
        char c2;
        try {
            m.a();
            string = bundle.getString("action");
            com.igexin.c.a.c.a.a("PushController|action pushmanager action = ".concat(String.valueOf(string)), new Object[0]);
        } catch (Throwable th) {
            com.igexin.c.a.c.a.a(th);
        }
        if (TextUtils.isEmpty(string)) {
            return;
        }
        switch (string.hashCode()) {
            case -1710807787:
                if (string.equals("queryPushOnLine")) {
                    c2 = 18;
                    break;
                }
                c2 = 65535;
                break;
            case -1673882831:
                if (string.equals("setVivoBadgeNum")) {
                    c2 = 11;
                    break;
                }
                c2 = 65535;
                break;
            case -1411528570:
                if (string.equals("setNotificationIcon")) {
                    c2 = 16;
                    break;
                }
                c2 = 65535;
                break;
            case -1166665294:
                if (string.equals(PushConsts.QUERY_TAG)) {
                    c2 = 17;
                    break;
                }
                c2 = 65535;
                break;
            case -1092138459:
                if (string.equals("setOppoBadgeNum")) {
                    c2 = '\f';
                    break;
                }
                c2 = 65535;
                break;
            case -957964269:
                if (string.equals("bindAlias")) {
                    c2 = 7;
                    break;
                }
                c2 = 65535;
                break;
            case -908867308:
                if (string.equals("setHwBadgeNum")) {
                    c2 = '\n';
                    break;
                }
                c2 = 65535;
                break;
            case -905799720:
                if (string.equals("setTag")) {
                    c2 = 0;
                    break;
                }
                c2 = 65535;
                break;
            case -889524838:
                if (string.equals("unbindAlias")) {
                    c2 = '\b';
                    break;
                }
                c2 = 65535;
                break;
            case -850755092:
                if (string.equals("turnOffPush")) {
                    c2 = 6;
                    break;
                }
                c2 = 65535;
                break;
            case -479268212:
                if (string.equals("registerPushActivity")) {
                    c2 = 14;
                    break;
                }
                c2 = 65535;
                break;
            case -344351336:
                if (string.equals("sendApplinkFeedback")) {
                    c2 = '\t';
                    break;
                }
                c2 = 65535;
                break;
            case -159289499:
                if (string.equals("setBadgeNum")) {
                    c2 = '\r';
                    break;
                }
                c2 = 65535;
                break;
            case -101965284:
                if (string.equals("setLinkMerge")) {
                    c2 = 21;
                    break;
                }
                c2 = 65535;
                break;
            case -12797509:
                if (string.equals("setGuardOptions")) {
                    c2 = 20;
                    break;
                }
                c2 = 65535;
                break;
            case 329771905:
                if (string.equals("setDeviceToken")) {
                    c2 = 19;
                    break;
                }
                c2 = 65535;
                break;
            case 495464132:
                if (string.equals("setSilentTime")) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case 539767084:
                if (string.equals("setSocketTimeout")) {
                    c2 = 4;
                    break;
                }
                c2 = 65535;
                break;
            case 556182983:
                if (string.equals("registerUserService")) {
                    c2 = 15;
                    break;
                }
                c2 = 65535;
                break;
            case 691453791:
                if (string.equals("sendMessage")) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            case 999002527:
                if (string.equals("setHeartbeatInterval")) {
                    c2 = 3;
                    break;
                }
                c2 = 65535;
                break;
            case 1809534414:
                if (string.equals("setFenceLabels")) {
                    c2 = 22;
                    break;
                }
                c2 = 65535;
                break;
            case 1841202202:
                if (string.equals("sendFeedbackMessage")) {
                    c2 = 5;
                    break;
                }
                c2 = 65535;
                break;
            default:
                c2 = 65535;
                break;
        }
        switch (c2) {
            case 0:
                if (com.igexin.push.config.d.k) {
                    String string2 = bundle.getString("tags");
                    String string3 = bundle.getString("sn");
                    if (TextUtils.isEmpty(com.igexin.push.core.e.A)) {
                        com.igexin.c.a.c.a.d.a().a("setTag : " + string2 + ", failed, has not get clientid");
                        l.a().a(string3, "20008");
                        return;
                    }
                    try {
                        long currentTimeMillis = System.currentTimeMillis();
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("action", "set_tag");
                            jSONObject.put("id", String.valueOf(currentTimeMillis));
                            jSONObject.put(ba.D, com.igexin.push.core.e.A);
                            jSONObject.put("appid", com.igexin.push.core.e.f6143a);
                            jSONObject.put("tags", URLEncoder.encode(string2, s.b));
                            jSONObject.put("sn", string3);
                        } catch (Exception e) {
                            com.igexin.c.a.c.a.a(e);
                        }
                        com.igexin.push.core.e.e = string2.replaceAll(",", PPSLabelView.Code);
                        String jSONObject2 = jSONObject.toString();
                        com.igexin.push.core.e.e.a().b(new com.igexin.push.core.b.n(currentTimeMillis, jSONObject2, (byte) 2, com.igexin.push.core.e.u ? currentTimeMillis : 0L));
                        com.igexin.push.d.c.o oVar = new com.igexin.push.d.c.o();
                        oVar.c = 128;
                        oVar.e = com.igexin.push.core.b.O;
                        oVar.f = jSONObject2;
                        d.a.f6125a.h.a("C-" + com.igexin.push.core.e.A, oVar, false);
                        com.igexin.c.a.c.a.a("settag", new Object[0]);
                        return;
                    } catch (Exception e2) {
                        com.igexin.c.a.c.a.a(e2);
                        return;
                    }
                }
                return;
            case 1:
                if (com.igexin.push.config.d.l) {
                    int i = bundle.getInt("beginHour", 0);
                    int i2 = bundle.getInt("duration", 0);
                    com.igexin.push.core.e.l.getPackageName();
                    m.a(i, i2);
                    AssistPushManager.getInstance().setSilentTime(com.igexin.push.core.e.l, i, i2);
                    return;
                }
                return;
            case 2:
                boolean z = com.igexin.push.config.d.j;
                com.igexin.c.a.c.a.a("PushController onPushManagerMessage recevie action : sendMessage", new Object[0]);
                if (com.igexin.push.config.d.j) {
                    String string4 = bundle.getString("taskid");
                    byte[] byteArray = bundle.getByteArray("extraData");
                    com.igexin.c.a.c.a.a("PushController receive broadcast msg data , task id : " + string4 + " ######@##@@@#", new Object[0]);
                    if (com.igexin.push.core.e.A != null) {
                        JSONObject jSONObject3 = new JSONObject();
                        long currentTimeMillis2 = System.currentTimeMillis();
                        try {
                            jSONObject3.put("action", "sendmessage");
                            jSONObject3.put("id", String.valueOf(currentTimeMillis2));
                            jSONObject3.put(ba.D, com.igexin.push.core.e.A);
                            jSONObject3.put("appid", com.igexin.push.core.e.f6143a);
                            jSONObject3.put("taskid", string4);
                            jSONObject3.put("extraData", Base64.encodeToString(byteArray, 0));
                            String jSONObject4 = jSONObject3.toString();
                            com.igexin.push.core.e.e.a().b(new com.igexin.push.core.b.n(currentTimeMillis2, jSONObject4, (byte) 6, currentTimeMillis2));
                            com.igexin.push.d.c.b bVar = new com.igexin.push.d.c.b();
                            bVar.c = 128;
                            bVar.b = (int) currentTimeMillis2;
                            String str = com.igexin.push.core.e.A;
                            bVar.e = str;
                            bVar.f = jSONObject4;
                            bVar.g = byteArray;
                            bVar.h = str;
                            d.a.f6125a.h.a("C-" + com.igexin.push.core.e.A, bVar, false);
                            if (string4 == null || !string4.startsWith("4T5@S_")) {
                                return;
                            }
                            com.igexin.c.a.c.a.a("PushController sending lbs report message : ".concat(String.valueOf(jSONObject4)), new Object[0]);
                            return;
                        } catch (Throwable th2) {
                            com.igexin.c.a.c.a.a(th2);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 3:
                if (com.igexin.push.config.d.m) {
                    int i3 = bundle.getInt(bm.aY, 0);
                    com.igexin.push.core.e.l.getPackageName();
                    com.igexin.push.config.d.e = i3;
                    com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) com.igexin.push.config.a.a().new AnonymousClass3(), false, true);
                    if (com.igexin.push.core.e.u) {
                        System.currentTimeMillis();
                        com.igexin.c.a.c.a.a("setHeartbeatInterval heartbeatReq", new Object[0]);
                        if (System.currentTimeMillis() - com.igexin.push.core.e.Y > 5000) {
                            com.igexin.push.core.e.Y = System.currentTimeMillis();
                            d();
                            f();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 4:
                if (com.igexin.push.config.d.n) {
                    int i4 = bundle.getInt("submitTimeoutEvent", 0);
                    com.igexin.push.core.e.l.getPackageName();
                    com.igexin.push.config.d.f = i4;
                    com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) com.igexin.push.config.a.a().new AnonymousClass4(), false, true);
                    return;
                }
                return;
            case 5:
                boolean z2 = com.igexin.push.config.d.o;
                int i5 = com.igexin.push.core.e.am;
                if (!com.igexin.push.config.d.o || com.igexin.push.core.e.am > 200) {
                    return;
                }
                String string5 = bundle.getString("taskid");
                String string6 = bundle.getString("messageid");
                String string7 = bundle.getString("actionid");
                String str2 = string5 + ":" + string6 + ":" + string7;
                if (com.igexin.push.core.e.al.get(str2) == null) {
                    long currentTimeMillis3 = System.currentTimeMillis();
                    PushTaskBean pushTaskBean = new PushTaskBean();
                    pushTaskBean.setTaskId(string5);
                    pushTaskBean.setMessageId(string6);
                    pushTaskBean.setAppid(com.igexin.push.core.e.f6143a);
                    FeedbackImpl.getInstance().feedbackMessageAction(pushTaskBean, string7);
                    com.igexin.push.core.e.am++;
                    com.igexin.push.core.e.al.put(str2, Long.valueOf(currentTimeMillis3));
                    return;
                }
                return;
            case 6:
                com.igexin.push.core.d dVar = d.a.f6125a;
                if (com.igexin.push.core.e.l != null) {
                    com.igexin.push.core.d.d.a().a("p", Boolean.FALSE);
                    com.igexin.push.core.e.s = false;
                    com.igexin.push.core.e.v = false;
                    dVar.h.b();
                }
                AssistPushManager.getInstance().turnOffPush(com.igexin.push.core.e.l);
                return;
            case 7:
                String string8 = bundle.getString(PushConstants.SUB_ALIAS_STATUS_NAME);
                String string9 = bundle.getString("sn");
                com.igexin.c.a.c.a.a("PushController|onPushManagerMessage bindAlias...", new Object[0]);
                if (TextUtils.isEmpty(com.igexin.push.core.e.A)) {
                    com.igexin.c.a.c.a.d.a().a("bindAlias : " + string8 + ", failed, has not get clientid");
                    l.a().b(string9, "30005");
                    return;
                }
                long currentTimeMillis4 = System.currentTimeMillis();
                if (currentTimeMillis4 - com.igexin.push.core.e.aa <= 1000) {
                    com.igexin.c.a.c.a.a("PushController|bindAlias frequently called", new Object[0]);
                    return;
                }
                String format = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date(currentTimeMillis4));
                if (!format.equals(com.igexin.push.core.e.Z)) {
                    com.igexin.push.core.e.f.a().d(format);
                    com.igexin.push.core.e.f.a().a(0);
                }
                int i6 = com.igexin.push.core.e.ab;
                com.igexin.c.a.c.a.a("-> CoreRuntimeInfo.opAliasTimes:" + com.igexin.push.core.e.ab, new Object[0]);
                if (com.igexin.push.core.e.ab < 100) {
                    com.igexin.c.a.c.a.a("start bindAlias ###", new Object[0]);
                    com.igexin.push.core.e.aa = currentTimeMillis4;
                    com.igexin.push.core.e.f.a().a(com.igexin.push.core.e.ab + 1);
                    m.a(string8, string9, false, true);
                    return;
                }
                com.igexin.c.a.c.a.a("PushController|bindAlias times exceed", new Object[0]);
                com.igexin.c.a.c.a.d.a().a("bindAlias : " + string8 + ", failed, , the number of calls per day cannot exceed 100");
                l.a().b(string9, "30003");
                return;
            case '\b':
                String string10 = bundle.getString(PushConstants.SUB_ALIAS_STATUS_NAME);
                String string11 = bundle.getString("sn");
                boolean z3 = bundle.getBoolean("isSeft");
                com.igexin.c.a.c.a.a("PushController|onPushManagerMessage unbindAlias...", new Object[0]);
                if (TextUtils.isEmpty(com.igexin.push.core.e.A)) {
                    com.igexin.c.a.c.a.d.a().a("unbindAlias : " + string10 + ", failed, has not get clientid");
                    l.a().c(string11, "30005");
                    return;
                }
                if (z3 && TextUtils.isEmpty(com.igexin.push.core.e.A)) {
                    return;
                }
                long currentTimeMillis5 = System.currentTimeMillis();
                if (currentTimeMillis5 - com.igexin.push.core.e.aa <= 1000) {
                    com.igexin.c.a.c.a.a("PushController|unbindAlias frequently called", new Object[0]);
                    return;
                }
                String format2 = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date(currentTimeMillis5));
                if (!format2.equals(com.igexin.push.core.e.Z)) {
                    com.igexin.push.core.e.f.a().d(format2);
                    com.igexin.push.core.e.f.a().a(0);
                }
                if (com.igexin.push.core.e.ab < 100) {
                    com.igexin.c.a.c.a.a("start unbindAlias ###", new Object[0]);
                    com.igexin.push.core.e.aa = currentTimeMillis5;
                    com.igexin.push.core.e.f.a().a(com.igexin.push.core.e.ab + 1);
                    m.a(string10, string11, true, z3);
                    return;
                }
                com.igexin.c.a.c.a.a("PushController|unbindAlias times exceed", new Object[0]);
                com.igexin.c.a.c.a.d.a().a("unbindAlias : " + string10 + ", failed, , the number of calls per day cannot exceed 100");
                l.a().c(string11, "30003");
                return;
            case '\t':
                String string12 = bundle.getString("url");
                boolean z4 = com.igexin.push.config.d.E;
                if (TextUtils.isEmpty(string12)) {
                    return;
                }
                try {
                    Uri parse = Uri.parse(string12);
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
                        PushTaskBean pushTaskBean2 = new PushTaskBean();
                        pushTaskBean2.setTaskId("getuiapplinkup");
                        pushTaskBean2.setMessageId(queryParameter);
                        pushTaskBean2.setAppid(com.igexin.push.core.e.f6143a);
                        FeedbackImpl.getInstance().feedbackMessageAction(pushTaskBean2, "20000");
                        return;
                    }
                    com.igexin.c.a.c.a.a("PushController|url " + string12 + " is invalid", new Object[0]);
                    return;
                } catch (Exception e3) {
                    com.igexin.c.a.c.a.a(e3);
                    com.igexin.c.a.c.a.a("PushController|" + e3.toString(), new Object[0]);
                    return;
                }
            case '\n':
                com.igexin.push.g.d.a(bundle.getInt("badgeNum"), true);
                return;
            case 11:
                com.igexin.push.g.d.b(bundle.getInt("badgeNum"), true);
                return;
            case '\f':
                com.igexin.push.g.d.c(bundle.getInt("badgeNum"), true);
                return;
            case '\r':
                if (!o.d().equalsIgnoreCase(AssistUtils.BRAND_HW) && !o.d().equalsIgnoreCase(AssistUtils.BRAND_HON)) {
                    if (o.d().equalsIgnoreCase(AssistUtils.BRAND_OPPO)) {
                        com.igexin.push.g.d.c(bundle.getInt("badgeNum"), true);
                        return;
                    } else {
                        if (o.d().equalsIgnoreCase(AssistUtils.BRAND_VIVO)) {
                            com.igexin.push.g.d.b(bundle.getInt("badgeNum"), true);
                            return;
                        }
                        return;
                    }
                }
                com.igexin.push.g.d.a(bundle.getInt("badgeNum"), true);
                return;
            case 14:
            case 15:
                com.igexin.push.core.e.a();
                return;
            case 16:
                com.igexin.push.core.e.aK = bundle.getString("smallIcon", "");
                com.igexin.push.core.e.aL = bundle.getString("largeIcon", "");
                com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) com.igexin.push.core.e.f.a().new AnonymousClass27(com.igexin.push.core.e.aK, com.igexin.push.core.e.aL), false, true);
                com.igexin.c.a.c.a.d.a().a("[PushController] setNotificationIcon success");
                return;
            case 17:
                String string13 = bundle.getString("sn");
                if (TextUtils.isEmpty(com.igexin.push.core.e.A)) {
                    return;
                }
                if (System.currentTimeMillis() - com.igexin.push.core.e.c < com.igexin.push.config.d.f6051a * 1000 && com.igexin.push.core.e.d != null) {
                    com.igexin.c.a.c.a.a("PushController|query tag already cache, tag = " + com.igexin.push.core.e.d, new Object[0]);
                    l.a().a(string13, "0", com.igexin.push.core.e.d);
                    return;
                }
                try {
                    long currentTimeMillis6 = System.currentTimeMillis();
                    JSONObject jSONObject5 = new JSONObject();
                    try {
                        jSONObject5.put("action", "query_tag");
                        jSONObject5.put("id", String.valueOf(currentTimeMillis6));
                        jSONObject5.put(ba.D, com.igexin.push.core.e.A);
                        jSONObject5.put("appid", com.igexin.push.core.e.f6143a);
                        jSONObject5.put("sn", string13);
                    } catch (Exception e4) {
                        com.igexin.c.a.c.a.a(e4);
                    }
                    String jSONObject6 = jSONObject5.toString();
                    com.igexin.push.core.e.e.a().b(new com.igexin.push.core.b.n(currentTimeMillis6, jSONObject6, (byte) 11, currentTimeMillis6));
                    com.igexin.push.d.c.o oVar2 = new com.igexin.push.d.c.o();
                    oVar2.c = 128;
                    oVar2.e = com.igexin.push.core.b.O;
                    oVar2.f = jSONObject6;
                    d.a.f6125a.h.a("C-" + com.igexin.push.core.e.A, oVar2, false);
                    com.igexin.push.core.e.f a2 = com.igexin.push.core.e.f.a();
                    if (com.igexin.push.core.e.c != currentTimeMillis6) {
                        com.igexin.push.core.e.c = currentTimeMillis6;
                        com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) a2.new AnonymousClass28(), false, true);
                    }
                    com.igexin.c.a.c.a.a("PushController｜queryTag", new Object[0]);
                    return;
                } catch (Exception e5) {
                    com.igexin.c.a.c.a.a(e5);
                    return;
                }
            case 18:
                l.a().b();
                return;
            case 19:
                try {
                    String string14 = bundle.getString("token", "");
                    if (!TextUtils.isEmpty(string14) && com.igexin.push.core.e.b().booleanValue() && !string14.equals(com.igexin.push.core.e.I)) {
                        com.igexin.push.core.e.f.a().b(string14);
                        if (com.igexin.push.core.e.u) {
                            com.igexin.c.a.c.a.b("PushController", "online, send addphoneinfo");
                            d().i();
                        }
                    }
                    com.igexin.c.a.c.a.d.a().a("[PushController] setDeviceToken success ".concat(String.valueOf(string14)));
                    return;
                } catch (Throwable th3) {
                    com.igexin.c.a.c.a.a(th3);
                    return;
                }
            case 20:
                com.igexin.push.config.e.a(bundle.getBoolean("guardMe", true), bundle.getBoolean("guardOthers", true));
                com.igexin.push.core.e.a();
                com.igexin.c.a.c.a.d.a().a("[PushController] setGuardOptions success");
                return;
            case 21:
                boolean z5 = bundle.getBoolean("enable", true);
                com.igexin.push.config.e.a(z5, z5);
                com.igexin.push.core.e.a();
                com.igexin.c.a.c.a.d.a().a("[PushController] setLinkMerge success");
                return;
            case 22:
                if (!TextUtils.isEmpty(com.igexin.push.core.e.A)) {
                    i.a(com.igexin.push.core.e.l, com.igexin.push.core.e.g, com.igexin.push.core.e.aO, bundle.getString("labels"));
                    return;
                } else {
                    com.igexin.c.a.c.a.d.a().a("set fence labels failed, has not get clientid");
                    l.a().b("40008");
                    return;
                }
            default:
                return;
        }
        com.igexin.c.a.c.a.a(th);
    }

    public static void a(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("action", com.igexin.push.core.b.F);
            jSONObject.put("id", str);
        } catch (JSONException e) {
            com.igexin.c.a.c.a.a(e);
        }
        String jSONObject2 = jSONObject.toString();
        com.igexin.push.d.c.o oVar = new com.igexin.push.d.c.o();
        oVar.c = 128;
        ((com.igexin.push.d.c.b) oVar).b = (int) System.currentTimeMillis();
        oVar.e = com.igexin.push.core.b.O;
        oVar.f = jSONObject2;
        oVar.h = com.igexin.push.core.e.A;
        d.a.f6125a.h.a("C-" + com.igexin.push.core.e.A, oVar, false);
    }

    @TargetApi(12)
    private static void a(String str, String str2, String str3, String str4) {
        l.a().a(str, str2, str3, str4);
    }

    @Override // com.igexin.push.e.b
    public final boolean a(com.igexin.push.d.c.c cVar) {
        if (cVar != null) {
            a aVar = c.get(cVar.m);
            com.igexin.c.a.c.a.a("CoreAction|receive : " + cVar.getClass().getName() + " resp ~~~~", new Object[0]);
            if ((cVar instanceof h) || (cVar instanceof com.igexin.push.d.c.k) || (cVar instanceof com.igexin.push.d.c.m) || (cVar instanceof p) || (cVar instanceof com.igexin.push.d.c.f) || (cVar instanceof com.igexin.push.d.c.q)) {
                com.igexin.c.a.b.a.a.d.a().a(cVar.getClass().getName());
            }
            if ((cVar instanceof com.igexin.push.d.c.k) || (cVar instanceof com.igexin.push.d.c.m) || (cVar instanceof p)) {
                com.igexin.push.core.e.a("action: " + cVar.m, 0L);
                com.igexin.push.c.c.a().d().b();
            }
            if (aVar != null) {
                aVar.a(cVar);
            }
            com.igexin.push.f.b.b.g().i();
            return true;
        }
        return false;
    }

    @Override // com.igexin.push.core.a.a
    public final boolean a(Object obj) {
        com.igexin.push.e.a aVar = d.a.f6125a.h;
        if ((obj instanceof com.igexin.push.d.c.c) && aVar != null) {
            com.igexin.push.e.a.a((com.igexin.push.d.c.c) obj);
        } else if (obj instanceof com.igexin.push.d.b.b) {
            com.igexin.c.a.c.a.a("CoreAction|TcpExceptionNotify###", new Object[0]);
            com.igexin.push.c.c.a().d().c();
            com.igexin.push.c.a d2 = com.igexin.push.c.c.a().d();
            j.a().a(j.a.c);
            d2.f();
            if (com.igexin.push.e.a.d()) {
                com.igexin.c.a.c.a.a(com.igexin.push.e.a.f6260a, "sdkOn = false or pushOn = false, disconnect|user");
                com.igexin.c.a.c.a.a(com.igexin.push.e.a.f6260a + "|sdkOn = false or pushOn = false, disconnect|user", new Object[0]);
            } else {
                com.igexin.c.a.c.a.a(com.igexin.push.e.a.f6260a + "|disconnect by network", new Object[0]);
            }
            com.igexin.c.a.d.e<com.igexin.c.a.d.f> eVar = com.igexin.c.a.b.e.a().s;
            if (eVar != null) {
                eVar.a(com.igexin.c.a.b.a.a.f.class);
            }
            com.igexin.push.e.a.a(false);
        } else if (obj instanceof com.igexin.push.d.b.a) {
            com.igexin.c.a.c.a.a("CoreAction|TcpDisconnectSuccessNotify ###", new Object[0]);
            if (com.igexin.push.core.e.u) {
                com.igexin.push.core.e.u = false;
                com.igexin.c.a.c.a.a("CoreAction|broadcast online state = offline", new Object[0]);
                l.a().b();
            }
            com.igexin.push.d.a.c.b = -1;
            if (com.igexin.push.core.e.q) {
                com.igexin.c.a.c.a.a(com.igexin.push.e.a.f6260a, "isAppidWrong = true");
                com.igexin.c.a.c.a.a(com.igexin.push.e.a.f6260a + "|isAppidWrong = true", new Object[0]);
                com.igexin.c.a.c.a.d.a().a("isAppidWrong = true");
            } else if (!g.a()) {
                com.igexin.c.a.c.a.a(com.igexin.push.e.a.f6260a, "so error ++++++++");
                com.igexin.c.a.c.a.a(com.igexin.push.e.a.f6260a + "|so error ++++++++", new Object[0]);
            } else if (com.igexin.push.core.e.az) {
                com.igexin.push.e.a.a("disconnect success");
            } else {
                com.igexin.c.a.c.a.a(com.igexin.push.e.a.f6260a, "initSuccess = false");
                com.igexin.c.a.c.a.a(com.igexin.push.e.a.f6260a + "|initSuccess = false", new Object[0]);
            }
        }
        return false;
    }

    public static boolean a(String str, String str2, String str3) {
        return n.a().a(str, str2, str3);
    }

    private static boolean a(JSONObject jSONObject, PushTaskBean pushTaskBean) {
        return n.a().a(jSONObject, pushTaskBean);
    }
}
