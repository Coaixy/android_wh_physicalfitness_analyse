package com.kwad.components.core.innerEc.live.comment;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import com.kwad.components.core.innerEc.live.base.QLiveMessage;
import com.kwad.components.core.innerEc.live.i.f;
import com.kwad.components.core.innerEc.live.widget.m;
import com.kwad.sdk.R;
import com.kwad.sdk.core.c.b;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {
    public static CharSequence a(Context context, QLiveMessage qLiveMessage) {
        m mVar = new m(context, new SpannableStringBuilder());
        if (!TextUtils.isEmpty(qLiveMessage.user.userName)) {
            m.a a2 = f.a(qLiveMessage.user.userName + "：", context);
            a2.ba(R.color.ksad_color_FFDA73);
            mVar.a(a2);
        }
        m.a a3 = f.a(qLiveMessage.content, context);
        a3.ba(TextUtils.isEmpty(qLiveMessage.user.userName) ? R.color.ksad_color_FFDA73 : R.color.ksad_color_FEFEFE);
        mVar.a(a3);
        return com.kwad.components.core.innerEc.f.a(b.LQ().getApplication(), mVar.th(), com.kwad.sdk.c.a.a.a(context, 10.0f));
    }
}
