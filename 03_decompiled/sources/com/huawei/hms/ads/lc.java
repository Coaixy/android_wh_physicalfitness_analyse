package com.huawei.hms.ads;

import android.app.Activity;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.tencent.tauth.DefaultUiListener;
import com.tencent.tauth.Tencent;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class lc implements la {
    private static final int B = 600;
    private static final String C = "com.tencent.tauth.Tencent";
    private static final String Code = "QQSharer";
    private static final int I = 40;
    private static final int V = 30;
    private static final int Z = 200;

    @NonNull
    private static Bundle Code(le leVar, lg lgVar) {
        Bundle bundle = new Bundle();
        if (leVar != null && lgVar != null) {
            boolean booleanValue = lgVar.V().booleanValue();
            bundle.putString("title", lh.Code(leVar.V(), booleanValue ? 30 : 40));
            bundle.putString("summary", lh.Code(leVar.I(), lgVar.V().booleanValue() ? 200 : 600));
            bundle.putString("targetUrl", leVar.Z());
            String Code2 = leVar.Code();
            bundle.putString(Code2.startsWith("http") ? "imageUrl" : "imageLocalUrl", Code2);
            bundle.putInt("req_type", 1);
            bundle.putInt("cflag", booleanValue ? 2 : 1);
        }
        return bundle;
    }

    @Override // com.huawei.hms.ads.la
    public void Code(Activity activity, le leVar, lg lgVar) {
        fh.V(Code, "start QQ share");
        Tencent.createInstance(lgVar.Code(), activity).shareToQQ(activity, Code(leVar, lgVar), new DefaultUiListener());
    }

    @Override // com.huawei.hms.ads.la
    public boolean Code() {
        return lh.Code(C);
    }
}
