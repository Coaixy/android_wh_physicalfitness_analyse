package com.kwad.components.core.webview.tachikoma.c;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.huawei.openalliance.ad.constant.ba;
import com.ksad.json.annotation.KsJson;

@KsJson
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class y extends com.kwad.sdk.core.response.a.a {
    public String atV;
    public int errorCode;
    public String errorReason;
    public int qT;

    public final boolean isFailed() {
        return TextUtils.equals(com.alipay.sdk.util.e.f2397a, this.atV);
    }

    public final boolean zq() {
        return TextUtils.equals("start", this.atV);
    }

    public final boolean zr() {
        return TextUtils.equals(TtmlNode.END, this.atV);
    }

    public final boolean zs() {
        return TextUtils.equals(NotificationCompat.CATEGORY_PROGRESS, this.atV);
    }

    public final boolean zt() {
        return TextUtils.equals("pause", this.atV);
    }

    public final boolean zu() {
        return TextUtils.equals(ba.ag, this.atV);
    }

    public final int zv() {
        try {
            return (int) Long.parseLong(this.errorReason);
        } catch (NumberFormatException e) {
            com.kwad.sdk.core.d.c.printStackTrace(e);
            return 0;
        }
    }
}
