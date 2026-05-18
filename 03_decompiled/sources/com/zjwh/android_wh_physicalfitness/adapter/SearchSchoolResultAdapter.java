package com.zjwh.android_wh_physicalfitness.adapter;

import android.content.Context;
import android.text.Html;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.entity.School;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class SearchSchoolResultAdapter extends BaseAdapter {
    private Context context;
    private List<School> schools;
    private String userInput;
    private ViewHolder viewHolder;

    public static class ViewHolder {
        TextView school_name;

        public ViewHolder(View view) {
            this.school_name = (TextView) view.findViewById(R.id.school_name);
        }
    }

    public SearchSchoolResultAdapter(Context context, List<School> schools) {
        this.context = context;
        this.schools = schools;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<School> list = this.schools;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder viewHolder;
        if (convertView == null) {
            convertView = View.inflate(this.context, R.layout.item_school, null);
            viewHolder = new ViewHolder(convertView);
            convertView.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) convertView.getTag();
        }
        School school = this.schools.get(position);
        String name = school.getName();
        if (name == null || !name.contains(this.userInput)) {
            viewHolder.school_name.setText(school.getName());
        } else {
            int indexOf = name.indexOf(this.userInput);
            int length = this.userInput.length();
            StringBuilder sb = new StringBuilder();
            sb.append(name.substring(0, indexOf));
            sb.append("<font color=#00c18b>");
            int i = length + indexOf;
            sb.append(name.substring(indexOf, i));
            sb.append("</font>");
            sb.append(name.substring(i, name.length()));
            viewHolder.school_name.setText(Html.fromHtml(sb.toString()));
        }
        return convertView;
    }

    public void setUserInput(String userInput) {
        this.userInput = userInput;
    }

    @Override // android.widget.Adapter
    public School getItem(int position) {
        return this.schools.get(position);
    }
}
