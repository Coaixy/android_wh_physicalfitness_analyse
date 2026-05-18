package com.kwad.components.core.innerEc.local;

import com.kwad.sdk.core.d.c;
import com.kwad.sdk.core.response.b.b;
import com.kwad.sdk.core.response.model.AdTemplate;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {
    private static final CancelInfo aaf = new CancelInfo();

    private static void aK(AdTemplate adTemplate) {
        AdTemplate.isInnerEcCancelDowngrade = !be(b.ev(adTemplate));
    }

    public static void aO(String str) {
        c.d("LoginLocalCounter", "onAuthSuccess: " + str);
        aaf.reset();
    }

    public static boolean be(int i) {
        c.d("LoginLocalCounter", "checkEnableInnerEc maxCount: " + i);
        return i <= 0 || aaf.getCancelCount() < i;
    }

    public static void f(AdTemplate adTemplate, String str) {
        c.d("LoginLocalCounter", "onAuthFail: " + str);
        aaf.checkAndAdd();
        aK(adTemplate);
    }

    public static void g(AdTemplate adTemplate, String str) {
        c.d("LoginLocalCounter", "onAuthCancel: " + str);
        aaf.checkAndAdd();
        aK(adTemplate);
    }

    public static int getCancelCount() {
        return aaf.getCancelCount();
    }
}
