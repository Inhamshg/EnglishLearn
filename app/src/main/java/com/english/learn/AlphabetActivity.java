package com.english.learn;

import android.animation.*;
import android.app.*;
import android.content.*;
import android.content.Intent;
import android.content.res.*;
import android.graphics.*;
import android.graphics.drawable.*;
import android.media.*;
import android.net.*;
import android.net.Uri;
import android.os.*;
import android.os.Bundle;
import android.text.*;
import android.text.style.*;
import android.util.*;
import android.view.*;
import android.view.View.*;
import android.view.animation.*;
import android.webkit.*;
import android.widget.*;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import java.io.*;
import java.io.InputStream;
import java.text.*;
import java.util.*;
import java.util.regex.*;
import org.json.*;

public class AlphabetActivity extends AppCompatActivity {
	
	private CardView cardAlphabet;
	private LinearLayout linear2;
	private LinearLayout linear1;
	private TextView textAlphabet;
	private TextView textWord;
	private ImageButton btnPrev;
	private ImageButton btnSound;
	private ImageButton btnNext;
	
	private Intent v = new Intent();
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.alphabet);
		initialize(_savedInstanceState);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		cardAlphabet = findViewById(R.id.cardAlphabet);
		linear2 = findViewById(R.id.linear2);
		linear1 = findViewById(R.id.linear1);
		textAlphabet = findViewById(R.id.textAlphabet);
		textWord = findViewById(R.id.textWord);
		btnPrev = findViewById(R.id.btnPrev);
		btnSound = findViewById(R.id.btnSound);
		btnNext = findViewById(R.id.btnNext);
	}
	
	private void initializeLogic() {
		cardAlphabet = findViewById(R.id.cardAlphabet);
		textAlphabet = findViewById(R.id.textAlphabet);
		textWord = findViewById(R.id.textWord);
		btnPrev = findViewById(R.id.btnPrev);
		btnNext = findViewById(R.id.btnNext);
		btnSound = findViewById(R.id.btnSound);
		
		final String[] alphabets = {
			"A","B","C","D","E","F","G","H","I","J",
			"K","L","M","N","O","P","Q","R","S","T",
			"U","V","W","X","Y","Z"
		};
		
		final String[] words = {
			"Apple","Ball","Cat","Dog","Egg","Fish","Goat","Hat","Ice","Jug",
			"Kite","Lion","Monkey","Nest","Orange","Pen","Queen","Rat","Sun","Tree",
			"Umbrella","Van","Watch","Xylophone","Yam","Zebra"
		};
		
		final int[] index = {0};
		
		textAlphabet.setText(alphabets[index[0]]);
		textWord.setText(words[index[0]]);
		
		btnNext.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v) {
				if (index[0] < alphabets.length - 1) {
					index[0]++;
					textAlphabet.setText(alphabets[index[0]]);
					textWord.setText(words[index[0]]);
					Animation anim = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.bounce);
					cardAlphabet.startAnimation(anim);
				}
			}
		});
		
		btnPrev.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v) {
				if (index[0] > 0) {
					index[0]--;
					textAlphabet.setText(alphabets[index[0]]);
					textWord.setText(words[index[0]]);
					Animation anim = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.bounce);
					cardAlphabet.startAnimation(anim);
				}
			}
		});
		
		btnSound.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v) {
				Toast.makeText(getApplicationContext(), "Coming soon", Toast.LENGTH_SHORT).show();
			}
		});
	}
	
}