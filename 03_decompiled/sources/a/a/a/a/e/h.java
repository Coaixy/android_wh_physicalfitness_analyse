package a.a.a.a.e;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.provider.MediaStore;
import com.yfanads.android.libs.net.UrlHttpUtil;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    public Activity f1112a;
    public Activity b;
    public Uri c = null;
    public int d = 0;
    public int e = 0;
    public int f = 0;
    public String g = null;

    public h(Activity activity) {
        this.f1112a = activity;
        this.b = activity;
    }

    public final Bitmap a(Bitmap bitmap, int i, int i2) {
        if (i > 0 || i2 > 0) {
            float width = i > 0 ? i / bitmap.getWidth() : 0.0f;
            float height = i2 > 0 ? i2 / bitmap.getHeight() : 0.0f;
            float f = width == 0.0f ? height : width;
            if (height != 0.0f) {
                width = height;
            }
            float min = Math.min(f, width);
            if (min < 1.0f && min > 0.0f) {
                int width2 = (int) (bitmap.getWidth() * min);
                int height2 = (int) (min * bitmap.getHeight());
                if (width2 == bitmap.getWidth() && height2 == bitmap.getHeight()) {
                    return bitmap;
                }
                Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, width2, height2, true);
                bitmap.recycle();
                return createScaledBitmap;
            }
        }
        return bitmap;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0070, code lost:
    
        if (r6.isRecycled() == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0072, code lost:
    
        r6.recycle();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0060, code lost:
    
        if (r6.isRecycled() == false) goto L31;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String a(java.lang.String r6) {
        /*
            r5 = this;
            boolean r0 = a.a.a.a.b.d.b(r6)
            r1 = 0
            if (r0 == 0) goto L82
            java.io.File r0 = new java.io.File
            r0.<init>(r6)
            java.io.FileInputStream r6 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L63 java.io.FileNotFoundException -> L65
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L63 java.io.FileNotFoundException -> L65
            android.graphics.Bitmap r6 = android.graphics.BitmapFactory.decodeStream(r6)     // Catch: java.lang.Throwable -> L63 java.io.FileNotFoundException -> L65
            if (r6 == 0) goto L5a
            r0 = 0
            android.graphics.Bitmap r6 = r5.a(r6, r0, r0)     // Catch: java.lang.Throwable -> L55 java.io.FileNotFoundException -> L58
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L55 java.io.FileNotFoundException -> L58
            r0.<init>()     // Catch: java.lang.Throwable -> L55 java.io.FileNotFoundException -> L58
            android.graphics.Bitmap$CompressFormat r2 = android.graphics.Bitmap.CompressFormat.JPEG     // Catch: java.lang.Throwable -> L55 java.io.FileNotFoundException -> L58
            r3 = 90
            r6.compress(r2, r3, r0)     // Catch: java.lang.Throwable -> L55 java.io.FileNotFoundException -> L58
            byte[] r0 = r0.toByteArray()     // Catch: java.lang.Throwable -> L55 java.io.FileNotFoundException -> L58
            r2 = 2
            java.lang.String r0 = android.util.Base64.encodeToString(r0, r2)     // Catch: java.lang.Throwable -> L55 java.io.FileNotFoundException -> L58
            java.lang.String r2 = "rexy_x"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L55 java.io.FileNotFoundException -> L58
            r3.<init>()     // Catch: java.lang.Throwable -> L55 java.io.FileNotFoundException -> L58
            java.lang.String r4 = "photo base64 lenth="
            r3.append(r4)     // Catch: java.lang.Throwable -> L55 java.io.FileNotFoundException -> L58
            int r4 = r0.length()     // Catch: java.lang.Throwable -> L55 java.io.FileNotFoundException -> L58
            r3.append(r4)     // Catch: java.lang.Throwable -> L55 java.io.FileNotFoundException -> L58
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> L55 java.io.FileNotFoundException -> L58
            a.a.a.a.b.d.a(r2, r3)     // Catch: java.lang.Throwable -> L55 java.io.FileNotFoundException -> L58
            boolean r1 = r6.isRecycled()
            if (r1 != 0) goto L54
            r6.recycle()
        L54:
            return r0
        L55:
            r0 = move-exception
            r1 = r6
            goto L76
        L58:
            r0 = move-exception
            goto L67
        L5a:
            if (r6 == 0) goto L82
            boolean r0 = r6.isRecycled()
            if (r0 != 0) goto L82
            goto L72
        L63:
            r0 = move-exception
            goto L76
        L65:
            r0 = move-exception
            r6 = r1
        L67:
            r0.printStackTrace()     // Catch: java.lang.Throwable -> L55
            if (r6 == 0) goto L82
            boolean r0 = r6.isRecycled()
            if (r0 != 0) goto L82
        L72:
            r6.recycle()
            goto L82
        L76:
            if (r1 == 0) goto L81
            boolean r6 = r1.isRecycled()
            if (r6 != 0) goto L81
            r1.recycle()
        L81:
            throw r0
        L82:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: a.a.a.a.e.h.a(java.lang.String):java.lang.String");
    }

    public void a(int i, Object obj) {
        throw null;
    }

    public final boolean a(Uri uri) {
        int i;
        Intent intent;
        if (uri == null) {
            intent = new Intent("android.intent.action.GET_CONTENT", (Uri) null);
            intent.addCategory("android.intent.category.OPENABLE");
            intent.setDataAndType(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, UrlHttpUtil.FILE_TYPE_IMAGE);
            i = 1;
        } else {
            Intent intent2 = new Intent("android.media.action.IMAGE_CAPTURE");
            intent2.putExtra("output", uri);
            i = 2;
            intent = intent2;
        }
        this.d = 1;
        Activity activity = this.f1112a;
        if (activity != null || (activity = this.b) != null) {
            activity.startActivityForResult(Intent.createChooser(intent, "选择文件"), i);
        }
        return true;
    }
}
