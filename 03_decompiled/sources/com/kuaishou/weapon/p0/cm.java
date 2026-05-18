package com.kuaishou.weapon.p0;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.alibaba.idst.nui.FileUtil;
import com.cdo.oaps.ad.wrapper.BaseWrapper;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.huawei.openalliance.ad.activity.PPSLauncherActivity;
import com.kuaishou.weapon.p0.jni.Engine;
import com.tencent.connect.common.Constants;
import com.yfanads.android.model.YFAdError;
import java.net.InetAddress;
import java.net.UnknownHostException;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class cm {

    /* renamed from: a, reason: collision with root package name */
    private Context f6374a;

    public cm(Context context) {
        this.f6374a = context;
    }

    public String a(String str) {
        JSONObject a2;
        JSONObject a3;
        try {
            ck ckVar = new ck(str, ci.j);
            String a4 = dj.a(cs.f6381a);
            String b = b(a4);
            if (TextUtils.isEmpty(b) || (a2 = ckVar.a(this.f6374a)) == null) {
                return null;
            }
            String str2 = cs.h + "?" + ct.a(this.f6374a);
            if (cs.a() && cs.f6381a.contains("api")) {
                str2 = "/api" + str2;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(IjkMediaPlayer.OnNativeInvokeListener.ARG_IP, b);
            jSONObject.put("host", a4);
            jSONObject.put("path", str2);
            String str3 = WeaponHI.cookieData;
            if (!TextUtils.isEmpty(str3) && str3.length() > 10) {
                jSONObject.put("cookie", str3);
            }
            jSONObject.put(TtmlNode.TAG_HEAD, a2);
            StringBuilder sb = new StringBuilder();
            sb.append("sdk=" + Build.VERSION.SDK_INT);
            jSONObject.put("parame", sb.toString());
            if (str.equals(ci.i) && (a3 = a()) != null) {
                jSONObject.put("sjd", a3);
            }
            return jSONObject.toString();
        } catch (Throwable unused) {
            return null;
        }
    }

    public String b(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            String hostAddress = InetAddress.getByName(dj.a(str)).getHostAddress();
            try {
                if (!TextUtils.isEmpty(hostAddress)) {
                    if (hostAddress.contains(FileUtil.FILE_EXTENSION_SEPARATOR)) {
                        return hostAddress;
                    }
                }
                return "";
            } catch (UnknownHostException unused) {
                return hostAddress;
            }
        } catch (UnknownHostException unused2) {
            return "";
        }
    }

    private JSONObject a() {
        try {
            System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            h a2 = h.a(this.f6374a, "re_po_rt");
            a2.e("a1_p_s_p_s");
            a2.e("a1_p_s_p_s_c_b");
            aj ajVar = new aj(this.f6374a);
            jSONObject.put("0", ajVar.d());
            jSONObject.put("1", ajVar.a());
            jSONObject.put("2", ajVar.c());
            jSONObject.put("3", ajVar.f());
            jSONObject.put(Constants.VIA_REPORT_TYPE_CHAT_AIO, ajVar.e());
            jSONObject.put(BaseWrapper.ENTER_ID_OAPS_SPEECH_ASSIST, ab.b() ? 1 : 0);
            jSONObject.put(BaseWrapper.ENTER_ID_OAPS_FLOWMARKET, ab.a(this.f6374a) ? 1 : 0);
            Object a3 = ai.a(this.f6374a);
            if (a3 != null) {
                jSONObject.put("4", a3);
            }
            a2.b(dd.ac, 0);
            ac acVar = new ac();
            jSONObject.put("7", acVar.a() ? 1 : 0);
            boolean a4 = acVar.a(this.f6374a);
            jSONObject.put("8", a4 ? 1 : 0);
            if (a4) {
                jSONObject.put("61", acVar.b(this.f6374a));
            }
            jSONObject.put("10", acVar.e(this.f6374a));
            jSONObject.put("11", acVar.c(this.f6374a));
            ae aeVar = new ae();
            jSONObject.put(Constants.VIA_REPORT_TYPE_CHAT_VIDEO, aeVar.a("cpuinfo") ? 1 : 0);
            jSONObject.put("27", aeVar.a("meminfo") ? 1 : 0);
            ao aoVar = new ao();
            jSONObject.put("65", aoVar.d() ? 1 : 0);
            boolean b = aoVar.b();
            jSONObject.put("66", b ? 1 : 0);
            if (b) {
                jSONObject.put("67", aoVar.a() ? 1 : 0);
            }
            jSONObject.put("68", aoVar.f() ? 1 : 0);
            jSONObject.put(PPSLauncherActivity.Code, aoVar.e());
            jSONObject.put("101", aoVar.c() ? 1 : 0);
            jSONObject.put("102", aoVar.g() ? 1 : 0);
            jSONObject.put(YFAdError.ERROR_DEFAULT, new af().a());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("03007", bt.a(this.f6374a));
            jSONObject2.put("03014", bf.g(this.f6374a));
            jSONObject2.put("03020", bt.b(this.f6374a));
            jSONObject2.put("03030", be.d(this.f6374a));
            jSONObject.put("51", jSONObject2);
            jSONObject.put("107", new an().d());
            jSONObject.put("60", ab.b(this.f6374a) ? 1 : 0);
            try {
                jSONObject.put("11028", WeaponHI.sKSSdkver);
                jSONObject.put("11301", bf.c(com.kwad.sdk.e.b.QO().QN()));
                jSONObject.put("11302", bf.c(com.kwad.sdk.e.b.QO().getSdkVersion()));
                jSONObject.put("11303", bf.c(com.kwad.sdk.e.b.QO().getAppId()));
                jSONObject.put("11002", Engine.soVersion);
            } catch (Throwable unused) {
            }
            return jSONObject;
        } catch (Throwable unused2) {
            return null;
        }
    }
}
