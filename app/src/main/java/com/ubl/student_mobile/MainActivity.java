package com.ubl.student_mobile;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.android.volley.AuthFailureError;
import com.android.volley.NetworkError;
import com.android.volley.NoConnectionError;
import com.android.volley.ParseError;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.ServerError;
import com.android.volley.TimeoutError;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import java.util.HashMap;
import java.util.Map;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "MainActivity";

    private EditText etName;
    private EditText etEmail;
    private Button btnSave;
    private Button btnLoad;
    private TextView tvResult;
    private RequestQueue requestQueue;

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

        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        btnSave = findViewById(R.id.btnSave);
        btnLoad = findViewById(R.id.btnLoad);
        tvResult = findViewById(R.id.tvResult);

        requestQueue = Volley.newRequestQueue(this);

        btnSave.setOnClickListener(v -> saveStudent());
        btnLoad.setOnClickListener(v -> loadStudents());
    }

    // Save student using HTTP POST
    private void saveStudent() {
        String name = etName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();

        if (name.isEmpty()) {
            Toast.makeText(this, "Name is required", Toast.LENGTH_SHORT).show();
            etName.requestFocus();
            return;
        }
        if (email.isEmpty()) {
            Toast.makeText(this, "Email is required", Toast.LENGTH_SHORT).show();
            etEmail.requestFocus();
            return;
        }

        btnSave.setEnabled(false);
        tvResult.setText("Loading...");

        String url = ApiConfig.CREATE_STUDENT;
        Log.d(TAG, "POST to: " + url);

        StringRequest postRequest = new StringRequest(Request.Method.POST, url,
                response -> {
                    Log.d(TAG, "Response: " + response);
                    tvResult.setText(response);
                    Toast.makeText(this, "Saved (server response shown)", Toast.LENGTH_SHORT).show();
                    btnSave.setEnabled(true);
                },
                error -> {
                    handleVolleyError(error);
                    btnSave.setEnabled(true);
                }) {
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String, String> params = new HashMap<>();
                params.put("name", name);
                params.put("email", email);
                return params;
            }
        };
        requestQueue.add(postRequest);
    }

    // Load students using HTTP GET
    private void loadStudents() {
        btnLoad.setEnabled(false);
        tvResult.setText("Loading...");

        String url = ApiConfig.GET_STUDENTS;
        Log.d(TAG, "GET from: " + url);

        StringRequest getRequest = new StringRequest(Request.Method.GET, url,
                response -> {
                    Log.d(TAG, "Response: " + response);
                    tvResult.setText(response);
                    btnLoad.setEnabled(true);
                },
                error -> {
                    handleVolleyError(error);
                    btnLoad.setEnabled(true);
                });
        requestQueue.add(getRequest);
    }

    private void handleVolleyError(VolleyError error) {
        String message = "Failed to connect to server";
        if (error instanceof TimeoutError) {
            message = "Connection timeout";
        } else if (error instanceof NoConnectionError) {
            message = "No internet connection";
        } else if (error instanceof AuthFailureError) {
            message = "Authentication failure";
        } else if (error instanceof ServerError) {
            message = "Server error - check URL or server";
        } else if (error instanceof NetworkError) {
            message = "Network error";
        } else if (error instanceof ParseError) {
            message = "Invalid server response";
        }
        Log.e(TAG, "Volley error: " + message, error);
        Toast.makeText(this, message, Toast.LENGTH_LONG).show();
        tvResult.setText(message);
    }
}
