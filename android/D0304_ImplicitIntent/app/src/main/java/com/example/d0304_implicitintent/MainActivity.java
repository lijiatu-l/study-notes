package com.example.d0304_implicitintent;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    private EditText etPhone;
    private EditText etSmsContent;
    private EditText etSmsPhone;
    private EditText etUrl;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        etPhone = findViewById(R.id.et_phone);
        etSmsContent = findViewById(R.id.et_sms_content);
        etSmsPhone = findViewById(R.id.et_sms_phone);
        etUrl = findViewById(R.id.et_url);

        Button btnCall = findViewById(R.id.btn_call);
        Button btnBrowser = findViewById(R.id.btn_browser);
        Button btnMessage = findViewById(R.id.btn_message);

        // 设置点击监听
        btnCall.setOnClickListener(this);
        btnBrowser.setOnClickListener(this);
        btnMessage.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        int id = v.getId();
        if (id == R.id.btn_call) {
            callPhone();
        } else if (id == R.id.btn_browser) {
            openBrowser();
        } else if (id == R.id.btn_message) {
            sendMessage();
        }
    }

    // 打电话
    public void callPhone() {
        String phoneNum = etPhone.getText().toString().trim();
        if (phoneNum.isEmpty()) {
            Toast.makeText(this, "请输入电话号码", Toast.LENGTH_SHORT).show();
            return;
        }
        Intent intent = new Intent(Intent.ACTION_DIAL);
        intent.setData(Uri.parse("tel:" + phoneNum));
        startActivity(intent);
    }

    // 发短信
    private void sendMessage() {
        String content = etSmsContent.getText().toString().trim();
        String smsNum = etSmsPhone.getText().toString().trim();

        if (smsNum.isEmpty()) {
            Toast.makeText(this, "请输入短信号码", Toast.LENGTH_SHORT).show();
            return;
        }

        Intent intent = new Intent(Intent.ACTION_VIEW);
        intent.setData(Uri.parse("sms:" + smsNum));

        if (!content.isEmpty()) {
            intent.putExtra("sms_body", content);
        }
        intent.putExtra("exit_on_sent", true);

        startActivity(intent);
    }

    // 打开网页
    private void openBrowser() {
        String url = etUrl.getText().toString().trim();

        if (url.isEmpty()) {
            Toast.makeText(this, "请输入网址", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!url.startsWith("http://") && !url.startsWith("https://")) {
            url = "http://" + url;
        }

        Intent intent = new Intent(Intent.ACTION_VIEW);
        intent.setData(Uri.parse(url));
        startActivity(intent);
    }
}