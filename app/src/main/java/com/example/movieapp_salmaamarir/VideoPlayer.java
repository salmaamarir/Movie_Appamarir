package com.example.movieapp_salmaamarir;

import android.content.res.Configuration;
import android.os.Bundle;
import android.webkit.WebView;
import androidx.appcompat.app.AppCompatActivity;

public class VideoPlayer extends AppCompatActivity {
    private WebView webView;
    private String videoUrl;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_video_player);

        // Get the video URL from the intent
        videoUrl = getIntent().getStringExtra("videoUrl");

        // Initialize the WebView
        webView = findViewById(R.id.webView);
        webView.getSettings().setJavaScriptEnabled(true);

        // Load the video URL in the WebView
        if (videoUrl != null) {
            webView.loadUrl(videoUrl);
        }
    }

    @Override
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        if (webView != null && videoUrl != null) {
            webView.loadUrl(videoUrl);
        }
    }
}
