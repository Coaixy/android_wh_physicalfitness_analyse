package com.zjwh.android_wh_physicalfitness.entity.eventbus;

import com.zjwh.android_wh_physicalfitness.entity.TeacherResModel;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ChooseTeaClassEvent {
    private boolean hasChooseTeacher;
    private List<TeacherResModel> teacherResModels;

    public ChooseTeaClassEvent(List<TeacherResModel> model, boolean hasChooseTeacher) {
        this.teacherResModels = model;
        this.hasChooseTeacher = hasChooseTeacher;
    }

    public List<TeacherResModel> getTeaClassData() {
        return this.teacherResModels;
    }

    public boolean isHasChooseTeacher() {
        return this.hasChooseTeacher;
    }
}
