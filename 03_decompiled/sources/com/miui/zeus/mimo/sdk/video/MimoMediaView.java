package com.miui.zeus.mimo.sdk.video;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.google.android.exoplayer2.audio.SilenceSkippingAudioProcessor;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.mimo.sdk.a0;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.click.ClickAreaType;
import com.miui.zeus.mimo.sdk.m;
import com.miui.zeus.mimo.sdk.o8;
import com.miui.zeus.mimo.sdk.p8;
import com.miui.zeus.mimo.sdk.r3;
import com.miui.zeus.mimo.sdk.track.info.AdEvent;
import com.miui.zeus.mimo.sdk.view.component.ImageICP;
import com.miui.zeus.mimo.sdk.w6;
import com.miui.zeus.mimo.sdk.x6;
import com.miui.zeus.mimo.sdk.y6;
import com.miui.zeus.mimo.sdk.z6;
import com.miui.zeus.mimo.sdk.z7;
import ijiami_1011.s.s.s;
import java.io.File;
import java.util.Iterator;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class MimoMediaView extends BaseVideoAdView {
    public ImageICP A;
    public ClickAreaType B;
    public View v;
    public TextureVideoView w;
    public ImageICP x;
    public ProgressBar y;
    public FrameLayout z;

    public class a implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ z7 f6916a;

        public a(z7 z7Var) {
            this.f6916a = z7Var;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            z7 z7Var = this.f6916a;
            if (z7Var != null) {
                z7Var.onClick(view, MimoMediaView.this.B);
            }
        }
    }

    public class b implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ z7 f6917a;

        public b(MimoMediaView mimoMediaView, z7 z7Var) {
            this.f6917a = z7Var;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            z7 z7Var = this.f6917a;
            if (z7Var != null) {
                z7Var.onClick(view, ClickAreaType.TYPE_OTHER);
            }
        }
    }

    public class c implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ z7 f6918a;

        public c(MimoMediaView mimoMediaView, z7 z7Var) {
            this.f6918a = z7Var;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            z7 z7Var = this.f6918a;
            if (z7Var != null) {
                z7Var.onClick(view, ClickAreaType.TYPE_PICTURE);
            }
        }
    }

    public MimoMediaView(Context context) {
        super(context);
        this.B = ClickAreaType.TYPE_VIDEO;
    }

    public void a(int i) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        if (i == 2) {
            layoutParams.width = -2;
            layoutParams.height = -1;
        } else {
            layoutParams.width = -1;
            layoutParams.height = -2;
        }
        this.b.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.z.getLayoutParams();
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.x.getLayoutParams();
        if (i == 2) {
            layoutParams2.width = -2;
            layoutParams2.height = -1;
            layoutParams3.width = -2;
            layoutParams3.height = -1;
        } else {
            layoutParams2.width = -1;
            layoutParams2.height = -2;
            layoutParams3.width = -1;
            layoutParams3.height = -2;
        }
        this.x.setLayoutParams(layoutParams3);
        this.z.setLayoutParams(layoutParams2);
    }

    @Override // com.miui.zeus.mimo.sdk.video.BaseVideoAdView
    public void b(Context context) {
        View inflate = LayoutInflater.from(context).inflate(a0.N3, (ViewGroup) this, true);
        this.v = inflate;
        this.w = (TextureVideoView) inflate.findViewById(a0.b5);
        this.y = (ProgressBar) this.v.findViewById(a0.A2);
        this.x = (ImageICP) this.v.findViewById(a0.M);
        this.z = (FrameLayout) this.v.findViewById(a0.X0);
        this.A = (ImageICP) this.v.findViewById(a0.f1);
    }

    @Override // com.miui.zeus.mimo.sdk.video.BaseVideoAdView
    public ImageICP getBackgroundImageView() {
        return this.x;
    }

    @Override // com.miui.zeus.mimo.sdk.video.BaseVideoAdView
    public TextureVideoView getTextureVideoView() {
        return this.w;
    }

    public FrameLayout getVideoLayout() {
        return this.z;
    }

    public void setBackgroundImage(Bitmap bitmap) {
        ImageICP imageICP = this.x;
        if (imageICP != null) {
            imageICP.setImageBitmap(bitmap);
            this.x.setVisibility(0);
            m.a(s.d(new byte[]{117, 92, 11, 9, 9, 94, 55, 12, 86, 85, 88, 48, 95, 86, 17}, "63fdf0"), s.d(new byte[]{SignedBytes.MAX_POWER_OF_TWO, 91, 85, 82, 12, Ascii.DC4, Ascii.ETB, 12, 87, 71, Ascii.ETB, 4, 87, 81, 90, 80, 17, 91, Ascii.DC4, 11, 86, 16, 94, 11, 87, 85, 84, Ascii.ETB, 16, 92, 14, Ascii.DC2}, "6217c4"));
        }
    }

    public void setBackgroundScaleType(ImageView.ScaleType scaleType) {
        ImageICP imageICP = this.x;
        if (imageICP != null) {
            imageICP.setScaleType(scaleType);
        }
    }

    public void setCustomProgressView(ProgressBar progressBar) {
        if (progressBar == null) {
            return;
        }
        ProgressBar progressBar2 = this.y;
        if (progressBar2 != null) {
            progressBar2.setVisibility(8);
            removeView(this.y);
        }
        this.y = progressBar;
    }

    public void setProgress(int i) {
        ProgressBar progressBar = this.y;
        if (progressBar == null || progressBar.getVisibility() != 0) {
            return;
        }
        this.y.setProgress(i);
    }

    public void setProgressViewVisibility(int i) {
        ProgressBar progressBar = this.y;
        if (progressBar != null) {
            progressBar.setVisibility(i);
        }
    }

    public void setViewClickAreaType(ClickAreaType clickAreaType) {
        this.B = clickAreaType;
    }

    public MimoMediaView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.B = ClickAreaType.TYPE_VIDEO;
    }

    public MimoMediaView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.B = ClickAreaType.TYPE_VIDEO;
    }

    public void a(MimoAdInfo mimoAdInfo, r3 r3Var, z7 z7Var) {
        ImageICP imageICP;
        Uri uri;
        String str;
        if (r3Var != null) {
            m.a(BaseVideoAdView.u, s.d(new byte[]{Ascii.DC2, 0, 68, 120, 5, 40, 15, 3, 93}, "ae09aa"));
            if (z6.d == null) {
                synchronized (z6.class) {
                    try {
                        if (z6.d == null) {
                            z6.d = new z6();
                        }
                    } finally {
                    }
                }
            }
            boolean a2 = z6.d.a(mimoAdInfo);
            this.n = mimoAdInfo;
            mimoAdInfo.U = a2 ? String.valueOf(1) : String.valueOf(0);
            this.b.setUseXiaomiVideoPlayer(a2);
            this.o = mimoAdInfo.d(r3Var);
            if ((!this.n.p() && this.o == null) || this.n.r()) {
                this.f = true;
            }
            String c2 = com.miui.zeus.mimo.sdk.b.h(mimoAdInfo.c(r3Var)) ? mimoAdInfo.c(r3Var) : mimoAdInfo.f();
            if ((this.f || this.o == null) && c2 != null && (imageICP = this.c) != null) {
                imageICP.setVisibility(0);
                o8.d(new w6(this, c2));
            }
            if (this.f) {
                ImageICP imageICP2 = this.c;
                if (imageICP2 != null) {
                    imageICP2.setVisibility(0);
                }
                this.b.setVisibility(8);
                this.g = (int) SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US;
                Iterator<y6> it = this.d.iterator();
                while (it.hasNext()) {
                    it.next().onPicMode();
                }
                if (this.p) {
                    a(AdEvent.PIC_START);
                    removeCallbacks(this.t);
                    post(this.t);
                }
            } else {
                this.b.setVisibility(0);
                this.b.setShouldRequestAudioFocus(false);
                TextureVideoView textureVideoView = this.b;
                MimoAdInfo mimoAdInfo2 = this.n;
                mimoAdInfo2.getClass();
                File d = mimoAdInfo2.d(r3Var);
                if (d == null || !d.exists()) {
                    if (mimoAdInfo2.p()) {
                        str = mimoAdInfo2.B;
                        uri = Uri.parse(str);
                        textureVideoView.setData(uri);
                    } else {
                        uri = null;
                        textureVideoView.setData(uri);
                    }
                } else if (a2) {
                    str = d.getAbsolutePath();
                    uri = Uri.parse(str);
                    textureVideoView.setData(uri);
                } else {
                    uri = Uri.fromFile(d);
                    textureVideoView.setData(uri);
                }
            }
        }
        this.z.setOnClickListener(new a(z7Var));
        Bitmap videoBitmap = r3Var.getVideoBitmap();
        if (!this.f) {
            this.A.setClickAreaType(this.B);
        }
        if (videoBitmap != null) {
            this.A.a(videoBitmap, true, z7Var);
        } else if (getContext() != null) {
            String c3 = mimoAdInfo.c(r3Var);
            if (TextUtils.isEmpty(c3)) {
                c3 = mimoAdInfo.f();
            }
            if (com.miui.zeus.mimo.sdk.b.h(c3)) {
                Glide.with(p8.f6839a).asBitmap().load(c3).into((RequestBuilder<Bitmap>) new x6(this, z7Var));
            }
        }
        setOnClickListener(new b(this, z7Var));
        this.x.setOnClickListener(new c(this, z7Var));
        if (this.w.getVisibility() == 8) {
            this.z.setVisibility(8);
        }
    }
}
