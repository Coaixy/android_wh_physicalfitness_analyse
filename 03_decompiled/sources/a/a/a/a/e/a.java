package a.a.a.a.e;

import android.graphics.Rect;
import android.view.ViewTreeObserver;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class a implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f1107a;

    public a(b bVar) {
        this.f1107a = bVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        b bVar = this.f1107a;
        bVar.getClass();
        Rect rect = new Rect();
        bVar.f1108a.getWindowVisibleDisplayFrame(rect);
        int i = rect.bottom;
        if (i != bVar.b) {
            if (i < bVar.f1108a.getHeight()) {
                bVar.a(i);
            } else {
                bVar.a(-1);
            }
            bVar.b = i;
        }
    }
}
