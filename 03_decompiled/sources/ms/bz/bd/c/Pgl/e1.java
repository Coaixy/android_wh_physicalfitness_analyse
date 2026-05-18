package ms.bz.bd.c.Pgl;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.Signature;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import android.os.SystemClock;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.security.MessageDigest;
import kotlin.io.encoding.Base64;
import ms.bz.bd.c.Pgl.pblk;
import okio.Utf8;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public final class e1 {
    private final Context ix;
    private f1 k;
    private String l;
    ServiceConnection st;

    public class pgla implements ServiceConnection {
        public pgla() {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            e1.this.k = new f1(iBinder);
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            e1.this.k = null;
        }
    }

    public e1(Context context) {
        com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "8ea24d", new byte[]{6, 82, 59, 98});
        this.st = new pgla();
        this.ix = context;
    }

    public final void st(pblk.pblb pblbVar) {
        boolean z = false;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new IllegalStateException((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "c79b4c", new byte[]{81, 52, 68, Ascii.CAN, 4, 96, 32, 4, 125, 60, 50, 58, 68, 86, 38, 117, 105, Ascii.CAN, 92, 58, 96, 48, 75, Ascii.DC2}));
        }
        Intent intent = new Intent();
        intent.setComponent(new ComponentName((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "d01b79", new byte[]{118, Base64.padSymbol, 79, 88, 0, 43, 126, 5, 97, 34, 59, Base64.padSymbol, 82, 19, 6, 39, 99}), (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "126c53", new byte[]{35, Utf8.REPLACEMENT_BYTE, 72, 89, 2, 33, 43, 7, 102, 35, 110, Utf8.REPLACEMENT_BYTE, 85, Ascii.DC2, 4, 45, 54, 93, 78, 55, 37, 62, 81, Ascii.RS, 12, Base64.padSymbol, 1, Ascii.SYN, 117, 37, 41, 51, SignedBytes.MAX_POWER_OF_TWO})));
        intent.setAction((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "9aa7f0", new byte[]{41, 96, 6, 74, 86, 41, 116, 67, Utf8.REPLACEMENT_BYTE, 106, 102, 107, Ascii.ETB, 90, 77, 38, 42, 14, Utf8.REPLACEMENT_BYTE, 119, 45, 109, Ascii.ESC, 71, Ascii.ETB, 8, 10, 101, Ascii.RS, 88, 1, 71, 45, 112, 124, Ascii.NAK, 12, 105, 19, 66}));
        if (this.ix.bindService(intent, this.st, 1)) {
            try {
                try {
                    SystemClock.sleep(3000L);
                } catch (Exception unused) {
                }
                f1 f1Var = this.k;
                if (f1Var != null) {
                    String st = st(f1Var, (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "2d3ffa", new byte[]{12, 83, 105, 54}));
                    if (pblbVar != null) {
                        pblbVar.st(st);
                    }
                }
            } catch (Throwable unused2) {
                z = true;
                try {
                    com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "00fb13", new byte[]{46, 34});
                } finally {
                    if (z) {
                        this.ix.unbindService(this.st);
                    }
                }
            }
        }
    }

    private String st(f1 f1Var, String str) {
        Signature[] signatureArr;
        String str2;
        MessageDigest messageDigest;
        String packageName = this.ix.getPackageName();
        String str3 = null;
        if (this.l == null) {
            try {
                signatureArr = this.ix.getPackageManager().getPackageInfo(packageName, 64).signatures;
            } catch (Exception unused) {
                signatureArr = null;
            }
            if (signatureArr != null && signatureArr.length > 0) {
                byte[] byteArray = signatureArr[0].toByteArray();
                try {
                    messageDigest = MessageDigest.getInstance((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "f67ad6", new byte[]{68, Ascii.FS, 101, 68}));
                } catch (Exception unused2) {
                }
                if (messageDigest != null) {
                    byte[] digest = messageDigest.digest(byteArray);
                    StringBuilder sb = new StringBuilder();
                    for (byte b : digest) {
                        sb.append(Integer.toHexString((b & 255) | 256).substring(1, 3));
                    }
                    str2 = sb.toString();
                    this.l = str2;
                }
            }
            str2 = null;
            this.l = str2;
        }
        String str4 = this.l;
        f1Var.getClass();
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            try {
                obtain.writeInterfaceToken((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "4e77bc", new byte[]{38, 104, 73, 13, 85, 113, 46, 80, 103, 119, 107, 104, 84, 70, 83, 125, 51, 10, 79, 72, 53, 98, 74, 106, 121}));
                obtain.writeString(packageName);
                obtain.writeString(str4);
                obtain.writeString(str);
                f1Var.st.transact(1, obtain, obtain2, 0);
                obtain2.readException();
                str3 = obtain2.readString();
            } catch (Exception unused3) {
                com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "d4e50b", new byte[]{122, 38, Ascii.US});
            }
            return str3;
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }
}
