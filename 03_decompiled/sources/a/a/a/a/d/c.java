package a.a.a.a.d;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.IOException;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class c implements Callback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f1097a;
    public final /* synthetic */ e b;

    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Bitmap f1098a;

        public a(Bitmap bitmap) {
            this.f1098a = bitmap;
        }

        @Override // java.lang.Runnable
        public void run() {
            b bVar = c.this.f1097a;
            Bitmap bitmap = this.f1098a;
            a.a.a.a.c.b bVar2 = (a.a.a.a.c.b) bVar;
            int measuredWidth = bVar2.f1095a.m.getMeasuredWidth();
            int measuredHeight = bVar2.f1095a.m.getMeasuredHeight();
            if (bitmap.getWidth() != measuredWidth || bitmap.getHeight() != measuredHeight) {
                bitmap = Bitmap.createScaledBitmap(bitmap, measuredWidth, measuredHeight, true);
            }
            bVar2.f1095a.c.setImageBitmap(bitmap);
        }
    }

    public c(e eVar, b bVar) {
        this.b = eVar;
        this.f1097a = bVar;
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
        a.a.a.a.b.d.a("DownloadImage", "Failed to download image:" + iOException);
        e.a(this.b, this.f1097a);
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        if (!response.isSuccessful()) {
            e.a(this.b, this.f1097a);
            throw new IOException("Unexpected code " + response);
        }
        if (response.body() == null) {
            e.a(this.b, this.f1097a);
            return;
        }
        byte[] bytes = response.body().bytes();
        Bitmap decodeByteArray = BitmapFactory.decodeByteArray(bytes, 0, bytes.length);
        if (this.f1097a != null) {
            this.b.d.post(new a(decodeByteArray));
        }
    }
}
