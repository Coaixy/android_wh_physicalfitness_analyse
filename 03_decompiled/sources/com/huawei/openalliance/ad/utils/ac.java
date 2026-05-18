package com.huawei.openalliance.ad.utils;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import com.bumptech.glide.Registry;
import com.huawei.hms.ads.dd;
import com.huawei.hms.ads.dy;
import com.huawei.hms.ads.fh;
import com.huawei.openalliance.ad.beans.inner.SourceParam;
import com.huawei.openalliance.ad.constant.cf;
import com.huawei.openalliance.ad.ipc.CallResult;
import com.huawei.openalliance.ad.ipc.RemoteCallResultCallback;
import java.io.Closeable;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class ac {
    private static final String Code = "ImageUtil";
    private static final byte[] V = new byte[0];
    private static final Map<String, Set<aq>> I = new HashMap();

    private static Set<aq> B(String str) {
        return I.get(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void C(String str) {
        synchronized (V) {
            try {
                Set<aq> B = B(str);
                if (B != null) {
                    Iterator<aq> it = B.iterator();
                    while (it.hasNext()) {
                        it.next().Code();
                    }
                }
                Z(str);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static int Code(InputStream inputStream) {
        try {
            String Code2 = u.Code(inputStream);
            if (com.huawei.openalliance.ad.constant.x.aw.equals(Code2)) {
                return 4;
            }
            return Code2 != null ? 2 : 100;
        } catch (Resources.NotFoundException unused) {
            fh.Z(Code, "resId is not found");
            return 100;
        }
    }

    private static Pair<Drawable, String> I(BitmapFactory.Options options, String str, Context context) {
        String str2;
        BitmapDrawable bitmapDrawable = null;
        try {
            Bitmap decodeResource = BitmapFactory.decodeResource(context.getResources(), Integer.parseInt(str.substring(cf.RES.toString().length())), options);
            if (decodeResource == null) {
                fh.V(Code, "Image decode fail");
                at.Code(context).V((Integer) 0);
            }
            BitmapDrawable bitmapDrawable2 = new BitmapDrawable(context.getResources(), decodeResource);
            str2 = null;
            bitmapDrawable = bitmapDrawable2;
        } catch (Resources.NotFoundException e) {
            fh.I(Code, "loadImage " + e.getClass().getSimpleName());
            str2 = "loadResImg Resources.NotFoundException";
        } catch (NumberFormatException e2) {
            fh.I(Code, "loadImage " + e2.getClass().getSimpleName());
            str2 = "loadResImg NumberFormatException";
        }
        return new Pair<>(bitmapDrawable, str2);
    }

    private static Drawable S(String str) {
        return ab.Code().Code(ay.Code(str));
    }

    public static Bitmap V(Drawable drawable) {
        Bitmap Code2;
        if (drawable == null || (Code2 = Code(drawable)) == null) {
            return null;
        }
        Matrix matrix = new Matrix();
        matrix.postScale(-1.0f, 1.0f);
        return Bitmap.createBitmap(Code2, 0, 0, Code2.getWidth(), Code2.getHeight(), matrix, false);
    }

    private static void Z(String str) {
        synchronized (V) {
            try {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                I.remove(str);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static Bitmap Code(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            fh.V(Code, Registry.BUCKET_BITMAP_DRAWABLE);
            return ((BitmapDrawable) drawable).getBitmap();
        }
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicHeight <= 0) {
            intrinsicHeight = 1;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth > 0 ? intrinsicWidth : 1, intrinsicHeight, Bitmap.Config.ARGB_8888);
        Code(drawable, createBitmap);
        return createBitmap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean I(String str) {
        boolean containsKey;
        synchronized (V) {
            containsKey = I.containsKey(str);
        }
        return containsKey;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v5 */
    private static Pair<Drawable, String> V(BitmapFactory.Options options, String str, Context context) {
        InputStream inputStream;
        String str2;
        String substring = str.substring(cf.ASSET.toString().length());
        ?? r1 = 0;
        BitmapDrawable bitmapDrawable = null;
        try {
            try {
                inputStream = context.getAssets().open(substring);
                try {
                    Bitmap decodeStream = BitmapFactory.decodeStream(inputStream, null, options);
                    if (decodeStream == null) {
                        fh.V(Code, "Image decode fail");
                        at.Code(context).V((Integer) 0);
                    }
                    BitmapDrawable bitmapDrawable2 = new BitmapDrawable(context.getResources(), decodeStream);
                    bb.Code((Closeable) inputStream);
                    str2 = null;
                    bitmapDrawable = bitmapDrawable2;
                } catch (IOException e) {
                    e = e;
                    str2 = "loadAssetImg " + e.getClass().getSimpleName();
                    fh.I(Code, "lAI " + e.getClass().getSimpleName());
                    bb.Code((Closeable) inputStream);
                    return new Pair<>(bitmapDrawable, str2);
                }
            } catch (Throwable th) {
                th = th;
                r1 = substring;
                bb.Code((Closeable) r1);
                throw th;
            }
        } catch (IOException e2) {
            e = e2;
            inputStream = null;
        } catch (Throwable th2) {
            th = th2;
            bb.Code((Closeable) r1);
            throw th;
        }
        return new Pair<>(bitmapDrawable, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v11, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r7v13, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r7v16, types: [android.graphics.drawable.Drawable] */
    private static Pair<Drawable, String> Code(Context context, String str) {
        Object obj;
        Object obj2;
        BitmapFactory.Options options = new BitmapFactory.Options();
        Object obj3 = null;
        try {
            options.inJustDecodeBounds = false;
        } catch (OutOfMemoryError unused) {
        } catch (Throwable th) {
            th = th;
        }
        try {
        } catch (OutOfMemoryError unused2) {
            obj3 = str;
            fh.I(Code, "OOM read image");
            obj = obj3;
            obj3 = "OOM read image";
            return new Pair<>(obj, obj3);
        } catch (Throwable th2) {
            th = th2;
            obj3 = str;
            Object obj4 = "loadImageFromDisk " + th.getClass().getSimpleName();
            fh.I(Code, "loadImageFromDisk " + th.getClass().getSimpleName());
            Object obj5 = obj3;
            obj3 = obj4;
            obj = obj5;
            return new Pair<>(obj, obj3);
        }
        if (str.startsWith(cf.RES.toString())) {
            Pair<Drawable, String> I2 = I(options, str, context);
            ?? r7 = (Drawable) I2.first;
            obj2 = I2.second;
            str = r7;
        } else if (str.startsWith(cf.ASSET.toString())) {
            Pair<Drawable, String> V2 = V(options, str, context);
            ?? r72 = (Drawable) V2.first;
            obj2 = V2.second;
            str = r72;
        } else {
            if (!str.startsWith(cf.CONTENT.toString())) {
                Bitmap decodeFile = BitmapFactory.decodeFile(str, options);
                if (decodeFile == null) {
                    fh.V(Code, "Image decode fail");
                    at.Code(context).V((Integer) 0);
                }
                obj = new BitmapDrawable(context.getResources(), decodeFile);
                return new Pair<>(obj, obj3);
            }
            Pair<Drawable, String> Code2 = Code(options, str, context);
            ?? r73 = (Drawable) Code2.first;
            obj2 = Code2.second;
            str = r73;
        }
        obj3 = (String) obj2;
        obj = str;
        return new Pair<>(obj, obj3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void V(Context context, int i, SourceParam sourceParam, String str) {
        if (sourceParam == null || sourceParam.F() == null) {
            return;
        }
        dd.Code(context, i, str, sourceParam.F());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.io.Closeable] */
    private static Pair<Drawable, String> Code(BitmapFactory.Options options, String str, Context context) {
        ?? r9;
        InputStream inputStream;
        InputStream inputStream2;
        String str2;
        String str3;
        Uri parse;
        ContentResolver contentResolver;
        InputStream inputStream3 = null;
        try {
            try {
                parse = Uri.parse(str);
                contentResolver = context.getContentResolver();
                inputStream2 = contentResolver.openInputStream(parse);
            } catch (Throwable th) {
                th = th;
            }
            try {
                if (Code(inputStream2) == 4) {
                    Pair<Drawable, String> pair = new Pair<>(new dy(context, str), null);
                    bb.Code((Closeable) inputStream2);
                    bb.Code((Closeable) null);
                    return pair;
                }
                inputStream = contentResolver.openInputStream(parse);
                try {
                    Bitmap decodeStream = BitmapFactory.decodeStream(inputStream, null, options);
                    if (decodeStream == null) {
                        fh.V(Code, "Image decode fail");
                        at.Code(context).V((Integer) 0);
                    }
                    Pair<Drawable, String> pair2 = new Pair<>(new BitmapDrawable(context.getResources(), decodeStream), null);
                    bb.Code((Closeable) inputStream2);
                    bb.Code((Closeable) inputStream);
                    return pair2;
                } catch (FileNotFoundException e) {
                    e = e;
                    str2 = "loadFromProvider FileNotFoundException";
                    str3 = "lfP " + e.getClass().getSimpleName();
                    fh.I(Code, str3);
                    bb.Code((Closeable) inputStream2);
                    bb.Code((Closeable) inputStream);
                    return new Pair<>(null, str2);
                } catch (Exception e2) {
                    e = e2;
                    str2 = "loadFromProvider " + e.getClass().getSimpleName();
                    str3 = "lfP " + e.getClass().getSimpleName();
                    fh.I(Code, str3);
                    bb.Code((Closeable) inputStream2);
                    bb.Code((Closeable) inputStream);
                    return new Pair<>(null, str2);
                }
            } catch (FileNotFoundException e3) {
                e = e3;
                inputStream = null;
            } catch (Exception e4) {
                e = e4;
                inputStream = null;
            } catch (Throwable th2) {
                th = th2;
                str = null;
                inputStream3 = inputStream2;
                r9 = str;
                bb.Code((Closeable) inputStream3);
                bb.Code((Closeable) r9);
                throw th;
            }
        } catch (FileNotFoundException e5) {
            e = e5;
            inputStream = null;
            inputStream2 = null;
        } catch (Exception e6) {
            e = e6;
            inputStream = null;
            inputStream2 = null;
        } catch (Throwable th3) {
            th = th3;
            r9 = 0;
            bb.Code((Closeable) inputStream3);
            bb.Code((Closeable) r9);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void V(final Context context, final SourceParam sourceParam, String str, String str2) {
        if (!bc.B(sourceParam.B())) {
            C(sourceParam.B());
            V(context, 2, sourceParam, "fromNet url is not http | " + sourceParam.D());
            return;
        }
        fh.V(Code, "loadImageFromNet");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("content_id", str);
            jSONObject.put("slotid", str2);
            jSONObject.put("content", ad.V(sourceParam));
            com.huawei.openalliance.ad.ipc.g.V(context).Code(com.huawei.openalliance.ad.constant.s.L, jSONObject.toString(), new RemoteCallResultCallback<String>() { // from class: com.huawei.openalliance.ad.utils.ac.2
                @Override // com.huawei.openalliance.ad.ipc.RemoteCallResultCallback
                public void onRemoteCallResult(String str3, CallResult<String> callResult) {
                    Context applicationContext;
                    SourceParam sourceParam2;
                    String str4;
                    int i;
                    String data = callResult.getData();
                    fh.V(ac.Code, "get drawable from net, errorCode: %s filePath: %s", Integer.valueOf(callResult.getCode()), bl.Code(data));
                    if (data == null) {
                        ac.C(SourceParam.this.B());
                        applicationContext = context.getApplicationContext();
                        sourceParam2 = SourceParam.this;
                        str4 = "filepath is null";
                        i = 3;
                    } else {
                        if (ac.V(context.getApplicationContext(), SourceParam.this.B(), data, SourceParam.this)) {
                            return;
                        }
                        ac.C(SourceParam.this.B());
                        applicationContext = context.getApplicationContext();
                        sourceParam2 = SourceParam.this;
                        str4 = "image not download";
                        i = 4;
                    }
                    ac.V(applicationContext, i, sourceParam2, str4);
                }
            }, String.class);
        } catch (JSONException unused) {
            fh.I(Code, "loadImageInfo jsonex");
        }
    }

    public static void Code(Context context, SourceParam sourceParam, aq aqVar) {
        Code(context.getApplicationContext(), sourceParam, null, null, aqVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void V(String str, aq aqVar) {
        if (aqVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (V) {
            try {
                Map<String, Set<aq>> map = I;
                Set<aq> set = map.get(str);
                if (set == null) {
                    set = new HashSet<>();
                    map.put(str, set);
                }
                set.add(aqVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean V(Context context, String str, String str2, SourceParam sourceParam) {
        Integer c = at.Code(context).c();
        if (c != null) {
            sourceParam.V(c.intValue());
        }
        Drawable S = S(str);
        if (S != null) {
            fh.V(Code, "get drawable from cache");
            Code(str, S);
            return true;
        }
        if (bc.B(str2)) {
            return false;
        }
        Pair<Drawable, String> Code2 = Code(context, str2);
        Drawable drawable = (Drawable) Code2.first;
        sourceParam.Z((String) Code2.second);
        if (drawable == null) {
            return false;
        }
        fh.V(Code, "get drawable from disk");
        ab.Code().Code(ay.Code(str), drawable);
        Code(str, drawable);
        return true;
    }

    public static void Code(Context context, final SourceParam sourceParam, final String str, final String str2, final aq aqVar) {
        if (context != null) {
            context = context.getApplicationContext();
        }
        final Context context2 = context;
        if (sourceParam == null || sourceParam.B() == null) {
            aqVar.Code();
            V(context2, 1, sourceParam, "url is null");
            return;
        }
        fh.V(Code, "load: " + bl.Code(sourceParam.B()));
        i.I(new Runnable() { // from class: com.huawei.openalliance.ad.utils.ac.1
            @Override // java.lang.Runnable
            public void run() {
                synchronized (ac.V) {
                    try {
                        String B = SourceParam.this.B();
                        if (ac.I(B)) {
                            ac.V(B, aqVar);
                            return;
                        }
                        ac.V(B, aqVar);
                        if (ac.V(context2, SourceParam.this.B(), SourceParam.this.B(), SourceParam.this)) {
                            return;
                        }
                        i.V(new Runnable() { // from class: com.huawei.openalliance.ad.utils.ac.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                ac.V(context2, SourceParam.this, str, str2);
                            }
                        });
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        });
    }

    private static void Code(Drawable drawable, Bitmap bitmap) {
        Canvas canvas = new Canvas(bitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
    }

    private static void Code(String str, Drawable drawable) {
        synchronized (V) {
            try {
                Set<aq> B = B(str);
                if (B != null) {
                    Iterator<aq> it = B.iterator();
                    while (it.hasNext()) {
                        it.next().Code(str, drawable);
                    }
                }
                Z(str);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
