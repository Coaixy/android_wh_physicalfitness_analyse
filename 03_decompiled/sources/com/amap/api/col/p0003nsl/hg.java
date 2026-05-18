package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.drawable.PictureDrawable;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import com.alibaba.idst.nui.FileUtil;
import com.autonavi.ae.svg.SVG;
import com.autonavi.base.ae.gmap.AMapAppRequestParam;
import com.autonavi.base.ae.gmap.AMapAppResourceItem;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class hg {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.InputStream] */
    public static AMapAppResourceItem a(Context context, AMapAppRequestParam aMapAppRequestParam) {
        InputStream inputStream;
        String substring;
        float f;
        Bitmap bitmap;
        ?? r0 = 0;
        try {
        } catch (Throwable th) {
            th = th;
            r0 = aMapAppRequestParam;
        }
        try {
            try {
                int lastIndexOf = aMapAppRequestParam.getUrl().lastIndexOf("/") + 1;
                int lastIndexOf2 = aMapAppRequestParam.getUrl().lastIndexOf(FileUtil.FILE_EXTENSION_SEPARATOR);
                if (aMapAppRequestParam.getUrl().indexOf("horusAssets/cloudres") != -1) {
                    substring = "horus_" + aMapAppRequestParam.getUrl().substring(lastIndexOf, lastIndexOf2);
                } else {
                    substring = aMapAppRequestParam.getUrl().substring(lastIndexOf, lastIndexOf2);
                }
                f = 1.0f;
                if (aMapAppRequestParam.getResourceType() == 1) {
                    int identifier = ib.b(context).getIdentifier(substring, "drawable", il.f2771a ? "com.amap.api.navi" : context.getPackageName());
                    TypedValue typedValue = new TypedValue();
                    inputStream = ib.b(context).openRawResource(identifier, typedValue);
                    try {
                        bitmap = BitmapFactory.decodeStream(inputStream);
                        int i = typedValue.density;
                        if (i == 0) {
                            i = 160;
                        } else if (i == 65535) {
                            i = 0;
                        }
                        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                        int i2 = displayMetrics != null ? displayMetrics.densityDpi : 0;
                        if (i2 > 0 && i > 0) {
                            f = i2 / i;
                        }
                    } catch (Exception e) {
                        e = e;
                        e.printStackTrace();
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        return null;
                    }
                } else {
                    if (aMapAppRequestParam.getResourceType() == 2) {
                        SVG fromAsset = SVG.getFromAsset(context.getAssets(), "svg/" + substring + ".svg");
                        if (fromAsset != null) {
                            PictureDrawable pictureDrawable = new PictureDrawable(fromAsset.renderToPicture((int) fromAsset.getDocumentWidth(), (int) fromAsset.getDocumentHeight()));
                            bitmap = Bitmap.createBitmap(pictureDrawable.getIntrinsicWidth(), pictureDrawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
                            Canvas canvas = new Canvas(bitmap);
                            pictureDrawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                            pictureDrawable.draw(canvas);
                            inputStream = null;
                        }
                    }
                    inputStream = null;
                    bitmap = null;
                }
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        } catch (Exception e3) {
            e = e3;
            inputStream = null;
        } catch (Throwable th2) {
            th = th2;
            if (r0 != 0) {
                try {
                    r0.close();
                } catch (IOException e4) {
                    e4.printStackTrace();
                }
            }
            throw th;
        }
        if (bitmap == null) {
            if (inputStream != null) {
                inputStream.close();
            }
            return null;
        }
        ByteBuffer allocate = ByteBuffer.allocate(bitmap.getByteCount());
        bitmap.copyPixelsToBuffer(allocate);
        AMapAppResourceItem aMapAppResourceItem = new AMapAppResourceItem();
        aMapAppResourceItem.setData(allocate.array());
        aMapAppResourceItem.setImageWidth(bitmap.getWidth());
        aMapAppResourceItem.setImageHeight(bitmap.getHeight());
        aMapAppResourceItem.setSize(bitmap.getRowBytes() * bitmap.getHeight());
        aMapAppResourceItem.setPreAlpha(bitmap.hasAlpha());
        aMapAppResourceItem.setImageScale(f);
        aMapAppResourceItem.setResourceType(1);
        bitmap.recycle();
        allocate.clear();
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e5) {
                e5.printStackTrace();
            }
        }
        return aMapAppResourceItem;
    }
}
