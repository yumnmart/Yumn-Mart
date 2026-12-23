package com.yumnmart.business;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

public class MainActivity extends Activity {
    private final int BLACK = Color.rgb(10,10,10);
    private final int GOLD = Color.rgb(211,174,89);
    private final int CREAM = Color.rgb(247,243,234);
    private LinearLayout root, content, nav;
    private String current = "Dashboard";

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(BLACK);
        getWindow().setNavigationBarColor(BLACK);
        showLogin();
    }

    private GradientDrawable bg(int color, int radius, int stroke) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color); d.setCornerRadius(radius);
        if (stroke != 0) d.setStroke(1, stroke);
        return d;
    }
    private TextView text(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this); t.setText(value); t.setTextSize(size);
        t.setTextColor(color); if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return t;
    }
    private LinearLayout column() {
        LinearLayout l = new LinearLayout(this); l.setOrientation(LinearLayout.VERTICAL); return l;
    }
    private void showLogin() {
        root = column(); root.setGravity(Gravity.CENTER); root.setPadding(26,30,26,30); root.setBackgroundColor(BLACK);
        TextView brand = text("Yumn Mart", 34, GOLD, true); brand.setGravity(Gravity.CENTER);
        TextView sub = text("BUSINESS MANAGEMENT", 12, Color.LTGRAY, false); sub.setGravity(Gravity.CENTER);
        LinearLayout box = column(); box.setPadding(22,24,22,22); box.setBackground(bg(CREAM,24,GOLD));
        EditText email = new EditText(this); email.setSingleLine(true); email.setHint("Admin email"); email.setInputType(33);
        EditText pass = new EditText(this); pass.setSingleLine(true); pass.setHint("Password"); pass.setInputType(129);
        Button login = button("LOGIN", BLACK, GOLD);
        TextView info = text("Native Android app base", 13, Color.DKGRAY, false); info.setGravity(Gravity.CENTER);
        box.addView(brand); box.addView(sub); addSpace(box,20); box.addView(email); box.addView(pass); addSpace(box,12); box.addView(login); addSpace(box,10); box.addView(info);
        root.addView(box, new LinearLayout.LayoutParams(-1,-2));
        login.setOnClickListener(v -> Toast.makeText(this, "Admin login will be connected to Yumn Mart database in the next build.", Toast.LENGTH_LONG).show());
        setContentView(root);
    }
    private Button button(String label, int fg, int fill) {
        Button b = new Button(this); b.setText(label); b.setTextColor(fg); b.setAllCaps(false);
        b.setBackground(bg(fill,16,0)); return b;
    }
    private void addSpace(LinearLayout l, int h) {
        View v = new View(this); l.addView(v,new LinearLayout.LayoutParams(1,h));
    }
    private void showApp() {
        root = column(); root.setBackgroundColor(CREAM);
        LinearLayout header = column(); header.setPadding(20,18,20,16); header.setBackgroundColor(BLACK);
        header.addView(text("Yumn Mart",27,GOLD,true));
        header.addView(text("Your Trusted Online Shopping Store",12,Color.LTGRAY,false));
        root.addView(header);
        ScrollView scroll = new ScrollView(this);
        content = column(); content.setPadding(16,20,16,20); scroll.addView(content);
        root.addView(scroll,new LinearLayout.LayoutParams(-1,0,1));
        nav = new LinearLayout(this); nav.setPadding(4,7,4,7); nav.setBackgroundColor(BLACK);
        String[] tabs={"Dashboard","Products","Orders","Reports"};
        for(String tab:tabs){ Button b=button(tab, GOLD, BLACK); b.setTextSize(11); nav.addView(b,new LinearLayout.LayoutParams(0,-2,1)); b.setOnClickListener(v->showTab(tab)); }
        root.addView(nav);
        setContentView(root); showTab(current);
    }
    private void showTab(String tab) {
        current=tab; content.removeAllViews();
        content.addView(text(tab,25,BLACK,true)); addSpace(content,12);
        if(tab.equals("Dashboard")) {
            card("Welcome to Yumn Mart Business","Your native Android app is installed and running.");
            card("Products","Product management will connect to your live store database.");
            card("Orders","Order management will connect to your live store database.");
        } else if(tab.equals("Products")) {
            card("Product Inventory","Your products will appear here after database connection.");
        } else if(tab.equals("Orders")) {
            card("Order Management","Your customer orders will appear here after database connection.");
        } else {
            card("Business Reports","Sales, income and expense reports will be connected in the next build.");
        }
        Button logout=button("Log out",BLACK,GOLD); content.addView(logout); logout.setOnClickListener(v->showLogin());
    }
    private void card(String title, String detail) {
        LinearLayout c=column(); c.setPadding(18,18,18,18); c.setBackground(bg(Color.WHITE,18,Color.rgb(225,213,188)));
        c.addView(text(title,17,BLACK,true)); addSpace(c,8); c.addView(text(detail,14,Color.DKGRAY,false));
        LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2); p.bottomMargin=13; content.addView(c,p);
    }
}
