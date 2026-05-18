package com.baidu.oauth.sdkbqt.auth;

import android.app.Activity;
import android.content.Intent;
import com.baidu.oauth.sdkbqt.callback.BdOauthCallback;
import com.baidu.oauth.sdkbqt.dto.BdOauthDTO;
import com.baidu.oauth.sdkbqt.result.BdOauthResult;
import com.baidu.oauth.sdkbqt.result.OauthResult;
import com.baidu.oauth.sdkbqt.view.WebViewActivity;
import com.zjwh.android_wh_physicalfitness.statistics.UMengHelper;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class BdSsoHandler implements com.baidu.oauth.sdkbqt.a.e {
    public static final String EXTRA_DEGRADE_EXEMPT_AUTH_PAGE = "extra_degrade_exempt_auth_page";
    public static final String EXTRA_DEGRADE_H5_AUTH = "extra_degrade_h5_auth";
    public static final String EXTRA_GUID_TYPE = "extra_guid_type";
    public static final String EXTRA_OAUTH_RESULT_JSON = "extra_oauth_result_json";
    public static final String EXTRA_OAUTH_STATE = "extra_oauth_state";
    public static final String EXTRA_QR_CODE_URL = "extra_qr_code_url";
    public static final String EXTRA_REDIRECT_URL = "extra_redirect_url";
    public static final String EXTRA_SCOPE = "extra_scope";
    public static final String EXTRA_USE_SHA1_AUTH = "extra_use_sha1_auth";
    public static final int GUID_TYPE_BAIDUAPP_AND_WEB = 1;
    public static final int GUID_TYPE_ONLY_BAIDUAPP = 0;
    public static final int GUID_TYPE_ONLY_WEB = 2;

    /* renamed from: a, reason: collision with root package name */
    private static final String f3661a = "BdSsoHandler";
    private static final int b = 1001;
    private static final int c = 1002;
    private static final int d = 1003;
    private static final String e = "extra_calling_app_id";
    private static final String f = "extra_oauth_type";
    private static final String g = "extra_oauth_sdk_version";
    private static final String h = "extra_pass_sdk_version";
    private Activity i;
    private BdOauthCallback j;
    private BdOauthDTO k;
    private BdOauthResult l;
    private boolean m;
    private boolean n;

    public BdSsoHandler(Activity activity) {
        com.baidu.oauth.sdkbqt.a.h.a((Object) activity, "activity is null");
        this.i = activity;
    }

    private HashMap<String, String> a(List<String> list) {
        if (list == null || list.isEmpty()) {
            return com.baidu.oauth.sdkbqt.a.b.d;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(com.baidu.oauth.sdkbqt.a.b.d.size());
        Object[] array = com.baidu.oauth.sdkbqt.a.b.d.keySet().toArray();
        if (!"0".equals(com.baidu.oauth.sdkbqt.a.h.b(list.get(0)))) {
            linkedHashMap.put(array[0].toString(), com.baidu.oauth.sdkbqt.a.b.d.get(array[0]));
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            String b2 = com.baidu.oauth.sdkbqt.a.h.b(it.next());
            Iterator<String> it2 = com.baidu.oauth.sdkbqt.a.b.d.keySet().iterator();
            while (true) {
                if (it2.hasNext()) {
                    String next = it2.next();
                    if (next.equals(b2)) {
                        linkedHashMap.put(next, com.baidu.oauth.sdkbqt.a.b.d.get(next));
                        break;
                    }
                }
            }
        }
        return linkedHashMap;
    }

    public void authorize(BdOauthDTO bdOauthDTO, BdOauthCallback bdOauthCallback) {
        com.baidu.oauth.sdkbqt.a.h.a(bdOauthDTO, "please set auth dto params");
        if (a(bdOauthCallback)) {
            this.k = bdOauthDTO;
            HashMap<String, String> a2 = a(bdOauthDTO.authorizedPkgs);
            String str = f3661a;
            com.baidu.oauth.sdkbqt.a.d.a(str, "authorize isSlient:" + bdOauthDTO.isSilent);
            if (a2.size() > 0) {
                Object[] array = a2.keySet().toArray();
                StringBuilder sb = new StringBuilder();
                sb.append("authorize first package=");
                sb.append(array.length > 0 ? array[0] : com.igexin.push.core.b.m);
                sb.append(", dto.authorizedPkgs.size=");
                List<String> list = bdOauthDTO.authorizedPkgs;
                sb.append(list == null ? 0 : list.size());
                sb.append(", final authorizedPkgs.size=");
                sb.append(a2.size());
                com.baidu.oauth.sdkbqt.a.d.a(str, sb.toString());
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("authorize  to.authorizedPkgs.size=");
                List<String> list2 = bdOauthDTO.authorizedPkgs;
                sb2.append(list2 == null ? 0 : list2.size());
                sb2.append(", final authorizedPkgs.size=");
                sb2.append(a2.size());
                com.baidu.oauth.sdkbqt.a.d.a(str, sb2.toString());
            }
            Intent a3 = new h().a(this.i, a2, bdOauthDTO.isSilent);
            if (a3 != null) {
                this.n = true;
            }
            char c2 = bdOauthDTO.oauthType;
            if (c2 != 0) {
                if (c2 == 1) {
                    if (a3 != null) {
                        com.baidu.oauth.sdkbqt.a.d.a(str, "authorize oauthType=OAUTH_TYPE_SSO, intent not null");
                        a(a3, bdOauthDTO.state);
                        return;
                    } else {
                        com.baidu.oauth.sdkbqt.a.d.a(str, "authorize oauthType=OAUTH_TYPE_SSO, ERROR_CODE_NOT_INSTALL_BAIDU_APP");
                        BdOauthResult bdOauthResult = new BdOauthResult();
                        bdOauthResult.setResultCode(OauthResult.ERROR_CODE_NOT_INSTALL_BAIDU_APP);
                        bdOauthCallback.onFailure(bdOauthResult);
                        return;
                    }
                }
                if (c2 == 2) {
                    com.baidu.oauth.sdkbqt.a.d.a(str, "authorize oauthType=OAUTH_TYPE_WEB");
                    a(bdOauthDTO.state);
                    return;
                } else if (c2 != 3) {
                    return;
                }
            }
            String str2 = c2 == 3 ? "OAUTH_TYPE_BOTH_V2" : "OAUTH_TYPE_BOTH";
            if (a3 != null) {
                com.baidu.oauth.sdkbqt.a.d.a(str, "authorize oauthType=" + str2 + ", intent not null");
                a(a3, bdOauthDTO.state);
                return;
            }
            Intent a4 = new h().a(this.i, a2, false);
            if (a4 != null) {
                com.baidu.oauth.sdkbqt.a.d.a(str, "authorize oauthType=" + str2 + ", intent is null, but intent2 not null");
                this.n = true;
                a(a4, bdOauthDTO.state);
                return;
            }
            com.baidu.oauth.sdkbqt.a.d.a(str, "authorize oauthType=" + str2 + ", intent is null, then OAUTH_TYPE_WEB");
            if (bdOauthDTO.isSilent) {
                a(bdOauthDTO.state, true, true);
            } else {
                a(bdOauthDTO.state);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x01e2 A[Catch: Exception -> 0x01ef, TryCatch #1 {Exception -> 0x01ef, blocks: (B:52:0x01c1, B:54:0x01e2, B:55:0x01f1, B:58:0x01ff), top: B:51:0x01c1 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void authorizeCallBack(int r24, int r25, android.content.Intent r26) {
        /*
            Method dump skipped, instructions count: 1029
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.oauth.sdkbqt.auth.BdSsoHandler.authorizeCallBack(int, int, android.content.Intent):void");
    }

    private boolean a(BdOauthCallback bdOauthCallback) {
        com.baidu.oauth.sdkbqt.a.h.a(bdOauthCallback, "please set auth listener");
        this.j = bdOauthCallback;
        if (com.baidu.oauth.sdkbqt.a.h.a(com.kuaishou.weapon.p0.g.f6411a, this.i)) {
            if (BdOauthSdk.getAuthInfo() != null) {
                return true;
            }
            BdOauthResult bdOauthResult = new BdOauthResult();
            bdOauthResult.setResultCode(OauthResult.ERROR_CODE_SDK_NOT_INIT);
            bdOauthCallback.onFailure(bdOauthResult);
            return false;
        }
        throw new IllegalArgumentException("Application requires permission to access the Internet");
    }

    private void a(Intent intent, String str) {
        AuthInfo authInfo = BdOauthSdk.getAuthInfo();
        intent.putExtra(e, authInfo.getAppKey());
        intent.putExtra(EXTRA_REDIRECT_URL, authInfo.getRedirectUrl());
        intent.putExtra(EXTRA_SCOPE, authInfo.getScope());
        intent.putExtra(EXTRA_OAUTH_STATE, str);
        intent.putExtra(g, "2.0.6.10");
        intent.putExtra(EXTRA_USE_SHA1_AUTH, authInfo.isUseSha1());
        intent.putExtra(h, "8.8.8");
        this.i.startActivityForResult(intent, 1001);
        HashMap hashMap = new HashMap();
        hashMap.put("oauth_type", "sso");
        com.baidu.oauth.sdkbqt.a.f.a(com.baidu.oauth.sdkbqt.a.f.b, hashMap);
    }

    private void a(String str) {
        a(str, false);
    }

    private void a(String str, boolean z) {
        a(str, z, false);
    }

    private void a(String str, boolean z, boolean z2) {
        new a().a(this.i, BdOauthSdk.getAuthInfo().getDeviceId());
        Intent intent = new Intent(this.i, (Class<?>) WebViewActivity.class);
        intent.putExtra(EXTRA_OAUTH_STATE, str);
        intent.putExtra(EXTRA_DEGRADE_H5_AUTH, z);
        intent.putExtra(EXTRA_DEGRADE_EXEMPT_AUTH_PAGE, z2);
        this.i.startActivityForResult(intent, 1002);
        HashMap hashMap = new HashMap();
        hashMap.put("oauth_type", com.huawei.openalliance.ad.constant.v.B);
        hashMap.put("isDegrade", z ? "1" : "0");
        com.baidu.oauth.sdkbqt.a.f.a(com.baidu.oauth.sdkbqt.a.f.b, hashMap);
    }

    public void authorize(BdOauthCallback bdOauthCallback) {
        authorize(new BdOauthDTO(), bdOauthCallback);
    }

    public void authorize(String str, BdOauthCallback bdOauthCallback) {
        authorize(str, bdOauthCallback, 0);
    }

    public void authorize(String str, BdOauthCallback bdOauthCallback, int i) {
        if (a(bdOauthCallback)) {
            BdOauthResult bdOauthResult = new BdOauthResult();
            HashMap hashMap = new HashMap();
            hashMap.put("oauth_type", UMengHelper.UMengKey.QR_CODE);
            com.baidu.oauth.sdkbqt.a.f.a(com.baidu.oauth.sdkbqt.a.f.b, hashMap);
            AuthInfo authInfo = BdOauthSdk.getAuthInfo();
            if (i == 2) {
                a(authInfo.getRedirectUrl(), str);
                HashMap hashMap2 = new HashMap();
                hashMap2.put("oauth_type", "qr_web");
                com.baidu.oauth.sdkbqt.a.f.a(com.baidu.oauth.sdkbqt.a.f.b, hashMap2);
                return;
            }
            Intent a2 = new h().a(this.i, com.baidu.oauth.sdkbqt.a.b.e, false);
            if (a2 != null) {
                a2.putExtra(e, authInfo.getAppKey());
                a2.putExtra(EXTRA_REDIRECT_URL, authInfo.getRedirectUrl());
                a2.putExtra(EXTRA_SCOPE, authInfo.getScope());
                a2.putExtra(EXTRA_QR_CODE_URL, str);
                a2.putExtra(f, 1);
                a2.putExtra(g, "2.0.6.10");
                a2.putExtra(h, "8.8.8");
                this.i.startActivityForResult(a2, 1003);
                return;
            }
            if (i == 1) {
                a(authInfo.getRedirectUrl(), str);
                HashMap hashMap3 = new HashMap();
                hashMap3.put("oauth_type", "qr_web");
                com.baidu.oauth.sdkbqt.a.f.a(com.baidu.oauth.sdkbqt.a.f.b, hashMap3);
                return;
            }
            bdOauthResult.setResultCode(OauthResult.ERROR_CODE_NOT_INSTALL_BAIDU_APP);
            bdOauthCallback.onFailure(bdOauthResult);
            HashMap hashMap4 = new HashMap();
            hashMap4.put("oauth_type", UMengHelper.UMengKey.QR_CODE);
            hashMap.put("code", bdOauthResult.getResultCode() + "");
            hashMap.put("msg", bdOauthResult.getResultMsg());
            hashMap.put(EXTRA_SCOPE, authInfo.getScope());
            com.baidu.oauth.sdkbqt.a.f.a(com.baidu.oauth.sdkbqt.a.f.d, hashMap4);
        }
    }

    private void a(String str, String str2) {
        new a().a(this.i, BdOauthSdk.getAuthInfo().getDeviceId());
        Intent intent = new Intent(this.i, (Class<?>) WebViewActivity.class);
        intent.putExtra(EXTRA_GUID_TYPE, 1);
        intent.putExtra(EXTRA_REDIRECT_URL, str);
        intent.putExtra(EXTRA_QR_CODE_URL, str2);
        this.i.startActivityForResult(intent, 1002);
    }
}
