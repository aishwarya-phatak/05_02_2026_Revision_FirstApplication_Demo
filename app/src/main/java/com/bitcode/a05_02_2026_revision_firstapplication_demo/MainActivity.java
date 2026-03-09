package com.bitcode.a05_02_2026_revision_firstapplication_demo;

import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewGroupCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.widget.TextViewCompat;

public class MainActivity extends AppCompatActivity {

    LinearLayout linearLayout;
    TextView welcomeTextView;
    EditText edtUsername;
    Button btnChange;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        linearLayout = new LinearLayout(this);

        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
        );

        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setPadding(10,10,10,10);
        linearLayout.setGravity(Gravity.CENTER_HORIZONTAL | Gravity.CENTER_VERTICAL);
        linearLayout.setOrientation(LinearLayout.VERTICAL);

        ViewGroup.LayoutParams layoutParamsForSubViews = new ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        );

        welcomeTextView = new TextView(this);

        welcomeTextView.setLayoutParams(layoutParamsForSubViews);
        welcomeTextView.setPadding(5,5,5,5);
        welcomeTextView.setTextSize(20.0F);
        welcomeTextView.setText("Welcome To Bitcode!");

        linearLayout.addView(welcomeTextView);

        edtUsername = new EditText(this);
        edtUsername.setHint("Enter the username");
        edtUsername.setTextSize(20.0F);
        edtUsername.setPadding(5,5,5,5);

        linearLayout.addView(edtUsername);


        btnChange = new Button(this);
        btnChange.setText("Change");
        btnChange.setTextSize(20.0F);

        btnChange.setOnClickListener(new MyBtnChangeClickListener());

        linearLayout.addView(btnChange);
        setContentView(linearLayout);
    }

    public class MyBtnChangeClickListener implements View.OnClickListener{
        @Override
        public void onClick(View view) {
            welcomeTextView.setText("Welcome  " + edtUsername.getText().toString());
        }
    }
}