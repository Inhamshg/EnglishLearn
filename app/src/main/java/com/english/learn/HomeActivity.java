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
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import java.io.*;
import java.text.*;
import java.util.*;
import java.util.regex.*;
import org.json.*;

public class HomeActivity extends AppCompatActivity {
	
	private LinearLayout linear1;
	private TextView textview1;
	private CardView card_alphabet;
	private CardView card_numbers;
	private CardView card_words;
	private CardView card_sentences;
	private CardView card_grammar;
	private CardView card_quiz;
	private LinearLayout linear2;
	private ImageView imageview1;
	private TextView textview2;
	private LinearLayout linear3;
	private ImageView imageview2;
	private TextView textview3;
	private LinearLayout linear4;
	private ImageView imageview3;
	private TextView textview4;
	private LinearLayout linear5;
	private ImageView imageview4;
	private TextView textview5;
	private LinearLayout linear6;
	private ImageView imageview5;
	private TextView textview6;
	private LinearLayout linear7;
	private ImageView imageview6;
	private TextView textview7;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.home);
		initialize(_savedInstanceState);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		linear1 = findViewById(R.id.linear1);
		textview1 = findViewById(R.id.textview1);
		card_alphabet = findViewById(R.id.card_alphabet);
		card_numbers = findViewById(R.id.card_numbers);
		card_words = findViewById(R.id.card_words);
		card_sentences = findViewById(R.id.card_sentences);
		card_grammar = findViewById(R.id.card_grammar);
		card_quiz = findViewById(R.id.card_quiz);
		linear2 = findViewById(R.id.linear2);
		imageview1 = findViewById(R.id.imageview1);
		textview2 = findViewById(R.id.textview2);
		linear3 = findViewById(R.id.linear3);
		imageview2 = findViewById(R.id.imageview2);
		textview3 = findViewById(R.id.textview3);
		linear4 = findViewById(R.id.linear4);
		imageview3 = findViewById(R.id.imageview3);
		textview4 = findViewById(R.id.textview4);
		linear5 = findViewById(R.id.linear5);
		imageview4 = findViewById(R.id.imageview4);
		textview5 = findViewById(R.id.textview5);
		linear6 = findViewById(R.id.linear6);
		imageview5 = findViewById(R.id.imageview5);
		textview6 = findViewById(R.id.textview6);
		linear7 = findViewById(R.id.linear7);
		imageview6 = findViewById(R.id.imageview6);
		textview7 = findViewById(R.id.textview7);
	}
	
	private void initializeLogic() {
		CardView card_alphabet, card_numbers, card_words, card_sentences, card_grammar, card_quiz;
		
		card_alphabet = findViewById(R.id.card_alphabet);
		card_numbers = findViewById(R.id.card_numbers);
		card_words = findViewById(R.id.card_words);
		card_sentences = findViewById(R.id.card_sentences);
		card_grammar = findViewById(R.id.card_grammar);
		card_quiz = findViewById(R.id.card_quiz);
		
		card_alphabet.setOnClickListener(v -> {
			startActivity(new Intent(HomeActivity.this, AlphabetActivity.class));
		});
		
		card_numbers.setOnClickListener(v -> {
			startActivity(new Intent(HomeActivity.this, NumbersActivity.class));
		});
		
		card_words.setOnClickListener(v -> {
			startActivity(new Intent(HomeActivity.this, WordsActivity.class));
		});
		
		card_sentences.setOnClickListener(v -> {
			startActivity(new Intent(HomeActivity.this, SentencesActivity.class));
		});
		
		card_grammar.setOnClickListener(v -> {
			startActivity(new Intent(HomeActivity.this, GrammarActivity.class));
		});
		
		card_quiz.setOnClickListener(v -> {
			startActivity(new Intent(HomeActivity.this, QuizActivity.class));
		});
		// Load animations
		Animation slideLeft = AnimationUtils.loadAnimation(this, R.anim.slide_in_left);
		Animation slideRight = AnimationUtils.loadAnimation(this, R.anim.slide_in_right);
		Animation bounce = AnimationUtils.loadAnimation(this, R.anim.bounce);
		
		// Apply animations
		card_alphabet.startAnimation(slideLeft);
		card_numbers.startAnimation(slideRight);
		card_words.startAnimation(slideLeft);
		card_sentences.startAnimation(slideRight);
		card_grammar.startAnimation(slideLeft);
		card_quiz.startAnimation(bounce);
	}
	
}