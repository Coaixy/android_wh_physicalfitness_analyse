package com.baidu.passbqt.http;

import android.os.Looper;
import com.baidu.passbqt.NoProguard;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class BinaryHttpResponseHandler extends HttpResponseHandler implements NoProguard {

    /* renamed from: a, reason: collision with root package name */
    private String[] f3721a;

    public BinaryHttpResponseHandler(Looper looper) {
        super(looper);
        this.f3721a = new String[]{"image/png", "image/jpeg", "image/jpg", "image/gif"};
    }

    public void a(int i, byte[] bArr) {
    }

    @Override // com.baidu.passbqt.http.HttpResponseHandler
    public void b(int i, HashMap<String, String> hashMap, byte[] bArr) {
        if (hashMap == null || hashMap.get("Content-Type") == null) {
            b(new HttpErrorException(i, "None or more than one Content-Type Header found!"), null);
            return;
        }
        String str = hashMap.get("Content-Type");
        for (String str2 : this.f3721a) {
            if (str2.equalsIgnoreCase(str)) {
                a(i, bArr);
                return;
            }
        }
        b(new HttpErrorException(i, "Content-Type not allowed!"), null);
    }

    @Override // com.baidu.passbqt.http.HttpResponseHandler
    public void a(int i, HashMap<String, String> hashMap, byte[] bArr) {
        if (this.o) {
            b(i, hashMap, bArr);
        } else {
            sendMessage(obtainMessage(0, new Object[]{Integer.valueOf(i), hashMap, bArr}));
        }
    }

    public BinaryHttpResponseHandler(Looper looper, String[] strArr) {
        this(looper, strArr, false);
    }

    public BinaryHttpResponseHandler(Looper looper, String[] strArr, boolean z) {
        super(looper);
        this.f3721a = strArr;
        this.o = z;
    }
}
