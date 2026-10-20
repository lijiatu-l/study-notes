package com.example.info;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.Toast;
import com.google.android.material.snackbar.Snackbar;

public class MainActivity extends AppCompatActivity implements View.OnClickListener, CompoundButton.OnCheckedChangeListener {

    // 步骤6：定义各个控件对象并初始化
    private LinearLayout mainLayout;
    private EditText etUsername, etPhone;
    private RadioGroup rgSex;
    // CheckBox 选中的文本字符串
    private String selected = "";

    // 为了方便在 onCreate 外使用，把 CheckBox 声明提升为成员变量（书中写在 onCreate 里也可以，但事件监听里用不到局部变量）
    private CheckBox cbJava, cbAndroid, cbEnglish, cbMath;
    private Button btnConfirm;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 初始化布局对象
        mainLayout = findViewById(R.id.ll_main);

        // 初始化输入框、单选控件对象
        etUsername = findViewById(R.id.et_name);
        etPhone = findViewById(R.id.et_phone);
        rgSex = findViewById(R.id.rg_sex);

        // 初始化复选框控件
        cbAndroid = findViewById(R.id.cb_android);
        cbJava = findViewById(R.id.cb_java);
        cbEnglish = findViewById(R.id.cb_english);
        cbMath = findViewById(R.id.cb_math);

        // 获取按钮对象（注：书上没贴按钮布局，我补上了）
        btnConfirm = findViewById(R.id.btn_confirm);

        // 步骤7：设置事件监听器
        cbJava.setOnCheckedChangeListener(this);
        cbAndroid.setOnCheckedChangeListener(this);
        cbEnglish.setOnCheckedChangeListener(this);
        cbMath.setOnCheckedChangeListener(this);

        if (btnConfirm != null) {
            btnConfirm.setOnClickListener(this);
        }
    }

    // 步骤8：编写 onCheckedChanged() 的功能代码 (处理复选框)
    @Override
    public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
        CheckBox checkbox = (CheckBox) buttonView;
        if (isChecked) {
            // 如果选中，将文本拼接到 selected 后面
            selected += checkbox.getText().toString() + "，";
        } else {
            // 如果取消选中，从 selected 字符串中删除该文本
            selected = selected.replace(checkbox.getText().toString() + "，", "");
        }
        // 使用 Snackbar 实时显示当前所选课程的名称
        Snackbar.make(mainLayout, selected, Snackbar.LENGTH_LONG).show();
    }

    // 步骤9：编写 onClick() 的功能代码 (处理确定按钮)
    @Override
    public void onClick(View v) {
        // 假设点击的是 btn_confirm 按钮
        if (v.getId() == R.id.btn_confirm) {
            // 获取输入的值
            String username = etUsername.getText().toString().trim();
            String phone = etPhone.getText().toString().trim();

            // 获取 RadioButton 选项的值
            String sex = "男";
            int id = rgSex.getCheckedRadioButtonId();
            if (id == R.id.rb_female) {
                sex = "女";
            }

            // 将数据组合成字符串
            String info = "用户名：" + username + "，手机号：" + phone +
                    "，性别：" + sex + "\n喜欢的课程：" + selected;

            // 使用 Snackbar 显示信息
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