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
import android.widget.LinearLayout;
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

public class GrammarActivity extends AppCompatActivity {
	
	private LinearLayout layoutGrammar;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.grammar);
		initialize(_savedInstanceState);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		layoutGrammar = findViewById(R.id.layoutGrammar);
	}
	
	private void initializeLogic() {
		LinearLayout layout = findViewById(R.id.layoutGrammar);
		
		String[][] grammarTopics = {
			{"Nouns", "Words that name people, places, things, or ideas."},
			{"Pronouns", "Words that replace nouns in a sentence."},
			{"Verbs", "Words that express actions or states."},
			{"Adjectives", "Words that describe nouns."},
			{"Adverbs", "Words that describe verbs, adjectives, or other adverbs."},
			{"Prepositions", "Words that show direction, time, or place."},
			{"Conjunctions", "Words that connect words or sentences."},
			{"Interjections", "Words used to express strong emotion."},
			{"Tenses", "Used to express time of action (Past, Present, Future)."},
			{"Articles", "Words that define a noun as specific or unspecific."}
		};
		
		for (int i = 0; i < grammarTopics.length; i++) {
			CardView card = new CardView(this);
			LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(
			LinearLayout.LayoutParams.MATCH_PARENT,
			LinearLayout.LayoutParams.WRAP_CONTENT
			);
			cardParams.setMargins(0, 0, 0, 24);
			card.setLayoutParams(cardParams);
			card.setRadius(16);
			card.setCardElevation(10);
			card.setUseCompatPadding(true);
			
			LinearLayout inner = new LinearLayout(this);
			inner.setOrientation(LinearLayout.VERTICAL);
			inner.setPadding(32, 32, 32, 32);
			inner.setBackgroundColor(Color.WHITE);
			
			TextView title = new TextView(this);
			title.setText(grammarTopics[i][0]);
			title.setTextSize(20);
			title.setTypeface(null, Typeface.BOLD);
			title.setTextColor(Color.parseColor("#2C3E50"));
			
			TextView explanation = new TextView(this);
			explanation.setText(grammarTopics[i][1]);
			explanation.setTextSize(16);
			explanation.setTextColor(Color.parseColor("#555555"));
			explanation.setPadding(0, 8, 0, 16);
			
			Button quizBtn = new Button(this);
			quizBtn.setText("Start Quiz");
			quizBtn.setBackgroundColor(Color.parseColor("#4CAF50"));
			quizBtn.setTextColor(Color.WHITE);
			quizBtn.setAllCaps(false);
			
			final String topicName = grammarTopics[i][0];
			quizBtn.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View v) {
					Intent intent = new Intent(GrammarActivity.this, GrammarQuizActivity.class);
					intent.putExtra("topic", topicName);
					startActivity(intent);
				}
			});
			
			inner.addView(title);
			inner.addView(explanation);
			inner.addView(quizBtn);
			
			card.addView(inner);
			layout.addView(card);
		}
	}
	
}