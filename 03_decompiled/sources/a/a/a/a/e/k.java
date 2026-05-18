package a.a.a.a.e;

import android.app.Activity;
import android.net.Uri;
import android.webkit.ValueCallback;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class k extends h {
    public a h;

    public static class a implements ValueCallback<Uri> {

        /* renamed from: a, reason: collision with root package name */
        public ValueCallback<Uri[]> f1115a;

        public a(ValueCallback<Uri> valueCallback, ValueCallback<Uri[]> valueCallback2) {
            this.f1115a = valueCallback2;
        }

        @Override // android.webkit.ValueCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onReceiveValue(Uri uri) {
            ValueCallback<Uri[]> valueCallback = this.f1115a;
            if (valueCallback != null) {
                valueCallback.onReceiveValue(new Uri[]{uri});
            }
        }
    }

    public k(Activity activity) {
        super(activity);
    }

    @Override // a.a.a.a.e.h
    public void a(int i, Object obj) {
        if (i == 1) {
            String.valueOf(obj);
        }
        a aVar = this.h;
        if (aVar != null) {
            ValueCallback<Uri[]> valueCallback = aVar.f1115a;
            if (valueCallback != null) {
                valueCallback.onReceiveValue(null);
            }
            this.h = null;
        }
    }
}
