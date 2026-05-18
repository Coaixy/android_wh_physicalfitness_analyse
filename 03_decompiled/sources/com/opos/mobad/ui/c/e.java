package com.opos.mobad.ui.c;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.opos.mobad.cmn.func.b.h;
import com.opos.mobad.d.a;
import com.opos.mobad.template.a;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class e {

    public interface a {
        boolean a();
    }

    public interface b {
        void a(Bitmap bitmap);
    }

    public static final void a(final String str, String str2, int i, int i2, com.opos.mobad.d.a aVar, final ViewGroup viewGroup, a.InterfaceC0977a interfaceC0977a, a aVar2) {
        if (TextUtils.isEmpty(str) || aVar == null || viewGroup == null) {
            return;
        }
        viewGroup.setTag(str);
        a(str, str2, Integer.valueOf(i), Integer.valueOf(i2), aVar, interfaceC0977a, new b() { // from class: com.opos.mobad.ui.c.e.2
            @Override // com.opos.mobad.ui.c.e.b
            public void a(Bitmap bitmap) {
                BitmapDrawable a2;
                Object tag = viewGroup.getTag();
                if (tag instanceof String) {
                    String str3 = (String) tag;
                    if (TextUtils.isEmpty(str3) || !str3.equals(str) || (a2 = h.a(viewGroup.getContext(), bitmap)) == null) {
                        return;
                    }
                    h.a(viewGroup, a2);
                }
            }
        }, aVar2);
    }

    public static final void a(final String str, String str2, int i, int i2, com.opos.mobad.d.a aVar, final ImageView imageView, a.InterfaceC0977a interfaceC0977a, a aVar2) {
        if (TextUtils.isEmpty(str) || aVar == null || imageView == null) {
            return;
        }
        imageView.setTag(str);
        a(str, str2, Integer.valueOf(i), Integer.valueOf(i2), aVar, interfaceC0977a, new b() { // from class: com.opos.mobad.ui.c.e.1
            @Override // com.opos.mobad.ui.c.e.b
            public void a(Bitmap bitmap) {
                Object tag = imageView.getTag();
                if (tag instanceof String) {
                    String str3 = (String) tag;
                    if (TextUtils.isEmpty(str3) || !str3.equals(str)) {
                        return;
                    }
                    imageView.setImageBitmap(bitmap);
                    imageView.setVisibility(0);
                }
            }
        }, aVar2);
    }

    public static final void a(String str, String str2, int i, int i2, com.opos.mobad.d.a aVar, a.InterfaceC0977a interfaceC0977a, b bVar, a aVar2) {
        a(str, str2, Integer.valueOf(i), Integer.valueOf(i2), aVar, interfaceC0977a, bVar, aVar2);
    }

    private static final void a(String str, String str2, Integer num, Integer num2, com.opos.mobad.d.a aVar, final a.InterfaceC0977a interfaceC0977a, final b bVar, final a aVar2) {
        if (TextUtils.isEmpty(str) || aVar == null) {
            return;
        }
        a.InterfaceC0929a interfaceC0929a = new a.InterfaceC0929a() { // from class: com.opos.mobad.ui.c.e.3
            @Override // com.opos.mobad.d.a.InterfaceC0929a
            public void a(int i, final Bitmap bitmap) {
                a.InterfaceC0977a interfaceC0977a2;
                a aVar3 = a.this;
                if (aVar3 == null || !aVar3.a()) {
                    if (i == 0 || i == 1) {
                        if (i == 1 && (interfaceC0977a2 = interfaceC0977a) != null) {
                            interfaceC0977a2.c(i);
                        }
                        com.opos.mobad.d.c.c.a(new Runnable() { // from class: com.opos.mobad.ui.c.e.3.1
                            @Override // java.lang.Runnable
                            public void run() {
                                Bitmap bitmap2;
                                a aVar4 = a.this;
                                if ((aVar4 != null && aVar4.a()) || (bitmap2 = bitmap) == null || bitmap2.isRecycled()) {
                                    return;
                                }
                                bVar.a(bitmap);
                            }
                        });
                        return;
                    }
                    a.InterfaceC0977a interfaceC0977a3 = interfaceC0977a;
                    if (interfaceC0977a3 != null) {
                        interfaceC0977a3.c(i);
                    }
                }
            }
        };
        if (num == null || num2 == null) {
            aVar.a(str, str2, interfaceC0929a);
        } else {
            aVar.a(str, str2, num.intValue(), num2.intValue(), interfaceC0929a);
        }
    }
}
