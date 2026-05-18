package com.cdo.oaps.ad;

import android.content.Context;
import com.cdo.oaps.ad.Launcher;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class n implements l {
    @Override // com.cdo.oaps.ad.l
    public boolean a(Context context, Map<String, Object> map) {
        return (!Launcher.Host.MK.equals(OapsWrapper.wrapper(map).getHost()) || p.b(context) >= 5100) ? new j().a(context, map) : ad.a(context, map);
    }

    @Override // com.cdo.oaps.ad.l
    public boolean b(Context context, Map<String, Object> map) {
        return (!Launcher.Host.MK.equals(OapsWrapper.wrapper(map).getHost()) || p.b(context) >= 5100) ? new j().b(context, map) : ad.b(context, map);
    }
}
