package a.a.a.a.e;

import android.content.DialogInterface;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class g implements DialogInterface.OnDismissListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f1111a;

    public g(h hVar) {
        this.f1111a = hVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        h hVar = this.f1111a;
        if (hVar.d == 0) {
            hVar.a(4, null);
        }
    }
}
