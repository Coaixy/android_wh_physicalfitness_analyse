package defpackage;

import com.zjwh.android_wh_physicalfitness.application.MyApplication;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* synthetic */ class ld0 implements HostnameVerifier {
    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String str, SSLSession sSLSession) {
        boolean initPublicApplication$lambda$0;
        initPublicApplication$lambda$0 = MyApplication.initPublicApplication$lambda$0(str, sSLSession);
        return initPublicApplication$lambda$0;
    }
}
