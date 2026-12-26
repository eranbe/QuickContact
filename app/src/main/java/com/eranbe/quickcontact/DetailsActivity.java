package com.eranbe.quickcontact;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class DetailsActivity extends AppCompatActivity {

    public static final String EXTRA_NAME = "extra_contact_name";
    public static final String EXTRA_PHONE = "extra_contact_phone";

    private String phoneNumber;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details);

        final TextView tvSummary = findViewById(R.id.tvSummary);
        final Button btnDial = findViewById(R.id.btnDial);
        final Button btnBack = findViewById(R.id.btnBack);

        final Intent receivedIntent = getIntent();
        String name =
                receivedIntent.getStringExtra(EXTRA_NAME);
        final String phone =
                receivedIntent.getStringExtra(EXTRA_PHONE);

        if (name == null) {
            name = "";
        }

        if (phone == null) {
            this.phoneNumber = phone;
        } else {
            this.phoneNumber = "";
        }

        tvSummary.setText(name + "\n" + this.phoneNumber);

        btnDial.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                openDialer();
            }
        });

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
    }

    private void openDialer() {
        final Uri telUri = Uri.parse("tel:" + this.phoneNumber);
        final Intent dialIntent =
                new Intent(Intent.ACTION_DIAL, telUri);

        try {
            startActivity(dialIntent);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(
                    DetailsActivity.this,
                    "לא נמצאה אפליקציית חייגן במכשיר",
                    Toast.LENGTH_SHORT
            ).show();
        }
    }
}