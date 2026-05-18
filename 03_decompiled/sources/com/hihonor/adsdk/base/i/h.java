package com.hihonor.adsdk.base.i;

import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.hihonor.adsdk.base.i.i.b;
import com.huawei.hms.support.api.entity.common.CommonConstant;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class h extends a {
    private static final String hnadsd = "StartDeeplinkImpl";
    private String hnadsb;
    private String hnadsc;

    public h(d dVar) {
        super(dVar);
    }

    @Override // com.hihonor.adsdk.base.i.a
    @NonNull
    public String hnadsa() {
        return hnadsd;
    }

    @Override // com.hihonor.adsdk.base.i.a
    public com.hihonor.adsdk.base.i.i.b hnadsb() {
        if (!TextUtils.isEmpty(this.hnadsb)) {
            return com.hihonor.adsdk.base.i.i.c.hnadsa(this.hnadsb, this.hnadsc);
        }
        com.hihonor.adsdk.common.b.b.hnadsc(hnadsd, "startActivityForRemote#deeplink is empty.", new Object[0]);
        return new b.a().hnadsb(1001).hnadsa(1006).hnadsc(1).hnadsa("deeplink is null.").hnadsa();
    }

    @Override // com.hihonor.adsdk.base.i.a, com.hihonor.adsdk.base.i.b
    public void hnadsa(c cVar) {
        this.hnadsb = this.hnadsa.hnadsg();
        this.hnadsc = this.hnadsa.hnadsl();
        super.hnadsa(cVar);
    }

    @Override // com.hihonor.adsdk.base.i.a
    public com.hihonor.adsdk.base.i.i.b hnadsa(boolean z) {
        com.hihonor.adsdk.common.b.b.hnadsc(hnadsd, "Start deeplink for Default. isDefault:" + z, new Object[0]);
        if (TextUtils.isEmpty(this.hnadsb)) {
            int i = z ? 1003 : 1004;
            com.hihonor.adsdk.common.b.b.hnadsc(hnadsd, "start activity for default fail,cause by deeplink is null.", new Object[0]);
            return new b.a().hnadsa(i).hnadsa("start activity for default fail,cause by deeplink is null.").hnadsc(0).hnadsa();
        }
        Intent intent = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL, Uri.parse(this.hnadsb));
        if (!TextUtils.isEmpty(this.hnadsc)) {
            intent.setPackage(this.hnadsc);
        }
        intent.addFlags(268435456);
        com.hihonor.adsdk.base.i.i.b hnadsa = hnadsa(intent, z, 1004);
        com.hihonor.adsdk.common.b.b.hnadsa(hnadsd, (Object) ("startDeeplinkDefault:deeplink = " + this.hnadsb + ", pkg=" + this.hnadsc));
        if (hnadsa.hnadsa() == 0) {
            com.hihonor.adsdk.common.b.b.hnadsc(hnadsd, "Start deeplink Success isDefault:" + z, new Object[0]);
        } else {
            com.hihonor.adsdk.common.b.b.hnadsc(hnadsd, "Start deeplink Fail code=" + hnadsa.hnadsa() + ", msg=" + hnadsa.hnadsc() + ", command=" + hnadsa.hnadsb() + " isDefault:" + z, new Object[0]);
        }
        return hnadsa;
    }
}
