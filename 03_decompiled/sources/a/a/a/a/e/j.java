package a.a.a.a.e;

import a.a.a.a.e.k;
import android.annotation.TargetApi;
import android.app.Activity;
import android.net.Uri;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.hjq.permissions.Permission;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class j extends WebChromeClient {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f1114a;
    public final /* synthetic */ k b;

    public j(k kVar, String str) {
        this.b = kVar;
        this.f1114a = str;
    }

    @Override // android.webkit.WebChromeClient
    @TargetApi(21)
    public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        k kVar = this.b;
        kVar.h = new k.a(null, valueCallback);
        int i = kVar.e;
        int i2 = kVar.f;
        Activity activity = kVar.b;
        if (activity != null) {
            if (i >= 0 && i <= 2) {
                kVar.e = i;
            }
            if (i2 >= 0 && i2 <= 1) {
                kVar.f = i2;
            }
            kVar.c = null;
            kVar.d = 0;
            int i3 = kVar.e;
            if (i3 == 2) {
                kVar.d = 0;
                a.a.a.a.f.b bVar = new a.a.a.a.f.b(kVar.b, new f(kVar), false);
                bVar.setOnDismissListener(new g(kVar));
                bVar.show();
            } else if (i3 == 1) {
                if (ContextCompat.checkSelfPermission(activity, Permission.CAMERA) != 0) {
                    ActivityCompat.requestPermissions(kVar.b, new String[]{Permission.CAMERA}, 101);
                } else {
                    e.a(kVar.f1112a);
                }
            } else if (i3 == 0) {
                kVar.a((Uri) null);
            }
        }
        return true;
    }
}
