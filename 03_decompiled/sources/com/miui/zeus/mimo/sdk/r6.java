package com.miui.zeus.mimo.sdk;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class r6 {

    /* renamed from: a, reason: collision with root package name */
    public static final String f6855a = ijiami_1011.s.s.s.d(new byte[]{SignedBytes.MAX_POWER_OF_TWO, 2}, "241a17");
    public static int b = 200;
    public static int c = -2;

    public class a implements Callable<Boolean> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f6856a;
        public final /* synthetic */ Context b;

        public a(String str, Context context) {
            this.f6856a = str;
            this.b = context;
        }

        @Override // java.util.concurrent.Callable
        public Boolean call() {
            String str = r6.f6855a;
            m.a(str, ijiami_1011.s.s.s.d(new byte[]{94, 69, 115, 73, 65, 122, 15, Ascii.SYN, 70, 81, 91, 10, 82, 82}, "762913"));
            Uri parse = Uri.parse(ijiami_1011.s.s.s.d(new byte[]{80, 91, 87, Ascii.ETB, 0, 15, Ascii.NAK, 95, Ascii.GS, Ascii.US, 84, 9, 94, 26, 65, 10, 4, 14, 12, 12, Ascii.FS, 93, 86, Ascii.DC4, 88, 81, 77, 77, Ascii.NAK, 19, 14, 19, 91, 84, 82, Ascii.DC4, Ascii.GS, 112, 80, 17, 0, 2, Ascii.NAK, 40, 83, 89, 91, 54, 65, 91, 79, 10, 1, 4, 19, 74, 65, 68, 86, Ascii.DC2, 70, 71}, "349cea"));
            Bundle bundle = new Bundle();
            bundle.putStringArrayList(ijiami_1011.s.s.s.d(new byte[]{Ascii.DC2, 2, 90, 10, 2, 84, 4, 43, 83, 93, 82, Ascii.NAK}, "bc9ac3"), new ArrayList<>(Collections.singletonList(this.f6856a)));
            Bundle call = this.b.getContentResolver().call(parse, ijiami_1011.s.s.s.d(new byte[]{72, SignedBytes.MAX_POWER_OF_TWO, 93, Ascii.ETB, 76, 101, 17, 14, 123, 94, 68, Ascii.DC2, 88, 89, 84, 54, 65, 86, Ascii.NAK, 16, 65}, "958e57"), (String) null, bundle);
            if (call != null) {
                ArrayList parcelableArrayList = call.getParcelableArrayList(ijiami_1011.s.s.s.d(new byte[]{73, 5, 85, 8, 82, 81, 4, 43, 83, 93, 82, Ascii.NAK}, "9d6c36"));
                if (b.a((Collection) parcelableArrayList)) {
                    Bundle bundle2 = (Bundle) parcelableArrayList.get(0);
                    String string = bundle2.getString(ijiami_1011.s.s.s.d(new byte[]{66, 80, 1, 83, 4, 84, 4, 43, 83, 93, 82}, "21b8e3"));
                    if (TextUtils.equals(string, this.f6856a)) {
                        int i = bundle2.getInt(ijiami_1011.s.s.s.d(new byte[]{Ascii.DC2, 76, 84, 68, Ascii.DC4, 67}, "a850a0"));
                        m.b(str, string + ijiami_1011.s.s.s.d(new byte[]{8, 89, 5, Ascii.SYN, 70, 82, Ascii.NAK, 16, 87, 67, 10, 91, 8}, "5d8e23") + i);
                        return Boolean.valueOf(i == 1);
                    }
                }
            }
            return Boolean.FALSE;
        }
    }

    public static boolean a(Context context, MimoAdInfo mimoAdInfo) {
        boolean w = mimoAdInfo.w();
        String str = mimoAdInfo.C;
        if (!w) {
            return w8.b(context, str);
        }
        try {
            b = mimoAdInfo.j1;
            FutureTask futureTask = new FutureTask(new a(str, context));
            o8.h.execute(futureTask);
            try {
                return ((Boolean) futureTask.get(b, TimeUnit.MILLISECONDS)).booleanValue();
            } catch (Exception e) {
                m.b(f6855a, ijiami_1011.s.s.s.d(new byte[]{95, SignedBytes.MAX_POWER_OF_TWO, 35, SignedBytes.MAX_POWER_OF_TWO, 68, 42, 15, Ascii.SYN, 70, 81, 91, 10, 83, 87}, "63b04c"), e);
                if (!futureTask.isDone() && !futureTask.isCancelled()) {
                    futureTask.cancel(true);
                }
                return false;
            }
        } catch (Exception e2) {
            m.b(f6855a, ijiami_1011.s.s.s.d(new byte[]{92, Ascii.SYN, 39, 72, 66, 112, 15, Ascii.SYN, 70, 81, 91, 10, 80, 1}, "5ef829"), e2);
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v9 */
    public static boolean a() {
        boolean z;
        int i = 14;
        i = 14;
        Context context = p8.f6839a;
        if (!(context == null ? false : m6.a(context, ijiami_1011.s.s.s.d(new byte[]{17, 67, Ascii.DC4, 67, 91, Ascii.SYN, Ascii.NAK, 52, 71, 89, 84, 13, 37, 87, 9, 86, 112, 13, 19, 0, 81, 68, 122, 7, 11, 90}, "b6d34d")))) {
            return false;
        }
        int i2 = c;
        if (i2 != -2) {
            if (i2 == 0) {
                z = true;
            }
            z = false;
        } else {
            try {
                FutureTask futureTask = new FutureTask(new s6());
                o8.h.execute(futureTask);
                try {
                    i = ((Boolean) futureTask.get(b, TimeUnit.MILLISECONDS)).booleanValue();
                    z = i;
                } catch (Exception e) {
                    m.b(f6855a, ijiami_1011.s.s.s.d(new byte[]{8, 65, 112, 72, Ascii.NAK, 43, 15, Ascii.SYN, 70, 81, 91, 10, 4, 86}, "a218eb"), e);
                }
            } catch (Exception e2) {
                byte[] bArr = new byte[i];
                // fill-array-data instruction
                bArr[0] = 8;
                bArr[1] = 18;
                bArr[2] = 37;
                bArr[3] = 68;
                bArr[4] = 72;
                bArr[5] = 123;
                bArr[6] = 15;
                bArr[7] = 22;
                bArr[8] = 70;
                bArr[9] = 81;
                bArr[10] = 91;
                bArr[11] = 10;
                bArr[12] = 4;
                bArr[13] = 5;
                m.b(f6855a, ijiami_1011.s.s.s.d(bArr, "aad482"), e2);
            }
        }
        return z;
    }
}
