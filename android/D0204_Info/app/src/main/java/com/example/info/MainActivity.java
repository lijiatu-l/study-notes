package com.example.info;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.snackbar.Snackbar;

public class MainActivity extends AppCompatActivity implements View.OnClickListener, CompoundButton.OnCheckedChangeListener {
    private LinearLayout mainLayout;
    private EditText etUsername, etPhone;
    private RadioGroup rgSex;
    private String selected = "";

    private CheckBox cbJava, cbAndroid, cbEnglish, cbMath;
    private Button btnConfirm;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        mainLayout = findViewById(R.id.ll_main);

        etUsername = findViewById(R.id.et_name);
        etPhone = findViewById(R.id.et_phone);
        rgSex = findViewById(R.id.rg_sex);

        cbAndroid = findViewById(R.id.cb_android);
        cbJava = findViewById(R.id.cb_java);
        cbEnglish = findViewById(R.id.cb_english);
        cbMath = findViewById(R.id.cb_math);

        btnConfirm = findViewById(R.id.btn_confirm);

        cbJava.setOnCheckedChangeListener(this);
        cbAndroid.setOnCheckedChangeListener(this);
        cbEnglish.setOnCheckedChangeListener(this);
        cbMath.setOnCheckedChangeListener(this);

        rgSex.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                if (checkedId == R.id.rb_male) {
                    Snackbar.make(mainLayout, "男", Snackbar.LENGTH_LONG).show();
                } else if (checkedId == R.id.rb_female) {
                    Snackbar.make(mainLayout, "女", Snackbar.LENGTH_LONG).show();
                }
            }
        });

        if (btnConfirm != null) {
            btnConfirm.setOnClickListener(this);
        }
    }

    @Override
    public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
        CheckBox checkbox = (CheckBox) buttonView;
        if (isChecked) {
            selected += checkbox.getText().toString() + "，";
        } else {
            selected = selected.replace(checkbox.getText().toString() + "，", "");
        }
        Snackbar.make(mainLayout, selected, Snackbar.LENGTH_LONG).show();
    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.btn_confirm) {
            String username = etUsername.getText().toString().trim();
            String phone = etPhone.getText().toString().trim();

            String sex = "男";
            int id = rgSex.getCheckedRadioButtonId();
            if (id == R.id.rb_female) {
                sex = "女";
            }

            String info = "用户名：" + username + "，手机号：" + phone +
                    "，性别：" + sex + "\n喜欢的课程：" + selected;

            Snackbar.make(mainLayout, info, Snackbar.LENGTH_LONG)
                    .setAction("确定", new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            Toast.makeText(MainActivity.this, "信息已确认", Toast.LENGTH_SHORT).show();
                        }
                    }).show();
        }
    }
}