package com.life.humanaction.staisport.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicYuvToRGB;
import android.renderscript.Type;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class NV21ToBitmap {
    private Type.Builder rgbaType;
    private RenderScript rs;
    private ScriptIntrinsicYuvToRGB yuvToRgbIntrinsic;
    private Type.Builder yuvType;

    public NV21ToBitmap(Context context) {
        RenderScript create = RenderScript.create(context);
        this.rs = create;
        this.yuvToRgbIntrinsic = ScriptIntrinsicYuvToRGB.create(create, Element.U8_4(create));
        RenderScript renderScript = this.rs;
        this.yuvType = new Type.Builder(renderScript, Element.U8(renderScript));
        RenderScript renderScript2 = this.rs;
        this.rgbaType = new Type.Builder(renderScript2, Element.RGBA_8888(renderScript2));
    }

    public Bitmap nv21ToBitmap(byte[] bArr, int i, int i2) {
        this.yuvType.setX(bArr.length);
        Allocation createTyped = Allocation.createTyped(this.rs, this.yuvType.create(), 1);
        createTyped.copyFrom(bArr);
        this.rgbaType.setX(i).setY(i2);
        Allocation createTyped2 = Allocation.createTyped(this.rs, this.rgbaType.create(), 1);
        this.yuvToRgbIntrinsic.setInput(createTyped);
        this.yuvToRgbIntrinsic.forEach(createTyped2);
        Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        createTyped2.copyTo(createBitmap);
        return createBitmap;
    }
}
