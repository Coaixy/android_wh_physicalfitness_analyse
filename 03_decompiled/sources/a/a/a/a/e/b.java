package a.a.a.a.e;

import android.view.ViewGroup;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public ViewGroup f1108a;
    public int b;

    public final void a(int i) {
        int childCount = this.f1108a.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            this.f1108a.getChildAt(i2).getLayoutParams().height = i;
        }
        this.f1108a.requestLayout();
    }
}
