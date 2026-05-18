package com.byazt.yrd;

import android.app.Activity;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.byazt.cvx.l;
import com.byazt.cvx.t;
import com.byazt.hd.ax;
import com.byazt.qjk.DownloadModel;
import com.byazt.suh.q;
import com.byazt.yyx.sl;
import com.qq.e.ads.nativ.NativeUnifiedADAppInfoImpl;
import com.ss.android.downloadlib.activity.TTDelegateActivity;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 156, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public SoftReference<Activity> st;

    @com.byazt.od.st(st = {0, 1, 156, 29})
    public static class st {
        public static ix st = new ix();
    }

    public void ix(long j) {
        com.byazt.yyx.eb st2 = com.byazt.mk.dm.st().st(com.byazt.bgu.re.st().eb(j).ix.getDownloadUrl());
        if (st2 != null) {
            st2.st(true, true);
        } else {
            mi.st(11, j);
            com.byazt.uzz.l.st().ix("startDownload handler null");
        }
    }

    private ix() {
    }

    public static ix st() {
        return st.st;
    }

    public void st(long j) {
        TTDelegateActivity.st(j);
    }

    public boolean st(DownloadModel downloadModel) {
        if (!downloadModel.isAd() || sl.lg().optInt("ad_lp_show_app_dialog") == 0) {
            return false;
        }
        String webUrl = downloadModel.getDeepLink() == null ? null : downloadModel.getDeepLink().getWebUrl();
        return (TextUtils.isEmpty(webUrl) || Pattern.compile(sl.lg().optString("ad_allow_web_url_regex", ".+(www.chengzijianzhan.com|www.toutiaopage.com/tetris/page|ad.toutiao.com/tetris/page).+")).matcher(webUrl).matches()) ? false : true;
    }

    public Activity ix() {
        Activity activity = this.st.get();
        this.st = null;
        return activity;
    }

    public boolean st(@NonNull com.byazt.bgu.eb ebVar) {
        long j;
        long j2;
        if (!TextUtils.isEmpty(ebVar.ix.getLogExtra())) {
            try {
                j = t.st(new JSONObject(ebVar.ix.getLogExtra()), "convert_id");
            } catch (Exception e) {
                ax.st(e);
                j = 0;
            }
            if (j <= 0) {
                mi.st(3, ebVar);
            }
            j2 = j;
        } else {
            mi.st(9, ebVar);
            com.byazt.uzz.l.st().st("requestAppInfo getLogExtra null");
            j2 = 0;
        }
        final long j3 = ebVar.st;
        com.byazt.bgu.ix st2 = l.st().st(j2, j3);
        if (st2 != null) {
            k.st().st(st2.st(), j3, st2.k);
            st(st2.st());
            mi.st("lp_app_dialog_try_show", ebVar);
            return true;
        }
        StringBuilder sb = new StringBuilder();
        if (j2 > 0) {
            sb.append("convert_id=");
            sb.append(j2);
        }
        if (!TextUtils.isEmpty(ebVar.ix.getPackageName())) {
            if (sb.length() > 0) {
                sb.append("&");
            }
            sb.append("package_name=");
            sb.append(ebVar.ix.getPackageName());
        }
        if (sb.length() <= 0) {
            mi.st(6, ebVar);
            return false;
        }
        final long j4 = j2;
        com.byazt.cvx.l.st((l.st<String, R>) new l.st<String, Boolean>() { // from class: com.byazt.yrd.ix.2
            @Override // com.byazt.cvx.l.st
            public Boolean st(String str) {
                final boolean[] zArr = {false};
                sl.k().st("GET", str, new HashMap(), new q() { // from class: com.byazt.yrd.ix.2.1
                    @Override // com.byazt.suh.q
                    public void st(String str2) {
                        boolean[] zArr2 = zArr;
                        AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                        zArr2[0] = ix.this.st(j4, j3, str2);
                    }

                    @Override // com.byazt.suh.q
                    public void st(Throwable th) {
                        mi.st(2, j3);
                        zArr[0] = false;
                    }
                });
                return Boolean.valueOf(zArr[0]);
            }
        }, "https://apps.oceanengine.com/customer/api/app/pkg_info?" + sb.toString()).st(new l.st<Boolean, Object>() { // from class: com.byazt.yrd.ix.1
            @Override // com.byazt.cvx.l.st
            public Object st(Boolean bool) {
                if (!bool.booleanValue()) {
                    ix.this.ix(j3);
                    return null;
                }
                ix.this.st(com.byazt.bgu.ix.st(j4, j3));
                mi.ix("lp_app_dialog_try_show", j3);
                return null;
            }
        }).st();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean st(long j, long j2, String str) {
        try {
            JSONObject optJSONObject = new JSONObject(str).optJSONObject("package");
            if (optJSONObject != null && optJSONObject.length() != 0) {
                com.byazt.bgu.ix ixVar = new com.byazt.bgu.ix();
                ixVar.st = j;
                ixVar.ix = j2;
                ixVar.k = optJSONObject.optString("icon_url");
                ixVar.eb = optJSONObject.optString("app_name");
                ixVar.l = optJSONObject.optString("package_name");
                ixVar.re = optJSONObject.optString(NativeUnifiedADAppInfoImpl.Keys.VERSION_NAME);
                ixVar.mi = optJSONObject.optString("developer_name");
                ixVar.lg = optJSONObject.optString("policy_url");
                JSONArray optJSONArray = optJSONObject.optJSONArray("permissions");
                if (optJSONArray != null) {
                    for (int i = 0; i < optJSONArray.length(); i++) {
                        JSONObject jSONObject = (JSONObject) optJSONArray.get(i);
                        ixVar.dm.add(new Pair<>(jSONObject.optString("permission_name"), jSONObject.optString("permission_desc")));
                    }
                }
                l.st().st(ixVar);
                k.st().st(ixVar.st(), j2, ixVar.k);
                return true;
            }
            mi.st(7, j2);
            return false;
        } catch (Exception e) {
            com.byazt.uzz.l.st().st(e, "AdLpComplianceManager parseResponse");
            mi.st(7, j2);
            return false;
        }
    }

    public void st(Activity activity) {
        this.st = new SoftReference<>(activity);
    }
}
