package com.kwad.sdk.h.a;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.huawei.hms.framework.common.BundleUtil;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.utils.br;

@KsJson
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b extends com.kwad.sdk.core.response.a.a {
    public String aEs;
    public String bfI;
    public String bfJ;
    public String bfK;
    public long bfL;
    public boolean bfM;
    public int loadType;
    public int packageType;
    public String packageUrl;
    public String version;

    public final long QU() {
        return this.bfL;
    }

    public final void aS(long j) {
        this.bfL = j;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            b bVar = (b) obj;
            if (br.isEquals(this.bfI, bVar.bfI) && br.isEquals(this.aEs, bVar.aEs) && br.isEquals(this.version, bVar.version)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.bfI);
        sb.append(BundleUtil.UNDERLINE_TAG);
        sb.append(this.aEs);
        sb.append(BundleUtil.UNDERLINE_TAG);
        sb.append(this.version);
        return TextUtils.isEmpty(sb.toString()) ? super.hashCode() : sb.toString().hashCode();
    }

    public final boolean isValid() {
        return (TextUtils.isEmpty(this.bfI) || TextUtils.isEmpty(this.packageUrl) || TextUtils.isEmpty(this.version) || TextUtils.isEmpty(this.bfJ)) ? false : true;
    }

    @Override // com.kwad.sdk.core.response.a.a
    @NonNull
    public String toString() {
        return "PackageInfoBean{packageId='" + this.bfI + "', zipFileName='" + this.bfJ + "', zipPath='" + this.bfK + "', startDownloadTime=" + this.bfL + ", packageUrl='" + this.packageUrl + "', version='" + this.version + "', checksum='" + this.aEs + "', loadType=" + this.loadType + ", packageType=" + this.packageType + ", isPublic=" + this.bfM + '}';
    }
}
