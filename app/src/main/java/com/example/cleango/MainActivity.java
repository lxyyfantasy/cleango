package com.example.cleango;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;

public class MainActivity extends AppCompatActivity {
    private static final String TAG = "JumpCleaner";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        try {
            Intent intent = new Intent("huawei.intent.action.HSM_STORAGE_CLEANER");
            intent.addCategory(Intent.CATEGORY_DEFAULT);
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            Log.e(TAG, "startActivity ok");
        } catch (Exception e) {
            Log.e(TAG, "startActivity fail: " + e);
            // 兜底换另一个 action 再试
            try {
                Intent intent2 = new Intent("com.huawei.systemmanager.intent.action.SPACE_CLEAN");
                intent2.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(intent2);
                Log.e(TAG, "fallback startActivity ok");
            } catch (Exception e2) {
                Log.e(TAG, "fallback fail: " + e2);
            }
        }

        finish();
    }
}