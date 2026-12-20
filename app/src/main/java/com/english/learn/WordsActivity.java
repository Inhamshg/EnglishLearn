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
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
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

public class WordsActivity extends AppCompatActivity {
	
	private ScrollView vscroll1;
	private LinearLayout linear1;
	private LinearLayout layoutWords;
	private Button btnPrev;
	private Button btnNext;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.words);
		initialize(_savedInstanceState);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		vscroll1 = findViewById(R.id.vscroll1);
		linear1 = findViewById(R.id.linear1);
		layoutWords = findViewById(R.id.layoutWords);
		btnPrev = findViewById(R.id.btnPrev);
		btnNext = findViewById(R.id.btnNext);
	}
	
	private void initializeLogic() {
		final String[] englishWords = {
			"Apple", "House", "Water", "Book", "Sun", "Moon", "Star", "Chair", "Table", "Pen",
			"Bag", "Foot", "Hand", "Eye", "Ear", "Mouth", "Nose", "Head", "Leg", "Boy",
			"Girl", "Father", "Mother", "Brother", "Sister", "Man", "Woman", "Friend", "Enemy", "Food"
		};
		
		final String[] hausaWords = {
			"Tuffa", "Gida", "Ruwa", "Littafi", "Rana", "Wata", "Tauraro", "Kujera", "Tebur", "Alƙalami",
			"Jaka", "Kafa", "Hannu", "Ido", "Kunne", "Baki", "Hanci", "Kai", "Ƙafa", "Yaro",
			"Yarinya", "Uba", "Uwa", "Dan Uwa", "Yar Uwa", "Namiji", "Mace", "Aboki", "Maƙiyi", "Abinci"
		};
		
		final int pageSize = 10;
		final int[] pageIndex = {0};
		final int totalWords = englishWords.length;
		
		LinearLayout layoutWords = findViewById(R.id.layoutWords);
		Button btnNext = findViewById(R.id.btnNext);
		Button btnPrev = findViewById(R.id.btnPrev);
		
		// --- Display First Page ---
		{
			layoutWords.removeAllViews();
			int start = pageIndex[0] * pageSize;
			int end = Math.min(start + pageSize, englishWords.length);
			
			for (int i = start; i < end; i++) {
				CardView card = new CardView(WordsActivity.this);
				LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(
				LinearLayout.LayoutParams.MATCH_PARENT,
				LinearLayout.LayoutParams.WRAP_CONTENT);
				cardParams.setMargins(0, 0, 0, 16);
				card.setLayoutParams(cardParams);
				card.setRadius(18);
				card.setCardElevation(8);
				card.setCardBackgroundColor(Color.WHITE);
				
				LinearLayout innerLayout = new LinearLayout(WordsActivity.this);
				innerLayout.setOrientation(LinearLayout.VERTICAL);
				innerLayout.setPadding(32, 32, 32, 32);
				
				TextView textEng = new TextView(WordsActivity.this);
				textEng.setText("ENGLISH: " + englishWords[i]);
				textEng.setTextSize(18);
				textEng.setTypeface(null, Typeface.BOLD);
				textEng.setTextColor(Color.BLACK);
				
				TextView textHau = new TextView(WordsActivity.this);
				textHau.setText("HAUSA: " + hausaWords[i]);
				textHau.setTextSize(16);
				textHau.setTextColor(Color.DKGRAY);
				
				innerLayout.addView(textEng);
				innerLayout.addView(textHau);
				card.addView(innerLayout);
				layoutWords.addView(card);
			}
		}
		
		// --- Next Button ---
		btnNext.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v) {
				if ((pageIndex[0] + 1) * pageSize < totalWords) {
					pageIndex[0]++;
					layoutWords.removeAllViews();
					int start = pageIndex[0] * pageSize;
					int end = Math.min(start + pageSize, englishWords.length);
					
					for (int i = start; i < end; i++) {
						CardView card = new CardView(WordsActivity.this);
						LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(
						LinearLayout.LayoutParams.MATCH_PARENT,
						LinearLayout.LayoutParams.WRAP_CONTENT);
						cardParams.setMargins(0, 0, 0, 16);
						card.setLayoutParams(cardParams);
						card.setRadius(18);
						card.setCardElevation(8);
						card.setCardBackgroundColor(Color.WHITE);
						
						LinearLayout innerLayout = new LinearLayout(WordsActivity.this);
						innerLayout.setOrientation(LinearLayout.VERTICAL);
						innerLayout.setPadding(32, 32, 32, 32);
						
						TextView textEng = new TextView(WordsActivity.this);
						textEng.setText("ENGLISH: " + englishWords[i]);
						textEng.setTextSize(18);
						textEng.setTypeface(null, Typeface.BOLD);
						textEng.setTextColor(Color.BLACK);
						
						TextView textHau = new TextView(WordsActivity.this);
						textHau.setText("HAUSA: " + hausaWords[i]);
						textHau.setTextSize(16);
						textHau.setTextColor(Color.DKGRAY);
						
						innerLayout.addView(textEng);
						innerLayout.addView(textHau);
						card.addView(innerLayout);
						layoutWords.addView(card);
					}
				} else {
					Toast.makeText(getApplicationContext(), "Last page reached", Toast.LENGTH_SHORT).show();
				}
			}
		});
		
		// --- Previous Button ---
		btnPrev.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v) {
				if (pageIndex[0] > 0) {
					pageIndex[0]--;
					layoutWords.removeAllViews();
					int start = pageIndex[0] * pageSize;
					int end = Math.min(start + pageSize, englishWords.length);
					
					for (int i = start; i < end; i++) {
						CardView card = new CardView(WordsActivity.this);
						LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(
						LinearLayout.LayoutParams.MATCH_PARENT,
						LinearLayout.LayoutParams.WRAP_CONTENT);
						cardParams.setMargins(0, 0, 0, 16);
						card.setLayoutParams(cardParams);
						card.setRadius(18);
						card.setCardElevation(8);
						card.setCardBackgroundColor(Color.WHITE);
						
						LinearLayout innerLayout = new LinearLayout(WordsActivity.this);
						innerLayout.setOrientation(LinearLayout.VERTICAL);
						innerLayout.setPadding(32, 32, 32, 32);
						
						TextView textEng = new TextView(WordsActivity.this);
						textEng.setText("ENGLISH: " + englishWords[i]);
						textEng.setTextSize(18);
						textEng.setTypeface(null, Typeface.BOLD);
						textEng.setTextColor(Color.BLACK);
						
						TextView textHau = new TextView(WordsActivity.this);
						textHau.setText("HAUSA: " + hausaWords[i]);
						textHau.setTextSize(16);
						textHau.setTextColor(Color.DKGRAY);
						
						innerLayout.addView(textEng);
						innerLayout.addView(textHau);
						card.addView(innerLayout);
						layoutWords.addView(card);
					}
				} else {
					Toast.makeText(getApplicationContext(), "This is the first page", Toast.LENGTH_SHORT).show();
				}
			}
		});
	}
	
}