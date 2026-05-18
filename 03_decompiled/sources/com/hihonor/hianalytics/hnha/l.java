package com.hihonor.hianalytics.hnha;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.hihonor.hianalytics.util.SystemUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class l {
    @NonNull
    public n a(@NonNull m mVar) {
        long a2 = com.hihonor.hianalytics.util.r.a();
        try {
            String[] q = g.q();
            return (mVar.c != 2 || q == null || q.length <= 0) ? TextUtils.isEmpty(mVar.f5100a) ? new n(-100, com.hihonor.hianalytics.util.r.a() - a2) : new n(l3.a(mVar.f5100a, mVar.d, mVar.b), com.hihonor.hianalytics.util.r.a() - a2) : new n(o3.a().a(mVar.d, mVar.b, "preload_url_tag"), com.hihonor.hianalytics.util.r.a() - a2);
        } catch (Throwable th) {
            j2.g("NetManager", "postData failE=" + SystemUtils.getDesensitizedException(th));
            return new n(th, com.hihonor.hianalytics.util.r.a() - a2);
        }
    }
}
