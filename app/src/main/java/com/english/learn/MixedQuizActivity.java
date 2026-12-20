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

public class MixedQuizActivity extends AppCompatActivity {
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.mixed_quiz);
		initialize(_savedInstanceState);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
	}
	
	private void initializeLogic() {
		// Define UI
		TextView questionText = findViewById(R.id.questionText);
		RadioGroup optionsGroup = findViewById(R.id.optionsGroup);
		RadioButton optionA = findViewById(R.id.optionA);
		RadioButton optionB = findViewById(R.id.optionB);
		RadioButton optionC = findViewById(R.id.optionC);
		RadioButton optionD = findViewById(R.id.optionD);
		Button btnNext = findViewById(R.id.btnNext);
		
		// Define data structures
		final ArrayList<String[]> quizQuestions = new ArrayList<>();
		final int[] currentIndex = {0};
		final int[] score = {0};
		final ArrayList<String> correctAnswers = new ArrayList<>();
		final ArrayList<String> userAnswers = new ArrayList<>();
		
		// Sample mixed questions (replace with your real data)
		final String[][] easyQuestions = {
			{"What is a noun?", "A person, place or thing", "A verb", "An adjective", "A pronoun", "A"},
			{"Choose a pronoun:", "Run", "She", "Big", "Eat", "B"},
			{"Pick the adjective:", "Quick", "Quickly", "Run", "He", "A"},
			{"'They' is a ____", "Noun", "Pronoun", "Verb", "Adverb", "B"},
			{"Choose a verb:", "Talk", "Blue", "Chair", "Him", "A"},
			{"What is a noun?", "A person, place or thing", "A verb", "An adjective", "A pronoun", "A"},
			{"Choose a pronoun:", "Run", "She", "Big", "Eat", "B"},
			{"Pick the adjective:", "Quick", "Quickly", "Run", "He", "A"},
			{"'They' is a ____", "Noun", "Pronoun", "Verb", "Adverb", "B"},
			{"Choose a verb:", "Talk", "Blue", "Chair", "Him", "A"},
			{"What is an adjective?", "Describes a noun", "Shows action", "Replaces noun", "Connects words", "A"},
			{"Which is a verb?", "Eat", "Red", "Happy", "She", "A"},
			{"'We' is an example of:", "Noun", "Verb", "Pronoun", "Adjective", "C"},
			{"Pick the noun:", "Run", "Apple", "Quick", "Him", "B"},
			{"Which is an adverb?", "Quickly", "Quick", "She", "Book", "A"},
			{"What is a pronoun?", "Replaces a noun", "Describes a noun", "An action", "A place", "A"},
			{"Choose the adjective:", "Beautiful", "Run", "He", "There", "A"},
			{"What is a verb?", "An action word", "A describing word", "A name", "A place", "A"},
			{"Which one is a noun?", "Book", "Run", "Blue", "Fast", "A"},
			{"Identify the verb:", "Jump", "Blue", "Fast", "Him", "A"},
			{"What does an adjective do?", "Describes a noun", "Shows time", "Names things", "Replaces noun", "A"},
			{"Choose the adverb:", "Slowly", "Slow", "Book", "She", "A"},
			{"'He' is a:", "Noun", "Pronoun", "Adjective", "Verb", "B"},
			{"Pick the pronoun:", "They", "Jump", "Quick", "Tree", "A"},
			{"Which is a verb?", "Run", "Big", "She", "Tree", "A"},
			{"Select the noun:", "Chair", "Jump", "Bright", "He", "A"},
			{"What is 'kindly'?", "Adverb", "Verb", "Noun", "Pronoun", "A"},
			{"Which one shows action?", "Dance", "Kind", "Chair", "She", "A"},
			{"Choose the describing word:", "Tall", "He", "Run", "Desk", "A"},
			{"'It' is used as a:", "Pronoun", "Noun", "Verb", "Adverb", "A"},
			{"Select the correct adjective:", "Soft", "Walk", "Them", "Pen", "A"},
			{"Find the adverb:", "Loudly", "Loud", "Bag", "He", "A"},
			{"Choose a verb:", "Eat", "Green", "Girl", "Him", "A"},
			{"What type of word is 'they'?", "Pronoun", "Verb", "Adverb", "Noun", "A"},
			{"Pick the noun:", "House", "Fast", "Him", "Bright", "A"},
			{"'Quick' is a:", "Adjective", "Verb", "Pronoun", "Noun", "A"},
			{"Which is an adverb?", "Silently", "Silent", "Girl", "He", "A"},
			{"'Run' is a:", "Verb", "Noun", "Pronoun", "Adjective", "A"},
			{"Choose the pronoun:", "I", "Eat", "Tall", "Chair", "A"},
			{"Pick the describing word:", "Beautiful", "Book", "He", "Dance", "A"},
			{"Which word replaces a noun?", "It", "Jump", "Blue", "Table", "A"},
			{"'She' is a:", "Pronoun", "Adverb", "Verb", "Adjective", "A"},
			{"Find the noun:", "Dog", "Quick", "Fast", "He", "A"},
			{"What is 'loudly'?", "Adverb", "Adjective", "Pronoun", "Verb", "A"},
			{"Choose the action word:", "Swim", "Big", "We", "Smart", "A"},
			{"'Happy' is an:", "Adjective", "Adverb", "Verb", "Noun", "A"},
			{"Pick the correct verb:", "Talk", "He", "Bright", "Pen", "A"},
			{"What type of word is 'her'?", "Pronoun", "Adjective", "Noun", "Verb", "A"},
			{"Choose the adverb:", "Quickly", "He", "Book", "Green", "A"},
			{"Select the noun:", "Apple", "Fast", "She", "Blue", "A"},
			{"'I' is a:", "Pronoun", "Noun", "Verb", "Adjective", "A"},
			{"Choose the adjective:", "Soft", "Run", "Tree", "Him", "A"},
			{"Which is an action word?", "Jump", "Chair", "Kind", "He", "A"},
			{"'Them' is a:", "Pronoun", "Verb", "Noun", "Adverb", "A"},
			{"Find the correct describing word:", "Beautiful", "Book", "He", "Walk", "A"},
		};
		
		final String[][] normalQuestions = {
			{"Which is an abstract noun?", "Love", "Table", "Cat", "Lagos", "A"},
			{"Identify the adverb:", "Quickly", "Quick", "He", "Run", "A"},
			{"'Beautiful' describes a noun. It is a:", "Verb", "Adjective", "Pronoun", "Adverb", "B"},
			{"Choose the correct pronoun:", "They", "Run", "Eating", "Red", "A"},
			{"Choose an example of a verb:", "Dance", "Tall", "Them", "Smart", "A"},
			{"Which sentence uses a noun?", "The cat sleeps", "She quickly ran", "They are tall", "Run fast", "A"},
			{"Identify the pronoun in the sentence: 'They went home.'", "They", "Went", "Home", "None", "A"},
			{"Which one is an adjective?", "Happy", "Happily", "Run", "Us", "A"},
			{"Choose the verb in the sentence: 'Birds fly.'", "Birds", "Fly", "The", "Blue", "B"},
			{"What does a pronoun do?", "Replaces a noun", "Names a place", "Describes a verb", "Shows feeling", "A"},
			{"Which word is an adverb?", "Quickly", "Quick", "Cat", "Tall", "A"},
			{"What is the function of an adjective?", "Describes nouns", "Shows action", "Replaces verbs", "Names things", "A"},
			{"Choose the sentence with a verb:", "She runs daily", "He is tall", "The red ball", "My sister", "A"},
			{"What is the noun in: 'The boy eats rice.'", "Boy", "Eats", "Rice", "Both A and C", "D"},
			{"Which is a compound noun?", "Toothbrush", "Clean", "It", "Ran", "A"},
			{"Pick the pronoun:", "We", "Fast", "Run", "Eat", "A"},
			{"'Happily' is a(n):", "Adverb", "Verb", "Adjective", "Noun", "A"},
			{"Find the verb in: 'The girls dance.'", "Girls", "Dance", "The", "None", "B"},
			{"What is the adjective in: 'The small dog barked.'", "Small", "Dog", "Barked", "The", "A"},
			{"'Run' is an example of a:", "Verb", "Adverb", "Pronoun", "Noun", "A"},
			{"Choose the correct adverb:", "Softly", "Soft", "Chair", "She", "A"},
			{"Which is a proper noun?", "Nigeria", "Country", "Place", "Village", "A"},
			{"Identify the verb in: 'I write stories.'", "Write", "Stories", "I", "None", "A"},
			{"Pick the sentence with an adverb:", "She sings well", "He is kind", "The dog barks", "It is big", "A"},
			{"What part of speech is 'we'?", "Pronoun", "Adjective", "Verb", "Adverb", "A"},
			{"'Smart' is a(n):", "Adjective", "Verb", "Pronoun", "Noun", "A"},
			{"Which sentence contains a noun?", "The baby cried", "He ran fast", "They are here", "She dances", "A"},
			{"What kind of word is 'running'?", "Verb", "Pronoun", "Adjective", "Noun", "A"},
			{"Pick the adverb in: 'He speaks slowly.'", "Slowly", "He", "Speaks", "None", "A"},
			{"Choose the adjective in: 'She has a bright smile.'", "Bright", "Smile", "She", "Has", "A"},
			{"Which of these is a collective noun?", "Team", "Boy", "Chair", "She", "A"},
			{"'I', 'you', 'they' are all:", "Pronouns", "Nouns", "Verbs", "Adverbs", "A"},
			{"Find the noun in: 'The bird sings.'", "Bird", "Sings", "The", "None", "A"},
			{"Which word shows an action?", "Play", "Soft", "Blue", "She", "A"},
			{"Choose the correct sentence:", "He is running", "She quickly", "Fast the cat", "Happy eats", "A"},
			{"What is the pronoun in: 'We love music.'", "We", "Love", "Music", "None", "A"},
			{"Identify the adjective in: 'The tasty soup is hot.'", "Tasty", "Soup", "Hot", "Both A and C", "D"},
			{"'Eat' is a:", "Verb", "Noun", "Adverb", "Pronoun", "A"},
			{"Which is an abstract noun?", "Happiness", "Table", "Walk", "He", "A"},
			{"Choose the correct verb:", "Talk", "Blue", "Him", "Tall", "A"},
			{"'Friendly' is a(n):", "Adjective", "Adverb", "Pronoun", "Verb", "A"},
			{"Which one is a demonstrative pronoun?", "This", "She", "I", "You", "A"},
			{"Pick the noun from this list:", "Car", "Quick", "Fast", "He", "A"},
			{"Find the correct sentence:", "She eats well", "Eats she well", "Well she eats", "Eat she well", "A"},
			{"Which is an example of a verb?", "Run", "Red", "Him", "Chair", "A"},
			{"What kind of word is 'honesty'?", "Abstract noun", "Verb", "Pronoun", "Adjective", "A"},
			{"Choose the adverb in: 'They danced beautifully.'", "Beautifully", "They", "Danced", "None", "A"},
			{"Identify the noun in: 'Books are useful.'", "Books", "Are", "Useful", "None", "A"},
			{"Pick the correct pronoun:", "Them", "Tall", "Blue", "Dance", "A"},
			{"Which sentence uses an adjective?", "The blue sky", "Run fast", "They walked", "She is she", "A"},
			{"'Bravely' is a:", "Adverb", "Adjective", "Verb", "Noun", "A"},
			{"What part of speech is 'eat'?", "Verb", "Adjective", "Noun", "Pronoun", "A"},
			{"Choose the sentence with a pronoun:", "He is my friend", "Book is big", "Sky is blue", "Bag is full", "A"},
			{"Which of the following is an adverb?", "Quickly", "Quick", "He", "Pen", "A"},
			{"What kind of word is 'laugh'?", "Verb", "Pronoun", "Adjective", "Noun", "A"},
		};
		
		final String[][] hardQuestions = {
			{"Identify the correct use of an adverb:", "He runs quickly.", "He quickly run.", "He quick runs.", "Runs he quickly.", "A"},
			{"'Wisdom' is an example of a/an:", "Abstract noun", "Proper noun", "Adjective", "Verb", "A"},
			{"Choose a transitive verb:", "Buy", "Go", "Sleep", "Arrive", "A"},
			{"Which sentence has a proper noun?", "Ali went home.", "He ran fast.", "She eats.", "They sleep.", "A"},
			{"Which sentence contains an adjective?", "The tall man ran.", "He runs.", "They dance.", "I sleep.", "A"},
			{"Which sentence contains a transitive verb?", "She wrote a letter", "He sleeps", "They ran quickly", "It is raining", "A"},
			{"Identify the reflexive pronoun:", "Myself", "He", "She", "Them", "A"},
			{"Which sentence contains a linking verb?", "The soup smells delicious", "He ran fast", "She sang a song", "They walk daily", "A"},
			{"What is the function of an auxiliary verb?", "Helps the main verb", "Describes nouns", "Names a place", "Replaces nouns", "A"},
			{"Which is a demonstrative adjective?", "That", "She", "We", "Fast", "A"},
			{"'Whom' is used as:", "An object pronoun", "A subject", "A verb", "An adjective", "A"},
			{"Identify the sentence with a prepositional phrase:", "The cat is under the table", "He walks fast", "She is tall", "They danced", "A"},
			{"What kind of noun is 'water'?", "Uncountable noun", "Collective noun", "Proper noun", "Abstract noun", "A"},
			{"Choose the sentence with a modal verb:", "She can swim", "He plays football", "They are happy", "It rains heavily", "A"},
			{"'Either' in 'Either of them' is a:", "Distributive pronoun", "Reflexive pronoun", "Demonstrative pronoun", "Indefinite pronoun", "A"},
			{"What is an abstract noun?", "A noun for an idea or quality", "A physical object", "An action word", "A pronoun", "A"},
			{"Which is a complex sentence?", "Although he was late, he still joined us", "He came", "They left early", "She is kind", "A"},
			{"What is the past participle of 'go'?", "Gone", "Go", "Went", "Going", "A"},
			{"Identify the passive sentence:", "The cake was eaten by John", "John eats the cake", "He bakes cakes", "She cooked rice", "A"},
			{"'Have been' is used in which tense?", "Present perfect continuous", "Past simple", "Future perfect", "Past perfect", "A"},
			{"Which of these is a correlative conjunction?", "Either...or", "And", "But", "So", "A"},
			{"What part of speech is 'running' in 'Running is fun'?", "Gerund", "Verb", "Adjective", "Adverb", "A"},
			{"Choose the sentence in future perfect tense:", "She will have finished by noon", "She is finishing", "She finishes", "She has finished", "A"},
			{"'Whose' is a:", "Possessive pronoun", "Interrogative noun", "Demonstrative adjective", "Linking verb", "A"},
			{"Which is an example of subjunctive mood?", "If I were rich, I'd travel", "She is happy", "He was late", "They go home", "A"},
			{"Identify the finite verb:", "Writes", "To write", "Writing", "Written", "A"},
			{"What is the correct comparative form of 'good'?", "Better", "More good", "Gooder", "Best", "A"},
			{"Choose the proper sequence of tenses:", "He said he would come", "He said he comes", "He says he came", "He says he will came", "A"},
			{"What is an intensifier?", "Word that strengthens adjectives", "A verb", "A noun", "A pronoun", "A"},
			{"Which word is a past perfect tense verb?", "Had eaten", "Have eat", "Is eating", "Eat", "A"},
			{"Identify the sentence with a noun clause:", "I know that he is honest", "He is honest", "That he is honest", "He knows", "A"},
			{"Which word is an indefinite pronoun?", "Someone", "He", "Which", "Quick", "A"},
			{"What is the function of 'not' in a sentence?", "Negates the verb", "Acts as a noun", "Describes a noun", "Acts as pronoun", "A"},
			{"Choose the correct order of adjectives:", "A beautiful old red car", "A red old beautiful car", "An old beautiful red car", "A red beautiful old car", "A"},
			{"What is a causative verb?", "Makes someone else do something", "Expresses doubt", "Shows place", "Names a person", "A"},
			{"Which of the following is a phrasal verb?", "Give up", "Gives", "Giving", "Given", "A"},
			{"Identify the gerund phrase:", "Swimming in the lake is fun", "She swims", "He is fast", "In the lake", "A"},
			{"Which is an example of an adjective clause?", "The man who called you is my uncle", "The man is here", "Who called you", "My uncle", "A"},
			{"'Neither' is used as:", "A negative choice word", "A verb", "An adjective", "A preposition", "A"},
			{"Find the correct relative pronoun:", "Which", "He", "You", "Fast", "A"},
			{"'Should have gone' is:", "Modal perfect", "Past simple", "Future perfect", "Present continuous", "A"},
			{"What is the superlative of 'bad'?", "Worst", "Badder", "More bad", "Baddest", "A"},
			{"'He had been reading' is an example of:", "Past perfect continuous", "Present perfect", "Future perfect", "Past simple", "A"},
			{"Choose the word that acts as an adverb of frequency:", "Always", "Slowly", "Now", "Here", "A"},
			{"Which is a countable noun?", "Book", "Water", "Rice", "Air", "A"},
			{"Choose the present participle:", "Eating", "Ate", "Eaten", "Eats", "A"},
			{"'Would you mind opening the window?' is an example of:", "Polite request", "Command", "Suggestion", "Order", "A"},
			{"Identify the sentence with inversion:", "Never have I seen such beauty", "I have never seen beauty", "She is beautiful", "Beauty is there", "A"},
			{"Which sentence uses reported speech?", "She said she was tired", "She said: I am tired", "She says: I tired", "She is tired", "A"},
			{"Choose the adverb of manner:", "Carefully", "Often", "There", "Now", "A"},
			{"What is the indirect object in 'She gave him a gift'?", "Him", "Gift", "She", "Gave", "A"},
			{"Which word is a preposition?", "Under", "Fast", "Run", "He", "A"},
			{"Identify the auxiliary verb in 'They have eaten.'", "Have", "They", "Eaten", "None", "A"},
			{"What kind of sentence is 'Close the door'?", "Imperative", "Declarative", "Exclamatory", "Interrogative", "A"},
		};
		
		// Shuffle and pick 20
		Collections.shuffle(quizQuestions);
		while (quizQuestions.size() > 20) {
			quizQuestions.remove(quizQuestions.size() - 1);
		}
		
		// Load first question
		String[] q = quizQuestions.get(currentIndex[0]);
		questionText.setText(q[0]);
		optionA.setText("A. " + q[1]);
		optionB.setText("B. " + q[2]);
		optionC.setText("C. " + q[3]);
		optionD.setText("D. " + q[4]);
		
		// OnClick for Next Button
		btnNext.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v) {
				int selectedId = optionsGroup.getCheckedRadioButtonId();
				if (selectedId == -1) {
					Toast.makeText(MixedQuizActivity.this, "Please select an answer", Toast.LENGTH_SHORT).show();
					return;
				}
				
				RadioButton selectedBtn = findViewById(selectedId);
				String answer = "";
				if (selectedBtn == optionA) answer = "A";
				else if (selectedBtn == optionB) answer = "B";
				else if (selectedBtn == optionC) answer = "C";
				else if (selectedBtn == optionD) answer = "D";
				
				String correct = quizQuestions.get(currentIndex[0])[5];
				userAnswers.add(answer);
				correctAnswers.add(correct);
				if (answer.equals(correct)) score[0]++;
				
				currentIndex[0]++;
				if (currentIndex[0] < quizQuestions.size()) {
					String[] q = quizQuestions.get(currentIndex[0]);
					questionText.setText(q[0]);
					optionA.setText("A. " + q[1]);
					optionB.setText("B. " + q[2]);
					optionC.setText("C. " + q[3]);
					optionD.setText("D. " + q[4]);
					optionsGroup.clearCheck();
				} else {
					// Show score
					StringBuilder result = new StringBuilder();
					for (int i = 0; i < quizQuestions.size(); i++) {
						String[] ques = quizQuestions.get(i);
						result.append("Q").append(i + 1).append(": ").append(ques[0]).append("\n");
						result.append("Correct: ").append(ques[5]).append(", Your: ").append(userAnswers.get(i)).append("\n\n");
					}
					result.append("Your Score: ").append(score[0]).append(" / ").append(quizQuestions.size());
					
					new AlertDialog.Builder(MixedQuizActivity.this)
					.setTitle("Quiz Results")
					.setMessage(result.toString())
					.setCancelable(false)
					.setPositiveButton("OK", null)
					.show();
				}
			}
		});
	}
	
}