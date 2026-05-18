package com.byazt.zp;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Shader;
import android.view.View;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED, 1771})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class BookPageView extends View {
    public Point eb;
    public Paint ix;
    public Point k;
    public Point l;
    public Point mi;
    public Point re;
    public Paint st;

    public BookPageView(Context context) {
        super(context);
        this.st = new Paint();
        this.ix = new Paint();
        this.l = new Point();
        this.k = new Point();
        this.eb = new Point();
        this.re = new Point();
        this.mi = new Point();
        this.st.setColor(-16711936);
        this.st.setTextSize(25.0f);
        post(new Runnable() { // from class: com.byazt.zp.BookPageView.1
            @Override // java.lang.Runnable
            public void run() {
                BookPageView.this.l.x = r0.getWidth() - 10;
                BookPageView.this.l.y = r0.getHeight() - 10;
                BookPageView.this.ix.setShader(new LinearGradient(0.0f, 0.0f, BookPageView.this.getWidth(), BookPageView.this.getHeight(), -7829368, -12303292, Shader.TileMode.MIRROR));
                BookPageView.this.ix.setStyle(Paint.Style.FILL_AND_STROKE);
                BookPageView.this.ix.setStrokeWidth(6.0f);
                BookPageView.this.ix.setShadowLayer(10.0f, 5.0f, 5.0f, -1);
            }
        });
    }

    public Path getFilterAreaPath() {
        Path path = new Path();
        Point point = this.k;
        path.moveTo(point.x, point.y);
        Point point2 = this.re;
        path.lineTo(point2.x, point2.y);
        Point point3 = this.mi;
        path.lineTo(point3.x, point3.y);
        path.close();
        return path;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        st();
        Path path = new Path();
        Point point = this.re;
        path.moveTo(point.x, point.y);
        Point point2 = this.l;
        path.lineTo(point2.x, point2.y);
        Point point3 = this.mi;
        path.lineTo(point3.x, point3.y);
        path.close();
        canvas.drawPath(path, this.ix);
    }

    public void st(Point point) {
        Point point2 = this.l;
        point2.x = point.x;
        point2.y = point.y;
        invalidate();
    }

    private void st() {
        this.k.x = getWidth();
        this.k.y = getHeight();
        Point point = this.eb;
        Point point2 = this.l;
        int i = point2.x;
        Point point3 = this.k;
        int i2 = (i + point3.x) / 2;
        point.x = i2;
        int i3 = (point2.y + point3.y) / 2;
        point.y = i3;
        Point point4 = this.re;
        int i4 = point3.y;
        point4.x = i2 - (((i4 - i3) * (i4 - i3)) / (point3.x - i2));
        point4.y = i4;
        Point point5 = this.mi;
        point5.x = point3.x;
        int i5 = point.y;
        int i6 = point3.x;
        int i7 = point.x;
        point5.y = i5 - (((i6 - i7) * (i6 - i7)) / (point3.y - i5));
    }
}
