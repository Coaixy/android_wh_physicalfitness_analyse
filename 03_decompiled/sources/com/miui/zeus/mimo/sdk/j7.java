package com.miui.zeus.mimo.sdk;

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import com.miui.zeus.mimo.sdk.click.ClickAreaType;
import com.miui.zeus.mimo.sdk.view.component.RootICP;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class j7 extends RootICP {

    /* renamed from: a, reason: collision with root package name */
    public int f6766a;
    public int b;
    public int c;
    public ValueAnimator d;
    public c[] e;
    public final List<b> f;
    public d g;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            j7.a(j7.this);
        }
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public c f6768a;
        public ImageView b;
        public int c;
        public int d;
        public int e;
        public int f;
    }

    public static class c {

        /* renamed from: a, reason: collision with root package name */
        public int f6769a;
        public String b;
    }

    public interface d {
        void a(ClickAreaType clickAreaType, i6 i6Var);
    }

    public j7(Context context, AttributeSet attributeSet) {
        this(context, null, -1);
    }

    private int getRandomWH() {
        int[] iArr = {240, 180};
        int width = getParent() instanceof View ? ((View) getParent()).getWidth() : 0;
        int[] copyOf = Arrays.copyOf(iArr, 2);
        if (width > 0 && width < 1080) {
            double d2 = width / 1080.0d;
            for (int i = 0; i < 2; i++) {
                int i2 = iArr[i];
                copyOf[i] = Math.max((int) (i2 * d2), i2 / 2);
            }
        }
        return copyOf[new Random().nextInt(2)];
    }

    private int getTotalTranslation() {
        if (this.f.size() <= 0) {
            return this.b;
        }
        return Math.abs(this.f.get(r0.size() - 1).d);
    }

    public void a() {
        post(new a());
    }

    public void b() {
        ValueAnimator valueAnimator = this.d;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.d;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.d.removeAllUpdateListeners();
            this.d.removeAllListeners();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (size <= 0 || size2 <= 0) {
            return;
        }
        this.f6766a = size;
        this.b = size2;
    }

    public void setDuration(int i) {
        if (i <= 0) {
            i = 5000;
        }
        this.c = i;
    }

    public void setImages(List<String> list) {
        if (list == null || list.size() <= 0) {
            list = new ArrayList<>();
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (!TextUtils.isEmpty(str)) {
                arrayList.add(str);
            }
        }
        this.e = new c[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            c cVar = new c();
            cVar.f6769a = i;
            cVar.b = (String) arrayList.get(i);
            this.e[i] = cVar;
        }
    }

    public void setRedPacketItemClickListener(d dVar) {
        this.g = dVar;
    }

    public j7(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.c = 5000;
        this.f = new ArrayList();
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x011d, code lost:
    
        if (r5 == r6.f6768a.f6769a) goto L56;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void a(com.miui.zeus.mimo.sdk.j7 r15) {
        /*
            Method dump skipped, instructions count: 520
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miui.zeus.mimo.sdk.j7.a(com.miui.zeus.mimo.sdk.j7):void");
    }
}
