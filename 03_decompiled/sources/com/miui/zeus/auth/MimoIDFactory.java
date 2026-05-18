package com.miui.zeus.auth;

import android.content.Context;
import android.os.SystemClock;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.auth.aidl.ICheckListener;
import com.miui.zeus.mimo.sdk.b;
import com.miui.zeus.mimo.sdk.h9;
import ijiami_1011.s.s.s;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.Random;
import java.util.UUID;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class MimoIDFactory extends ICheckListener.Stub {
    public static MimoIDFactory INSTANCE = new MimoIDFactory();
    private long lastGenerateTime;
    private String TAG = getClass().getSimpleName();
    private int validTime = 30;
    private String mimoID = "";

    private MimoIDFactory() {
    }

    private String generateMimoID() {
        Random random = new Random(System.nanoTime());
        try {
            return getMd5(UUID.randomUUID().toString() + s.d(new byte[]{10}, "0fb339") + random.nextLong());
        } catch (Exception unused) {
            return getMd5(Long.toString(random.nextLong()));
        }
    }

    private String getMd5(String str) {
        if (str == null) {
            str = "";
        }
        return getMd5(str.getBytes());
    }

    public String getMimoID(Context context) {
        if (this.mimoID.isEmpty() || SystemClock.elapsedRealtime() - this.lastGenerateTime > this.validTime * 60 * 1000) {
            this.lastGenerateTime = SystemClock.elapsedRealtime();
            String generateMimoID = generateMimoID();
            this.mimoID = generateMimoID;
            b.a(context, generateMimoID, this);
        }
        return this.mimoID;
    }

    @Override // com.miui.zeus.auth.aidl.ICheckListener
    public void onFailure(String str, int i) {
        h9.a(this.TAG, s.d(new byte[]{93, 69, SignedBytes.MAX_POWER_OF_TWO, 87, Ascii.ETB, 11, 92, 88}, "8728e6") + i + s.d(new byte[]{4, 89, 14}, "9d36a5") + str);
    }

    @Override // com.miui.zeus.auth.aidl.ICheckListener
    public void onSuccess(String str) {
        if (str != null) {
            try {
                if (str.isEmpty()) {
                    return;
                }
                int optInt = new JSONObject(str).optInt(s.d(new byte[]{8, 95, 65, 80, Ascii.ETB, 65, 0, 9, 102, 89, 90, 3}, "a155e7"));
                if (optInt > 0) {
                    this.validTime = optInt;
                }
                h9.a(this.TAG, s.d(new byte[]{14, 8, 100, 71, 83, 91, 4, Ascii.SYN, 65, 13, 10, 91}, "af7208") + this.validTime);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private String getMd5(byte[] bArr) {
        String str;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(s.d(new byte[]{41, 32, 5}, "dd0865"));
            messageDigest.update(bArr);
            str = String.format(s.d(new byte[]{71, 8, 17, 83, 86, 87, 57}, "b95cee"), new BigInteger(1, messageDigest.digest()));
        } catch (Exception unused) {
            str = "";
        }
        return str.toLowerCase();
    }
}
