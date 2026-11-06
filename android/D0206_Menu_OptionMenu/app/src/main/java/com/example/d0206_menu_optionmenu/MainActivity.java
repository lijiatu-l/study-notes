package com.example.d0206_menu_optionmenu;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu; // 新增
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class MainActivity extends AppCompatActivity {

    private EditText etUsername;
    private EditText etPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. 初始化 Toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        // ================= 新增：处理右上角 Toolbar 菜单的点击事件 =================
        toolbar.setOnMenuItemClickListener(new Toolbar.OnMenuItemClickListener() {
            @Override
            public boolean onMenuItemClick(MenuItem item) {
                int id = item.getItemId();
                if (id == R.id.action_add) {
                    Toast.makeText(MainActivity.this, "点击了添加", Toast.LENGTH_SHORT).show();
                    return true;
                } else if (id == R.id.action_search) {
                    Toast.makeText(MainActivity.this, "点击了搜索", Toast.LENGTH_SHORT).show();
                    return true;
                } else if (id == R.id.action_settings) {
                    Toast.makeText(MainActivity.this, "点击了设置", Toast.LENGTH_SHORT).show();
                    return true;
                }
                return false;
            }
        });
        // =======================================================================

        // 2. 找到输入框
        etUsername = findViewById(R.id.et_username);
        etPassword = findViewById(R.id.et_password);

        // 3. 为输入框注册上下文菜单
        registerForContextMenu(etUsername);
        registerForContextMenu(etPassword);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_option, menu);
        return true;
    }
    // ===============================================================

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        menu.clear();
        getMenuInflater().inflate(R.menu.menu_context, menu);
    }

    // 5. 处理上下文菜单的点击事件
    @Override
    public boolean onContextItemSelected(MenuItem item) {
        // 判断当前是哪个控件触发的长按
        View targetView = null;
        if (etUsername.hasFocus()) {
            targetView = etUsername;
        } else if (etPassword.hasFocus()) {
            targetView = etPassword;
        }

        if (targetView == null) return super.onContextItemSelected(item);

        EditText currentEditText = (EditText) targetView;

        int id = item.getItemId();
        if (id == R.id.action_copy) {
            // 复制逻辑 (调用系统剪贴板)
            ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
            ClipData clip = ClipData.newPlainText("text", currentEditText.getText().toString());
            if (clipboard != null) {
                clipboard.setPrimaryClip(clip);
                Toast.makeText(this, "已复制", Toast.LENGTH_SHORT).show();
            }
            return true;
        } else if (id == R.id.action_paste) {
            // 粘贴逻辑
            ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
            if (clipboard != null && clipboard.hasPrimaryClip()) {
                ClipData.Item clipItem = clipboard.getPrimaryClip().getItemAt(0);
                currentEditText.setText(clipItem.getText().toString());
                currentEditText.setSelection(currentEditText.getText().length()); // 光标移到末尾
                Toast.makeText(this, "已粘贴", Toast.LENGTH_SHORT).show();
            }
            return true;
        } else if (id == R.id.action_clear) {
            // 清空逻辑
            currentEditText.setText("");
            Toast.makeText(this, "已清空", Toast.LENGTH_SHORT).show();
            return true;
        }
        return super.onContextItemSelected(item);
    }

}