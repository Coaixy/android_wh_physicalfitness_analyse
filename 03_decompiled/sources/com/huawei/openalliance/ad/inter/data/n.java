package com.huawei.openalliance.ad.inter.data;

import com.huawei.hms.ads.AdvertiserInfo;
import com.huawei.openalliance.ad.beans.metadata.MediaFile;
import com.huawei.openalliance.ad.beans.metadata.MetaData;
import com.huawei.openalliance.ad.utils.ag;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class n extends c implements h, Comparable {
    private p B;
    private boolean F;
    private boolean S;
    private boolean V;

    public n(AdContentData adContentData) {
        super(adContentData);
        this.V = false;
        this.S = false;
        this.F = false;
    }

    public boolean B() {
        return this.S;
    }

    public int C() {
        AdContentData adContentData = this.I;
        if (adContentData != null) {
            return adContentData.K();
        }
        return 0;
    }

    public String Code() {
        MetaData j_ = j_();
        if (j_ != null) {
            return j_.a();
        }
        return null;
    }

    public List<AdvertiserInfo> D() {
        if (this.I == null || !F()) {
            return null;
        }
        return this.I.aL();
    }

    public boolean F() {
        if (this.I != null) {
            return !ag.Code(r0.aL());
        }
        return false;
    }

    public void I(boolean z) {
        this.F = z;
    }

    public boolean L() {
        return this.F;
    }

    @Override // com.huawei.openalliance.ad.inter.data.h
    public p S() {
        MetaData j_;
        MediaFile h;
        if (this.B == null && (j_ = j_()) != null && (h = j_.h()) != null) {
            this.B = new p(h, j_.k());
        }
        return this.B;
    }

    public boolean V() {
        p pVar = this.B;
        return pVar != null && "video/mp4".equals(pVar.b());
    }

    public boolean Z() {
        return this.V;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        return ((obj instanceof n) && ((n) obj).C() <= C()) ? 1 : -1;
    }

    public void Code(boolean z) {
        this.V = z;
    }

    public boolean I() {
        p pVar = this.B;
        return pVar != null && ("image/jpeg".equals(pVar.b()) || "image/gif".equals(this.B.b()) || "image/jpg".equals(this.B.b()) || "image/png".equals(this.B.b()));
    }
}
