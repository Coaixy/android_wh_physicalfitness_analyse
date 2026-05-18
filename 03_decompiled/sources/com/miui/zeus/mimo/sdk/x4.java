package com.miui.zeus.mimo.sdk;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep;
import com.miui.zeus.mimo.sdk.server.http.HttpRequest;
import java.io.Closeable;
import java.io.File;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class x4 extends v4 {
    public static final int d = v8.f6910a * 3;
    public final ExecutorService c = Executors.newFixedThreadPool(5);

    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public String f6986a;
        public String b;
        public long c = System.currentTimeMillis();

        @NonNull
        public z4 d;

        public a(String str, String str2, @NonNull z4 z4Var) {
            this.f6986a = str;
            this.b = str2;
            this.d = z4Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            i5 i5Var = new i5();
            g5<HttpRequest> a2 = HttpRequest.a(this.f6986a, this.d.f7000a, true);
            if (!a2.b()) {
                x4.this.a(this.f6986a, this.d, this.c, a2.c);
                return;
            }
            g5<e5> a3 = i5Var.a(a2.f6722a, x4.d);
            if (!a3.b()) {
                x4.this.a(this.f6986a, this.d, this.c, a3.c);
                return;
            }
            try {
                InputStream inputStream = a3.f6722a.c;
                Files.copy(inputStream, Paths.get(this.b, new String[0]), StandardCopyOption.REPLACE_EXISTING);
                b.a((Closeable) null);
                b.a(inputStream);
                String str = this.b;
                if (TextUtils.isEmpty(str) ? false : new File(str).exists()) {
                    x4.this.a(this.f6986a, this.d, this.c);
                    return;
                }
                x4.this.a(this.f6986a, this.d, this.c, new d5(DiagnosisStep.KEY_EXCEPTION_WHEN_DOWNLOAD_TO_FILE, (String) null, new Throwable(ijiami_1011.s.s.s.d(new byte[]{84, 94, 94, 84, 95, 78, 78}, "2721ea") + this.b + ijiami_1011.s.s.s.d(new byte[]{Ascii.EM, 91, 68, Ascii.DC4, 89, 86, Ascii.NAK, 69, 87, 72, 94, Ascii.NAK, 77}, "927479"))));
            } catch (Exception e) {
                x4.this.a(this.f6986a, this.d, this.c, new d5(DiagnosisStep.KEY_EXCEPTION_WHEN_DOWNLOAD_TO_FILE, ijiami_1011.s.s.s.d(new byte[]{70, SignedBytes.MAX_POWER_OF_TWO, 13, 69, 80, 16, Ascii.NAK, 10, Ascii.DC2, 86, 94, 10, 84, Ascii.DC2, 1, 73, 86, 85, 17, 17, 91, 95, 89, 70, 11, Ascii.DC2}, "12d150"), e));
            }
        }
    }
}
