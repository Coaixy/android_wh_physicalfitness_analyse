package com.geetest.captcha.utils;

import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.amap.api.col.p0003nsl.nt;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.bykv.vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.geetest.captcha.NoProguard;
import com.geetest.captcha.x;
import com.kuaishou.weapon.p0.t;
import java.io.File;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0018B\t\b\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0006\u001a\u00020\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0002J\u0016\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0002J\u000e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0002J\u000e\u0010\f\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0002J\u000e\u0010\r\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0002J\u000e\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0002J\u0018\u0010\n\u001a\u00020\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u0002J\u0018\u0010\u000b\u001a\u00020\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u0002J\u0018\u0010\f\u001a\u00020\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u0002J\u0018\u0010\r\u001a\u00020\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u0002J\u0018\u0010\u000e\u001a\u00020\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u0002J\u000e\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0002J\u0006\u0010\u0010\u001a\u00020\u0005J\u000e\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0011J\u000e\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0002¨\u0006\u0019"}, d2 = {"Lcom/geetest/captcha/utils/LogUtils;", "Lcom/geetest/captcha/NoProguard;", "", "tag", "msg", "", "log2sd", "", "level", "init", "v", t.t, "i", IAdInterListener.AdReqParam.WIDTH, nt.h, "release", "destroy", "", "enable", "setReleaseLog", "data", "printLongString", "<init>", "()V", "a", "captcha_release"}, k = 1, mv = {1, 6, 0})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class LogUtils implements NoProguard {

    @Nullable
    public static a c;

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final LogUtils f4252a = new LogUtils();
    public static int b = 4;

    @NotNull
    public static String d = "Captcha";
    public static boolean e = true;

    private LogUtils() {
    }

    private final void log2sd(String tag, String msg) {
        Message obtainMessage;
        if (c == null) {
            a aVar = new a();
            c = aVar;
            aVar.a();
        }
        a aVar2 = c;
        if (aVar2 != null) {
            synchronized (aVar2) {
                com.geetest.captcha.utils.a aVar3 = aVar2.b;
                if (aVar3 != null && (obtainMessage = aVar3.obtainMessage(0)) != null) {
                    obtainMessage.obj = new a.b(System.currentTimeMillis(), tag, msg);
                    aVar2.c();
                    com.geetest.captcha.utils.a aVar4 = aVar2.b;
                    if (aVar4 != null) {
                        aVar4.sendMessage(obtainMessage);
                    }
                }
            }
        }
    }

    public final void d(@NotNull String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (b <= 2) {
            log2sd(d, msg);
        }
    }

    public final void destroy() {
        try {
            a aVar = c;
            if (aVar != null) {
                aVar.b();
            }
            c = null;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void e(@NotNull String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (b <= 5) {
            Log.e(d, msg);
            log2sd(d, msg);
        }
    }

    public final void i(@NotNull String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (b <= 3) {
            log2sd(d, msg);
        }
    }

    public final void init(int level, @NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        b = level;
        d = tag;
    }

    public final void printLongString(@NotNull String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        int length = data.length();
        if (length <= 3800) {
            Log.e(d, data);
            return;
        }
        int i = 0;
        while (length - i > 3800) {
            String substring = data.substring(i, 3800);
            Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String…ing(startIndex, endIndex)");
            Log.e(d, substring);
            i += 3800;
        }
        String str = d;
        String substring2 = data.substring(i);
        Intrinsics.checkNotNullExpressionValue(substring2, "this as java.lang.String).substring(startIndex)");
        Log.e(str, substring2);
    }

    public final void release(@NotNull String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        log2sd(d, msg);
    }

    public final void setReleaseLog(boolean enable) {
        e = enable;
        b = enable ? 1 : AVMDLDataLoader.KeyIsEnableEventInfo;
    }

    public final void v(@NotNull String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (b <= 1) {
            log2sd(d, msg);
        }
    }

    public final void w(@NotNull String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (b <= 4) {
            log2sd(d, msg);
        }
    }

    public final void d(@Nullable String tag, @NotNull String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (b <= 2) {
            log2sd(tag, msg);
        }
    }

    public final void i(@Nullable String tag, @NotNull String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (b <= 3) {
            log2sd(tag, msg);
        }
    }

    public final void v(@Nullable String tag, @NotNull String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (b <= 1) {
            log2sd(tag, msg);
        }
    }

    public final void w(@Nullable String tag, @NotNull String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (b <= 4) {
            log2sd(tag, msg);
        }
    }

    public final void e(@Nullable String tag, @NotNull String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (b <= 5) {
            Log.e(tag, msg);
            log2sd(tag, msg);
        }
    }

    public static final class a {

        @NotNull
        public static final SimpleDateFormat c;

        /* renamed from: a, reason: collision with root package name */
        @Nullable
        public HandlerThread f4253a;

        @Nullable
        public com.geetest.captcha.utils.a b;

        public static final class b {

            /* renamed from: a, reason: collision with root package name */
            public final long f4254a;

            @Nullable
            public final String b;

            @Nullable
            public final String c;

            public b() {
                this(0);
            }

            public final boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                return this.f4254a == bVar.f4254a && Intrinsics.areEqual(this.b, bVar.b) && Intrinsics.areEqual(this.c, bVar.c);
            }

            public final int hashCode() {
                int hashCode = Long.hashCode(this.f4254a) * 31;
                String str = this.b;
                int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.c;
                return hashCode2 + (str2 != null ? str2.hashCode() : 0);
            }

            @NotNull
            public final String toString() {
                return "Item(millis=" + this.f4254a + ", tag=" + this.b + ", message=" + this.c + ')';
            }

            public /* synthetic */ b(int i) {
                this(0L, null, null);
            }

            public b(long j, @Nullable String str, @Nullable String str2) {
                this.f4254a = j;
                this.b = str;
                this.c = str2;
            }
        }

        static {
            new C0373a();
            c = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.CHINA);
        }

        public a() {
            c();
        }

        public static final void a(a aVar, String str) {
            aVar.getClass();
            try {
                File file = new File(x.f4263a + File.separator + "Geetest");
                if (!file.exists()) {
                    file.mkdirs();
                }
                FileOutputStream fileOutputStream = new FileOutputStream(new File(file, "captcha_log.txt"), true);
                try {
                    byte[] bytes = str.getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
                    fileOutputStream.write(bytes);
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(fileOutputStream, null);
                } finally {
                }
            } catch (Exception unused) {
            }
        }

        public final void b() {
            synchronized (this) {
                try {
                    com.geetest.captcha.utils.a aVar = this.b;
                    if (aVar != null) {
                        aVar.removeCallbacksAndMessages(null);
                    }
                    HandlerThread handlerThread = this.f4253a;
                    if (handlerThread != null) {
                        handlerThread.quitSafely();
                    }
                    this.f4253a = null;
                    this.b = null;
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final synchronized void c() {
            try {
                HandlerThread handlerThread = this.f4253a;
                if (handlerThread != null) {
                    Intrinsics.checkNotNull(handlerThread);
                    if (!handlerThread.isAlive()) {
                    }
                }
                HandlerThread handlerThread2 = new HandlerThread("Captcha Thread");
                handlerThread2.start();
                this.f4253a = handlerThread2;
                Intrinsics.checkNotNull(handlerThread2);
                Looper looper = handlerThread2.getLooper();
                Intrinsics.checkNotNullExpressionValue(looper, "thread!!.looper");
                this.b = new com.geetest.captcha.utils.a(looper, this);
            } catch (Throwable th) {
                throw th;
            }
        }

        /* renamed from: com.geetest.captcha.utils.LogUtils$a$a, reason: collision with other inner class name */
        public static final class C0373a {
            public static final String a(SimpleDateFormat simpleDateFormat, long j, String str, String str2) {
                SimpleDateFormat simpleDateFormat2 = a.c;
                String str3 = simpleDateFormat.format(new Date(j)) + '\t' + str + '\n' + str2 + '\n';
                Intrinsics.checkNotNullExpressionValue(str3, "StringBuilder().apply {\n…             }.toString()");
                return str3;
            }

            public static final void a() {
                SimpleDateFormat simpleDateFormat = a.c;
                File file = new File(new File(x.f4263a + File.separator + "Geetest"), "captcha_log.txt");
                if (!file.exists() || file.length() < 10485760) {
                    return;
                }
                file.delete();
            }
        }

        public final synchronized void a() {
            Message obtainMessage;
            com.geetest.captcha.utils.a aVar = this.b;
            if (aVar != null && (obtainMessage = aVar.obtainMessage(1)) != null) {
                c();
                com.geetest.captcha.utils.a aVar2 = this.b;
                if (aVar2 != null) {
                    aVar2.sendMessage(obtainMessage);
                }
            }
        }
    }
}
