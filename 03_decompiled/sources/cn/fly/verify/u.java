package cn.fly.verify;

import android.net.Network;
import android.text.TextUtils;
import androidx.core.view.InputDeviceCompat;
import cn.fly.commons.CSCenter;
import cn.fly.verify.common.exception.VerifyException;
import java.util.UUID;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class u extends j {
    private static final byte[] l = {98, 126, 126, 122, 121, 48, 37, 37, 99, 110, 60, 36, 103, 111, 37, 107, Byte.MAX_VALUE, 126, 98, 37, 122, 120, 111, 121, 110, 97, 36, 110, 101};
    private static final byte[] m = {98, 126, 126, 122, 121, 48, 37, 37, 105, 107, 120, 110, 36, 111, 36, 59, 50, 51, 36, 105, 100, 37, 107, Byte.MAX_VALUE, 126, 98, 37, 122, 120, 111, 121, 110, 97, 36, 110, 101};
    private static final byte[] n = {126, 115, 114};
    private int h;
    private String i;
    private String j;
    private String k;
    private int o;

    private byte[] b(String str) {
        if (str == null) {
            return null;
        }
        char[] charArray = str.toCharArray();
        int length = charArray.length / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            int digit = Character.digit(charArray[i2 + 1], 16) | (Character.digit(charArray[i2], 16) << 4);
            if (digit > 127) {
                digit += InputDeviceCompat.SOURCE_ANY;
            }
            bArr[i] = (byte) digit;
        }
        return bArr;
    }

    private String i() {
        String uuid = UUID.randomUUID().toString();
        try {
            uuid = UUID.nameUUIDFromBytes((uuid + System.currentTimeMillis() + Math.random()).getBytes("utf8")).toString();
        } catch (Throwable th) {
            e.a().a(th);
        }
        return !TextUtils.isEmpty(uuid) ? uuid.replace("-", "") : uuid;
    }

    private String j() {
        String c = cn.fly.verify.util.a.c(UUID.randomUUID().toString() + "default");
        return TextUtils.isEmpty(c) ? "default" : c;
    }

    @Override // cn.fly.verify.j
    public Object a(boolean z) {
        d dVar;
        try {
            if (cn.fly.verify.util.h.f()) {
                boolean isIpAddressEnable = CSCenter.getInstance().isIpAddressEnable();
                v.a(isIpAddressEnable);
                if (!isIpAddressEnable && (dVar = this.f) != null) {
                    dVar.a("mcc_ipv4", CSCenter.getInstance().getCellIpv4());
                    this.f.a("mcc_ipv6", CSCenter.getInstance().getCellIpv6());
                }
            }
            JSONObject jSONObject = new JSONObject(v.a(this.d, this.b, this.c, v.b(n), h()));
            String string = jSONObject.getString("p");
            this.k = jSONObject.getString("k");
            return TextUtils.isEmpty(string) ? new Throwable("p is null") : string;
        } catch (Throwable th) {
            e.a().a(th);
            return th;
        }
    }

    public String h() {
        return "SDK-HY-v4.5.9";
    }

    @Override // cn.fly.verify.j
    public void a(String str, String str2, String str3, d dVar) {
        this.d = cn.fly.verify.util.a.c();
        this.b = str.trim();
        this.c = str2.trim();
        this.f = dVar;
        this.f1605a = str3;
        String a2 = af.a("key_d_i_u", (String) null);
        this.j = a2;
        if (TextUtils.isEmpty(a2)) {
            String j = j();
            this.j = j;
            af.b("key_d_i_u", j);
        }
    }

    @Override // cn.fly.verify.j
    public void a(boolean z, Network network, Object obj, cn.fly.verify.common.callback.b bVar, d dVar) {
        this.h = 0;
        this.i = i();
        if (TextUtils.isEmpty(this.b) || TextUtils.isEmpty(this.c)) {
            if (bVar != null) {
                bVar.onFailure(new VerifyException(80103, ""));
                return;
            }
            return;
        }
        String b = v.b(l);
        if (!TextUtils.isEmpty(b) && !(obj instanceof Throwable)) {
            a(z, network, b, obj, 1, bVar);
        } else if (bVar != null) {
            bVar.onFailure(new VerifyException(80102, cn.fly.verify.util.h.b((Throwable) obj)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x031e A[Catch: all -> 0x035b, TRY_ENTER, TryCatch #13 {all -> 0x035b, blocks: (B:137:0x0311, B:140:0x031e, B:142:0x0322, B:144:0x0326, B:161:0x0361, B:162:0x037c, B:172:0x0380, B:175:0x0386, B:176:0x03a2, B:179:0x03a8, B:181:0x03c6), top: B:136:0x0311 }] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x03e4 A[Catch: all -> 0x0306, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0306, blocks: (B:119:0x0301, B:165:0x03e4), top: B:2:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:166:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x03d5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0380 A[Catch: all -> 0x035b, TryCatch #13 {all -> 0x035b, blocks: (B:137:0x0311, B:140:0x031e, B:142:0x0322, B:144:0x0326, B:161:0x0361, B:162:0x037c, B:172:0x0380, B:175:0x0386, B:176:0x03a2, B:179:0x03a8, B:181:0x03c6), top: B:136:0x0311 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01b4 A[Catch: all -> 0x014d, TryCatch #4 {all -> 0x014d, blocks: (B:49:0x0125, B:53:0x012b, B:57:0x0142, B:59:0x0148, B:60:0x0153, B:75:0x0178, B:77:0x017e, B:83:0x01aa, B:87:0x01b4, B:89:0x01b8, B:90:0x01bf, B:109:0x01a1, B:113:0x01e5, B:115:0x023f, B:51:0x0245), top: B:48:0x0125 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01d7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(boolean r19, android.net.Network r20, java.lang.String r21, java.lang.Object r22, int r23, cn.fly.verify.common.callback.b r24) {
        /*
            Method dump skipped, instructions count: 1031
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.fly.verify.u.a(boolean, android.net.Network, java.lang.String, java.lang.Object, int, cn.fly.verify.common.callback.b):void");
    }
}
