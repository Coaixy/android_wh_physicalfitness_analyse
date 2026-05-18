package com.volcengine.mobsecBiz.metasec.ml;

import java.util.Map;
import ms.bz.bd.c.Pgl.p0;
import ms.bz.bd.c.Pgl.q0;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class PglMSManager implements q0.pgla {

    /* renamed from: a, reason: collision with root package name */
    private final q0.pgla f11735a;

    public PglMSManager(p0 p0Var) {
        this.f11735a = p0Var;
    }

    @Override // ms.bz.bd.c.Pgl.q0.pgla
    public Map<String, String> getFeatureHash(String str, byte[] bArr) {
        return this.f11735a.getFeatureHash(str, bArr);
    }

    @Override // ms.bz.bd.c.Pgl.q0.pgla
    public String getToken() {
        return this.f11735a.getToken();
    }

    @Override // ms.bz.bd.c.Pgl.q0.pgla
    public void report(String str) {
        this.f11735a.report(str);
    }

    @Override // ms.bz.bd.c.Pgl.q0.pgla
    public void setBDDeviceID(String str) {
        this.f11735a.setBDDeviceID(str);
    }

    @Override // ms.bz.bd.c.Pgl.q0.pgla
    public void setCollectMode(int i) {
        this.f11735a.setCollectMode(i);
    }

    @Override // ms.bz.bd.c.Pgl.q0.pgla
    public void setDeviceID(String str) {
        this.f11735a.setDeviceID(str);
    }

    @Override // ms.bz.bd.c.Pgl.q0.pgla
    public void setInstallID(String str) {
        this.f11735a.setInstallID(str);
    }
}
