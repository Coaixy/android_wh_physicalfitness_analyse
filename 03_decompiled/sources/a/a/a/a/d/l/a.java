package a.a.a.a.d.l;

import a.a.a.a.b.d;
import a.a.a.a.e.c;
import android.app.Activity;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import com.alipay.sdk.packet.e;
import com.huawei.hms.push.AttributionReporter;
import com.tencent.connect.common.Constants;
import com.zjwh.android_wh_physicalfitness.utils.CacheDataUtils;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class a implements Interceptor {
    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) {
        Request.Builder addHeader = chain.request().newBuilder().addHeader("X-NEW-CHANNEL", "MAIN_LUFUNDS").addHeader("X-NEW-SOURCE", "ANDROID");
        String string = d.c.getString("GeneralUserAgent", "");
        if (TextUtils.isEmpty(string)) {
            Activity activity = a.a.a.a.b.a.f1088a;
            String a2 = activity != null ? c.a(activity) : "";
            String str = Build.MODEL;
            if (str == null) {
                str = "";
            }
            string = String.format("%s/%s(Android;Android %s)", str, a2, Build.VERSION.SDK);
            SharedPreferences.Editor edit = d.c.edit();
            edit.putString("GeneralUserAgent", string);
            edit.apply();
        }
        Request.Builder addHeader2 = addHeader.addHeader("User-Agent", d.a(string)).addHeader("appId", "");
        Activity activity2 = a.a.a.a.b.a.f1088a;
        b a3 = new b().a(AttributionReporter.APP_VERSION, activity2 != null ? c.a(activity2) : "").a(Constants.PARAM_PLATFORM, "android").a(CacheDataUtils.DEVICE_KEY_OS_VERSION, String.valueOf(Build.VERSION.SDK_INT));
        String a4 = d.a(Build.MODEL);
        if (a4 != null && a4.contains(",")) {
            a4 = a4.replace(",", "-");
        }
        return chain.proceed(addHeader2.addHeader("mobile_agent", a3.a(e.n, a4).a("brand", d.a(Build.BRAND)).f1106a.toString()).build());
    }
}
