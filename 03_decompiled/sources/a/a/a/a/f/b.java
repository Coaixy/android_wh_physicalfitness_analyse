package a.a.a.a.f;

import a.a.a.a.e.d;
import a.a.a.a.e.f;
import a.a.a.a.e.h;
import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.hjq.permissions.Permission;
import com.lufunds.sdk.asset.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class b extends a.a.a.a.f.a implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public a f1116a;
    public TextView b;
    public TextView c;

    public static abstract class a {
    }

    public b(Context context, a aVar, boolean z) {
        super(context, z);
        this.f1116a = aVar;
    }

    @Override // a.a.a.a.f.a
    public View a(LayoutInflater layoutInflater, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.view_popupwindow_bottom_photo, (ViewGroup) null);
        this.b = (TextView) inflate.findViewById(R.id.tv_gallery);
        TextView textView = (TextView) inflate.findViewById(R.id.tv_camera);
        this.c = textView;
        textView.setOnClickListener(this);
        this.b.setOnClickListener(this);
        inflate.findViewById(R.id.tv_cancel).setOnClickListener(this);
        return inflate;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.tv_camera) {
            f fVar = (f) this.f1116a;
            int checkSelfPermission = ContextCompat.checkSelfPermission(fVar.f1110a.b, Permission.CAMERA);
            h hVar = fVar.f1110a;
            if (checkSelfPermission != 0) {
                hVar.d = 1;
                ActivityCompat.requestPermissions(hVar.b, new String[]{Permission.CAMERA}, 102);
            } else {
                Uri a2 = d.a(a.a.a.a.b.a.f1088a.getApplicationContext());
                hVar.c = a2;
                hVar.a(a2);
            }
        } else if (id == R.id.tv_gallery) {
            ((f) this.f1116a).f1110a.a((Uri) null);
        } else if (id == R.id.tv_cancel) {
            this.f1116a.getClass();
        }
        cancel();
    }
}
