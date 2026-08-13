package com.pingpong.game;

import android.app.*;
import android.os.*;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.*;
import android.widget.*;

public class MainActivity extends Activity {
    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,
                WindowManager.LayoutParams.FLAG_FULLSCREEN);
        showLogin();
    }

    void showLogin() {
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setGravity(Gravity.CENTER);
        box.setPadding(55,40,55,40);
        box.setBackgroundColor(Color.rgb(5,10,7));

        TextView title = new TextView(this);
        title.setText("ASYLUM");
        title.setTextColor(Color.rgb(131,193,66));
        title.setTextSize(42);
        title.setTypeface(Typeface.DEFAULT_BOLD);
        title.setGravity(Gravity.CENTER);

        TextView sub = new TextView(this);
        sub.setText("◆  ENTER THE ARENA  ◆");
        sub.setTextColor(Color.LTGRAY);
        sub.setTextSize(14);
        sub.setGravity(Gravity.CENTER);
        sub.setPadding(0,0,0,45);

        EditText user = new EditText(this);
        user.setHint("ADMIN");
        user.setSingleLine(true);
        user.setTextColor(Color.WHITE);
        user.setHintTextColor(Color.GRAY);
        user.setInputType(1);

        EditText pass = new EditText(this);
        pass.setHint("PASSWORD");
        pass.setSingleLine(true);
        pass.setTextColor(Color.WHITE);
        pass.setHintTextColor(Color.GRAY);
        pass.setInputType(0x81);

        Button login = new Button(this);
        login.setText("ENTER GAME");
        login.setTextColor(Color.WHITE);
        login.setTextSize(15);
        login.setAllCaps(false);

        TextView status = new TextView(this);
        status.setGravity(Gravity.CENTER);
        status.setTextColor(Color.RED);
        status.setPadding(0,25,0,0);

        box.addView(title, new LinearLayout.LayoutParams(-1, -2));
        box.addView(sub, new LinearLayout.LayoutParams(-1, -2));
        box.addView(user, new LinearLayout.LayoutParams(-1, 65));
        box.addView(pass, new LinearLayout.LayoutParams(-1, 65));
        LinearLayout.LayoutParams bp = new LinearLayout.LayoutParams(-1, 65);
        bp.setMargins(0,35,0,0);
        box.addView(login,bp);
        box.addView(status,new LinearLayout.LayoutParams(-1,-2));

        login.setOnClickListener(v -> {
            if(user.getText().toString().equals("Neelam") &&
               pass.getText().toString().equals("Neelam143")) {
                setContentView(new PongView(this));
            } else status.setText("ACCESS DENIED");
        });

        setContentView(box);
    }
}
