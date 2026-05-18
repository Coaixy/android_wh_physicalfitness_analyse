package com.byazt.gx;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ImageDecoder;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.widget.ImageView;
import com.byazt.gnl.st;
import com.byazt.hd.ax;
import com.byazt.hd.v;
import com.byazt.hv.jf;
import com.byazt.iv.g;
import com.byazt.mr.e;
import com.byazt.mr.x;
import com.byazt.tmb.vu;
import com.byazt.zp.GifView;
import defpackage.oO00o00;
import defpackage.oO00o000;
import java.io.File;
import java.io.FileOutputStream;
import java.util.Arrays;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 685, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class k implements com.byazt.gnl.st {

    public interface st {
        void st(Drawable drawable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Drawable l(byte[] bArr) {
        FileOutputStream fileOutputStream;
        ImageDecoder.Source createSource;
        Drawable decodeDrawable;
        try {
            boolean l = com.byazt.zq.ix.l();
            File ix = com.byazt.hd.mi.ix(jf.getContext(), l, l ? "UGEN_GIF_AD_CACHE/" : "/UGEN_GIF_CACHE/", "TT_UGEN_GIF_FILE");
            fileOutputStream = new FileOutputStream(ix);
            try {
                fileOutputStream.write(bArr, 0, bArr.length);
                if (Build.VERSION.SDK_INT < 28) {
                    BitmapDrawable bitmapDrawable = new BitmapDrawable(jf.getContext().getResources(), BitmapFactory.decodeByteArray(bArr, 0, bArr.length));
                    try {
                        fileOutputStream.close();
                    } catch (Throwable unused) {
                    }
                    return bitmapDrawable;
                }
                createSource = ImageDecoder.createSource(ix);
                decodeDrawable = ImageDecoder.decodeDrawable(createSource);
                try {
                    fileOutputStream.close();
                } catch (Throwable unused2) {
                }
                return decodeDrawable;
            } catch (Throwable th) {
                th = th;
                try {
                    ax.l("ImageLoaderProvider", "GifView  getSourceByFile fail : ", th);
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable unused3) {
                        }
                    }
                    return null;
                } catch (Throwable th2) {
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable unused4) {
                        }
                    }
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream = null;
        }
    }

    public void ix(com.byazt.pvb.ax axVar, String str, final st.InterfaceC0162st interfaceC0162st) {
        com.byazt.mr.ax type = com.byazt.va.ix.st(str).type(1);
        st(axVar, type, str);
        type.to(new x() { // from class: com.byazt.gx.k.3
            @Override // com.byazt.mr.x
            public void onFailed(int i, String str2, Throwable th) {
                st.InterfaceC0162st interfaceC0162st2 = interfaceC0162st;
                if (interfaceC0162st2 != null) {
                    interfaceC0162st2.st(null);
                }
            }

            @Override // com.byazt.mr.x
            public void onSuccess(e eVar) {
                if (eVar == null) {
                    interfaceC0162st.st(null);
                    return;
                }
                st.InterfaceC0162st interfaceC0162st2 = interfaceC0162st;
                if (interfaceC0162st2 == null) {
                    interfaceC0162st2.st(null);
                    return;
                }
                if (eVar.getResult() instanceof Bitmap) {
                    interfaceC0162st.st((Bitmap) eVar.getResult());
                } else if (eVar.getResult() instanceof byte[]) {
                    try {
                        interfaceC0162st.st(BitmapFactory.decodeByteArray((byte[]) eVar.getResult(), 0, ((byte[]) eVar.getResult()).length));
                    } catch (Throwable unused) {
                    }
                }
            }
        });
    }

    @Override // com.byazt.gnl.st
    public void st(com.byazt.pvb.ax axVar, String str, ImageView imageView, st.InterfaceC0162st interfaceC0162st) {
        if (imageView instanceof GifView) {
            final GifView gifView = (GifView) imageView;
            gifView.setAdjustViewBounds(true);
            gifView.setBackgroundColor(0);
            com.byazt.va.ix.st(str).type(3).config(Bitmap.Config.RGB_565).to(new x() { // from class: com.byazt.gx.k.1
                @Override // com.byazt.mr.x
                public void onFailed(int i, String str2, Throwable th) {
                }

                @Override // com.byazt.mr.x
                public void onSuccess(e eVar) {
                    try {
                        Object result = eVar.getResult();
                        if (!(result instanceof byte[])) {
                            if (result instanceof Bitmap) {
                                gifView.setImageBitmap((Bitmap) result);
                            }
                        } else if (!eVar.isGif()) {
                            gifView.setImageDrawable(g.st((byte[]) result, 0));
                        } else {
                            gifView.st((byte[]) result, false);
                            gifView.setRepeatConfig(true);
                            gifView.ix();
                        }
                    } catch (Throwable th) {
                        onFailed(1002, "", th);
                    }
                }
            });
            return;
        }
        com.byazt.mr.ax st2 = com.byazt.va.ix.st(str);
        st(axVar, st2, str);
        st2.to(imageView);
    }

    public boolean ix(byte[] bArr) {
        return TextUtils.equals("png", v.st(Arrays.copyOfRange(bArr, 0, v.st()))) && com.byazt.qh.re.st(bArr);
    }

    @Override // com.byazt.gnl.st
    public void st(com.byazt.pvb.ax axVar, String str, final ImageView imageView, int i, int i2, st.InterfaceC0162st interfaceC0162st) {
        com.byazt.mr.ax type = com.byazt.va.ix.st(str).type(3);
        st(axVar, type, str);
        type.to(new x() { // from class: com.byazt.gx.k.2
            @Override // com.byazt.mr.x
            public void onFailed(int i3, String str2, Throwable th) {
            }

            @Override // com.byazt.mr.x
            public void onSuccess(final e eVar) {
                if (imageView.isAttachedToWindow()) {
                    k.this.st(eVar, imageView);
                } else {
                    imageView.post(new Runnable() { // from class: com.byazt.gx.k.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                            k.this.st(eVar, imageView);
                        }
                    });
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(e eVar, ImageView imageView) {
        Object result = eVar.getResult();
        if (result instanceof byte[]) {
            if (!eVar.isGif()) {
                byte[] bArr = (byte[]) result;
                if (!ix(bArr)) {
                    if (st(bArr)) {
                        com.byazt.qh.re.st(imageView, bArr, imageView.getWidth(), imageView.getHeight());
                        return;
                    }
                    int st2 = vu.st(imageView.getWidth(), imageView.getHeight());
                    Bitmap st3 = new com.byazt.cq.st(imageView.getWidth(), imageView.getHeight(), imageView.getScaleType(), Bitmap.Config.RGB_565, imageView.getWidth() / st2, imageView.getHeight() / st2).st(bArr);
                    if (st3 != null) {
                        imageView.setImageBitmap(st3);
                        return;
                    }
                    return;
                }
            }
            if (Build.VERSION.SDK_INT <= 30) {
                st((byte[]) result, imageView);
                return;
            } else {
                com.byazt.qh.re.st(imageView, (byte[]) result, imageView.getWidth(), imageView.getHeight());
                return;
            }
        }
        if (result instanceof Bitmap) {
            imageView.setImageBitmap((Bitmap) result);
        }
    }

    @Override // com.byazt.gnl.st
    public void st(com.byazt.pvb.ax axVar, String str, st.InterfaceC0162st interfaceC0162st) {
        ix(axVar, str, interfaceC0162st);
    }

    private void st(com.byazt.pvb.ax axVar, com.byazt.mr.ax axVar2, String str) {
        Map<String, Object> ix;
        if (axVar == null || (ix = axVar.ix()) == null) {
            return;
        }
        Object obj = ix.get("image_info");
        if (obj instanceof Map) {
            axVar2.key((String) ((Map) obj).get(str));
        }
        String str2 = (String) ix.get("cache_dir");
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        axVar2.cacheDir(str2);
    }

    private void st(byte[] bArr, final ImageView imageView) {
        try {
            ax.k("ImageLoaderProvider", "load animation image");
            st(bArr, new st() { // from class: com.byazt.gx.k.4
                @Override // com.byazt.gx.k.st
                public void st(final Drawable drawable) {
                    com.byazt.nf.mi.st(new Runnable() { // from class: com.byazt.gx.k.4.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (Build.VERSION.SDK_INT >= 28 && oO00o000.OooO00o(drawable)) {
                                oO00o00.OooO00o(drawable).start();
                            }
                            imageView.setImageDrawable(drawable);
                        }
                    });
                }
            });
        } catch (Exception e) {
            ax.st(e);
        }
    }

    private void st(final byte[] bArr, final st stVar) {
        com.byazt.id.mi.ix(new com.byazt.id.lg("csj_animation_drawable") { // from class: com.byazt.gx.k.5
            @Override // java.lang.Runnable
            public void run() {
                Drawable l = k.this.l(bArr);
                st stVar2 = stVar;
                if (stVar2 != null) {
                    stVar2.st(l);
                }
            }
        });
    }

    public boolean st(byte[] bArr) {
        return com.byazt.qh.re.st(bArr, 0);
    }
}
