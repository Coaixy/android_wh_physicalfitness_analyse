package ms.bz.bd.c.Pgl;

import com.google.common.base.Ascii;
import java.io.BufferedInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import ms.bz.bd.c.Pgl.pblz;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public abstract class pbly extends pblz.pgla {
    public abstract Object[] ix(String str, String str2, String str3);

    @Override // ms.bz.bd.c.Pgl.pblz.pgla
    public final Object st(int i, int i2, long j, String str, Object obj) throws Throwable {
        if (!g1.st((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "ebec9c", new byte[]{117, 110, Ascii.DC2, 5, 9, 125, 98, 13, 36, 54, 102, 109, Ascii.US, 4, Ascii.NAK, 125, 105, 77, 122, 26, 90, 84, 51, 37, 40, 81, 82}))) {
            return null;
        }
        switch (i) {
            case 196609:
                Object[] objArr = (Object[]) obj;
                return st(str, (byte[]) objArr[0], (String) objArr[1], (String) objArr[2]);
            case 196610:
                Object[] objArr2 = (Object[]) obj;
                return st(str, (String) objArr2[0], (String) objArr2[1]);
            case 196611:
                Object[] objArr3 = (Object[]) obj;
                return ix(str, (String) objArr3[0], (String) objArr3[1]);
            default:
                return super.st(i, i2, j, str, obj);
        }
    }

    public abstract Object[] st(String str, String str2, String str3);

    public abstract Object[] st(String str, byte[] bArr, String str2, String str3);

    public static void st(BufferedInputStream bufferedInputStream) {
        if (bufferedInputStream != null) {
            try {
                bufferedInputStream.close();
            } catch (IOException unused) {
                com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "89a9c1", new byte[]{36, 56, 45, 78, 85});
            }
        }
    }

    public static void st(DataOutputStream dataOutputStream) {
        if (dataOutputStream != null) {
            try {
                dataOutputStream.close();
            } catch (IOException unused) {
                com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "4633b1", new byte[]{40, 55, Byte.MAX_VALUE, 68, 82});
            }
        }
    }
}
