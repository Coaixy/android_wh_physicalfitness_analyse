package com.xiaomi.onetrack.api;

import android.text.TextUtils;
import com.google.common.base.Ascii;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.xiaomi.onetrack.Configuration;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class w implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Map f11913a;
    public final /* synthetic */ m b;

    public w(m mVar, Map map) {
        this.b = mVar;
        this.f11913a = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        Configuration configuration;
        Configuration configuration2;
        try {
            JSONObject a2 = com.xiaomi.onetrack.util.r.a((Map<String, Object>) this.f11913a, true);
            configuration = this.b.f;
            String a3 = com.xiaomi.onetrack.util.k.a(com.xiaomi.onetrack.util.r.a(configuration));
            JSONObject a4 = com.xiaomi.onetrack.util.r.a(a2, !TextUtils.isEmpty(a3) ? new JSONObject(a3) : null);
            configuration2 = this.b.f;
            com.xiaomi.onetrack.util.k.a(com.xiaomi.onetrack.util.r.a(configuration2), a4.toString());
        } catch (Exception e) {
            com.xiaomi.onetrack.util.p.b(ijiami_1011.s.s.s.d(new byte[]{46, 88, 6, 54, Ascii.SYN, 5, 2, 14, 123, 93, 71}, "a6cbdd"), PPSLabelView.Code + e.toString());
        }
    }
}
