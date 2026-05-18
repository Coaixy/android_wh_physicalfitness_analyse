package com.huawei.hms.ads;

import com.huawei.openalliance.ad.beans.metadata.Om;
import com.iab.omid.library.huawei.adsession.VerificationScriptResource;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class hq implements hn {
    private static final String Code = "VerficationScriptResourceWrapper";
    private static boolean V = hc.Code(hc.q);
    private List<VerificationScriptResource> I = new ArrayList();

    private URL Code(String str) {
        if (str == null) {
            return null;
        }
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            fh.I(Code, "parseURL: " + com.huawei.openalliance.ad.utils.bl.Code(e.getMessage()));
            return null;
        }
    }

    public List<VerificationScriptResource> V() {
        return this.I;
    }

    public void Code(Om om) {
        if (om == null || !V) {
            fh.V(Code, "om is not avalible");
            return;
        }
        String Code2 = om.Code();
        URL Code3 = Code(om.V());
        String I = om.I();
        if (Code2 == null || Code3 == null || I == null) {
            fh.V(Code, "Parameters is null");
            return;
        }
        VerificationScriptResource createVerificationScriptResourceWithParameters = VerificationScriptResource.createVerificationScriptResourceWithParameters(Code2, Code3, I);
        if (createVerificationScriptResourceWithParameters == null) {
            fh.V(Code, "Create verificationScriptResource failed");
        } else {
            this.I.add(createVerificationScriptResourceWithParameters);
        }
    }

    public static boolean Code() {
        return V;
    }
}
