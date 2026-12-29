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
    public static final String EXTRA_ADDRESS = "extra_contact_address";

    private String phoneNumber;
    private String address;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details);

        final TextView tvSummary = findViewById(R.id.tvSummary);
        final Button btnDial = findViewById(R.id.btnDial);
        final Button btnGeo = findViewById(R.id.btnGeo);
        final Button btnBack = findViewById(R.id.btnBack);

        final Intent receivedIntent = getIntent();
        String name =
                receivedIntent.getStringExtra(EXTRA_NAME);
        final String phone =
                receivedIntent.getStringExtra(EXTRA_PHONE);
        final String address =
                receivedIntent.getStringExtra(EXTRA_ADDRESS);

        if (name == null) {
            name = "";
        }

        if (phone == null) {
            this.phoneNumber = "";
        } else {
            this.phoneNumber = phone;
        }

        if (address == null) {
            this.address = "";
        } else {
            this.address = address;
        }

        tvSummary.setText(name + "\n" + this.phoneNumber + "\n" + this.address);

        btnDial.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                openDialer();
            }
        });


        btnGeo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                openGeo();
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

    private void openGeo() {
        // Replace spaces with '+' for the geo URI.
        final Uri geoUri = Uri.parse("geo:0,0?q="
                + this.address.replace(' ', '+'));
        final Intent geoIntent =
                new Intent(Intent.ACTION_VIEW, geoUri);

        try {
            startActivity(geoIntent);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(
                    DetailsActivity.this,
                    "לא נמצאה אפליקציית מפות",
                    Toast.LENGTH_SHORT
            ).show();
        }
    }

}