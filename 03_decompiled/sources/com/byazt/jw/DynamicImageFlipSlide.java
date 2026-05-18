package com.byazt.jw;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import com.byazt.fg.ek;
import com.byazt.ft.dm;
import com.byazt.ty.v;
import com.byazt.zp.ImageFlipSlideGroup;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 54, 1634})
@SuppressLint({"ViewConstructor"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class DynamicImageFlipSlide extends DynamicImageView {
    public final ix ix;
    public final ImageFlipSlideGroup st;

    public interface ix {
        void st(st stVar);
    }

    public interface st {
        void st();
    }

    public DynamicImageFlipSlide(Context context, DynamicRootView dynamicRootView, dm dmVar) {
        super(context, dynamicRootView, dmVar);
        this.ix = new ix() { // from class: com.byazt.jw.DynamicImageFlipSlide.1
            @Override // com.byazt.jw.DynamicImageFlipSlide.ix
            public void st(st stVar) {
                if (DynamicImageFlipSlide.this.st != null) {
                    DynamicImageFlipSlide.this.st.st(stVar);
                }
            }
        };
        ImageFlipSlideGroup imageFlipSlideGroup = new ImageFlipSlideGroup(getContext(), TextUtils.equals(getDynamicLayoutBrickValue().fq(), "slide"));
        this.st = imageFlipSlideGroup;
        addView(imageFlipSlideGroup, getWidgetLayoutParams());
    }

    @Override // com.byazt.jw.DynamicImageView, com.byazt.jw.DynamicBaseWidgetImp, com.byazt.jw.k
    public boolean dm() {
        super.dm();
        this.st.st(this.sl.v(), ix(this.sl.v()));
        this.st.ix(this.sl.gh(), ix(this.sl.gh()));
        this.st.setFilterColors(this.sl.jn());
        this.st.l();
        return true;
    }

    @Override // com.byazt.jw.DynamicBaseWidget
    public com.byazt.qf.st getDynamicClickListener() {
        com.byazt.qf.st dynamicClickListener = this.ax.getDynamicClickListener();
        return this.sl.ez() ? new l(dynamicClickListener, this.ix) : dynamicClickListener;
    }

    @Override // com.byazt.jw.DynamicImageView, com.byazt.jw.DynamicBaseWidgetImp, com.byazt.jw.DynamicBaseWidget, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.st.st();
    }

    @Override // com.byazt.jw.DynamicImageView, com.byazt.jw.DynamicBaseWidgetImp, com.byazt.jw.DynamicBaseWidget, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.st.ix();
    }

    @com.byazt.od.st(st = {0, 1, 54, 2139})
    public static class l implements View.OnClickListener, View.OnTouchListener, com.byazt.qf.st {
        public ix ix;
        public com.byazt.qf.st st;

        public l(com.byazt.qf.st stVar, ix ixVar) {
            this.st = stVar;
            this.ix = ixVar;
        }

        @Override // com.byazt.qf.st
        public void ix(View view) {
            com.byazt.qf.st stVar = this.st;
            if (stVar != null) {
                stVar.ix(view);
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(final View view) {
            ix ixVar = this.ix;
            if (ixVar != null) {
                ixVar.st(new st() { // from class: com.byazt.jw.DynamicImageFlipSlide.l.1
                    @Override // com.byazt.jw.DynamicImageFlipSlide.st
                    public void st() {
                        com.byazt.qf.st stVar = l.this.st;
                        if (stVar instanceof View.OnClickListener) {
                            ((View.OnClickListener) stVar).onClick(view);
                        }
                    }
                });
                return;
            }
            com.byazt.qf.st stVar = this.st;
            if (stVar instanceof View.OnClickListener) {
                ((View.OnClickListener) stVar).onClick(view);
            }
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            com.byazt.qf.st stVar = this.st;
            if (stVar instanceof View.OnTouchListener) {
                return ((View.OnTouchListener) stVar).onTouch(view, motionEvent);
            }
            return false;
        }

        @Override // com.byazt.qf.st
        public void st(View view) {
            com.byazt.qf.st stVar = this.st;
            if (stVar != null) {
                stVar.st(view);
            }
        }

        @Override // com.byazt.qf.st
        public void st(v vVar) {
            com.byazt.qf.st stVar = this.st;
            if (stVar != null) {
                stVar.st(vVar);
            }
        }

        @Override // com.byazt.qf.st
        public void st(boolean z, ek ekVar) {
            com.byazt.qf.st stVar = this.st;
            if (stVar != null) {
                stVar.st(z, ekVar);
            }
        }

        @Override // com.byazt.qf.st
        public void st(JSONObject jSONObject) {
            com.byazt.qf.st stVar = this.st;
            if (stVar != null) {
                stVar.st(jSONObject);
            }
        }
    }
}
