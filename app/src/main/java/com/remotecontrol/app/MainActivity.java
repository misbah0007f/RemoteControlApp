package com.remotecontrol.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(30, 30, 30, 30);
        layout.setBackgroundColor(Color.rgb(15, 23, 42));

        TextView title = new TextView(this);
        title.setText("REMOTE CONTROL");
        title.setTextSize(26);
        title.setTextColor(Color.WHITE);
        title.setGravity(Gravity.CENTER);

        TextView subtitle = new TextView(this);
        subtitle.setText("নিরাপদ ফোন সংযোগ");
        subtitle.setTextSize(17);
        subtitle.setTextColor(Color.LTGRAY);
        subtitle.setGravity(Gravity.CENTER);

        Button remote = new Button(this);
        remote.setText("REMOTE DEVICE");

        Button controller = new Button(this);
        controller.setText("CONTROLLER");

        TextView status = new TextView(this);
        status.setTextColor(Color.WHITE);
        status.setTextSize(15);
        status.setGravity(Gravity.CENTER);
        status.setText("একটি মোড নির্বাচন করুন");

        remote.setOnClickListener(v ->
            status.setText("এই ফোন শেয়ার করার মোড নির্বাচন করেছেন।\nপরবর্তী ধাপে অনুমতি চাওয়া হবে।")
        );

        controller.setOnClickListener(v ->
            status.setText("অন্য ফোন দেখার মোড নির্বাচন করেছেন।\nপরবর্তী ধাপে সংযোগ তৈরি হবে।")
        );

        layout.addView(title);
        layout.addView(subtitle);
        layout.addView(remote);
        layout.addView(controller);
        layout.addView(status);

        setContentView(layout);
    }
}
