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

public class NumbersActivity extends AppCompatActivity {
	
	private CardView cardNumber;
	private LinearLayout linearButtons;
	private LinearLayout linear1;
	private TextView textNumber;
	private TextView textWord;
	private ImageButton btnPrev;
	private ImageButton btnSound;
	private ImageButton btnNext;
	
	private Intent v = new Intent();
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.numbers);
		initialize(_savedInstanceState);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		cardNumber = findViewById(R.id.cardNumber);
		linearButtons = findViewById(R.id.linearButtons);
		linear1 = findViewById(R.id.linear1);
		textNumber = findViewById(R.id.textNumber);
		textWord = findViewById(R.id.textWord);
		btnPrev = findViewById(R.id.btnPrev);
		btnSound = findViewById(R.id.btnSound);
		btnNext = findViewById(R.id.btnNext);
	}
	
	private void initializeLogic() {
		cardNumber = findViewById(R.id.cardNumber);
		textNumber = findViewById(R.id.textNumber);
		textWord = findViewById(R.id.textWord);
		btnPrev = findViewById(R.id.btnPrev);
		btnNext = findViewById(R.id.btnNext);
		btnSound = findViewById(R.id.btnSound);
		
		final String[] numbers = new String[100];
		final String[] words = new String[100];
		
		for (int i = 0; i < 100; i++) {
			numbers[i] = String.valueOf(i + 1);
		}
		
		// Kalmar lamba ta turanci
		String[] wordsRaw = {
			"One","Two","Three","Four","Five","Six","Seven","Eight","Nine","Ten",
			"Eleven","Twelve","Thirteen","Fourteen","Fifteen","Sixteen","Seventeen","Eighteen","Nineteen","Twenty",
			"Twenty-one","Twenty-two","Twenty-three","Twenty-four","Twenty-five","Twenty-six","Twenty-seven","Twenty-eight","Twenty-nine","Thirty",
			"Thirty-one","Thirty-two","Thirty-three","Thirty-four","Thirty-five","Thirty-six","Thirty-seven","Thirty-eight","Thirty-nine","Forty",
			"Forty-one","Forty-two","Forty-three","Forty-four","Forty-five","Forty-six","Forty-seven","Forty-eight","Forty-nine","Fifty",
			"Fifty-one","Fifty-two","Fifty-three","Fifty-four","Fifty-five","Fifty-six","Fifty-seven","Fifty-eight","Fifty-nine","Sixty",
			"Sixty-one","Sixty-two","Sixty-three","Sixty-four","Sixty-five","Sixty-six","Sixty-seven","Sixty-eight","Sixty-nine","Seventy",
			"Seventy-one","Seventy-two","Seventy-three","Seventy-four","Seventy-five","Seventy-six","Seventy-seven","Seventy-eight","Seventy-nine","Eighty",
			"Eighty-one","Eighty-two","Eighty-three","Eighty-four","Eighty-five","Eighty-six","Eighty-seven","Eighty-eight","Eighty-nine","Ninety",
			"Ninety-one","Ninety-two","Ninety-three","Ninety-four","Ninety-five","Ninety-six","Ninety-seven","Ninety-eight","Ninety-nine","One Hundred"
		};
		
		for (int i = 0; i < 100; i++) {
			words[i] = wordsRaw[i];
		}
		
		final int[] index = {0};
		
		textNumber.setText(numbers[index[0]]);
		textWord.setText(words[index[0]]);
		
		btnNext.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v) {
				if (index[0] < numbers.length - 1) {
					index[0]++;
					textNumber.setText(numbers[index[0]]);
					textWord.setText(words[index[0]]);
					Animation anim = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.bounce);
					cardNumber.startAnimation(anim);
				}
			}
		});
		
		btnPrev.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v) {
				if (index[0] > 0) {
					index[0]--;
					textNumber.setText(numbers[index[0]]);
					textWord.setText(words[index[0]]);
					Animation anim = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.bounce);
					cardNumber.startAnimation(anim);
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