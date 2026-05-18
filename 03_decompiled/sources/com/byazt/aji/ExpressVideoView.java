package com.byazt.aji;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.byazt.iv.tp;
import com.byazt.sq.NativeVideoTsView;
import com.byazt.tmb.ez;
import com.byazt.tmb.zw;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_DROP_FRAME, 1405})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ExpressVideoView extends NativeVideoTsView implements View.OnClickListener {
    public boolean i;
    public ImageView ix;
    public boolean jf;
    public boolean p;
    public int st;

    public ExpressVideoView(Context context, zw zwVar, String str, boolean z) {
        super(context, zwVar, false, false, str, false, false);
        this.jf = false;
        if ("draw_ad".equals(str)) {
            this.jf = true;
        }
        this.i = z;
        setOnClickListener(this);
        setNeedNativeVideoPlayBtnVisible(false);
    }

    private void dm() {
        tp.st((View) this.m, 0);
        tp.st((View) this.v, 0);
        tp.st((View) this.t, 8);
    }

    private void i() {
        sl();
        RelativeLayout relativeLayout = this.m;
        if (relativeLayout != null) {
            if (relativeLayout.getVisibility() == 0) {
                return;
            }
            com.byazt.va.ix.st(ez.ix(this.k)).to(this.v);
            st(this.v, ez.ix(this.k));
        }
        dm();
    }

    public boolean A_() {
        com.byazt.r.l lVar = this.eb;
        return (lVar == null || lVar.iy() == null || !this.eb.iy().isPlaying()) ? false : true;
    }

    public com.byazt.r.l getVideoController() {
        return this.eb;
    }

    @Override // com.byazt.sq.NativeVideoTsView
    public void ix() {
        if (this.jf) {
            super.ix(this.st);
        }
    }

    public void l() {
        ImageView imageView = this.t;
        if (imageView != null) {
            tp.st((View) imageView, 8);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ImageView imageView = this.sl;
        if (imageView != null && imageView.getVisibility() == 0) {
            tp.eb(this.m);
        }
        ix(this.st);
    }

    @Override // com.byazt.sq.NativeVideoTsView, android.view.View
    public void onWindowFocusChanged(boolean z) {
        ImageView imageView = this.sl;
        if (imageView == null || imageView.getVisibility() != 0) {
            super.onWindowFocusChanged(z);
        } else {
            i();
        }
    }

    @Override // com.byazt.sq.NativeVideoTsView, android.view.View
    public void onWindowVisibilityChanged(int i) {
        ImageView imageView = this.sl;
        if (imageView == null || imageView.getVisibility() != 0) {
            super.onWindowVisibilityChanged(i);
        } else {
            i();
        }
    }

    public void re() {
        ImageView imageView = this.sl;
        if (imageView != null) {
            tp.st((View) imageView, 8);
        }
    }

    public void setCanInterruptVideoPlay(boolean z) {
        this.jf = z;
    }

    public void setPauseIcon(boolean z) {
        if (this.ix == null) {
            this.ix = new ImageView(getContext());
            if (com.byazt.hv.dm.iy().tp() != null) {
                this.ix.setImageBitmap(com.byazt.hv.dm.iy().tp());
            } else {
                com.byazt.hd.i.st(com.byazt.hv.jf.getContext(), "tt_new_play_video", this.ix);
            }
            this.ix.setScaleType(ImageView.ScaleType.FIT_XY);
            int l = tp.l(getContext(), this.e);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(l, l);
            layoutParams.gravity = 17;
            this.re.addView(this.ix, layoutParams);
        }
        if (z) {
            this.ix.setVisibility(0);
        } else {
            this.ix.setVisibility(8);
        }
    }

    public void setShouldCheckNetChange(boolean z) {
        com.byazt.r.l lVar = this.eb;
        if (lVar != null) {
            lVar.eb(z);
        }
    }

    public void setShowAdInteractionView(boolean z) {
        com.byazt.r.ix f;
        com.byazt.r.l lVar = this.eb;
        if (lVar == null || (f = lVar.f()) == null) {
            return;
        }
        f.st(z);
    }

    public void setVideoPlayStatus(int i) {
        this.st = i;
    }

    @Override // com.byazt.sq.NativeVideoTsView
    public com.byazt.r.l st(Context context, ViewGroup viewGroup, zw zwVar, String str, boolean z, boolean z2, boolean z3) {
        return this.i ? new com.byazt.sq.l(context, viewGroup, zwVar, str, z, z2, z3) : super.st(context, viewGroup, zwVar, str, z, z2, z3);
    }

    public void y_() {
        ImageView imageView = this.t;
        if (imageView != null) {
            tp.st((View) imageView, 0);
        }
    }

    public void z_() {
        sl();
        tp.st((View) this.m, 0);
    }

    public void ix(boolean z) {
        this.p = z;
    }

    @Override // com.byazt.sq.NativeVideoTsView
    public void st(boolean z) {
        if (this.p) {
            super.st(z);
        }
    }
}
