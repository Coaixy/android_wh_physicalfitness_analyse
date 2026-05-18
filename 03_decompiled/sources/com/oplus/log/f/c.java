package com.oplus.log.f;

import android.text.TextUtils;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c implements d {

    /* renamed from: a, reason: collision with root package name */
    private final com.oplus.log.a.a f7159a;

    public c(com.oplus.log.a.a aVar) {
        this.f7159a = aVar;
    }

    private static String c(com.oplus.log.b.b bVar) {
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(bVar.c)) {
            sb.append(bVar.c);
            sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        }
        sb.append(d(bVar));
        sb.append(bVar.b);
        return sb.toString();
    }

    private static String d(com.oplus.log.b.b bVar) {
        String str;
        StringBuilder sb = new StringBuilder();
        HashMap<String, String> hashMap = bVar.f;
        if (hashMap != null) {
            Iterator<Map.Entry<String, String>> it = hashMap.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<String, String> next = it.next();
                String str2 = null;
                try {
                    str = next.getKey();
                    try {
                        str2 = next.getValue();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    str = null;
                }
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                    if ("RAMSize".equals(str)) {
                        str2 = a(str2) + "GB";
                    }
                    if ("InternalFreeSpace".equals(str)) {
                        str2 = a(str2) + "GB";
                    }
                    sb.append(str);
                    sb.append(":");
                    sb.append(str2);
                    if (it.hasNext()) {
                        sb.append(", ");
                    }
                }
            }
            sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        }
        return sb.toString();
    }

    public final int a() {
        return 104;
    }

    @Override // com.oplus.log.f.d
    public final void b(com.oplus.log.b.b bVar) {
        com.oplus.log.a.a aVar = this.f7159a;
        if (aVar == null || !(bVar.b instanceof String)) {
            return;
        }
        aVar.a(bVar.e, c(bVar), bVar.d, a());
    }

    private static String a(String str) {
        long j;
        try {
            j = Long.parseLong(str);
        } catch (Throwable unused) {
            j = 0;
        }
        return new DecimalFormat("##.##").format(j / 1048576.0f);
    }

    @Override // com.oplus.log.f.d
    public final void a(com.oplus.log.b.b bVar) {
        com.oplus.log.a.a aVar = this.f7159a;
        if (aVar == null || !(bVar.b instanceof String)) {
            return;
        }
        aVar.a(bVar.e, c(bVar), bVar.d, a());
    }
}
