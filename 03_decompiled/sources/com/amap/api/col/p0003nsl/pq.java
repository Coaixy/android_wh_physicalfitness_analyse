package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.os.Build;
import com.alibaba.idst.nui.FileUtil;
import com.umeng.socialize.net.dplus.CommonNetImpl;
import java.io.ByteArrayOutputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class pq extends ps {

    /* renamed from: a, reason: collision with root package name */
    public static int f3099a = 13;
    public static int b = 6;
    private Context e;

    public pq(Context context, ps psVar) {
        super(psVar);
        this.e = context;
    }

    @Override // com.amap.api.col.p0003nsl.ps
    public final byte[] a(byte[] bArr) {
        byte[] a2 = a(this.e);
        byte[] bArr2 = new byte[a2.length + bArr.length];
        System.arraycopy(a2, 0, bArr2, 0, a2.length);
        System.arraycopy(bArr, 0, bArr2, a2.length, bArr.length);
        return bArr2;
    }

    private static byte[] a(Context context) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[0];
        try {
            try {
                ms.a(byteArrayOutputStream, "1.2." + f3099a + FileUtil.FILE_EXTENSION_SEPARATOR + b);
                ms.a(byteArrayOutputStream, "Android");
                ms.a(byteArrayOutputStream, mj.k());
                ms.a(byteArrayOutputStream, mj.h());
                ms.a(byteArrayOutputStream, mj.f(context));
                ms.a(byteArrayOutputStream, Build.MANUFACTURER);
                ms.a(byteArrayOutputStream, Build.MODEL);
                ms.a(byteArrayOutputStream, Build.DEVICE);
                ms.a(byteArrayOutputStream, mj.n());
                ms.a(byteArrayOutputStream, mf.c(context));
                ms.a(byteArrayOutputStream, mf.d(context));
                ms.a(byteArrayOutputStream, mf.f(context));
                byteArrayOutputStream.write(new byte[]{0});
                bArr = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        } catch (Throwable th2) {
            try {
                nv.c(th2, CommonNetImpl.SM, "gh");
                byteArrayOutputStream.close();
            } catch (Throwable th3) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th4) {
                    th4.printStackTrace();
                }
                throw th3;
            }
        }
        return bArr;
    }
}
