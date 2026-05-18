package com.opos.mobad.video.player.d;

import android.app.Activity;
import android.os.Bundle;
import com.opos.mobad.model.data.AdItemData;
import com.opos.mobad.model.data.MaterialData;
import com.opos.mobad.template.a;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a {
    public static com.opos.mobad.template.a a(Activity activity, AdItemData adItemData, MaterialData materialData, Bundle bundle, a.InterfaceC0977a interfaceC0977a) {
        com.opos.mobad.template.a a2 = com.opos.mobad.ui.c.b.a().a(activity, adItemData, materialData, bundle, interfaceC0977a);
        if (a2 != null) {
            return a2 instanceof com.opos.mobad.ui.c.a ? a2 : new b(activity, adItemData, a2);
        }
        return null;
    }
}
