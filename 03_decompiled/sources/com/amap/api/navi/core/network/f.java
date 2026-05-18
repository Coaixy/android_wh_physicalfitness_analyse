package com.amap.api.navi.core.network;

import android.text.TextUtils;
import android.util.Base64;
import com.amap.api.col.p0003nsl.hx;
import com.amap.api.col.p0003nsl.nv;
import com.amap.api.col.p0003nsl.pb;
import com.amap.api.services.core.AMapException;
import com.autonavi.ae.guide.ServerErrorInfo;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class f {
    /* JADX WARN: Removed duplicated region for block: B:26:0x003a A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x003d A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int a(int r1) {
        /*
            r0 = 10029(0x272d, float:1.4054E-41)
            if (r1 == r0) goto L49
            r0 = 10044(0x273c, float:1.4075E-41)
            if (r1 == r0) goto L49
            r0 = 20800(0x5140, float:2.9147E-41)
            if (r1 == r0) goto L46
            r0 = 20803(0x5143, float:2.9151E-41)
            if (r1 == r0) goto L43
            r0 = 40000(0x9c40, float:5.6052E-41)
            if (r1 == r0) goto L49
            r0 = 40002(0x9c42, float:5.6055E-41)
            if (r1 == r0) goto L49
            r0 = 20000(0x4e20, float:2.8026E-41)
            if (r1 == r0) goto L40
            r0 = 20001(0x4e21, float:2.8027E-41)
            if (r1 == r0) goto L40
            switch(r1) {
                case 10001: goto L3d;
                case 10002: goto L3a;
                case 10003: goto L49;
                case 10004: goto L37;
                default: goto L25;
            }
        L25:
            switch(r1) {
                case 10007: goto L34;
                case 10008: goto L34;
                case 10009: goto L31;
                default: goto L28;
            }
        L28:
            switch(r1) {
                case 10012: goto L3a;
                case 10013: goto L3d;
                case 10014: goto L49;
                case 10015: goto L49;
                case 10016: goto L49;
                default: goto L2b;
            }
        L2b:
            switch(r1) {
                case 10019: goto L49;
                case 10020: goto L49;
                case 10021: goto L49;
                case 10022: goto L49;
                case 10023: goto L49;
                default: goto L2e;
            }
        L2e:
            r1 = 19
            goto L4b
        L31:
            r1 = 24
            goto L4b
        L34:
            r1 = 22
            goto L4b
        L37:
            r1 = 23
            goto L4b
        L3a:
            r1 = 16
            goto L4b
        L3d:
            r1 = 13
            goto L4b
        L40:
            r1 = 18
            goto L4b
        L43:
            r1 = 26
            goto L4b
        L46:
            r1 = 25
            goto L4b
        L49:
            r1 = 17
        L4b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.navi.core.network.f.a(int):int");
    }

    public static void a(ServerErrorInfo serverErrorInfo, int i) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6 = "";
        switch (i) {
            case 3:
                str = "5030";
                str2 = "起点错误";
                str3 = str;
                str4 = str2;
                break;
            case 4:
                str = "5031";
                str2 = AMapException.AMAP_SERVICE_ILLEGAL_REQUEST;
                str3 = str;
                str4 = str2;
                break;
            case 5:
                str = "5050";
                str2 = "呼叫中心错误";
                str3 = str;
                str4 = str2;
                break;
            case 6:
                str = "5060";
                str2 = "终点错误";
                str3 = str;
                str4 = str2;
                break;
            case 7:
                str = "5070";
                str2 = "算路服务端编码失败";
                str3 = str;
                str4 = str2;
                break;
            case 8:
                str = "5080";
                str2 = "路径数据缺乏预览数据";
                str3 = str;
                str4 = str2;
                break;
            case 9:
                str = "5090";
                str2 = "Buf数据格式错误";
                str3 = str;
                str4 = str2;
                break;
            case 10:
                str = "5100";
                str2 = "起点找不到道路";
                str3 = str;
                str4 = str2;
                break;
            case 11:
                str = "5110";
                str2 = "终点找不到道路";
                str3 = str;
                str4 = str2;
                break;
            case 12:
                str = "5120";
                str2 = "途经点找不到道路";
                str3 = str;
                str4 = str2;
                break;
            default:
                switch (i) {
                    case 19:
                        str = "5042";
                        str2 = "算路失败未知错误";
                        str3 = str;
                        str4 = str2;
                        break;
                    case 20:
                        str = "5051";
                        str2 = "路径距离太长";
                        str3 = str;
                        str4 = str2;
                        break;
                    case 21:
                        str = "5210";
                        str2 = "途经点错误";
                        str3 = str;
                        str4 = str2;
                        break;
                    default:
                        str4 = "";
                        str3 = str4;
                        break;
                }
        }
        if (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(serverErrorInfo.responseHeader);
            str5 = jSONObject.getString("gsid");
            try {
                str6 = jSONObject.getString("csid");
            } catch (JSONException e) {
                e = e;
                e.printStackTrace();
                nv.a(hx.a(), serverErrorInfo.urlPath, str4, str5, str6, str3);
            }
        } catch (JSONException e2) {
            e = e2;
            str5 = "";
        }
        nv.a(hx.a(), serverErrorInfo.urlPath, str4, str5, str6, str3);
    }

    public static void a(ServerErrorInfo serverErrorInfo) {
        String str;
        String str2 = "";
        try {
            JSONObject jSONObject = new JSONObject(serverErrorInfo.responseHeader);
            str = jSONObject.getString("gsid");
            try {
                str2 = jSONObject.getString("csid");
            } catch (JSONException e) {
                e = e;
                e.printStackTrace();
                nv.a(hx.a(), serverErrorInfo.urlPath, "", str, str2, serverErrorInfo.infoCode);
            }
        } catch (JSONException e2) {
            e = e2;
            str = "";
        }
        nv.a(hx.a(), serverErrorInfo.urlPath, "", str, str2, serverErrorInfo.infoCode);
    }

    public static g a(pb pbVar) {
        JSONObject optJSONObject;
        if (pbVar == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(new String(pbVar.f3083a, "UTF-8"));
            if ((jSONObject.has("errcode") ? jSONObject.getInt("errcode") : 0) == 10000 && (optJSONObject = jSONObject.optJSONObject("data")) != null) {
                String optString = optJSONObject.optString("driving", "");
                if (optString.length() > 0) {
                    g gVar = new g();
                    gVar.a(Base64.decode(optString, 0));
                    return gVar;
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "RestFront", "parserTsV1Error");
        }
        return null;
    }
}
