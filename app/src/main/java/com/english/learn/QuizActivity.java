package com.english.learn;

import android.animation.*;
import android.app.*;
import android.content.*;
import android.content.res.*;
import android.graphics.*;
import android.graphics.drawable.*;
import android.media.*;
import android.net.*;
import android.os.*;
import android.text.*;
import android.text.style.*;
import android.util.*;
import android.view.*;
import android.view.View.*;
import android.view.animation.*;
import android.webkit.*;
import android.widget.*;
import androidx.annotation.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import java.io.*;
import java.text.*;
import java.util.*;
import java.util.regex.*;
import org.json.*;
import androidx.cardview.widget.CardView;

public class QuizActivity extends AppCompatActivity {
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.quiz);
		initialize(_savedInstanceState);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
	}
	
	private void initializeLogic() {
		LinearLayout layout = findViewById(R.id.levelContainer);
		SharedPreferences prefs = getSharedPreferences("quiz_progress", MODE_PRIVATE);
		String[] difficulties = {"Easy", "Normal", "Hard"};
		
		for (int level = 1; level <= 10; level++) {
			CardView card = new CardView(this);
			LinearLayout cardLayout = new LinearLayout(this);
			cardLayout.setOrientation(LinearLayout.VERTICAL);
			cardLayout.setPadding(32, 32, 32, 32);
			
			TextView levelText = new TextView(this);
			levelText.setText("Level " + level);
			levelText.setTextSize(20);
			levelText.setTypeface(null, Typeface.BOLD);
			
			Spinner difficultySpinner = new Spinner(this);
			ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, difficulties);
			difficultySpinner.setAdapter(adapter);
			
			int savedStars = prefs.getInt("level_" + level + "_stars", 0);
			boolean unlocked = level == 1 || prefs.getBoolean("level_" + (level - 1) + "_completed", false);
			
			TextView starView = new TextView(this);
			starView.setText("⭐".repeat(savedStars));
			starView.setTextSize(18);
			
			Button startBtn = new Button(this);
			startBtn.setText("Start Quiz");
			startBtn.setEnabled(unlocked);
			
			final int selectedLevel = level;
			startBtn.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View v) {
					String difficulty = difficultySpinner.getSelectedItem().toString();
					Intent i = new Intent(QuizActivity.this, MixedQuizActivity.class);
					i.putExtra("level", selectedLevel);
					i.putExtra("difficulty", difficulty);
					startActivity(i);
				}
			});
			
			cardLayout.addView(levelText);
			cardLayout.addView(difficultySpinner);
			cardLayout.addView(starView);
			cardLayout.addView(startBtn);
			
			card.addView(cardLayout);
			card.setContentPadding(16, 16, 16, 16);
			card.setCardElevation(8);
			card.setRadius(16);
			card.setUseCompatPadding(true);
			
			LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
			LinearLayout.LayoutParams.MATCH_PARENT,
			LinearLayout.LayoutParams.WRAP_CONTENT
			);
			params.setMargins(16, 16, 16, 16);
			card.setLayoutParams(params);
			
			layout.addView(card);
		}
	}
	
}