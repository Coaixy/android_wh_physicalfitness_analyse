package com.life.humanaction.staisport.utils;

import android.graphics.PointF;
import com.sensetime.stmobile.model.STAnimalFace;
import com.sensetime.stmobile.model.STHumanAction;
import com.sensetime.stmobile.model.STMobileBodyInfo;
import com.sensetime.stmobile.model.STMobileFaceInfo;
import com.sensetime.stmobile.model.STMobileHandInfo;
import com.sensetime.stmobile.model.STPoint;
import java.util.ArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class PointsUtils {
    public static float[] getAnimalKeyPoints(STAnimalFace sTAnimalFace, int i, int i2) {
        if (sTAnimalFace == null) {
            return null;
        }
        float[] fArr = new float[sTAnimalFace.getKey_points_count() * 2];
        for (int i3 = 0; i3 < sTAnimalFace.getKey_points_count(); i3++) {
            int i4 = i3 * 2;
            fArr[i4] = ((sTAnimalFace.getP_key_points()[i3].getX() / i) * 2.0f) - 1.0f;
            fArr[i4 + 1] = ((sTAnimalFace.getP_key_points()[i3].getY() / i2) * 2.0f) - 1.0f;
        }
        return fArr;
    }

    public static float[] getAnimalRectPoints(STAnimalFace sTAnimalFace, int i, int i2) {
        if (sTAnimalFace == null) {
            return null;
        }
        float f = i;
        float f2 = i2;
        return new float[]{((sTAnimalFace.getRect().convertToRect().left / f) * 2.0f) - 1.0f, ((sTAnimalFace.getRect().convertToRect().top / f2) * 2.0f) - 1.0f, ((sTAnimalFace.getRect().convertToRect().right / f) * 2.0f) - 1.0f, ((sTAnimalFace.getRect().convertToRect().top / f2) * 2.0f) - 1.0f, ((sTAnimalFace.getRect().convertToRect().right / f) * 2.0f) - 1.0f, ((sTAnimalFace.getRect().convertToRect().bottom / f2) * 2.0f) - 1.0f, ((sTAnimalFace.getRect().convertToRect().left / f) * 2.0f) - 1.0f, ((sTAnimalFace.getRect().convertToRect().bottom / f2) * 2.0f) - 1.0f};
    }

    public static float[] getBodyHandKeyPointsWithVisibles(STMobileBodyInfo sTMobileBodyInfo, int i, int i2) {
        if (sTMobileBodyInfo == null) {
            return null;
        }
        STPoint[] keyPoints = sTMobileBodyInfo.getKeyPoints();
        float[] keyPointsScore = sTMobileBodyInfo.getKeyPointsScore();
        ArrayList arrayList = new ArrayList();
        for (int i3 = 17; i3 < keyPoints.length; i3++) {
            if (keyPointsScore[i3] > 0.5f) {
                arrayList.add(new PointF(((keyPoints[i3].getX() / i) * 2.0f) - 1.0f, ((keyPoints[i3].getY() / i2) * 2.0f) - 1.0f));
            }
        }
        float[] fArr = new float[arrayList.size() * 2];
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            int i5 = i4 * 2;
            fArr[i5] = ((PointF) arrayList.get(i4)).x;
            fArr[i5 + 1] = ((PointF) arrayList.get(i4)).y;
        }
        return fArr;
    }

    public static float[] getBodyKeyPoints(STMobileBodyInfo sTMobileBodyInfo, int i, int i2) {
        if (sTMobileBodyInfo == null) {
            return null;
        }
        float[] fArr = new float[sTMobileBodyInfo.keyPointsCount * 2];
        for (int i3 = 0; i3 < sTMobileBodyInfo.keyPointsCount; i3++) {
            int i4 = i3 * 2;
            fArr[i4] = ((sTMobileBodyInfo.keyPoints[i3].getX() / i) * 2.0f) - 1.0f;
            fArr[i4 + 1] = ((sTMobileBodyInfo.keyPoints[i3].getY() / i2) * 2.0f) - 1.0f;
        }
        return fArr;
    }

    public static float[] getBodyKeyPointsWithVisibles(STMobileBodyInfo sTMobileBodyInfo, int i, int i2) {
        if (sTMobileBodyInfo == null) {
            return null;
        }
        STPoint[] keyPoints = sTMobileBodyInfo.getKeyPoints();
        float[] keyPointsScore = sTMobileBodyInfo.getKeyPointsScore();
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < keyPoints.length; i3++) {
            if (keyPointsScore[i3] > 0.3f) {
                arrayList.add(new PointF(((keyPoints[i3].getX() / i) * 2.0f) - 1.0f, ((keyPoints[i3].getY() / i2) * 2.0f) - 1.0f));
            }
        }
        float[] fArr = new float[arrayList.size() * 2];
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            int i5 = i4 * 2;
            fArr[i5] = ((PointF) arrayList.get(i4)).x;
            fArr[i5 + 1] = ((PointF) arrayList.get(i4)).y;
        }
        return fArr;
    }

    public static float[] getBodyLinesPoints(STMobileBodyInfo sTMobileBodyInfo, int i, int i2) {
        if (sTMobileBodyInfo == null) {
            return null;
        }
        STPoint[] sTPointArr = sTMobileBodyInfo.keyPoints;
        if (sTPointArr.length == 0) {
            return null;
        }
        float f = i;
        float f2 = i2;
        return new float[]{((sTPointArr[0].getX() / f) * 2.0f) - 1.0f, ((sTMobileBodyInfo.keyPoints[0].getY() / f2) * 2.0f) - 1.0f, ((sTMobileBodyInfo.keyPoints[1].getX() / f) * 2.0f) - 1.0f, ((sTMobileBodyInfo.keyPoints[1].getY() / f2) * 2.0f) - 1.0f, ((sTMobileBodyInfo.keyPoints[2].getX() / f) * 2.0f) - 1.0f, ((sTMobileBodyInfo.keyPoints[2].getY() / f2) * 2.0f) - 1.0f, ((sTMobileBodyInfo.keyPoints[4].getX() / f) * 2.0f) - 1.0f, ((sTMobileBodyInfo.keyPoints[4].getY() / f2) * 2.0f) - 1.0f, ((sTMobileBodyInfo.keyPoints[4].getX() / f) * 2.0f) - 1.0f, ((sTMobileBodyInfo.keyPoints[4].getY() / f2) * 2.0f) - 1.0f, ((sTMobileBodyInfo.keyPoints[6].getX() / f) * 2.0f) - 1.0f, ((sTMobileBodyInfo.keyPoints[6].getY() / f2) * 2.0f) - 1.0f, ((sTMobileBodyInfo.keyPoints[3].getX() / f) * 2.0f) - 1.0f, ((sTMobileBodyInfo.keyPoints[3].getY() / f2) * 2.0f) - 1.0f, ((sTMobileBodyInfo.keyPoints[5].getX() / f) * 2.0f) - 1.0f, ((sTMobileBodyInfo.keyPoints[5].getY() / f2) * 2.0f) - 1.0f, ((sTMobileBodyInfo.keyPoints[5].getX() / f) * 2.0f) - 1.0f, ((sTMobileBodyInfo.keyPoints[5].getY() / f2) * 2.0f) - 1.0f, ((sTMobileBodyInfo.keyPoints[7].getX() / f) * 2.0f) - 1.0f, ((sTMobileBodyInfo.keyPoints[7].getY() / f2) * 2.0f) - 1.0f, ((sTMobileBodyInfo.keyPoints[8].getX() / f) * 2.0f) - 1.0f, ((sTMobileBodyInfo.keyPoints[8].getY() / f2) * 2.0f) - 1.0f, ((sTMobileBodyInfo.keyPoints[9].getX() / f) * 2.0f) - 1.0f, ((sTMobileBodyInfo.keyPoints[9].getY() / f2) * 2.0f) - 1.0f, ((sTMobileBodyInfo.keyPoints[8].getX() / f) * 2.0f) - 1.0f, ((sTMobileBodyInfo.keyPoints[8].getY() / f2) * 2.0f) - 1.0f, ((sTMobileBodyInfo.keyPoints[10].getX() / f) * 2.0f) - 1.0f, ((sTMobileBodyInfo.keyPoints[10].getY() / f2) * 2.0f) - 1.0f, ((sTMobileBodyInfo.keyPoints[10].getX() / f) * 2.0f) - 1.0f, ((sTMobileBodyInfo.keyPoints[10].getY() / f2) * 2.0f) - 1.0f, ((sTMobileBodyInfo.keyPoints[12].getX() / f) * 2.0f) - 1.0f, ((sTMobileBodyInfo.keyPoints[12].getY() / f2) * 2.0f) - 1.0f, ((sTMobileBodyInfo.keyPoints[9].getX() / f) * 2.0f) - 1.0f, ((sTMobileBodyInfo.keyPoints[9].getY() / f2) * 2.0f) - 1.0f, ((sTMobileBodyInfo.keyPoints[11].getX() / f) * 2.0f) - 1.0f, ((sTMobileBodyInfo.keyPoints[11].getY() / f2) * 2.0f) - 1.0f, ((sTMobileBodyInfo.keyPoints[11].getX() / f) * 2.0f) - 1.0f, ((sTMobileBodyInfo.keyPoints[11].getY() / f2) * 2.0f) - 1.0f, ((sTMobileBodyInfo.keyPoints[13].getX() / f) * 2.0f) - 1.0f, ((sTMobileBodyInfo.keyPoints[13].getY() / f2) * 2.0f) - 1.0f, ((sTMobileBodyInfo.keyPoints[2].getX() / f) * 2.0f) - 1.0f, ((sTMobileBodyInfo.keyPoints[2].getY() / f2) * 2.0f) - 1.0f, ((sTMobileBodyInfo.keyPoints[3].getX() / f) * 2.0f) - 1.0f, ((sTMobileBodyInfo.keyPoints[3].getY() / f2) * 2.0f) - 1.0f, ((sTMobileBodyInfo.keyPoints[2].getX() / f) * 2.0f) - 1.0f, ((sTMobileBodyInfo.keyPoints[2].getY() / f2) * 2.0f) - 1.0f, ((sTMobileBodyInfo.keyPoints[8].getX() / f) * 2.0f) - 1.0f, ((sTMobileBodyInfo.keyPoints[8].getY() / f2) * 2.0f) - 1.0f, ((sTMobileBodyInfo.keyPoints[3].getX() / f) * 2.0f) - 1.0f, ((sTMobileBodyInfo.keyPoints[3].getY() / f2) * 2.0f) - 1.0f, ((sTMobileBodyInfo.keyPoints[9].getX() / f) * 2.0f) - 1.0f, ((sTMobileBodyInfo.keyPoints[9].getY() / f2) * 2.0f) - 1.0f};
    }

    public static float[] getBodyLinesPointsWithVisibles(STMobileBodyInfo sTMobileBodyInfo, int i, int i2) {
        if (sTMobileBodyInfo == null || sTMobileBodyInfo.keyPoints.length == 0) {
            return null;
        }
        STPoint[] keyPoints = sTMobileBodyInfo.getKeyPoints();
        PointF[] pointFArr = new PointF[keyPoints.length];
        for (int i3 = 0; i3 < keyPoints.length; i3++) {
            pointFArr[i3] = new PointF(((keyPoints[i3].getX() / i) * 2.0f) - 1.0f, ((keyPoints[i3].getY() / i2) * 2.0f) - 1.0f);
        }
        float[] keyPointsScore = sTMobileBodyInfo.getKeyPointsScore();
        ArrayList arrayList = new ArrayList();
        float f = keyPointsScore[0];
        if (f > 0.3f) {
            float f2 = keyPointsScore[1];
            if (f2 > 0.3f) {
                arrayList.add(new STLine(pointFArr[0], pointFArr[1], f, f2));
            }
        }
        float f3 = keyPointsScore[2];
        if (f3 > 0.3f) {
            float f4 = keyPointsScore[4];
            if (f4 > 0.3f) {
                arrayList.add(new STLine(pointFArr[2], pointFArr[4], f3, f4));
            }
        }
        float f5 = keyPointsScore[4];
        if (f5 > 0.3f) {
            float f6 = keyPointsScore[6];
            if (f6 > 0.3f) {
                arrayList.add(new STLine(pointFArr[4], pointFArr[6], f5, f6));
            }
        }
        float f7 = keyPointsScore[3];
        if (f7 > 0.3f) {
            float f8 = keyPointsScore[5];
            if (f8 > 0.3f) {
                arrayList.add(new STLine(pointFArr[3], pointFArr[5], f7, f8));
            }
        }
        float f9 = keyPointsScore[5];
        if (f9 > 0.3f) {
            float f10 = keyPointsScore[7];
            if (f10 > 0.3f) {
                arrayList.add(new STLine(pointFArr[5], pointFArr[7], f9, f10));
            }
        }
        float f11 = keyPointsScore[8];
        if (f11 > 0.3f) {
            float f12 = keyPointsScore[9];
            if (f12 > 0.3f) {
                arrayList.add(new STLine(pointFArr[8], pointFArr[9], f11, f12));
            }
        }
        float f13 = keyPointsScore[8];
        if (f13 > 0.3f) {
            float f14 = keyPointsScore[10];
            if (f14 > 0.3f) {
                arrayList.add(new STLine(pointFArr[8], pointFArr[10], f13, f14));
            }
        }
        float f15 = keyPointsScore[10];
        if (f15 > 0.3f) {
            float f16 = keyPointsScore[12];
            if (f16 > 0.3f) {
                arrayList.add(new STLine(pointFArr[10], pointFArr[12], f15, f16));
            }
        }
        float f17 = keyPointsScore[9];
        if (f17 > 0.3f) {
            float f18 = keyPointsScore[11];
            if (f18 > 0.3f) {
                arrayList.add(new STLine(pointFArr[9], pointFArr[11], f17, f18));
            }
        }
        float f19 = keyPointsScore[11];
        if (f19 > 0.3f) {
            float f20 = keyPointsScore[13];
            if (f20 > 0.3f) {
                arrayList.add(new STLine(pointFArr[11], pointFArr[13], f19, f20));
            }
        }
        float f21 = keyPointsScore[2];
        if (f21 > 0.3f) {
            float f22 = keyPointsScore[3];
            if (f22 > 0.3f) {
                arrayList.add(new STLine(pointFArr[2], pointFArr[3], f21, f22));
            }
        }
        float f23 = keyPointsScore[2];
        if (f23 > 0.3f) {
            float f24 = keyPointsScore[8];
            if (f24 > 0.3f) {
                arrayList.add(new STLine(pointFArr[2], pointFArr[8], f23, f24));
            }
        }
        float f25 = keyPointsScore[3];
        if (f25 > 0.3f) {
            float f26 = keyPointsScore[9];
            if (f26 > 0.3f) {
                arrayList.add(new STLine(pointFArr[3], pointFArr[9], f25, f26));
            }
        }
        float[] fArr = new float[arrayList.size() * 4];
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            int i5 = i4 * 4;
            fArr[i5] = ((STLine) arrayList.get(i4)).getStartPoint().x;
            fArr[i5 + 1] = ((STLine) arrayList.get(i4)).getStartPoint().y;
            fArr[i5 + 2] = ((STLine) arrayList.get(i4)).getEndPoint().x;
            fArr[i5 + 3] = ((STLine) arrayList.get(i4)).getEndPoint().y;
        }
        return fArr;
    }

    public static float[] getEarPoints(STMobileFaceInfo sTMobileFaceInfo, int i, int i2) {
        if (sTMobileFaceInfo == null || sTMobileFaceInfo.getEarInfo() == null) {
            return null;
        }
        float[] fArr = new float[sTMobileFaceInfo.getEarInfo().earPointsCount * 2];
        int i3 = 0;
        if (sTMobileFaceInfo.getEarInfo().leftEarScore > 0.6f) {
            int i4 = 0;
            while (i3 < 18) {
                int i5 = i4 * 2;
                fArr[i5] = ((sTMobileFaceInfo.getEarInfo().earPoints[i3].getX() / i) * 2.0f) - 1.0f;
                fArr[i5 + 1] = ((sTMobileFaceInfo.getEarInfo().earPoints[i3].getY() / i2) * 2.0f) - 1.0f;
                i4++;
                i3++;
            }
            i3 = i4;
        }
        if (sTMobileFaceInfo.getEarInfo().rightEarScore > 0.6f) {
            for (int i6 = 18; i6 < sTMobileFaceInfo.getEarInfo().earPointsCount; i6++) {
                int i7 = i3 * 2;
                fArr[i7] = ((sTMobileFaceInfo.getEarInfo().earPoints[i6].getX() / i) * 2.0f) - 1.0f;
                fArr[i7 + 1] = ((sTMobileFaceInfo.getEarInfo().earPoints[i6].getY() / i2) * 2.0f) - 1.0f;
                i3++;
            }
        }
        return fArr;
    }

    public static float[] getEyeBallCenterPoints(STMobileFaceInfo sTMobileFaceInfo, int i, int i2) {
        if (sTMobileFaceInfo == null) {
            return null;
        }
        float f = sTMobileFaceInfo.leftEyeballScore;
        int i3 = 0;
        if (f >= 0.8f && sTMobileFaceInfo.rightEyeballScore >= 0.8f) {
            float[] fArr = new float[sTMobileFaceInfo.eyeballCenterPointsCount * 2];
            while (i3 < sTMobileFaceInfo.eyeballCenter.length) {
                int i4 = i3 * 2;
                fArr[i4] = ((sTMobileFaceInfo.getEyeballCenter()[i3].getX() / i) * 2.0f) - 1.0f;
                fArr[i4 + 1] = ((sTMobileFaceInfo.getEyeballCenter()[i3].getY() / i2) * 2.0f) - 1.0f;
                i3++;
            }
            return fArr;
        }
        if (f >= 0.8f) {
            float[] fArr2 = new float[(sTMobileFaceInfo.eyeballCenterPointsCount / 2) * 2];
            while (i3 < sTMobileFaceInfo.eyeballCenter.length / 2) {
                int i5 = i3 * 2;
                fArr2[i5] = ((sTMobileFaceInfo.getEyeballCenter()[i3].getX() / i) * 2.0f) - 1.0f;
                fArr2[i5 + 1] = ((sTMobileFaceInfo.getEyeballCenter()[i3].getY() / i2) * 2.0f) - 1.0f;
                i3++;
            }
            return fArr2;
        }
        if (sTMobileFaceInfo.rightEyeballScore >= 0.8f) {
            float[] fArr3 = new float[(sTMobileFaceInfo.eyeballCenterPointsCount / 2) * 2];
            for (int length = sTMobileFaceInfo.eyeballCenter.length / 2; length < sTMobileFaceInfo.eyeballCenter.length / 2; length++) {
                int i6 = length * 2;
                fArr3[i6] = ((sTMobileFaceInfo.getEyeballCenter()[(sTMobileFaceInfo.eyeballCenter.length / 2) + length].getX() / i) * 2.0f) - 1.0f;
                fArr3[i6 + 1] = ((sTMobileFaceInfo.getEyeballCenter()[(sTMobileFaceInfo.eyeballCenter.length / 2) + length].getY() / i2) * 2.0f) - 1.0f;
            }
        }
        return null;
    }

    public static float[] getEyeBallContourPoints(STMobileFaceInfo sTMobileFaceInfo, int i, int i2) {
        if (sTMobileFaceInfo == null) {
            return null;
        }
        float f = sTMobileFaceInfo.leftEyeballScore;
        int i3 = 0;
        if (f >= 0.8f && sTMobileFaceInfo.rightEyeballScore >= 0.8f) {
            float[] fArr = new float[sTMobileFaceInfo.eyeballContourPointsCount * 2];
            while (i3 < sTMobileFaceInfo.eyeballContour.length) {
                int i4 = i3 * 2;
                fArr[i4] = ((sTMobileFaceInfo.getEyeballContour()[i3].getX() / i) * 2.0f) - 1.0f;
                fArr[i4 + 1] = ((sTMobileFaceInfo.getEyeballContour()[i3].getY() / i2) * 2.0f) - 1.0f;
                i3++;
            }
            return fArr;
        }
        if (f >= 0.8f) {
            float[] fArr2 = new float[(sTMobileFaceInfo.eyeballContourPointsCount / 2) * 2];
            while (i3 < sTMobileFaceInfo.eyeballContour.length / 2) {
                int i5 = i3 * 2;
                fArr2[i5] = ((sTMobileFaceInfo.getEyeballContour()[i3].getX() / i) * 2.0f) - 1.0f;
                fArr2[i5 + 1] = ((sTMobileFaceInfo.getEyeballContour()[i3].getY() / i2) * 2.0f) - 1.0f;
                i3++;
            }
            return fArr2;
        }
        if (sTMobileFaceInfo.rightEyeballScore >= 0.8f) {
            float[] fArr3 = new float[(sTMobileFaceInfo.eyeballContourPointsCount / 2) * 2];
            for (int length = sTMobileFaceInfo.eyeballContour.length / 2; length < sTMobileFaceInfo.eyeballContour.length / 2; length++) {
                int i6 = length * 2;
                fArr3[i6] = ((sTMobileFaceInfo.getEyeballContour()[(sTMobileFaceInfo.eyeballContour.length / 2) + length].getX() / i) * 2.0f) - 1.0f;
                fArr3[i6 + 1] = ((sTMobileFaceInfo.getEyeballContour()[(sTMobileFaceInfo.eyeballContour.length / 2) + length].getY() / i2) * 2.0f) - 1.0f;
            }
        }
        return null;
    }

    public static float[] getFace106Points(STHumanAction sTHumanAction, int i, int i2, int i3) {
        if (sTHumanAction == null || sTHumanAction.faceCount < i + 1) {
            return null;
        }
        float[] fArr = new float[212];
        for (int i4 = 0; i4 < 106; i4++) {
            int i5 = i4 * 2;
            fArr[i5] = ((sTHumanAction.faces[i].face106.getPointsArray()[i4].getX() / i2) * 2.0f) - 1.0f;
            fArr[i5 + 1] = ((sTHumanAction.faces[i].face106.getPointsArray()[i4].getY() / i3) * 2.0f) - 1.0f;
        }
        return fArr;
    }

    public static float[] getFaceExtraPoints(STHumanAction sTHumanAction, int i, int i2, int i3) {
        if (sTHumanAction == null || sTHumanAction.faceCount < i + 1) {
            return null;
        }
        float[] fArr = new float[sTHumanAction.faces[i].extraFacePointsCount * 2];
        int i4 = 0;
        while (true) {
            STMobileFaceInfo sTMobileFaceInfo = sTHumanAction.faces[i];
            if (i4 >= sTMobileFaceInfo.extraFacePointsCount) {
                return fArr;
            }
            int i5 = i4 * 2;
            fArr[i5] = ((sTMobileFaceInfo.getExtraFacePoints()[i4].getX() / i2) * 2.0f) - 1.0f;
            fArr[i5 + 1] = ((sTHumanAction.faces[i].getExtraFacePoints()[i4].getY() / i3) * 2.0f) - 1.0f;
            i4++;
        }
    }

    public static float[] getFaceRectPoints(STMobileFaceInfo sTMobileFaceInfo, int i, int i2) {
        if (sTMobileFaceInfo == null) {
            return null;
        }
        float f = i;
        float f2 = i2;
        return new float[]{((sTMobileFaceInfo.face106.getRect().convertToRect().left / f) * 2.0f) - 1.0f, ((sTMobileFaceInfo.face106.getRect().convertToRect().top / f2) * 2.0f) - 1.0f, ((sTMobileFaceInfo.face106.getRect().convertToRect().right / f) * 2.0f) - 1.0f, ((sTMobileFaceInfo.face106.getRect().convertToRect().top / f2) * 2.0f) - 1.0f, ((sTMobileFaceInfo.face106.getRect().convertToRect().right / f) * 2.0f) - 1.0f, ((sTMobileFaceInfo.face106.getRect().convertToRect().bottom / f2) * 2.0f) - 1.0f, ((sTMobileFaceInfo.face106.getRect().convertToRect().left / f) * 2.0f) - 1.0f, ((sTMobileFaceInfo.face106.getRect().convertToRect().bottom / f2) * 2.0f) - 1.0f};
    }

    public static float[] getForeheadPoints(STMobileFaceInfo sTMobileFaceInfo, int i, int i2) {
        if (sTMobileFaceInfo == null || sTMobileFaceInfo.getForeheadInfo() == null) {
            return null;
        }
        float[] fArr = new float[sTMobileFaceInfo.getForeheadInfo().foreheadPointsCount * 2];
        for (int i3 = 0; i3 < sTMobileFaceInfo.getForeheadInfo().foreheadPointsCount; i3++) {
            int i4 = i3 * 2;
            fArr[i4] = ((sTMobileFaceInfo.getForeheadInfo().foreheadPoints[i3].getX() / i) * 2.0f) - 1.0f;
            fArr[i4 + 1] = ((sTMobileFaceInfo.getForeheadInfo().foreheadPoints[i3].getY() / i2) * 2.0f) - 1.0f;
        }
        return fArr;
    }

    public static float[] getGazePoints(STMobileFaceInfo sTMobileFaceInfo, int i, int i2) {
        float[] fArr;
        if (sTMobileFaceInfo == null) {
            return null;
        }
        float[] fArr2 = sTMobileFaceInfo.gazeScore;
        float f = fArr2[0];
        if (f > 0.5d) {
            fArr = fArr2;
            if (fArr2[1] > 0.5d) {
                float f2 = i;
                float f3 = i2;
                return new float[]{((sTMobileFaceInfo.face106.getPointsArray()[74].getX() / f2) * 2.0f) - 1.0f, ((sTMobileFaceInfo.face106.getPointsArray()[74].getY() / f3) * 2.0f) - 1.0f, (((sTMobileFaceInfo.face106.getPointsArray()[74].getX() - (sTMobileFaceInfo.getGazeDirection()[0].getX() * 1000.0f)) / f2) * 2.0f) - 1.0f, (((sTMobileFaceInfo.face106.getPointsArray()[74].getY() - (sTMobileFaceInfo.getGazeDirection()[0].getY() * 1000.0f)) / f3) * 2.0f) - 1.0f, ((sTMobileFaceInfo.face106.getPointsArray()[77].getX() / f2) * 2.0f) - 1.0f, ((sTMobileFaceInfo.face106.getPointsArray()[77].getY() / f3) * 2.0f) - 1.0f, (((sTMobileFaceInfo.face106.getPointsArray()[77].getX() - (sTMobileFaceInfo.getGazeDirection()[1].getX() * 1000.0f)) / f2) * 2.0f) - 1.0f, (((sTMobileFaceInfo.face106.getPointsArray()[77].getY() - (sTMobileFaceInfo.getGazeDirection()[1].getY() * 1000.0f)) / f3) * 2.0f) - 1.0f};
            }
        } else {
            fArr = fArr2;
        }
        if (f > 0.5d) {
            float f4 = i;
            float f5 = i2;
            return new float[]{((sTMobileFaceInfo.face106.getPointsArray()[74].getX() / f4) * 2.0f) - 1.0f, ((sTMobileFaceInfo.face106.getPointsArray()[74].getY() / f5) * 2.0f) - 1.0f, (((sTMobileFaceInfo.face106.getPointsArray()[74].getX() - (sTMobileFaceInfo.getGazeDirection()[0].getX() * 1000.0f)) / f4) * 2.0f) - 1.0f, (((sTMobileFaceInfo.face106.getPointsArray()[74].getY() - (sTMobileFaceInfo.getGazeDirection()[0].getY() * 1000.0f)) / f5) * 2.0f) - 1.0f};
        }
        if (fArr[1] <= 0.5d) {
            return null;
        }
        float f6 = i;
        float f7 = i2;
        return new float[]{((sTMobileFaceInfo.face106.getPointsArray()[77].getX() / f6) * 2.0f) - 1.0f, ((sTMobileFaceInfo.face106.getPointsArray()[77].getY() / f7) * 2.0f) - 1.0f, (((sTMobileFaceInfo.face106.getPointsArray()[77].getX() - (sTMobileFaceInfo.getGazeDirection()[1].getX() * 1000.0f)) / f6) * 2.0f) - 1.0f, (((sTMobileFaceInfo.face106.getPointsArray()[77].getY() - (sTMobileFaceInfo.getGazeDirection()[1].getY() * 1000.0f)) / f7) * 2.0f) - 1.0f};
    }

    public static float[] getHandExtra2dKeyPoints(STMobileHandInfo sTMobileHandInfo, int i, int i2) {
        STPoint[] sTPointArr;
        if (sTMobileHandInfo == null || (sTPointArr = sTMobileHandInfo.extra2dKeyPoints) == null || sTPointArr.length == 0) {
            return null;
        }
        float[] fArr = new float[sTMobileHandInfo.extra2dKeyPointsCount * 2];
        for (int i3 = 0; i3 < sTMobileHandInfo.extra2dKeyPointsCount; i3++) {
            int i4 = i3 * 2;
            fArr[i4] = ((sTMobileHandInfo.extra2dKeyPoints[i3].getX() / i) * 2.0f) - 1.0f;
            fArr[i4 + 1] = ((sTMobileHandInfo.extra2dKeyPoints[i3].getY() / i2) * 2.0f) - 1.0f;
        }
        return fArr;
    }

    public static float[] getHandExtra2dLinesPoints(STMobileHandInfo sTMobileHandInfo, int i, int i2) {
        STPoint[] sTPointArr;
        if (sTMobileHandInfo == null || (sTPointArr = sTMobileHandInfo.extra2dKeyPoints) == null || sTPointArr.length == 0) {
            return null;
        }
        float f = i;
        float f2 = i2;
        return new float[]{((sTPointArr[0].getX() / f) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[0].getY() / f2) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[1].getX() / f) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[1].getY() / f2) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[1].getX() / f) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[1].getY() / f2) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[2].getX() / f) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[2].getY() / f2) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[2].getX() / f) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[2].getY() / f2) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[3].getX() / f) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[3].getY() / f2) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[0].getX() / f) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[0].getY() / f2) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[4].getX() / f) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[4].getY() / f2) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[4].getX() / f) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[4].getY() / f2) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[5].getX() / f) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[5].getY() / f2) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[5].getX() / f) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[5].getY() / f2) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[6].getX() / f) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[6].getY() / f2) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[6].getX() / f) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[6].getY() / f2) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[7].getX() / f) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[7].getY() / f2) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[0].getX() / f) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[0].getY() / f2) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[8].getX() / f) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[8].getY() / f2) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[8].getX() / f) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[8].getY() / f2) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[9].getX() / f) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[9].getY() / f2) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[9].getX() / f) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[9].getY() / f2) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[10].getX() / f) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[10].getY() / f2) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[10].getX() / f) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[10].getY() / f2) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[11].getX() / f) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[11].getY() / f2) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[0].getX() / f) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[0].getY() / f2) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[12].getX() / f) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[12].getY() / f2) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[12].getX() / f) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[12].getY() / f2) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[13].getX() / f) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[13].getY() / f2) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[13].getX() / f) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[13].getY() / f2) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[14].getX() / f) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[14].getY() / f2) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[14].getX() / f) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[14].getY() / f2) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[15].getX() / f) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[15].getY() / f2) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[0].getX() / f) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[0].getY() / f2) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[16].getX() / f) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[16].getY() / f2) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[16].getX() / f) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[16].getY() / f2) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[17].getX() / f) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[17].getY() / f2) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[17].getX() / f) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[17].getY() / f2) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[18].getX() / f) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[18].getY() / f2) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[18].getX() / f) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[18].getY() / f2) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[19].getX() / f) * 2.0f) - 1.0f, ((sTMobileHandInfo.extra2dKeyPoints[19].getY() / f2) * 2.0f) - 1.0f};
    }

    public static float[] getHandKeyPoints(STMobileHandInfo sTMobileHandInfo, int i, int i2) {
        if (sTMobileHandInfo == null) {
            return null;
        }
        float[] fArr = new float[sTMobileHandInfo.keyPointsCount * 2];
        for (int i3 = 0; i3 < sTMobileHandInfo.keyPointsCount; i3++) {
            int i4 = i3 * 2;
            fArr[i4] = ((sTMobileHandInfo.keyPoints[i3].getX() / i) * 2.0f) - 1.0f;
            fArr[i4 + 1] = ((sTMobileHandInfo.keyPoints[i3].getY() / i2) * 2.0f) - 1.0f;
        }
        return fArr;
    }

    public static float[] getHandRectPoints(STMobileHandInfo sTMobileHandInfo, int i, int i2) {
        if (sTMobileHandInfo == null) {
            return null;
        }
        float f = i;
        float f2 = i2;
        return new float[]{((sTMobileHandInfo.handRect.convertToRect().left / f) * 2.0f) - 1.0f, ((sTMobileHandInfo.handRect.convertToRect().top / f2) * 2.0f) - 1.0f, ((sTMobileHandInfo.handRect.convertToRect().right / f) * 2.0f) - 1.0f, ((sTMobileHandInfo.handRect.convertToRect().top / f2) * 2.0f) - 1.0f, ((sTMobileHandInfo.handRect.convertToRect().right / f) * 2.0f) - 1.0f, ((sTMobileHandInfo.handRect.convertToRect().bottom / f2) * 2.0f) - 1.0f, ((sTMobileHandInfo.handRect.convertToRect().left / f) * 2.0f) - 1.0f, ((sTMobileHandInfo.handRect.convertToRect().bottom / f2) * 2.0f) - 1.0f};
    }

    public static float[] getTonguePoints(STMobileFaceInfo sTMobileFaceInfo, int i, int i2) {
        if (sTMobileFaceInfo == null) {
            return null;
        }
        float[] fArr = new float[sTMobileFaceInfo.tonguePointsCount * 2];
        for (int i3 = 0; i3 < sTMobileFaceInfo.tonguePointsCount; i3++) {
            int i4 = i3 * 2;
            fArr[i4] = ((sTMobileFaceInfo.getTonguePoints()[i3].getX() / i) * 2.0f) - 1.0f;
            fArr[i4 + 1] = ((sTMobileFaceInfo.getTonguePoints()[i3].getY() / i2) * 2.0f) - 1.0f;
        }
        return fArr;
    }

    private void sa() {
        for (int i = 0; i <= 61900; i = (int) (i + 100.0d)) {
        }
    }
}
