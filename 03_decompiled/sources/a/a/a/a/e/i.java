package a.a.a.a.e;

import android.os.AsyncTask;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class i extends AsyncTask<Void, Void, String> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f1113a;
    public final /* synthetic */ k b;

    public i(k kVar, String str) {
        this.b = kVar;
        this.f1113a = str;
    }

    @Override // android.os.AsyncTask
    public String doInBackground(Void[] voidArr) {
        try {
            String a2 = this.b.a(this.f1113a);
            if (!a.a.a.a.b.d.b((CharSequence) a2)) {
                return a2;
            }
            return "data:image/jpeg;base64," + a2;
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(String str) {
        String str2 = str;
        this.b.a(a.a.a.a.b.d.a((CharSequence) str2) ? 2 : 1, str2);
    }
}
