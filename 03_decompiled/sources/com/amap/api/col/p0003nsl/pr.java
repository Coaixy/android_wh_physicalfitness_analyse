package com.amap.api.col.p0003nsl;

import com.huawei.openalliance.ad.views.PPSLabelView;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class pr extends ps {
    public pr() {
    }

    @Override // com.amap.api.col.p0003nsl.ps
    public final byte[] a(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(new SimpleDateFormat("yyyyMMdd HHmmss").format(new Date()));
        stringBuffer.append(PPSLabelView.Code);
        stringBuffer.append(UUID.randomUUID().toString());
        stringBuffer.append(PPSLabelView.Code);
        if (stringBuffer.length() != 53) {
            return new byte[0];
        }
        byte[] a2 = ms.a(stringBuffer.toString());
        byte[] bArr2 = new byte[a2.length + bArr.length];
        System.arraycopy(a2, 0, bArr2, 0, a2.length);
        System.arraycopy(bArr, 0, bArr2, a2.length, bArr.length);
        return bArr2;
    }

    public pr(ps psVar) {
        super(psVar);
    }
}
