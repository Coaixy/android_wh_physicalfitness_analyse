package com.tianmu.c.b.d.h.a;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import com.tianmu.TianmuSDK;
import com.tianmu.biz.widget.AdTargetView;
import com.tianmu.c.b.d.f.c.f;
import com.tianmu.config.ImageLoader;
import java.util.Random;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class b extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    protected ViewGroup f10555a;
    protected ImageView b;
    protected AdTargetView c;
    protected ImageView d;
    private com.tianmu.listener.b e;
    private String f;
    private String g;
    private String[] h;

    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final String f10556a;
        final b b;

        public a(b bVar, String str) {
            this.b = bVar;
            this.f10556a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            ImageLoader imageLoader = TianmuSDK.getInstance().getImageLoader();
            Context context = this.b.b.getContext();
            String str = this.f10556a;
            b bVar = this.b;
            imageLoader.loadImage(context, str, bVar.b, bVar.e);
        }
    }

    /* renamed from: com.tianmu.c.b.d.h.a.b$b, reason: collision with other inner class name */
    public class ViewOnAttachStateChangeListenerC1080b implements View.OnAttachStateChangeListener {

        /* renamed from: a, reason: collision with root package name */
        final String f10557a;
        final b b;

        /* renamed from: com.tianmu.c.b.d.h.a.b$b$a */
        public class a implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final ViewOnAttachStateChangeListenerC1080b f10558a;

            public a(ViewOnAttachStateChangeListenerC1080b viewOnAttachStateChangeListenerC1080b) {
                this.f10558a = viewOnAttachStateChangeListenerC1080b;
            }

            @Override // java.lang.Runnable
            public void run() {
                ImageLoader imageLoader = TianmuSDK.getInstance().getImageLoader();
                Context context = this.f10558a.b.b.getContext();
                ViewOnAttachStateChangeListenerC1080b viewOnAttachStateChangeListenerC1080b = this.f10558a;
                String str = viewOnAttachStateChangeListenerC1080b.f10557a;
                b bVar = viewOnAttachStateChangeListenerC1080b.b;
                imageLoader.loadImage(context, str, bVar.b, bVar.e);
            }
        }

        public ViewOnAttachStateChangeListenerC1080b(b bVar, String str) {
            this.b = bVar;
            this.f10557a = str;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.b.b.removeOnAttachStateChangeListener(this);
            this.b.b.post(new a(this));
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    public b(Context context) {
        super(context);
        this.h = new String[]{"限时红包雨来了，立刻领!", "点击查看您可能感兴趣的特别内容", "真香警告！", "今日推荐→", "免费福利多多查看领取", "不试不知，一试上头", "建议看一眼，反正不花钱", "精彩多多点击立可看", "现在知道还不晚，原来这么多人早就偷偷用上了", "品质生活，轻松拥有！"};
        a();
    }

    public static b a(Context context, int i, com.tianmu.listener.b bVar) {
        b cVar = i == 1 ? new c(context) : i == 2 ? new e(context) : i == 3 ? new d(context) : i == 4 ? new com.tianmu.c.b.d.h.a.a(context) : new c(context);
        cVar.a(bVar);
        return cVar;
    }

    private String getRandomContent() {
        return this.h[new Random().nextInt(this.h.length)];
    }

    public abstract void a();

    public void b() {
    }

    public abstract View getClickView();

    public ImageView getCloseView() {
        return this.d;
    }

    public String getContent() {
        return !TextUtils.isEmpty(this.g) ? this.g : !TextUtils.isEmpty(this.f) ? this.f : getRandomContent();
    }

    public abstract View getView();

    public void setAdTargetViewLongClickListener(View.OnLongClickListener onLongClickListener) {
        AdTargetView adTargetView;
        if (onLongClickListener == null || (adTargetView = this.c) == null) {
            return;
        }
        adTargetView.setOnLongClickListener(onLongClickListener);
    }

    public void setColorString(String str) {
    }

    public void setContainerPadding(com.tianmu.c.b.d.f.c.e eVar) {
    }

    public void setContainerRadius(f fVar) {
    }

    public void setHideBackground(boolean z) {
    }

    public void setImagePadding(int i) {
    }

    public void setTextAutoScroll(boolean z) {
    }

    public void b(int i, int i2, boolean z) {
    }

    public void a(float f, String str, boolean z, boolean z2, com.tianmu.c.b.d.f.c.e eVar) {
    }

    public void a(int i, int i2) {
    }

    public void a(int i, int i2, boolean z) {
    }

    public void a(com.tianmu.listener.b bVar) {
        this.e = bVar;
    }

    public void a(String str, String str2, String str3, String str4, String str5, String str6) {
        this.f = str2;
        this.g = str3;
        if (this.b != null && !TextUtils.isEmpty(str)) {
            if (ViewCompat.isAttachedToWindow(this.b)) {
                this.b.post(new a(this, str));
            } else {
                this.b.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC1080b(this, str));
            }
        }
        AdTargetView adTargetView = this.c;
        if (adTargetView != null) {
            adTargetView.setText(str4);
        }
    }
}
