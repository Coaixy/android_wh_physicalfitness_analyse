package com.mob.tools.network;

import com.mob.tools.utils.Data;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class ByteArrayPart extends HTTPPart {

    /* renamed from: a, reason: collision with root package name */
    private ByteArrayOutputStream f7047a;

    public ByteArrayPart append(byte[] bArr) throws Throwable {
        if (this.f7047a == null) {
            this.f7047a = new ByteArrayOutputStream(bArr.length);
        }
        this.f7047a.write(bArr);
        this.f7047a.flush();
        return this;
    }

    @Override // com.mob.tools.network.HTTPPart
    public InputStream getInputStream() throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream = this.f7047a;
        if (byteArrayOutputStream == null) {
            return new ByteArrayInputStream(new byte[0]);
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        return (byteArray == null || this.f7047a.size() <= 0) ? new ByteArrayInputStream(new byte[0]) : new ByteArrayInputStream(byteArray, 0, this.f7047a.size());
    }

    @Override // com.mob.tools.network.HTTPPart
    public long length() throws Throwable {
        if (this.f7047a == null) {
            return 0L;
        }
        return r0.size();
    }

    public String toString() {
        byte[] byteArray;
        ByteArrayOutputStream byteArrayOutputStream = this.f7047a;
        if (byteArrayOutputStream == null || (byteArray = byteArrayOutputStream.toByteArray()) == null) {
            return null;
        }
        return Data.byteToHex(byteArray, 0, this.f7047a.size());
    }
}
