package com.miui.zeus.mimo.sdk.view.component;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.miui.zeus.mimo.sdk.a0;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.click.ClickAreaType;
import com.miui.zeus.mimo.sdk.l6;
import com.miui.zeus.mimo.sdk.p8;
import com.miui.zeus.mimo.sdk.r3;
import com.miui.zeus.mimo.sdk.y7;
import com.miui.zeus.mimo.sdk.z7;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class ImageICP extends ImageView implements y7 {

    /* renamed from: a, reason: collision with root package name */
    public ClickAreaType f6958a;
    public boolean b;

    public class a implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ z7 f6959a;

        public a(z7 z7Var) {
            this.f6959a = z7Var;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f6959a.onClick(view, ImageICP.this.getClickAreaType());
        }
    }

    public class b implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ z7 f6960a;

        public b(z7 z7Var) {
            this.f6960a = z7Var;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            z7 z7Var = this.f6960a;
            if (z7Var != null) {
                z7Var.onClick(view, ImageICP.this.getClickAreaType());
            }
        }
    }

    public class c extends CustomTarget<Bitmap> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ z7 f6961a;

        public c(z7 z7Var) {
            this.f6961a = z7Var;
        }

        @Override // com.bumptech.glide.request.target.Target
        public void onLoadCleared(@Nullable Drawable drawable) {
        }

        @Override // com.bumptech.glide.request.target.CustomTarget, com.bumptech.glide.request.target.Target
        public void onLoadFailed(@Nullable Drawable drawable) {
            ImageICP.this.a((Bitmap) null, true, this.f6961a);
        }

        @Override // com.bumptech.glide.request.target.Target
        public void onResourceReady(@NonNull Object obj, @Nullable Transition transition) {
            ImageICP.this.a((Bitmap) obj, true, this.f6961a);
        }
    }

    public ImageICP(Context context) {
        this(context, null);
    }

    public void a(String str, z7 z7Var, RequestListener<Drawable> requestListener) {
        a(str, requestListener);
        if (z7Var == null) {
            return;
        }
        setOnClickListener(new a(z7Var));
    }

    public ClickAreaType getClickAreaType() {
        return this.f6958a;
    }

    public void setClickAreaType(ClickAreaType clickAreaType) {
        this.f6958a = clickAreaType;
    }

    public ImageICP(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void a(String str, RequestListener<Drawable> requestListener) {
        Glide.with(p8.f6839a).load(str).addListener(requestListener).into(this);
    }

    public ImageICP(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f6958a = ClickAreaType.TYPE_PICTURE;
        this.b = false;
        if (attributeSet != null) {
            try {
                TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a0.T3);
                this.b = obtainStyledAttributes.getBoolean(a0.D, false);
                obtainStyledAttributes.recycle();
            } catch (Exception unused) {
            }
        }
    }

    public void a(Bitmap bitmap, boolean z, z7 z7Var) {
        if (z) {
            Glide.with(p8.f6839a).load(bitmap).error((Drawable) new ColorDrawable(-16777216)).transform(new l6(25, 8, true, this.b)).into(this);
        } else {
            setImageBitmap(bitmap);
        }
        setOnClickListener(new b(z7Var));
    }

    public void a(MimoAdInfo mimoAdInfo, r3 r3Var, z7 z7Var) {
        String f = TextUtils.isEmpty(mimoAdInfo.c(r3Var)) ? mimoAdInfo.f() : mimoAdInfo.c(r3Var);
        if (!com.miui.zeus.mimo.sdk.b.g(f) || r3Var.getVideoBitmap() == null) {
            Glide.with(p8.f6839a).asBitmap().load(f).into((RequestBuilder<Bitmap>) new c(z7Var));
        } else {
            a(r3Var.getVideoBitmap(), true, z7Var);
        }
    }

    public void a(String str, z7 z7Var) {
        a(str, (RequestListener<Drawable>) null);
        if (z7Var == null) {
            return;
        }
        setOnClickListener(new a(z7Var));
    }
}
