package com.acse.ottn;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.AccessibilityService$TakeScreenshotCallback;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.Rect;
import android.hardware.HardwareBuffer;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.acse.ottn.activity.AcseHelpManager;
import com.acse.ottn.util.HelpShopAppUtil;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectStreamException;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.function.BiFunction;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class a3 {
    public static a3 c;

    /* renamed from: a, reason: collision with root package name */
    public AccessibilityService f1797a;
    public boolean b = false;

    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f1798a;
        public final /* synthetic */ int b;

        public a(int i, int i2) {
            this.f1798a = i;
            this.b = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a3.this.f1797a == null) {
                h2.c("samon-->", "mService is null");
            } else if (l0.e) {
                try {
                    if (n3.a().e("ocr_screen_scroll").equals("1")) {
                        com.acse.ottn.b.c().a(a3.this.f1797a, this.f1798a, this.b);
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (l0.e && n3.a().e("ocr_screen_scroll").equals("1")) {
                com.acse.ottn.b.c().a(a3.this.f1797a, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_CURRENT_DOWNLOAD_INDEX, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_CURRENT_DOWNLOAD_INDEX, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_CURRENT_DOWNLOAD_INDEX, 420, 250);
            }
        }
    }

    public class c implements AccessibilityService$TakeScreenshotCallback {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AccessibilityNodeInfo f1800a;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;

        public c(AccessibilityNodeInfo accessibilityNodeInfo, String str, String str2) {
            this.f1800a = accessibilityNodeInfo;
            this.b = str;
            this.c = str2;
        }

        public void onFailure(int i) {
            h2.c("samon ScreenShotResult", "onFailure code is " + i);
        }

        @RequiresApi(api = 30)
        public void onSuccess(@NonNull AccessibilityService.ScreenshotResult screenshotResult) {
            HardwareBuffer hardwareBuffer;
            ColorSpace colorSpace;
            Bitmap wrapHardwareBuffer;
            int i;
            int i2;
            int i3;
            hardwareBuffer = screenshotResult.getHardwareBuffer();
            colorSpace = screenshotResult.getColorSpace();
            wrapHardwareBuffer = Bitmap.wrapHardwareBuffer(hardwareBuffer, colorSpace);
            try {
                Rect rect = new Rect();
                this.f1800a.getBoundsInScreen(rect);
                if ("1".equals(this.b)) {
                    i2 = rect.top - 90;
                    i3 = n4.c(a3.this.f1797a);
                    i = 155;
                } else {
                    i = 150;
                    if ("2".equals(this.b)) {
                        i2 = rect.bottom + 10;
                        i3 = n4.c(a3.this.f1797a);
                    } else if ("3".equals(this.b)) {
                        i2 = rect.bottom + 10;
                        i3 = n4.c(a3.this.f1797a);
                    } else if ("4".equals(this.b)) {
                        i2 = rect.bottom + 20;
                        i3 = n4.c(a3.this.f1797a);
                    } else if ("5".equals(this.b)) {
                        i2 = rect.top - 150;
                        i3 = n4.c(a3.this.f1797a);
                    } else {
                        i2 = 0;
                        i3 = 0;
                        i = 0;
                    }
                }
                if (i2 <= n4.b(a3.this.f1797a) && i3 != 0 && i != 0) {
                    Bitmap createBitmap = Bitmap.createBitmap(wrapHardwareBuffer, 0, i2, i3, i);
                    a3.this.a(createBitmap, this.c);
                    a3.this.b(createBitmap, this.c);
                }
            } catch (Throwable th) {
                h2.c("samon croppedImage", "Throwable e =  " + th.getMessage());
            }
        }
    }

    public class d implements AccessibilityService$TakeScreenshotCallback {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AccessibilityNodeInfo f1801a;
        public final /* synthetic */ int b;

        public d(AccessibilityNodeInfo accessibilityNodeInfo, int i) {
            this.f1801a = accessibilityNodeInfo;
            this.b = i;
        }

        public void onFailure(int i) {
            h2.c("samon startCroppedTitle", "onFailure code is " + i);
        }

        @RequiresApi(api = 30)
        public void onSuccess(@NonNull AccessibilityService.ScreenshotResult screenshotResult) {
            HardwareBuffer hardwareBuffer;
            ColorSpace colorSpace;
            Bitmap wrapHardwareBuffer;
            hardwareBuffer = screenshotResult.getHardwareBuffer();
            colorSpace = screenshotResult.getColorSpace();
            wrapHardwareBuffer = Bitmap.wrapHardwareBuffer(hardwareBuffer, colorSpace);
            try {
                Rect rect = new Rect();
                this.f1801a.getBoundsInScreen(rect);
                Bitmap createBitmap = Bitmap.createBitmap(wrapHardwareBuffer, 0, 0, rect.right - rect.left, this.b);
                a3.this.a(createBitmap, "3");
                a3.this.b(createBitmap, "3");
            } catch (Throwable th) {
                h2.c("samon startCroppedTitle", "Throwable e =  " + th.getMessage());
            }
        }
    }

    public class e implements AccessibilityService$TakeScreenshotCallback {
        public e() {
        }

        public void onFailure(int i) {
            h2.c("samon startCroppedTitle", "onFailure code is " + i);
        }

        @RequiresApi(api = 30)
        public void onSuccess(@NonNull AccessibilityService.ScreenshotResult screenshotResult) {
            HardwareBuffer hardwareBuffer;
            ColorSpace colorSpace;
            Bitmap wrapHardwareBuffer;
            hardwareBuffer = screenshotResult.getHardwareBuffer();
            colorSpace = screenshotResult.getColorSpace();
            wrapHardwareBuffer = Bitmap.wrapHardwareBuffer(hardwareBuffer, colorSpace);
            try {
                a3.this.a(wrapHardwareBuffer, "3");
                a3.this.b(wrapHardwareBuffer, "3");
            } catch (Throwable th) {
                h2.c("samon startCroppedTitle", "Throwable e =  " + th.getMessage());
            }
        }
    }

    public class f implements AccessibilityService$TakeScreenshotCallback {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AccessibilityNodeInfo f1803a;
        public final /* synthetic */ int b;

        public f(AccessibilityNodeInfo accessibilityNodeInfo, int i) {
            this.f1803a = accessibilityNodeInfo;
            this.b = i;
        }

        public void onFailure(int i) {
            h2.c("samon startCroppedTitle", "onFailure code is " + i);
        }

        @RequiresApi(api = 30)
        public void onSuccess(@NonNull AccessibilityService.ScreenshotResult screenshotResult) {
            HardwareBuffer hardwareBuffer;
            ColorSpace colorSpace;
            Bitmap wrapHardwareBuffer;
            Bitmap createBitmap;
            hardwareBuffer = screenshotResult.getHardwareBuffer();
            colorSpace = screenshotResult.getColorSpace();
            wrapHardwareBuffer = Bitmap.wrapHardwareBuffer(hardwareBuffer, colorSpace);
            try {
                Rect rect = new Rect();
                this.f1803a.getBoundsInScreen(rect);
                int c = n4.c(a3.this.f1797a);
                int b = n4.b(a3.this.f1797a);
                int i = this.b;
                if (i == 0) {
                    int i2 = rect.bottom;
                    createBitmap = Bitmap.createBitmap(wrapHardwareBuffer, 0, i2 + 50, c, (b - i2) / 2);
                } else {
                    createBitmap = Bitmap.createBitmap(wrapHardwareBuffer, 0, rect.bottom + 50, c, i);
                }
                a3.this.a(createBitmap, "3");
                a3.this.b(createBitmap, "3");
            } catch (Throwable th) {
                h2.c("samon startCroppedTitle", "Throwable e =  " + th.getMessage());
            }
        }
    }

    public static a3 d() {
        if (c == null) {
            synchronized (a3.class) {
                try {
                    if (c == null) {
                        c = new a3();
                    }
                } finally {
                }
            }
        }
        return c;
    }

    public void b() {
        com.acse.ottn.d.d().m = "";
        com.acse.ottn.d.d().n = "";
    }

    public final File c() {
        File externalFilesDir = HelpShopAppUtil.getContext().getExternalFilesDir("crash");
        if (!externalFilesDir.exists()) {
            externalFilesDir.mkdirs();
        }
        return externalFilesDir;
    }

    public final Object e() throws ObjectStreamException {
        return c;
    }

    public String f() {
        File file = new File(c() + "/Screenshot.png");
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            byte[] bArr = new byte[(int) file.length()];
            fileInputStream.read(bArr);
            fileInputStream.close();
            return Base64.encodeToString(bArr, 0);
        } catch (Throwable unused) {
            return "";
        }
    }

    public void a(AccessibilityNodeInfo accessibilityNodeInfo, String str) {
        if (this.b || this.f1797a == null) {
            return;
        }
        this.b = true;
        h2.a("samon", "找到截图目标");
        a(accessibilityNodeInfo, "1", str);
        Rect rect = new Rect();
        accessibilityNodeInfo.getBoundsInScreen(rect);
        int i = rect.top;
        int i2 = rect.left + 200;
        try {
            new Handler(Looper.getMainLooper()).postDelayed(new a(i2, i + ((rect.bottom - i) / 2)), 0L);
            if (n4.b(HelpShopAppUtil.getContext()) - rect.bottom < 200) {
                new Handler(Looper.getMainLooper()).postDelayed(new b(), 500L);
            }
        } catch (Throwable unused) {
        }
    }

    public final void b(Bitmap bitmap, String str) {
        if (AcseHelpManager.mIsDebug) {
            if ("1".equals(str)) {
                a(bitmap, new File(c() + "/" + new Random().nextInt(10000) + "shot1.png"));
                return;
            }
            a(bitmap, new File(c() + "/" + new Random().nextInt(10000) + "shot2.png"));
        }
    }

    public void b(AccessibilityNodeInfo accessibilityNodeInfo, int i) {
        AccessibilityService accessibilityService;
        Executor mainExecutor;
        if (Build.VERSION.SDK_INT < 30 || (accessibilityService = this.f1797a) == null) {
            return;
        }
        mainExecutor = HelpShopAppUtil.getContext().getMainExecutor();
        accessibilityService.takeScreenshot(0, mainExecutor, new f(accessibilityNodeInfo, i));
    }

    public void a(Bitmap bitmap, File file) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 20, byteArrayOutputStream);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            fileOutputStream.write(byteArrayOutputStream.toByteArray());
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void a(Bitmap bitmap, String str) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.JPEG, 20, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if ("1".equals(str)) {
                com.acse.ottn.d.d().n = Base64.encodeToString(byteArray, 0);
            } else if ("2".equals(str)) {
                h2.a("samon-->", "imageBase64");
                com.acse.ottn.d.d().m = Base64.encodeToString(byteArray, 0);
            } else if ("3".equals(str)) {
                com.acse.ottn.d.d().m = Base64.encodeToString(byteArray, 0);
            }
        } catch (Throwable unused) {
        }
    }

    public void a(AccessibilityService accessibilityService) {
        this.f1797a = accessibilityService;
    }

    public final void a(AccessibilityNodeInfo accessibilityNodeInfo, String str, String str2) {
        AccessibilityService accessibilityService;
        Executor mainExecutor;
        if (Build.VERSION.SDK_INT < 30 || (accessibilityService = this.f1797a) == null) {
            return;
        }
        mainExecutor = HelpShopAppUtil.getContext().getMainExecutor();
        accessibilityService.takeScreenshot(0, mainExecutor, new c(accessibilityNodeInfo, str2, str));
    }

    public void a(AccessibilityNodeInfo accessibilityNodeInfo, int i) {
        AccessibilityService accessibilityService;
        Executor mainExecutor;
        if (Build.VERSION.SDK_INT < 30 || (accessibilityService = this.f1797a) == null) {
            return;
        }
        mainExecutor = HelpShopAppUtil.getContext().getMainExecutor();
        accessibilityService.takeScreenshot(0, mainExecutor, new d(accessibilityNodeInfo, i));
    }

    public void a() {
        AccessibilityService accessibilityService;
        Executor mainExecutor;
        if (Build.VERSION.SDK_INT < 30 || (accessibilityService = this.f1797a) == null) {
            return;
        }
        mainExecutor = HelpShopAppUtil.getContext().getMainExecutor();
        accessibilityService.takeScreenshot(0, mainExecutor, new e());
    }

    public int a(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i = width * height;
        int[] iArr = new int[i];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        HashMap hashMap = new HashMap();
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            hashMap.merge(Integer.valueOf(iArr[i3]), 1, new BiFunction() { // from class: fe1
                @Override // java.util.function.BiFunction
                public final Object apply(Object obj, Object obj2) {
                    return Integer.valueOf(Integer.sum(((Integer) obj).intValue(), ((Integer) obj2).intValue()));
                }
            });
        }
        int i4 = 0;
        for (Map.Entry entry : hashMap.entrySet()) {
            if (((Integer) entry.getValue()).intValue() > i4) {
                i4 = ((Integer) entry.getValue()).intValue();
                i2 = ((Integer) entry.getKey()).intValue();
            }
        }
        return i2;
    }
}
