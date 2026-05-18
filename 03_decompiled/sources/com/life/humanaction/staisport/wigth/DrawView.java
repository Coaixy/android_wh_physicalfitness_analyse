package com.life.humanaction.staisport.wigth;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.View;
import com.life.humanaction.staisport.utils.BodyPart;
import com.life.humanaction.staisport.utils.STLine;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class DrawView extends View {
    private static String TAG = "DrawView";
    private int GREENLINE;
    private int REDCOLOR;
    private int YELLOWDOT;
    private Pair[] bodyJoints;
    private final List<STLine> bodyLines;
    private Paint error_key_paint;
    private Paint error_line_paint;
    private final Map<Integer, Integer> error_points;
    private boolean feedbackStat;
    private int imageH;
    private int imageW;
    private boolean isFeet;
    private boolean isHands;
    public float[] keyPointsScore;
    private Paint key_paint;
    private Paint line_paint;
    private Paint line_point_paint;
    private final Object mLock;
    private Paint paintFace;
    private ArrayList<STLine> point_lines_error_list;
    private ArrayList<PointF> points_error_list;
    private final List<PointF> points_list;

    public DrawView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.feedbackStat = true;
        this.key_paint = new Paint();
        this.line_paint = new Paint();
        this.line_point_paint = new Paint();
        this.error_key_paint = new Paint();
        this.error_line_paint = new Paint();
        this.points_error_list = new ArrayList<>();
        this.point_lines_error_list = new ArrayList<>();
        this.points_list = Collections.synchronizedList(new ArrayList());
        this.bodyLines = Collections.synchronizedList(new ArrayList());
        this.error_points = Collections.synchronizedMap(new HashMap());
        this.mLock = new Object();
        this.YELLOWDOT = Color.parseColor("#EC9131");
        this.GREENLINE = Color.parseColor("#24D0A2");
        this.REDCOLOR = Color.parseColor("#DC143C");
        this.imageW = 0;
        this.imageH = 0;
        this.isHands = false;
        this.isFeet = false;
        BodyPart bodyPart = BodyPart.HEAD_TOP;
        BodyPart bodyPart2 = BodyPart.HADN_BOTTOM;
        Pair pair = new Pair(bodyPart, bodyPart2);
        BodyPart bodyPart3 = BodyPart.LEFT_SHOULDER;
        Pair pair2 = new Pair(bodyPart2, bodyPart3);
        BodyPart bodyPart4 = BodyPart.RIGHT_SHOULDER;
        Pair pair3 = new Pair(bodyPart2, bodyPart4);
        BodyPart bodyPart5 = BodyPart.LEFT_ELBOW;
        Pair pair4 = new Pair(bodyPart3, bodyPart5);
        Pair pair5 = new Pair(bodyPart5, BodyPart.LEFT_WRIST);
        BodyPart bodyPart6 = BodyPart.RIGHT_ELBOW;
        Pair pair6 = new Pair(bodyPart4, bodyPart6);
        Pair pair7 = new Pair(bodyPart6, BodyPart.RIGHT_WRIST);
        Pair pair8 = new Pair(bodyPart3, bodyPart4);
        BodyPart bodyPart7 = BodyPart.LEFT_HIP;
        Pair pair9 = new Pair(bodyPart3, bodyPart7);
        BodyPart bodyPart8 = BodyPart.RIGHT_HIP;
        Pair pair10 = new Pair(bodyPart4, bodyPart8);
        Pair pair11 = new Pair(bodyPart7, bodyPart8);
        BodyPart bodyPart9 = BodyPart.LEFT_KNEE;
        Pair pair12 = new Pair(bodyPart7, bodyPart9);
        Pair pair13 = new Pair(bodyPart9, BodyPart.LEFT_ANKLE);
        BodyPart bodyPart10 = BodyPart.RIGHT_KNEE;
        this.bodyJoints = new Pair[]{pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, pair10, pair11, pair12, pair13, new Pair(bodyPart8, bodyPart10), new Pair(bodyPart10, BodyPart.RIGHT_ANKLE)};
        this.key_paint.setColor(this.YELLOWDOT);
        Paint paint = this.key_paint;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        this.key_paint.setStrokeWidth(30.0f);
        this.line_paint.setColor(this.GREENLINE);
        this.line_paint.setStyle(style);
        this.line_paint.setStrokeWidth(10.0f);
        this.line_point_paint.setColor(this.YELLOWDOT);
        this.line_point_paint.setStyle(style);
        this.line_point_paint.setStrokeWidth(30.0f);
        this.error_key_paint.setStyle(style);
        this.error_key_paint.setStrokeWidth(30.0f);
        this.error_line_paint.setStyle(style);
        this.error_line_paint.setStrokeWidth(10.0f);
        if (this.feedbackStat) {
            this.error_key_paint.setColor(this.REDCOLOR);
            this.error_line_paint.setColor(this.REDCOLOR);
        } else {
            this.error_key_paint.setColor(this.YELLOWDOT);
            this.error_line_paint.setColor(this.GREENLINE);
        }
        Paint paint2 = new Paint();
        this.paintFace = paint2;
        paint2.setColor(this.YELLOWDOT);
        this.paintFace.setStyle(Paint.Style.FILL);
        this.paintFace.setStrokeWidth(4.0f);
        this.paintFace.setAntiAlias(true);
        setWillNotDraw(false);
    }

    public void addObjectRect(ArrayList<PointF> arrayList, float[] fArr, int i) {
        synchronized (this.mLock) {
            try {
                this.bodyLines.clear();
                this.points_list.clear();
                if (arrayList != null) {
                    this.points_list.addAll(arrayList);
                }
                this.keyPointsScore = fArr != null ? (float[]) fArr.clone() : null;
                if (arrayList.size() == 14 && arrayList.size() == fArr.length) {
                    this.bodyLines.add(new STLine(arrayList.get(0), arrayList.get(1), fArr[0], fArr[1], this.error_points.get(0) != null));
                    this.bodyLines.add(new STLine(arrayList.get(2), arrayList.get(4), fArr[2], fArr[4], this.error_points.get(1) != null));
                    this.bodyLines.add(new STLine(arrayList.get(4), arrayList.get(6), fArr[4], fArr[6], this.error_points.get(2) != null));
                    this.bodyLines.add(new STLine(arrayList.get(3), arrayList.get(5), fArr[3], fArr[5], this.error_points.get(3) != null));
                    this.bodyLines.add(new STLine(arrayList.get(5), arrayList.get(7), fArr[5], fArr[7], this.error_points.get(4) != null));
                    this.bodyLines.add(new STLine(arrayList.get(8), arrayList.get(9), fArr[8], fArr[9], this.error_points.get(5) != null));
                    this.bodyLines.add(new STLine(arrayList.get(8), arrayList.get(10), fArr[8], fArr[10], this.error_points.get(6) != null));
                    this.bodyLines.add(new STLine(arrayList.get(10), arrayList.get(12), fArr[10], fArr[12], this.error_points.get(7) != null));
                    this.bodyLines.add(new STLine(arrayList.get(9), arrayList.get(11), fArr[9], fArr[11], this.error_points.get(8) != null));
                    this.bodyLines.add(new STLine(arrayList.get(11), arrayList.get(13), fArr[11], fArr[13], this.error_points.get(9) != null));
                    this.bodyLines.add(new STLine(arrayList.get(2), arrayList.get(3), fArr[2], fArr[3], this.error_points.get(10) != null));
                    this.bodyLines.add(new STLine(arrayList.get(2), arrayList.get(8), fArr[2], fArr[8], this.error_points.get(11) != null));
                    this.bodyLines.add(new STLine(arrayList.get(3), arrayList.get(9), fArr[3], fArr[9], this.error_points.get(12) != null));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        postInvalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        ArrayList<STLine> arrayList;
        ArrayList arrayList2;
        float[] fArr;
        if (canvas == null) {
            return;
        }
        synchronized (this.mLock) {
            try {
                arrayList = new ArrayList(this.bodyLines);
                arrayList2 = new ArrayList(this.points_list);
                float[] fArr2 = this.keyPointsScore;
                fArr = fArr2 != null ? (float[]) fArr2.clone() : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!arrayList.isEmpty() && fArr != null) {
            for (STLine sTLine : arrayList) {
                if (sTLine.startPointVisiable > 0.4f && sTLine.endPointVisiable > 0.4f) {
                    canvas.drawLine(sTLine.getStartPoint().x, sTLine.getStartPoint().y, sTLine.getEndPoint().x, sTLine.getEndPoint().y, sTLine.isDiscoloration() ? this.error_line_paint : this.line_paint);
                }
            }
        }
        if (arrayList2.size() > 0) {
            for (int i = 0; i < arrayList2.size(); i++) {
                if (fArr[i] > 0.4f) {
                    canvas.drawCircle(((PointF) arrayList2.get(i)).x, ((PointF) arrayList2.get(i)).y, 10.0f, this.key_paint);
                }
            }
        }
        if (this.points_error_list.size() > 0) {
            for (int i2 = 0; i2 < this.points_error_list.size(); i2++) {
                if (fArr[i2] > 0.4f) {
                    canvas.drawCircle(this.points_error_list.get(i2).x, this.points_error_list.get(i2).y, 10.0f, this.error_key_paint);
                }
            }
        }
    }

    public void restCanvas() {
        synchronized (this.mLock) {
            try {
                if (this.points_list.size() > 0 && this.bodyLines.size() > 0) {
                    this.points_list.clear();
                    this.bodyLines.clear();
                    this.points_error_list.clear();
                    this.point_lines_error_list.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        postInvalidate();
    }

    public void setHasMapColor(HashMap<Integer, Integer> hashMap) {
        synchronized (this.mLock) {
            try {
                this.error_points.clear();
                if (hashMap != null) {
                    this.error_points.putAll(hashMap);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void setLineColor(boolean z, boolean z2) {
        this.isHands = z;
        this.isFeet = z2;
        invalidate();
    }
}
