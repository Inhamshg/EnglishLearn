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

public class GrammarQuizActivity extends AppCompatActivity {
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.grammar_quiz);
		initialize(_savedInstanceState);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
	}
	
	private void initializeLogic() {
		TextView txtQuestionNumber = findViewById(R.id.txtQuestionNumber);
		TextView txtQuestion = findViewById(R.id.txtQuestion);
		RadioGroup optionsGroup = findViewById(R.id.optionsGroup);
		RadioButton optionA = findViewById(R.id.optionA);
		RadioButton optionB = findViewById(R.id.optionB);
		RadioButton optionC = findViewById(R.id.optionC);
		RadioButton optionD = findViewById(R.id.optionD);
		Button btnNext = findViewById(R.id.btnNext);
		
		String topic = getIntent().getStringExtra("topic");
		
		final String[][] nounQuestions = {
			{"A noun is a ______.", "person, place or thing", "a type of food", "a number", "a verb", "A"},
			{"Which one is a noun?", "Run", "Beautiful", "City", "Quickly", "C"},
			{"Ali is a ______.", "noun", "verb", "pronoun", "adjective", "A"},
			{"What is a proper noun?", "A general name", "A name for an action", "A specific name", "A describing word", "C"},
			{"Which one is a common noun?", "Man", "Ali", "Nigeria", "Lagos", "A"},
			{"‘Class’ is an example of ______ noun.", "abstract", "proper", "collective", "material", "C"},
			{"Which of the following is an abstract noun?", "Love", "Table", "Chair", "Stone", "A"},
			{"Choose the material noun.", "Gold", "Smile", "Noise", "Team", "A"},
			{"‘Students’ is the plural form of ______.", "Student", "Study", "Studied", "Studying", "A"},
			{"Which one is not a noun?", "Happiness", "Run", "Table", "Bag", "B"},
			{"Is ‘happiness’ a noun?", "Yes", "No", "Sometimes", "Never", "A"},
			{"Identify the noun: 'She has a red car.'", "She", "has", "red", "car", "D"},
			{"Select the proper noun.", "Country", "Boy", "Fatima", "Fruit", "C"},
			{"‘Army’ refers to a group, so it is a ______ noun.", "collective", "abstract", "material", "proper", "A"},
			{"‘Wood’ is a ______ noun.", "proper", "material", "collective", "abstract", "B"},
			{"Which one is a countable noun?", "Water", "Air", "Book", "Rice", "C"},
			{"Which noun is uncountable?", "Book", "Table", "Sugar", "Pen", "C"},
			{"Choose the noun: 'He quickly opened the door.'", "quickly", "opened", "door", "He", "C"},
			{"‘Joy’ is an ______ noun.", "abstract", "collective", "material", "proper", "A"},
			{"‘Family’ is a ______ noun.", "material", "proper", "collective", "abstract", "C"},
			{"‘Teacher’ is a ______ noun.", "abstract", "common", "material", "proper", "B"},
			{"Which word is NOT a noun?", "Chair", "Apple", "Sing", "Bag", "C"},
			{"‘Salt’ is a ______ noun.", "proper", "abstract", "material", "common", "C"},
			{"‘Football team’ is a ______ noun.", "collective", "material", "proper", "abstract", "A"},
			{"‘Happiness’ is a ______ noun.", "material", "proper", "common", "abstract", "D"},
			{"Identify the noun: 'My brother is tall.'", "My", "brother", "is", "tall", "B"},
			{"‘Library’ is a ______ noun.", "proper", "common", "collective", "material", "B"},
			{"‘Oil’ is a ______ noun.", "material", "abstract", "collective", "common", "A"},
			{"‘Audience’ refers to a group, so it's a ______ noun.", "proper", "collective", "material", "abstract", "B"},
			{"Which one is an abstract noun?", "Pencil", "Hat", "Kindness", "Bag", "C"},
			{"Choose the proper noun.", "Table", "Love", "Zainab", "Air", "C"},
			{"‘Herd’ is a ______ noun.", "common", "abstract", "collective", "proper", "C"},
			{"‘Anger’ is a ______ noun.", "proper", "abstract", "collective", "common", "B"},
			{"‘Bottle’ is a ______ noun.", "material", "proper", "common", "abstract", "C"},
			{"‘London’ is a ______ noun.", "proper", "common", "material", "abstract", "A"},
			{"Choose the collective noun.", "Book", "Car", "Flock", "Bag", "C"},
			{"‘Honesty’ is an example of ______ noun.", "abstract", "material", "proper", "common", "A"},
			{"‘Sugar’ is a ______ noun.", "proper", "abstract", "common", "material", "D"},
			{"‘Students’ is the ______ form of ‘student’.", "singular", "plural", "abstract", "material", "B"},
			{"Identify the noun in: 'They laughed loudly.'", "They", "laughed", "loudly", "None", "A"},
			{"‘Bottle’ is a ______ noun.", "abstract", "collective", "material", "common", "D"},
			{"Which is a proper noun?", "boy", "city", "Kano", "school", "C"},
			{"‘Friendship’ is a/an ______ noun.", "proper", "abstract", "common", "material", "B"},
			{"Which noun cannot be touched?", "Glass", "Iron", "Happiness", "Phone", "C"},
			{"‘Teacher’, ‘Doctor’, and ‘Nurse’ are all ______ nouns.", "material", "proper", "common", "abstract", "C"},
			{"‘Courage’ is a/an ______ noun.", "material", "abstract", "proper", "common", "B"},
			{"‘Book’ is a ______ noun.", "common", "abstract", "collective", "material", "A"},
			{"Which is an example of an abstract noun?", "Run", "Stone", "Love", "Chair", "C"},
			{"Identify the collective noun.", "Computer", "Herd", "Air", "Water", "B"},
			{"Which one is a material noun?", "Book", "Gold", "Table", "Cat", "B"},
			{"‘Zainab’ is a ______ noun.", "common", "collective", "abstract", "proper", "D"},
			{"What type of noun is ‘Laughter’?", "common", "abstract", "material", "proper", "B"},
			{"‘Soap’ is a ______ noun.", "material", "abstract", "proper", "common", "A"},
			{"‘Shoes’ is the plural form of ______.", "Shoe", "Sho", "Shoe’s", "Shoes", "A"},
			{"‘Peace’ is an example of ______ noun.", "common", "material", "abstract", "collective", "C"},
			{"Which noun is used for a specific person or place?", "common", "abstract", "proper", "material", "C"},
			{"Which one is a noun?", "Run", "Swim", "Joy", "Quickly", "C"},
			{"‘Chair’ is a ______ noun.", "abstract", "common", "material", "proper", "B"},
			{"Which one is not a collective noun?", "Flock", "Group", "Pencil", "Team", "C"},
			{"Which one is an example of a compound noun?", "Notebook", "Book", "Note", "Pen", "A"},
			{"Choose the noun from: 'He ran fast.'", "ran", "fast", "He", "None", "C"},
			{"Identify the abstract noun.", "Love", "Pen", "Paper", "Bottle", "A"},
			{"‘Team’ is a ______ noun.", "abstract", "collective", "proper", "common", "B"},
			{"Which one is not a noun?", "Run", "Teacher", "Bag", "Book", "A"},
			{"‘Fire’ is a ______ noun.", "material", "abstract", "collective", "proper", "A"},
			{"‘Teacher’ is a ______ noun.", "common", "proper", "abstract", "collective", "A"},
			{"Which one is a proper noun?", "city", "John", "table", "apple", "B"},
			{"‘Joy’ is a/an ______ noun.", "abstract", "common", "material", "proper", "A"},
			{"‘Chocolate’ is a ______ noun.", "material", "proper", "collective", "abstract", "A"},
			{"Which one is an example of a collective noun?", "Family", "Love", "Book", "Pencil", "A"},
			{"‘India’ is a ______ noun.", "proper", "common", "material", "abstract", "A"},
			{"Which noun cannot be touched?", "Bag", "Chair", "Freedom", "Phone", "C"},
			{"‘Laughter’ is a/an ______ noun.", "abstract", "common", "material", "collective", "A"},
			{"‘Soldiers’ is the plural of ______.", "Soldier", "Soldierer", "Soldierss", "Sold", "A"},
			{"Which one is a noun of feeling?", "Anger", "Walk", "Book", "Fan", "A"},
			{"‘Blood’ is a ______ noun.", "abstract", "material", "proper", "collective", "B"},
			{"‘Mr. John’ is a ______ noun.", "proper", "common", "collective", "abstract", "A"},
			{"Which noun refers to an idea?", "Joy", "Glass", "Road", "Bag", "A"},
			{"‘Africa’ is a ______ noun.", "common", "proper", "abstract", "material", "B"},
			{"‘Committee’ is a noun that refers to a ______.", "person", "place", "group", "thing", "C"},
			{"Which noun refers to something we cannot see?", "Wind", "Table", "Pen", "Bag", "A"},
			{"‘Electricity’ is a ______ noun.", "material", "abstract", "proper", "common", "A"},
			{"‘Justice’ is an example of ______ noun.", "abstract", "common", "proper", "material", "A"},
			{"Which is the odd one out?", "Apple", "Banana", "Orange", "Run", "D"},
			{"‘Company’ is a ______ noun.", "abstract", "common", "collective", "proper", "C"},
			{"‘Bookshelf’ is a ______ noun.", "compound", "common", "proper", "abstract", "A"},
			{"Which noun is made of two words?", "Notebook", "Book", "Note", "Paper", "A"},
			{"‘Hope’ is an example of ______ noun.", "proper", "common", "abstract", "material", "C"},
			{"‘Leaves’ is the plural of ______.", "leaf", "leave", "live", "life", "A"},
			{"‘Rice’ is a ______ noun.", "countable", "abstract", "material", "collective", "C"},
			{"‘Doctor’ is a ______ noun.", "common", "abstract", "proper", "collective", "A"},
			{"Which one is not a proper noun?", "Lagos", "River", "Ali", "London", "B"},
		};
		
		final String[][] verbQuestions = {
			{"Which of the following is a verb?", "Run", "Happy", "Blue", "Chair", "A"},
			{"She ____ to the market yesterday.", "go", "went", "goes", "gone", "B"},
			{"I ____ my homework every day.", "do", "did", "does", "done", "A"},
			{"They ____ playing football now.", "are", "is", "was", "be", "A"},
			{"Choose the correct verb: He ____ fast.", "run", "runs", "ran", "runned", "B"},
			{"A verb shows:", "action or state", "color", "size", "sound", "A"},
			{"We ____ to school on foot.", "walk", "walking", "walks", "walked", "A"},
			{"She ____ dinner at the moment.", "cook", "cooked", "is cooking", "cooking", "C"},
			{"The dog ____ loudly.", "barks", "barked", "barking", "bark", "A"},
			{"He ____ his leg while running.", "break", "broke", "broken", "breaks", "B"},
			{"Which word is a verb?", "dance", "dancer", "dancing", "danced", "A"},
			{"They ____ a new house.", "build", "builds", "built", "building", "C"},
			{"She ____ every morning.", "exercise", "exercises", "exercised", "exercising", "B"},
			{"I ____ him yesterday.", "see", "saw", "seen", "seeing", "B"},
			{"Children ____ a lot of energy.", "have", "has", "had", "having", "A"},
			{"He ____ to be a doctor.", "want", "wants", "wanted", "wanting", "B"},
			{"We ____ TV now.", "watch", "watching", "watched", "are watching", "D"},
			{"She ____ the door.", "open", "opens", "opened", "opening", "C"},
			{"My phone ____ last night.", "ring", "rung", "rang", "rings", "C"},
			{"They ____ loudly.", "laugh", "laughed", "laughing", "laughs", "A"},
			{"He ____ me a letter.", "write", "wrote", "written", "writes", "B"},
			{"Which is the base form of the verb?", "writing", "wrote", "written", "write", "D"},
			{"She ____ very fast.", "run", "ran", "runs", "running", "C"},
			{"We ____ our hands before eating.", "wash", "washed", "washes", "washing", "A"},
			{"The baby ____ a lot.", "cry", "cries", "cried", "crying", "B"},
			{"He ____ the guitar well.", "play", "plays", "played", "playing", "B"},
			{"I ____ your help.", "need", "needed", "needing", "needs", "A"},
			{"She ____ the truth.", "tell", "tells", "told", "telling", "C"},
			{"They ____ to the party.", "come", "came", "comes", "coming", "B"},
			{"I ____ lunch now.", "eat", "eating", "eats", "am eating", "D"},
			{"The teacher ____ us English.", "teach", "teaches", "taught", "teaching", "B"},
			{"He ____ all night.", "sleep", "sleeps", "slept", "sleeping", "C"},
			{"I ____ to music daily.", "listen", "listens", "listened", "listening", "A"},
			{"She ____ in the mirror.", "look", "looks", "looked", "looking", "B"},
			{"They ____ a new game.", "play", "plays", "played", "playing", "C"},
			{"He ____ very early.", "wake", "wakes", "woke", "waking", "B"},
			{"We ____ the floor yesterday.", "clean", "cleaned", "cleans", "cleaning", "B"},
			{"She ____ a cake.", "bake", "baked", "bakes", "baking", "C"},
			{"I ____ a letter to my friend.", "write", "writes", "wrote", "writing", "C"},
			{"They ____ in the room now.", "sit", "sitting", "sat", "are sitting", "D"},
			{"He ____ the ball.", "kick", "kicked", "kicks", "kicking", "C"},
			{"I ____ the answer.", "know", "knew", "knows", "knowing", "A"},
			{"She ____ him well.", "know", "knew", "knows", "knowing", "C"},
			{"We ____ about it yesterday.", "talk", "talked", "talks", "talking", "B"},
			{"The bird ____ away.", "fly", "flies", "flew", "flying", "C"},
			{"They ____ the windows.", "close", "closes", "closed", "closing", "C"},
			{"He ____ the question.", "answer", "answers", "answered", "answering", "B"},
			{"The baby ____ milk.", "drink", "drinks", "drank", "drunk", "B"},
			{"I ____ a book now.", "read", "reading", "reads", "am reading", "D"},
			{"They ____ to the song.", "sing", "sang", "sings", "singing", "B"},
			{"He ____ fast every day.", "run", "runs", "ran", "running", "B"},
			{"We ____ soccer every weekend.", "play", "plays", "played", "playing", "A"},
			{"They ____ their homework.", "do", "does", "did", "doing", "A"},
			{"The sun ____ in the east.", "rise", "rose", "rises", "rising", "C"},
			{"Birds ____ in the sky.", "fly", "flies", "flew", "flying", "A"},
			{"She ____ a red dress.", "wear", "wears", "wore", "wearing", "B"},
			{"I ____ to the radio daily.", "listen", "listens", "listened", "listening", "A"},
			{"He ____ tea every morning.", "drink", "drinks", "drank", "drinking", "B"},
			{"They ____ a new song.", "sing", "sang", "sings", "singing", "A"},
			{"We ____ the road carefully.", "cross", "crossed", "crosses", "crossing", "B"},
			{"He ____ late yesterday.", "come", "comes", "came", "coming", "C"},
			{"I ____ to school every day.", "go", "goes", "went", "going", "A"},
			{"The cat ____ under the table.", "sleep", "sleeps", "slept", "sleeping", "B"},
			{"We ____ English in school.", "learn", "learns", "learned", "learning", "A"},
			{"She ____ a picture.", "draw", "draws", "drew", "drawing", "B"},
			{"They ____ their hands before eating.", "wash", "washes", "washed", "washing", "A"},
			{"I ____ my clothes yesterday.", "iron", "irons", "ironed", "ironing", "C"},
			{"He ____ the bell.", "ring", "rings", "rang", "ringing", "C"},
			{"We ____ rice today.", "cook", "cooked", "cooks", "cooking", "B"},
			{"She ____ for the exam.", "prepare", "prepares", "prepared", "preparing", "B"},
			{"They ____ to the teacher.", "talk", "talked", "talks", "talking", "A"},
			{"He ____ her name.", "remember", "remembers", "remembered", "remembering", "B"},
			{"I ____ to do my best.", "try", "tries", "tried", "trying", "A"},
			{"She ____ the answer correctly.", "guess", "guesses", "guessed", "guessing", "C"},
			{"We ____ a taxi.", "book", "books", "booked", "booking", "C"},
			{"The dog ____ at night.", "bark", "barks", "barked", "barking", "B"},
			{"He ____ down quickly.", "sit", "sits", "sat", "sitting", "C"},
			{"I ____ the window.", "open", "opens", "opened", "opening", "A"},
			{"They ____ the door tightly.", "shut", "shuts", "shutted", "shutting", "A"},
			{"She ____ the baby.", "feed", "feeds", "fed", "feeding", "C"},
			{"He ____ his pen.", "lose", "loses", "lost", "losing", "C"},
			{"I ____ with a pen.", "write", "writes", "wrote", "writing", "A"},
			{"They ____ loudly in class.", "speak", "speaks", "spoke", "speaking", "C"},
			{"She ____ about her day.", "talk", "talked", "talks", "talking", "B"},
			{"He ____ too much sugar.", "take", "takes", "took", "taking", "B"},
			{"I ____ the phone ring.", "hear", "hears", "heard", "hearing", "C"},
			{"We ____ our friend.", "meet", "meets", "met", "meeting", "C"},
			{"She ____ a mistake.", "make", "makes", "made", "making", "C"},
			{"He ____ fast last night.", "run", "runs", "ran", "running", "C"},
			{"They ____ games daily.", "play", "plays", "played", "playing", "A"},
			{"She ____ food quickly.", "eat", "eats", "ate", "eating", "B"},
			{"He ____ to his mother.", "write", "writes", "wrote", "writing", "C"},
			{"We ____ in the river.", "swim", "swam", "swims", "swimming", "B"},
			{"I ____ the door open.", "leave", "leaves", "left", "leaving", "C"},
			{"They ____ the wrong road.", "take", "took", "takes", "taking", "B"},
			{"She ____ the baby to sleep.", "rock", "rocks", "rocked", "rocking", "C"},
			{"He ____ his jacket.", "wear", "wears", "wore", "wearing", "C"},
			{"I ____ the answer yesterday.", "know", "knew", "knows", "knowing", "B"},
			{"They ____ the teacher's advice.", "follow", "follows", "followed", "following", "C"},
			{"She ____ him with kindness.", "treat", "treats", "treated", "treating", "C"},
			{"He ____ all his books.", "read", "reads", "readed", "reading", "A"},
			{"I ____ the glass.", "break", "broke", "broken", "breaking", "B"},
			{"They ____ us yesterday.", "call", "called", "calls", "calling", "B"},
			{"We ____ happily.", "live", "lives", "lived", "living", "A"},
			{"She ____ the truth.", "speak", "speaks", "spoke", "speaking", "C"},
			{"He ____ for help.", "shout", "shouts", "shouted", "shouting", "C"},
			{"I ____ a message to him.", "send", "sends", "sent", "sending", "C"},
			{"They ____ the car.", "wash", "washes", "washed", "washing", "C"},
			{"She ____ early in the morning.", "wake", "woke", "wakes", "waking", "B"},
			{"He ____ a beautiful song.", "sing", "sang", "sings", "singing", "B"},
			{"We ____ the movie last night.", "watch", "watched", "watches", "watching", "B"},
			{"I ____ about you.", "dream", "dreams", "dreamed", "dreaming", "A"},
			{"They ____ a game.", "play", "played", "plays", "playing", "B"},
			{"He ____ a good answer.", "give", "gave", "gives", "giving", "B"},
			{"She ____ up early.", "get", "got", "gets", "getting", "B"},
			{"We ____ our homework.", "complete", "completes", "completed", "completing", "C"},
			{"I ____ my friend at school.", "see", "sees", "saw", "seeing", "C"},
			{"They ____ to the beach.", "go", "goes", "went", "going", "C"},
			{"He ____ quietly.", "sit", "sits", "sat", "sitting", "C"},
			{"She ____ loudly.", "laugh", "laughs", "laughed", "laughing", "B"},
			{"We ____ a car.", "drive", "drives", "drove", "driving", "C"},
			{"I ____ my shoes.", "polish", "polished", "polishes", "polishing", "B"},
			{"They ____ books in the library.", "read", "reads", "reading", "readed", "A"},
			{"He ____ a letter to her.", "write", "writes", "wrote", "writing", "C"},
			{"She ____ a story.", "tell", "tells", "told", "telling", "C"},
			{"I ____ to my mother daily.", "talk", "talks", "talked", "talking", "A"},
			{"They ____ over the fence.", "jump", "jumps", "jumped", "jumping", "C"},
			{"He ____ his shirt.", "fold", "folds", "folded", "folding", "C"},
			{"We ____ our hands.", "clap", "clapped", "claps", "clapping", "B"},
			{"She ____ flowers.", "plant", "plants", "planted", "planting", "B"},
			{"I ____ to the music.", "dance", "danced", "dances", "dancing", "A"},
			{"They ____ in the park.", "run", "runs", "ran", "running", "A"},
			{"He ____ his name.", "spell", "spells", "spelled", "spelling", "B"},
			{"She ____ tea for me.", "make", "makes", "made", "making", "C"},
			{"We ____ the ball.", "kick", "kicks", "kicked", "kicking", "C"},
			{"I ____ for you.", "wait", "waits", "waited", "waiting", "A"},
			{"They ____ the road signs.", "follow", "follows", "followed", "following", "A"},
			{"He ____ the books neatly.", "arrange", "arranged", "arranges", "arranging", "B"},
			{"She ____ the table.", "set", "sets", "setting", "setted", "A"},
			{"We ____ about our trip.", "plan", "plans", "planned", "planning", "C"},
			{"I ____ a gift for you.", "buy", "buys", "bought", "buying", "C"},
			{"They ____ football every day.", "play", "plays", "played", "playing", "A"}
		};
		final String[][] pronounQuestions = {
			{"Which of the following is a pronoun?", "Run", "He", "Tall", "Apple", "B"},
			{"‘She’ is a ______ pronoun.", "personal", "possessive", "demonstrative", "reflexive", "A"},
			{"Which pronoun replaces 'Fatima'?", "He", "It", "She", "They", "C"},
			{"What is the pronoun in this sentence: 'They are coming'?", "They", "Are", "Coming", "None", "A"},
			{"‘It’ is used for ______.", "people", "animals/things", "groups", "numbers", "B"},
			{"‘I’ is a ______ pronoun.", "demonstrative", "interrogative", "personal", "possessive", "C"},
			{"Which of these is a possessive pronoun?", "She", "His", "Who", "This", "B"},
			{"Choose the correct pronoun: 'This bag is ______.'", "me", "mine", "I", "my", "B"},
			{"Which pronoun can replace ‘the boys’?", "He", "It", "She", "They", "D"},
			{"‘Myself’ is a ______ pronoun.", "reflexive", "possessive", "personal", "demonstrative", "A"},
			{"‘This’ and ‘That’ are ______ pronouns.", "personal", "demonstrative", "reflexive", "interrogative", "B"},
			{"What is the subject pronoun in this sentence: 'She dances well.'", "dances", "She", "well", "None", "B"},
			{"Which pronoun replaces 'The dog'?", "He", "It", "They", "We", "B"},
			{"Which one is a reflexive pronoun?", "Him", "Himself", "His", "He", "B"},
			{"‘Yours’ is a ______ pronoun.", "interrogative", "demonstrative", "possessive", "reflexive", "C"},
			{"Which is a first person pronoun?", "He", "You", "I", "They", "C"},
			{"Choose the pronoun: 'Ali and I went to the market. ______ bought rice.'", "He", "We", "They", "I", "B"},
			{"Which pronoun shows ownership?", "They", "She", "Hers", "We", "C"},
			{"What is the object pronoun in: 'I saw him yesterday.'", "I", "Saw", "Him", "Yesterday", "C"},
			{"Which pronoun replaces ‘The girls’?", "He", "She", "It", "They", "D"},
			{"What type of pronoun is 'Who'?", "Relative", "Reflexive", "Demonstrative", "Possessive", "A"},
			{"‘Ourselves’ is a ______ pronoun.", "personal", "demonstrative", "reflexive", "possessive", "C"},
			{"Select the correct pronoun: 'Is this pen ______?'", "your", "yours", "you", "mine", "B"},
			{"Which one is NOT a pronoun?", "Them", "This", "Book", "Ours", "C"},
			{"Which pronoun is used to ask questions?", "They", "Who", "He", "We", "B"},
			{"Choose the correct pronoun: 'I did it by ______.'", "me", "myself", "mine", "I", "B"},
			{"‘These’ refers to ______.", "far objects", "near people", "near plural objects", "none", "C"},
			{"What is the second person pronoun?", "I", "You", "We", "They", "B"},
			{"Which of these is a relative pronoun?", "Which", "This", "She", "Mine", "A"},
			{"‘That’ can be a ______ pronoun.", "personal", "possessive", "demonstrative", "reflexive", "C"},
			{"Which of these is a third person pronoun?", "I", "You", "He", "We", "C"},
			{"‘His’ is a ______ pronoun.", "reflexive", "personal", "possessive", "demonstrative", "C"},
			{"Choose the correct reflexive pronoun: 'She looked at ______ in the mirror.'", "herself", "hers", "she", "her", "A"},
			{"What type of pronoun is ‘Each other’?", "reflexive", "possessive", "reciprocal", "interrogative", "C"},
			{"Which pronoun is used for both male and female?", "He", "She", "It", "They", "D"},
			{"‘Anyone’ is an ______ pronoun.", "indefinite", "possessive", "personal", "reflexive", "A"},
			{"Choose the pronoun: 'The children enjoyed ______ at the party.'", "them", "themselves", "they", "themself", "B"},
			{"What is the pronoun in: 'Whose bag is this?'?", "this", "Whose", "Bag", "Is", "B"},
			{"Select the demonstrative pronoun: '______ is my friend.'", "He", "Her", "This", "Mine", "C"},
			{"Choose the correct: 'That ball is ______.'", "my", "mine", "me", "I", "B"},
			{"What type is ‘something’?", "personal", "interrogative", "indefinite", "possessive", "C"},
			{"Which is NOT a personal pronoun?", "We", "It", "Who", "I", "C"},
			{"Select the possessive: 'This is ______ house.'", "they", "their", "them", "theirs", "B"},
			{"‘Whom’ is a ______ pronoun.", "interrogative", "personal", "reflexive", "demonstrative", "A"},
			{"‘Nobody’ is a ______ pronoun.", "indefinite", "personal", "possessive", "reflexive", "A"},
			{"Choose correct: 'He saw ______ in the mirror.'", "him", "himself", "he", "his", "B"},
			{"Select indefinite pronoun:", "She", "Somebody", "His", "They", "B"},
			{"‘Whichever’ is a ______ pronoun.", "relative", "demonstrative", "possessive", "reflexive", "A"},
			{"Choose correct: 'Is this book ______?'", "your", "yours", "you", "mine", "B"},
			{"‘Each’ is a ______ pronoun.", "personal", "demonstrative", "indefinite", "reflexive", "C"},
			{"Which pronoun replaces 'Sarah and I'?", "We", "They", "She", "Us", "A"},
			{"Choose the correct pronoun: '___ is going to school.'", "Them", "They", "Me", "Us", "B"},
			{"'Him' is an example of a(n) ____ pronoun.", "subject", "object", "possessive", "reflexive", "B"},
			{"What type of pronoun is 'each'?", "interrogative", "reflexive", "indefinite", "possessive", "C"},
			{"Which is an interrogative pronoun?", "This", "Who", "Ours", "Those", "B"},
			{"What is the pronoun in this sentence: 'She went to the store.'", "store", "She", "went", "to", "B"},
			{"Choose the correct pronoun: 'It was ___ who called you.'", "me", "I", "mine", "myself", "B"},
			{"Which pronoun shows ownership?", "He", "Us", "Ours", "Them", "C"},
			{"Identify the reflexive pronoun: 'I hurt myself.'", "myself", "I", "hurt", "none", "A"},
			{"What is the pronoun in: 'Do you know them?'", "Do", "you", "know", "them", "D"},
			
			{"Which pronoun can replace 'the dog'?", "He", "It", "They", "She", "B"},
			{"Choose the correct possessive pronoun.", "Your", "Yours", "You", "You're", "B"},
			{"Which is a demonstrative pronoun?", "This", "He", "Mine", "Hers", "A"},
			{"What type of pronoun is 'myself'?", "possessive", "reflexive", "personal", "indefinite", "B"},
			{"Which is a personal pronoun?", "She", "Whom", "Each", "Whose", "A"},
			{"Select the correct sentence.", "Me went to the park.", "Him played soccer.", "They are late.", "Us is ready.", "C"},
			{"Choose the object pronoun.", "We", "They", "Us", "I", "C"},
			{"'Those' is an example of a ____ pronoun.", "personal", "demonstrative", "reflexive", "possessive", "B"},
			{"What is the pronoun in: 'I gave her the book.'", "book", "gave", "I", "the", "C"},
			{"Choose the correct pronoun: '___ are going to the match.'", "Them", "We", "Me", "Us", "B"},
			
			{"Identify the pronoun: 'This is my house.'", "is", "This", "house", "my", "B"},
			{"Which is an indefinite pronoun?", "Everybody", "He", "Mine", "Himself", "A"},
			{"Which is a correct pair of subject-object pronouns?", "They–Them", "She–He", "Us–We", "I–Me", "A"},
			{"Choose the correct word: 'That bag is ___.", "mine", "me", "my", "I", "A"},
			{"What is the pronoun in: 'We saw ourselves in the mirror.'", "saw", "ourselves", "mirror", "in", "B"},
			{"What kind of pronoun is 'hers'?", "object", "possessive", "reflexive", "subject", "B"},
			{"Which pronoun replaces 'John'?", "He", "She", "They", "It", "A"},
			{"Choose the sentence with a reflexive pronoun.", "They ran fast.", "She likes chocolate.", "I cut myself.", "We are ready.", "C"},
			{"Identify the pronoun: 'Can you help us?'", "help", "you", "us", "can", "C"},
			{"What is the object pronoun in: 'They saw him.'", "They", "saw", "him", "none", "C"},
			
			{"Which of these is not a pronoun?", "Who", "That", "Fast", "She", "C"},
			{"Choose the correct reflexive pronoun: 'He blamed ___.", "him", "himself", "his", "he", "B"},
			{"Which sentence contains a possessive pronoun?", "This is her pen.", "This is hers.", "She is smart.", "He likes it.", "B"},
			{"What is the function of a reflexive pronoun?", "To ask questions", "To express ownership", "To reflect the subject", "To replace nouns", "C"},
			{"What is the possessive form of 'they'?", "their", "them", "theirs", "they're", "C"},
			{"Choose the correct: '___ do you want to meet?'", "Whose", "Whom", "Who", "Which", "B"},
			{"Identify the subject pronoun.", "Us", "Them", "We", "Me", "C"},
			{"Which pronoun shows that something belongs to 'I'?", "me", "my", "mine", "I", "C"},
			{"Find the demonstrative pronoun: 'That is mine.'", "That", "is", "mine", "none", "A"},
			{"Which is both subject and object pronoun?", "It", "She", "They", "He", "A"},
			
			{"What kind of pronoun is 'who'?", "personal", "relative", "demonstrative", "possessive", "B"},
			{"Identify the possessive pronoun: 'This book is yours.'", "This", "book", "is", "yours", "D"},
			{"What is the reflexive form of 'we'?", "we", "us", "ourselves", "our", "C"},
			{"Choose the pronoun that can be singular or plural.", "They", "It", "Who", "You", "D"},
			{"Which pronoun shows a question is being asked?", "He", "Us", "Who", "Ours", "C"},
			{"Identify the correct sentence.", "Him is reading.", "They is going.", "She are late.", "They are here.", "D"},
			{"Which of these is an object pronoun?", "I", "Me", "We", "They", "B"},
			{"What type of pronoun is 'yours'?", "possessive", "subject", "reflexive", "object", "A"},
			{"What is the pronoun in: 'Tell her the truth.'", "Tell", "her", "truth", "the", "B"},
			{"What is the subject pronoun in: 'He gave us gifts.'", "He", "gave", "us", "gifts", "A"},
			{"Which word is a pronoun?", "Tree", "Jump", "They", "Green", "C"},
			{"Select the correct sentence.", "Them is happy.", "He is smart.", "Us are hungry.", "Me want food.", "B"},
			{"Identify the object pronoun.", "We", "He", "Her", "I", "C"},
			{"What is the possessive pronoun for 'she'?", "her", "hers", "she", "herself", "B"},
			{"Which is a reflexive pronoun?", "Them", "Yourself", "They", "You", "B"},
			{"Choose the correct option: '___ went to the party alone.'", "Myself", "Me", "I", "Mine", "C"},
			{"Which sentence uses an indefinite pronoun?", "Someone is outside.", "He is strong.", "They are ready.", "We go home.", "A"},
			{"What type of pronoun is 'ourselves'?", "Object", "Possessive", "Reflexive", "Demonstrative", "C"},
			{"Find the demonstrative pronoun.", "That", "His", "Ours", "Them", "A"},
			{"What is the object pronoun in: 'The teacher spoke to him.'", "The", "teacher", "to", "him", "D"},
			
			{"Choose the correct: 'Is this book ___?'", "you", "your", "yours", "you're", "C"},
			{"What kind of pronoun is 'each'?", "Relative", "Possessive", "Indefinite", "Subject", "C"},
			{"Identify the subject pronoun.", "Me", "Us", "They", "Them", "C"},
			{"Which pronoun replaces 'the boys and the girls'?", "He", "She", "It", "They", "D"},
			{"Choose the reflexive pronoun.", "myself", "her", "me", "our", "A"},
			{"Which pronoun is possessive?", "me", "mine", "we", "him", "B"},
			{"Find the pronoun: 'Nobody was there.'", "Nobody", "there", "was", "none", "A"},
			{"What kind of pronoun is 'ours'?", "Reflexive", "Possessive", "Indefinite", "Object", "B"},
			{"Identify the correct question word pronoun.", "Where", "When", "Who", "Which", "C"},
			{"Choose the correct: 'That car is ___.'", "our", "ours", "us", "we", "B"},
			
			{"Which pronoun can be both singular and plural?", "You", "He", "It", "She", "A"},
			{"Choose the object pronoun.", "I", "Me", "We", "They", "B"},
			{"Which sentence has a reflexive pronoun?", "We saw it.", "She prepared herself.", "He is here.", "They go fast.", "B"},
			{"Select the possessive pronoun.", "Her", "Hers", "She", "Herself", "B"},
			{"Identify the pronoun: 'We finished early.'", "finished", "We", "early", "none", "B"},
			{"What is the pronoun in: 'He told them the truth.'", "truth", "told", "them", "He", "C"},
			{"Which one is an indefinite pronoun?", "Everybody", "He", "Her", "They", "A"},
			{"What kind of pronoun is 'herself'?", "Possessive", "Object", "Reflexive", "Demonstrative", "C"},
			{"Choose the correct: 'Is this yours or ___?'", "mine", "me", "my", "I", "A"},
			{"Identify the demonstrative pronoun.", "This", "My", "His", "Our", "A"},
			
			{"Which is a reflexive pronoun?", "Yourself", "Your", "You", "Yours", "A"},
			{"What type of pronoun is 'something'?", "Reflexive", "Interrogative", "Indefinite", "Possessive", "C"},
			{"Find the object pronoun: 'Can she help us?'", "she", "help", "us", "can", "C"},
			{"Which is a personal pronoun?", "We", "Each", "That", "Whom", "A"},
			{"Choose the correct sentence.", "He and me went out.", "Him is late.", "She and I are here.", "Me is tired.", "C"},
			{"Which word is a possessive pronoun?", "His", "He", "Him", "He's", "A"},
			{"Identify the subject pronoun.", "Us", "I", "Me", "Mine", "B"},
			{"Choose the sentence with a reflexive pronoun.", "He cut himself.", "They run fast.", "She is tall.", "We are ready.", "A"},
			{"Select the correct pronoun: 'Give it to ___.'", "we", "I", "me", "mine", "C"},
			{"What is the correct possessive pronoun for 'I'?", "my", "me", "mine", "myself", "C"},
			
			{"What is the pronoun in: 'Do you like it?'", "like", "you", "Do", "it", "D"},
			{"Which type of pronoun is 'this'?", "Relative", "Demonstrative", "Reflexive", "Object", "B"},
			{"Choose the correct pronoun: 'He gave the book to ___.'", "she", "me", "I", "we", "B"},
			{"Identify the indefinite pronoun.", "Anybody", "They", "He", "You", "A"},
			{"Find the reflexive pronoun.", "Ourselves", "Us", "Our", "We", "A"},
			{"Which is not a pronoun?", "Those", "Quickly", "Who", "Her", "B"},
			{"Select the correct: '___ of the students was late.'", "Each", "Their", "They", "Them", "A"},
			{"Which pronoun replaces 'my brother'?", "He", "They", "We", "She", "A"},
			{"Identify the pronoun in: 'Nobody called me.'", "Nobody", "called", "me", "both A and C", "D"},
			{"Which pronoun is used for questions?", "Who", "She", "He", "They", "A"}
		};
		
		final String[][] adjectiveQuestions = {
			{"Which word is an adjective?", "Happy", "Run", "He", "Quickly", "A"},
			{"Adjectives describe a ______.", "noun", "verb", "pronoun", "sentence", "A"},
			{"What is the adjective in this sentence: 'The tall boy ran fast'?", "The", "tall", "boy", "ran", "B"},
			{"Choose the adjective: 'She has a red car.'", "She", "has", "red", "car", "C"},
			{"'Beautiful', 'strong', and 'tall' are examples of ______.", "verbs", "pronouns", "adjectives", "nouns", "C"},
			{"Which of the following is not an adjective?", "Soft", "Green", "Run", "Cold", "C"},
			{"What is the adjective in 'The food is delicious'?", "The", "food", "is", "delicious", "D"},
			{"Choose the correct adjective: 'This is a ____ house.'", "run", "big", "he", "quickly", "B"},
			{"Which sentence uses an adjective?", "He ran quickly.", "She is smart.", "They will go.", "I am tired.", "B"},
			{"Select the adjective: 'The little cat is sleeping.'", "little", "cat", "is", "sleeping", "A"},
			
			{"What does an adjective describe?", "noun", "verb", "adverb", "preposition", "A"},
			{"In 'The blue sky is clear', what is the adjective?", "The", "blue", "sky", "clear", "B"},
			{"Which word is an adjective?", "Quick", "Run", "Jump", "He", "A"},
			{"What is the adjective in 'It is a cold day.'?", "cold", "day", "It", "is", "A"},
			{"Choose the adjective: 'The chair is comfortable.'", "chair", "comfortable", "is", "The", "B"},
			{"Adjectives give more information about a ______.", "noun", "verb", "pronoun", "preposition", "A"},
			{"Select the adjective: 'They live in a small town.'", "They", "live", "small", "town", "C"},
			{"Which is not an adjective?", "Fast", "Red", "Boy", "Soft", "C"},
			{"What is the adjective in 'That is a funny story'?", "That", "funny", "story", "is", "B"},
			{"'Old', 'new', and 'clean' are all ______.", "verbs", "nouns", "adjectives", "adverbs", "C"},
			
			{"Choose the adjective: 'It was a cold night.'", "It", "was", "cold", "night", "C"},
			{"What is the adjective in 'She has blue eyes'?", "She", "has", "blue", "eyes", "C"},
			{"Select the adjective: 'The cake tastes sweet.'", "cake", "tastes", "sweet", "the", "C"},
			{"Which word is an adjective?", "Heavy", "He", "Will", "Do", "A"},
			{"Choose the adjective: 'He read an interesting book.'", "He", "read", "interesting", "book", "C"},
			{"What is the adjective in 'The view is beautiful'?", "The", "view", "is", "beautiful", "D"},
			{"Select the adjective: 'She wore a stylish dress.'", "She", "wore", "stylish", "dress", "C"},
			{"Choose the adjective: 'This glass is fragile.'", "This", "glass", "is", "fragile", "D"},
			{"What is the adjective in 'He gave a rude reply'?", "He", "gave", "rude", "reply", "C"},
			{"Which word is an adjective?", "Kind", "Sing", "You", "Soon", "A"},
			
			{"Choose the adjective: 'The box is empty.'", "box", "is", "empty", "the", "C"},
			{"Select the adjective: 'She has thick hair.'", "She", "has", "thick", "hair", "C"},
			{"What is the adjective in 'It’s a hot afternoon'?", "It’s", "a", "hot", "afternoon", "C"},
			{"Choose the adjective: 'He gave a clear answer.'", "He", "gave", "clear", "answer", "C"},
			{"Which word is not an adjective?", "Tall", "Happy", "Fast", "Run", "D"},
			{"What is the adjective in 'They live in a peaceful town'?", "They", "live", "peaceful", "town", "C"},
			{"Select the adjective: 'I love cold drinks.'", "I", "love", "cold", "drinks", "C"},
			{"Choose the adjective: 'She drew a perfect circle.'", "She", "drew", "perfect", "circle", "C"},
			{"What is the adjective in 'That was a tough question'?", "That", "was", "tough", "question", "C"},
			{"Which word is an adjective?", "Brave", "Go", "Him", "Sing", "A"},
			
			{"Select the adjective: 'He lives in a dirty room.'", "He", "lives", "dirty", "room", "C"},
			{"Choose the adjective: 'This table is square.'", "This", "table", "is", "square", "D"},
			{"What is the adjective in 'The task is difficult'?", "The", "task", "is", "difficult", "D"},
			{"Which of these is an adjective?", "Angry", "Run", "Sing", "It", "A"},
			{"Choose the adjective: 'They walked along the narrow bridge.'", "They", "walked", "narrow", "bridge", "C"},
			{"What is the adjective in 'He wore a woolen coat'?", "He", "wore", "woolen", "coat", "C"},
			{"Select the adjective: 'The soup is spicy.'", "soup", "is", "spicy", "the", "C"},
			{"Choose the adjective: 'She bought a plastic bottle.'", "She", "bought", "plastic", "bottle", "C"},
			{"What is the adjective in 'He is a confident speaker'?", "He", "is", "confident", "speaker", "C"},
			{"Which word is an adjective?", "Neat", "Play", "Me", "Run", "A"},
			
			{"Choose the adjective: 'That road is dangerous.'", "That", "road", "is", "dangerous", "D"},
			{"What is the adjective in 'This is a unique opportunity'?", "This", "is", "unique", "opportunity", "C"},
			{"Select the adjective: 'The lecture was boring.'", "lecture", "was", "boring", "the", "C"},
			{"Choose the adjective: 'He wrote a short story.'", "He", "wrote", "short", "story", "C"},
			{"What is the adjective in 'They have fresh vegetables'?", "They", "have", "fresh", "vegetables", "C"},
			{"Which word is an adjective?", "Beautiful", "Go", "Them", "Walk", "A"},
			{"Choose the adjective: 'She gave a quick reply.'", "She", "gave", "quick", "reply", "C"},
			{"What is the adjective in 'This chair is wooden'?", "This", "chair", "wooden", "is", "C"},
			{"Select the adjective: 'He is a reliable friend.'", "He", "is", "reliable", "friend", "C"},
			{"Which of the following is an adjective?", "Soft", "Quick", "Sing", "Both A and B", "D"},
			
			{"Choose the adjective: 'That water is clean.'", "That", "water", "is", "clean", "D"},
			{"What is the adjective in 'It is a silent room'?", "It", "is", "silent", "room", "C"},
			{"Select the adjective: 'She loves classical music.'", "She", "loves", "classical", "music", "C"},
			{"Choose the adjective: 'The child is clever.'", "The", "child", "is", "clever", "D"},
			{"What is the adjective in 'He has curly hair'?", "He", "has", "curly", "hair", "C"},
			{"Which word is an adjective?", "Tidy", "Go", "Dance", "Fast", "A"},
			{"Choose the adjective: 'The shoes are expensive.'", "The", "shoes", "are", "expensive", "D"},
			{"What is the adjective in 'It was a thrilling match'?", "It", "was", "thrilling", "match", "C"},
			{"Select the adjective: 'She wore colorful clothes.'", "She", "wore", "colorful", "clothes", "C"},
			{"Choose the adjective: 'He is a talented musician.'", "He", "is", "talented", "musician", "C"},
			
			{"Which word is an adjective?", "Kind", "Run", "They", "Go", "A"},
			{"What is the adjective in 'She has a shiny necklace'?", "She", "has", "shiny", "necklace", "C"},
			{"Choose the adjective: 'We saw a dangerous animal.'", "We", "saw", "dangerous", "animal", "C"},
			{"In 'He wore a clean shirt', what is the adjective?", "He", "clean", "shirt", "wore", "B"},
			{"Which of the following is not an adjective?", "Angry", "Quick", "Dance", "Tall", "C"},
			{"Select the adjective: 'The heavy box fell.'", "The", "heavy", "box", "fell", "B"},
			{"Choose the adjective: 'That test was easy.'", "That", "test", "was", "easy", "D"},
			{"What is the adjective in 'I met an honest man'?", "I", "met", "honest", "man", "C"},
			{"In 'The bag is light', what does the adjective describe?", "The", "bag", "is", "light", "D"},
			{"Which word is an adjective?", "Soft", "Walk", "She", "It", "A"},
			
			{"Choose the adjective: 'The lazy cat is sleeping.'", "lazy", "cat", "sleeping", "is", "A"},
			{"What is the adjective in 'He is a helpful person'?", "He", "is", "helpful", "person", "C"},
			{"Which of these is not an adjective?", "Old", "Jump", "Short", "Happy", "B"},
			{"Select the adjective: 'A large bird flew by.'", "A", "large", "bird", "flew", "B"},
			{"Choose the adjective: 'We stayed in a quiet place.'", "We", "stayed", "quiet", "place", "C"},
			{"What is the adjective in 'The soup was salty'?", "The", "soup", "salty", "was", "C"},
			{"Which word is an adjective?", "Funny", "Play", "He", "Quickly", "A"},
			{"Choose the adjective: 'She found a broken mirror.'", "She", "found", "broken", "mirror", "C"},
			{"In 'He likes sweet things', what is the adjective?", "He", "likes", "sweet", "things", "C"},
			{"What is the adjective in 'This is a round table'?", "This", "is", "round", "table", "C"},
			
			{"Which of the following is not an adjective?", "Red", "Jump", "Cold", "Happy", "B"},
			{"Choose the adjective: 'That was a fun activity.'", "That", "was", "fun", "activity", "C"},
			{"Select the adjective: 'I saw a scary movie.'", "I", "saw", "scary", "movie", "C"},
			{"What is the adjective in 'He is a polite boy'?", "He", "is", "polite", "boy", "C"},
			{"Which word is an adjective?", "Dirty", "Go", "Him", "Jump", "A"},
			{"Choose the adjective: 'We walked down a narrow street.'", "We", "walked", "narrow", "street", "C"},
			{"Select the adjective: 'The baby has tiny hands.'", "baby", "has", "tiny", "hands", "C"},
			{"What is the adjective in 'It was a boring day'?", "It", "was", "boring", "day", "C"},
			{"Which word is not an adjective?", "Fast", "Big", "Smile", "Tall", "C"},
			{"Choose the adjective: 'They entered a dark room.'", "They", "entered", "dark", "room", "C"},
			
			{"What is the adjective in 'She likes spicy food'?", "She", "likes", "spicy", "food", "C"},
			{"Which word is an adjective?", "Happy", "Run", "We", "Dance", "A"},
			{"Choose the adjective: 'This is a messy room.'", "This", "messy", "room", "is", "B"},
			{"What is the adjective in 'He lives in a noisy area'?", "He", "lives", "noisy", "area", "C"},
			{"Select the adjective: 'A sharp knife was on the table.'", "sharp", "knife", "was", "on", "A"},
			{"Which of the following is not an adjective?", "Clean", "Green", "Jump", "Short", "C"},
			{"Choose the adjective: 'The soft pillow is on the bed.'", "soft", "pillow", "on", "bed", "A"},
			{"What is the adjective in 'It’s a rainy day'?", "It’s", "a", "rainy", "day", "C"},
			{"Which word is an adjective?", "Tall", "Run", "With", "He", "A"},
			{"Select the adjective: 'The boy wore old shoes.'", "boy", "wore", "old", "shoes", "C"},
			
			{"Choose the adjective: 'That is a smooth surface.'", "That", "smooth", "surface", "is", "B"},
			{"What is the adjective in 'The loud music was annoying'?", "loud", "music", "was", "annoying", "A"},
			{"Which of these is not an adjective?", "Soft", "Fast", "Sing", "Hard", "C"},
			{"Select the adjective: 'A rough road lies ahead.'", "rough", "road", "lies", "ahead", "A"},
			{"Choose the adjective: 'She has curly hair.'", "She", "has", "curly", "hair", "C"},
			{"What is the adjective in 'The glass is transparent'?", "The", "glass", "is", "transparent", "D"},
			{"Which word is an adjective?", "Lazy", "Go", "He", "Them", "A"},
			{"Choose the adjective: 'They built a strong house.'", "They", "built", "strong", "house", "C"},
			{"What is the adjective in 'It’s a long journey'?", "It’s", "long", "journey", "a", "B"},
			{"Select the adjective: 'The children are cheerful.'", "The", "children", "cheerful", "are", "C"},
			
			{"Which word is an adjective?", "Blue", "Run", "He", "With", "A"},
			{"Choose the adjective in 'She wore a beautiful dress.'", "She", "wore", "beautiful", "dress", "C"},
			{"What is the adjective in this sentence: 'The lazy dog slept all day.'?", "lazy", "dog", "slept", "day", "A"},
			{"Adjectives usually come before a ______.", "noun", "verb", "sentence", "pronoun", "A"},
			{"Which is the adjective? 'It was a loud noise.'", "It", "was", "loud", "noise", "C"},
			{"Select the adjective: 'He is a smart boy.'", "He", "smart", "is", "boy", "B"},
			{"What is the adjective in 'We saw a tall building'?", "saw", "tall", "building", "We", "B"},
			{"Which of these is not an adjective?", "happy", "run", "beautiful", "angry", "B"},
			{"Choose the correct adjective: 'That was a boring movie.'", "That", "boring", "movie", "was", "B"},
			{"What does the adjective describe in 'a long road'?", "road", "long", "a", "the", "A"},
			
			{"Which word is an adjective?", "Thin", "Dance", "Him", "Go", "A"},
			{"What is the adjective in 'The soup is hot'?", "soup", "is", "hot", "The", "C"},
			{"Choose the adjective: 'We bought a new phone.'", "We", "bought", "new", "phone", "C"},
			{"What does the adjective describe in 'a soft pillow'?", "soft", "a", "pillow", "the", "C"},
			{"In 'It was a scary movie', what is the adjective?", "It", "was", "scary", "movie", "C"},
			{"Select the adjective: 'He had an old book.'", "He", "old", "book", "had", "B"},
			{"Which word is not an adjective?", "Green", "Fast", "Write", "Slow", "C"},
			{"What is the adjective in 'She drew a big circle'?", "She", "drew", "big", "circle", "C"},
			{"Choose the adjective: 'I love sweet food.'", "I", "love", "sweet", "food", "C"},
			{"Which of the following is an adjective?", "Angry", "Play", "She", "Him", "A"},
			
			{"Select the adjective: 'That tree is tall.'", "That", "tree", "is", "tall", "D"},
			{"Adjectives often answer the question ______?", "How?", "Which one?", "Why?", "When?", "B"},
			{"What is the adjective in 'The baby is cute'?", "baby", "is", "cute", "The", "C"},
			{"Choose the adjective: 'We saw a broken window.'", "We", "saw", "broken", "window", "C"},
			{"In 'It’s a warm day', what is the adjective?", "It’s", "a", "warm", "day", "C"},
			{"What does 'green' describe in 'green grass'?", "color", "verb", "noun", "pronoun", "C"},
			{"Which is the adjective in 'The water is cold'?", "The", "water", "cold", "is", "C"},
			{"Choose the adjective: 'They live in a quiet neighborhood.'", "They", "live", "quiet", "neighborhood", "C"},
			{"What is the adjective in 'A long rope was used.'?", "long", "rope", "used", "was", "A"},
			{"Which of the following is not an adjective?", "Short", "Nice", "Book", "Bright", "C"}
		};
		
		final String[][] tenseQuestions = {
			{"Which sentence is in present simple tense?", "She walks to school.", "She is walking.", "She walked.", "She was walking.", "A"},
			{"Identify the past tense verb.", "Went", "Go", "Goes", "Going", "A"},
			{"Which one is present continuous?", "I am eating.", "I eat.", "I ate.", "I will eat.", "A"},
			{"He _____ to the market yesterday.", "went", "go", "goes", "going", "A"},
			{"Which sentence is in future tense?", "She will travel tomorrow.", "She travels tomorrow.", "She is traveling.", "She traveled.", "A"},
			{"I have eaten my lunch. What tense is this?", "Present perfect", "Past simple", "Future", "Present", "A"},
			{"They had left before we arrived. What tense?", "Past perfect", "Future perfect", "Present", "Present perfect", "A"},
			{"She is writing a letter. What tense?", "Present continuous", "Past", "Future", "Present perfect", "A"},
			{"I will be sleeping at 10pm. What tense?", "Future continuous", "Past continuous", "Present perfect", "Present simple", "A"},
			{"They were playing football. What tense?", "Past continuous", "Future", "Present", "Present continuous", "A"},
			
			{"He ______ already eaten.", "has", "have", "had", "will", "A"},
			{"By next year, I ______ graduated.", "will have", "have", "had", "am", "A"},
			{"She ______ when I called.", "was sleeping", "sleeps", "is sleeping", "sleep", "A"},
			{"I ______ to the store every Saturday.", "go", "went", "going", "gone", "A"},
			{"Which is future perfect tense?", "She will have finished.", "She finishes.", "She has finished.", "She will finish.", "A"},
			{"Which one is in past perfect?", "He had gone home.", "He goes home.", "He will go home.", "He is going home.", "A"},
			{"They ______ watching TV now.", "are", "were", "was", "is", "A"},
			{"He will ______ here tomorrow.", "be", "was", "is", "been", "A"},
			{"She had ______ the letter before I came.", "written", "wrote", "write", "writing", "A"},
			{"I will ______ you later.", "call", "called", "calling", "calls", "A"},
			
			{"We ______ playing when it started to rain.", "were", "was", "are", "is", "A"},
			{"The children ______ lunch now.", "are having", "have", "had", "has", "A"},
			{"She ______ her homework yet.", "hasn't finished", "didn't finish", "won't finish", "finishes", "A"},
			{"He ______ before I arrived.", "had left", "left", "leaves", "has left", "A"},
			{"I ______ already done my work.", "have", "has", "had", "will", "A"},
			{"Which shows present perfect continuous?", "I have been studying.", "I studied.", "I study.", "I will study.", "A"},
			{"They ______ for two hours.", "have been working", "worked", "works", "will work", "A"},
			{"She ______ a book now.", "is reading", "read", "reads", "has read", "A"},
			{"We ______ dinner when you called.", "were having", "have", "had", "will have", "A"},
			{"By 5pm, I ______ completed the task.", "will have", "have", "had", "was", "A"},
			
			{"They ______ to school last week.", "went", "go", "goes", "gone", "A"},
			{"I ______ a movie last night.", "watched", "watch", "watches", "watching", "A"},
			{"She ______ her homework now.", "is doing", "did", "do", "does", "A"},
			{"We ______ finished when he came.", "had", "have", "will", "are", "A"},
			{"He ______ always late to school.", "is", "was", "will be", "been", "A"},
			{"The dog ______ barking loudly.", "is", "was", "were", "be", "A"},
			{"She ______ going to travel tomorrow.", "is", "was", "has", "had", "A"},
			{"They ______ already arrived.", "have", "has", "had", "will", "A"},
			{"I ______ work at 8 o’clock daily.", "start", "started", "starts", "starting", "A"},
			{"He ______ playing before sunset.", "had been", "has been", "was", "is", "A"},
			
			{"Which sentence is present perfect?", "I have seen the movie.", "I saw the movie.", "I see the movie.", "I will see the movie.", "A"},
			{"Which sentence is in future continuous?", "I will be eating dinner.", "I eat dinner.", "I ate dinner.", "I will have eaten dinner.", "A"},
			{"He ______ for hours when I called.", "had been sleeping", "has slept", "will sleep", "was sleep", "A"},
			{"They ______ a new car next week.", "will buy", "buy", "bought", "have bought", "A"},
			{"We ______ completed the work by Monday.", "will have", "have", "had", "has", "A"},
			{"The boy ______ home before dark.", "went", "goes", "has gone", "going", "A"},
			{"She ______ breakfast now.", "is eating", "eats", "ate", "will eat", "A"},
			{"They ______ working all day.", "have been", "has", "had", "are", "A"},
			{"He ______ gone when I arrived.", "had", "has", "have", "was", "A"},
			{"She ______ tomorrow at 8am.", "will leave", "leaves", "left", "leave", "A"},
			
			{"What tense is this: 'They have gone to the market'?", "Present perfect", "Past perfect", "Future perfect", "Present continuous", "A"},
			{"I ______ here since morning.", "have been", "had", "was", "am", "A"},
			{"He ______ reading when I entered.", "was", "is", "will be", "has", "A"},
			{"By next week, she ______ moved out.", "will have", "have", "had", "has", "A"},
			{"She always ______ tea in the morning.", "drinks", "drank", "drink", "drinking", "A"},
			{"The teacher ______ the test yesterday.", "gave", "gives", "give", "giving", "A"},
			{"They ______ playing when the bell rang.", "were", "are", "is", "will", "A"},
			{"What tense is used in: 'I had finished the task'?", "Past perfect", "Present perfect", "Future", "Present continuous", "A"},
			{"He ______ studied for three hours.", "has", "have", "had", "will", "A"},
			{"Which shows future perfect continuous?", "She will have been working.", "She works.", "She is working.", "She had worked.", "A"},
			
			{"We ______ lived here for ten years.", "have", "has", "had", "will", "A"},
			{"She ______ cooking dinner when I arrived.", "was", "is", "has", "will", "A"},
			{"They ______ completed the project.", "have", "has", "had", "will", "A"},
			{"The sun ______ in the east.", "rises", "rose", "risen", "rising", "A"},
			{"He ______ in this company since 2020.", "has worked", "had worked", "will work", "works", "A"},
			{"I ______ the book last night.", "read", "reads", "reading", "will read", "A"},
			{"She ______ asleep during the lecture.", "was", "is", "will be", "has", "A"},
			{"We ______ be travelling tomorrow.", "will", "are", "have", "had", "A"},
			{"They ______ for an hour when you arrived.", "had been working", "have worked", "will be working", "are working", "A"},
			{"He ______ TV now.", "is watching", "watched", "watches", "has watched", "A"},
			
			{"I ______ to the gym every morning.", "go", "went", "gone", "going", "A"},
			{"She ______ her friend yesterday.", "visited", "visits", "visit", "visiting", "A"},
			{"They ______ lunch when I called.", "were having", "are having", "have", "had", "A"},
			{"We ______ the assignment before class.", "had done", "have done", "do", "doing", "A"},
			{"He ______ home late every day.", "comes", "came", "coming", "come", "A"},
			{"By 6pm, I ______ finished the task.", "will have", "have", "had", "am", "A"},
			{"She ______ been crying.", "has", "have", "had", "was", "A"},
			{"They ______ playing when the teacher entered.", "were", "was", "are", "is", "A"},
			{"I ______ to Abuja last week.", "went", "go", "goes", "going", "A"},
			{"She ______ ready by 8am.", "will be", "is", "was", "has been", "A"},
			
			{"The baby ______ sleeping now.", "is", "was", "were", "has", "A"},
			{"They ______ just arrived.", "have", "has", "had", "will", "A"},
			{"I ______ completed the work.", "have", "has", "had", "am", "A"},
			{"We ______ going to Kano next week.", "are", "is", "was", "have", "A"},
			{"He ______ been waiting for hours.", "has", "have", "had", "is", "A"},
			{"The girl ______ a letter when I entered.", "was writing", "writes", "write", "has written", "A"},
			{"I ______ him since childhood.", "have known", "knew", "know", "will know", "A"},
			{"They ______ come tomorrow.", "will", "have", "has", "had", "A"},
			{"She ______ at 7am every day.", "wakes", "woke", "wake", "waking", "A"},
			{"I ______ never seen such a thing.", "have", "had", "has", "will", "A"},
			
			{"The students ______ reading now.", "are", "is", "was", "has", "A"},
			{"By the time you arrive, I ______ left.", "will have", "have", "had", "am", "A"},
			{"He ______ breakfast this morning.", "ate", "eats", "eat", "eating", "A"},
			{"She ______ writing the report.", "is", "was", "are", "has", "A"},
			{"They ______ watching TV when I knocked.", "were", "are", "is", "was", "A"},
			{"The match ______ started before we arrived.", "had", "has", "have", "will", "A"},
			{"She ______ her phone.", "has lost", "lost", "loses", "losing", "A"},
			{"I ______ studying English since 2010.", "have been", "had", "was", "am", "A"},
			{"They ______ the work tomorrow.", "will finish", "finish", "finishing", "finished", "A"},
			{"He ______ a new car.", "has bought", "buy", "bought", "buying", "A"},
			
			{"By tomorrow, they ______ moved out.", "will have", "had", "has", "have", "A"},
			{"I ______ seen that movie before.", "have", "has", "had", "will", "A"},
			{"He ______ breakfast at 8 AM.", "has", "have", "had", "will have", "A"},
			{"We ______ go to school every day.", "must", "shall", "do", "will", "C"},
			{"The dog ______ loudly last night.", "barked", "barks", "bark", "is barking", "A"},
			{"She ______ gone home when I called.", "had", "has", "have", "was", "A"},
			{"They ______ working all night.", "have been", "has been", "were", "are", "A"},
			{"I ______ playing football every weekend.", "enjoy", "enjoyed", "enjoys", "am enjoying", "A"},
			{"We ______ waiting for you.", "are", "is", "was", "has", "A"},
			{"He ______ to school when it started raining.", "was walking", "walk", "walks", "walked", "A"},
			
			{"I ______ lived here since 2005.", "have", "had", "has", "was", "A"},
			{"She ______ her homework already.", "has done", "did", "does", "do", "A"},
			{"The students ______ the teacher’s instructions.", "followed", "follows", "follow", "following", "A"},
			{"By 5 PM, we ______ eaten.", "will have", "have", "has", "had", "A"},
			{"They ______ arriving now.", "are", "is", "was", "were", "A"},
			{"The car ______ yesterday.", "broke down", "breaks down", "breaking down", "has broken", "A"},
			{"He ______ to the office every day.", "goes", "went", "going", "gone", "A"},
			{"I ______ reading a book now.", "am", "is", "was", "were", "A"},
			{"She ______ on the phone when I came in.", "was talking", "talked", "talking", "is talking", "A"},
			{"They ______ done the work before sunset.", "had", "has", "have", "will", "A"},
			
			{"She ______ arrived.", "has", "have", "had", "is", "A"},
			{"I ______ playing when I heard the noise.", "was", "am", "is", "will", "A"},
			{"He always ______ late to meetings.", "comes", "come", "came", "coming", "A"},
			{"By next month, we ______ here for a year.", "will have been", "have been", "has been", "had been", "A"},
			{"She ______ dinner right now.", "is cooking", "cooked", "cooks", "was cooking", "A"},
			{"He ______ a bath when the phone rang.", "was taking", "is taking", "takes", "has taken", "A"},
			{"The children ______ in the garden yesterday.", "were playing", "are playing", "is playing", "have played", "A"},
			{"We ______ at school tomorrow.", "will be", "are", "have", "had", "A"},
			{"I ______ English every day.", "study", "studies", "studied", "studying", "A"},
			{"She ______ for her exams last night.", "studied", "study", "studies", "studying", "A"},
			
			{"They ______ their room now.", "are cleaning", "clean", "cleaned", "was cleaning", "A"},
			{"He ______ his car before he left.", "had washed", "has washed", "washes", "wash", "A"},
			{"I ______ to work when I saw the accident.", "was going", "am going", "go", "gone", "A"},
			{"The baby ______ all night.", "cried", "cry", "cries", "crying", "A"},
			{"We ______ completed the report before the meeting.", "had", "has", "have", "will", "A"},
			{"She ______ very tired after work.", "was", "is", "will be", "were", "A"},
			{"The birds ______ south every winter.", "fly", "flew", "flies", "flying", "A"},
			{"He ______ the house already.", "has painted", "paint", "paints", "painting", "A"},
			{"I ______ a call while working.", "received", "receive", "receiving", "receives", "A"},
			{"They ______ to the beach every summer.", "go", "goes", "went", "going", "A"},
			
			{"We ______ ready before the guests came.", "had been", "have been", "are", "were", "A"},
			{"She ______ the door as I arrived.", "was opening", "opened", "opens", "has opened", "A"},
			{"I ______ my homework before dinner.", "had finished", "finish", "finishes", "am finishing", "A"},
			{"He ______ a letter when the lights went out.", "was writing", "writes", "write", "has written", "A"},
			{"They ______ studying since morning.", "have been", "had", "are", "were", "A"},
			{"The train ______ before I reached the station.", "had left", "has left", "left", "leaves", "A"},
			{"We ______ the food before it got cold.", "ate", "eats", "eating", "eat", "A"},
			{"She ______ shopping when I saw her.", "was", "is", "are", "will be", "A"},
			{"I ______ working hard lately.", "have been", "had", "was", "am", "A"},
			{"By next year, he ______ completed the course.", "will have", "have", "has", "had", "A"},
			{"She ______ crying when I entered.", "was", "is", "will be", "has", "A"},
			{"They ______ a party when the police arrived.", "were having", "are having", "has", "had", "A"},
			{"We ______ tired after the journey.", "were", "are", "was", "is", "A"},
			{"He ______ running every day.", "goes", "is", "was", "has", "A"},
			{"I ______ done with my homework.", "am", "is", "was", "were", "A"},
			{"She ______ her room before dinner.", "had cleaned", "cleans", "is cleaning", "cleaned", "A"},
			{"They ______ going to school regularly.", "are", "is", "was", "have", "A"},
			{"The sun ______ before we arrived.", "had set", "sets", "set", "is setting", "A"},
			{"He ______ already eaten when I offered food.", "had", "has", "have", "will", "A"},
			{"We ______ the project by the deadline.", "will have completed", "completed", "have completed", "had completed", "A"},
			{"She ______ at home every Sunday.", "stays", "stayed", "stay", "staying", "A"},
			{"The baby ______ now.", "is sleeping", "sleeps", "slept", "sleep", "A"},
			{"They ______ for the meeting yesterday.", "prepared", "prepare", "prepares", "preparing", "A"},
			{"I ______ breakfast at 7 every day.", "eat", "ate", "eats", "eating", "A"},
			{"He ______ tired after the exam.", "was", "is", "has", "were", "A"},
			{"She ______ her assignment already.", "has done", "do", "does", "did", "A"},
			{"We ______ visiting grandma tomorrow.", "are", "is", "were", "has", "A"},
			{"The car ______ before the trip.", "was serviced", "services", "service", "is servicing", "A"},
			{"I ______ washing dishes when he came.", "was", "am", "is", "are", "A"},
			{"They ______ finished the test early.", "had", "has", "have", "will", "A"},
			{"She ______ the house when it started raining.", "was cleaning", "clean", "cleans", "is cleaning", "A"},
			{"I ______ studied this chapter already.", "have", "had", "has", "will", "A"},
			{"The teacher ______ the class when I entered.", "was teaching", "teaches", "has taught", "teach", "A"},
			{"He ______ driving now.", "is", "was", "are", "has", "A"}
		};
		
		final String[][] adverbQuestions = {
			{"Which word is an adverb?", "Quickly", "Run", "She", "Happy", "A"},
			{"Adverbs usually describe a ______.", "verb", "noun", "pronoun", "preposition", "A"},
			{"He runs ______.", "quick", "quickly", "quicker", "quickest", "B"},
			{"Choose the adverb: She sings beautifully.", "She", "Sings", "Beautifully", "Sings beautifully", "C"},
			{"Adverbs often end in ______.", "-ful", "-ness", "-ly", "-ed", "C"},
			{"Select the sentence with an adverb.", "He walked slow", "He walked slowly", "He walk", "Walk fast", "B"},
			{"Which is an adverb of frequency?", "Never", "Happy", "Blue", "Book", "A"},
			{"Choose the adverb of time.", "Yesterday", "Fast", "High", "Hard", "A"},
			{"Adverbs answer which of the following?", "Who", "What", "When", "Which", "C"},
			{"Identify the adverb: They arrived early.", "They", "Arrived", "Early", "They arrived", "C"},
			
			{"Which adverb tells us how something happens?", "Softly", "Monday", "Under", "School", "A"},
			{"Choose the adverb of manner.", "Gently", "Dog", "Apple", "Tall", "A"},
			{"Which word is not an adverb?", "Angrily", "Kind", "Clearly", "Loudly", "B"},
			{"How did he speak?", "Loudly", "He", "Speak", "Talking", "A"},
			{"Choose the adverb of degree.", "Very", "He", "She", "School", "A"},
			{"What type of adverb is 'sometimes'?", "Time", "Place", "Manner", "Frequency", "D"},
			{"He eats too fast. Which is the adverb?", "He", "Eats", "Too", "Fast", "D"},
			{"Pick the adverb of place.", "Outside", "Blue", "Boy", "Strong", "A"},
			{"Select the correct sentence.", "She drive careful", "She drives carefully", "She drives careful", "Drives she carefully", "B"},
			{"Which is an adverb of manner?", "Sadly", "Book", "Desk", "Hat", "A"},
			
			{"Find the adverb: He almost fell.", "Almost", "Fell", "He", "He fell", "A"},
			{"Which word is an adverb?", "Rarely", "Table", "Sing", "Beautiful", "A"},
			{"Which adverb shows frequency?", "Always", "Big", "Red", "Cat", "A"},
			{"How often do you study?", "Daily", "Tall", "Fast", "Old", "A"},
			{"Which word tells how?", "Quickly", "Chair", "Tree", "Window", "A"},
			{"Which is not an adverb?", "Fast", "Slowly", "Rough", "Yesterday", "C"},
			{"What kind of adverb is 'nearby'?", "Place", "Time", "Frequency", "Degree", "A"},
			{"She sings ______.", "Well", "Good", "Better", "Singer", "A"},
			{"Choose the adverb of degree.", "Almost", "Tree", "Cold", "Bright", "A"},
			{"Pick the adverb: He nearly missed the bus.", "Nearly", "Missed", "Bus", "He", "A"},
			
			{"What kind of adverb is 'too'?", "Degree", "Time", "Place", "Manner", "A"},
			{"Which is an adverb of frequency?", "Often", "City", "Notebook", "Window", "A"},
			{"He waited patiently. Which word is the adverb?", "Waited", "He", "Patiently", "He waited", "C"},
			{"Which is not usually modified by adverbs?", "Verb", "Adjective", "Pronoun", "Another adverb", "C"},
			{"Which adverb tells where?", "Here", "Loudly", "Always", "Sadly", "A"},
			{"Choose the correct adverb usage.", "He speaks loudly", "He loudly speaks", "Speaks he loudly", "Loudly he speaks", "A"},
			{"Which of these is an adverb of time?", "Now", "Fast", "Careful", "High", "A"},
			{"Find the adverb: They almost cried.", "Almost", "They", "Cried", "They cried", "A"},
			{"Choose the adverb of place.", "Upstairs", "Lovely", "Student", "Smile", "A"},
			{"Which of the following is an adverb?", "Slowly", "Pretty", "Handsome", "Strong", "A"},
			
			{"How does she dance?", "Gracefully", "Dance", "She", "Dancer", "A"},
			{"Adverbs modify ______.", "verbs", "nouns", "articles", "prepositions", "A"},
			{"Which is a proper adverb sentence?", "He eats slowly", "He eat slowly", "Slowly he eat", "Eat slowly he", "A"},
			{"Identify the adverb of frequency.", "Rarely", "Home", "Faster", "Book", "A"},
			{"He whispered quietly. Find the adverb.", "Quietly", "He", "Whispered", "Whispered quietly", "A"},
			{"What kind of adverb is 'well'?", "Manner", "Time", "Place", "Degree", "A"},
			{"Choose the adverb of manner.", "Neatly", "School", "Short", "Work", "A"},
			{"Which of these is an adverb?", "Always", "Fast", "Angry", "Both A and B", "D"},
			{"Select the adverb in the sentence: 'They run fast.'", "They", "Run", "Fast", "Run fast", "C"},
			{"Choose the adverb of frequency.", "Usually", "Big", "Sad", "Shiny", "A"},
			
			
			{"Identify the adverb: He quickly ate his lunch.", "Quickly", "Ate", "Lunch", "He", "A"},
			{"Which word is an adverb of time?", "Soon", "Long", "Bright", "High", "A"},
			{"What is the adverb in: 'She completely forgot.'?", "Completely", "She", "Forgot", "She forgot", "A"},
			{"Choose the correct adverb form: He speaks ______.", "fluently", "fluent", "fluents", "fluency", "A"},
			{"Which adverb shows degree?", "Too", "Run", "Chair", "Eat", "A"},
			{"Where do adverbs usually appear in a sentence?", "Before or after the verb", "Only at the end", "Only at the start", "Only before subject", "A"},
			{"What type of adverb is 'rarely'?", "Frequency", "Time", "Place", "Manner", "A"},
			{"Choose the sentence with an adverb of place.", "She sat there", "She is smart", "She ran fast", "She walked slowly", "A"},
			{"Which sentence contains two adverbs?", "He spoke softly and clearly", "He runs quickly", "He smiled", "He sang a song", "A"},
			{"Which word is an adverb?", "Happily", "Happy", "Happiness", "Happier", "A"},
			
			{"Which is an adverb of manner?", "Bravely", "City", "Monday", "Fast", "A"},
			{"Select the adverb: The child is sleeping peacefully.", "Peacefully", "Sleeping", "Child", "Is", "A"},
			{"Which sentence contains an adverb?", "She always arrives early", "She arrive", "She is a girl", "She student", "A"},
			{"What kind of adverb is 'far'?", "Place", "Manner", "Degree", "Frequency", "A"},
			{"What does the adverb 'silently' describe?", "How", "When", "Where", "Why", "A"},
			{"Which is an adverb of frequency?", "Usually", "Run", "Bike", "House", "A"},
			{"How did he open the door?", "Slowly", "Door", "Open", "Hard", "A"},
			{"Pick the adverb of time.", "Tonight", "Quick", "Kind", "Tall", "A"},
			{"Which one is an adverb?", "Clearly", "Clarity", "Clear", "Cleaner", "A"},
			{"Which sentence uses an adverb of degree?", "He is very tall", "He is tall", "He is a boy", "He has shoes", "A"},
			
			{"Select the correct sentence.", "They walked quietly", "They walk quiet", "They walk quietly", "They quiet", "A"},
			{"Find the adverb: The bird flew high.", "High", "Flew", "Bird", "The", "A"},
			{"Which adverb shows place?", "Here", "Quickly", "Usually", "Now", "A"},
			{"Choose the adverb of frequency.", "Seldom", "Bright", "Color", "Walk", "A"},
			{"What kind of word is 'badly'?", "Adverb", "Adjective", "Verb", "Noun", "A"},
			{"Which sentence uses an adverb of time?", "He came yesterday", "He comes school", "He coming", "He school", "A"},
			{"Pick the adverb of manner.", "Carefully", "House", "Bus", "Road", "A"},
			{"Find the adverb: They danced gracefully.", "Gracefully", "Danced", "They", "They danced", "A"},
			{"Choose the adverb: She looked everywhere.", "Everywhere", "Looked", "She", "She looked", "A"},
			{"What is 'badly' in: He played badly?", "Adverb", "Adjective", "Verb", "Noun", "A"},
			
			{"Which adverb tells you how something is done?", "Neatly", "Desk", "Book", "Pen", "A"},
			{"Choose the adverb of degree.", "Quite", "Run", "Talk", "Street", "A"},
			{"Pick the sentence with an adverb of manner.", "He spoke kindly", "He speaks", "He a speaker", "He smart", "A"},
			{"Select the adverb: She runs fast.", "Fast", "Runs", "She", "Runs fast", "A"},
			{"What type of adverb is 'gently'?", "Manner", "Place", "Time", "Frequency", "A"},
			{"Choose the adverb of frequency.", "Always", "Clean", "Tall", "Car", "A"},
			{"Identify the adverb: He laughed loudly.", "Loudly", "He", "Laughed", "Laughed loudly", "A"},
			{"Which is not an adverb?", "Friend", "Fast", "Rarely", "Hardly", "A"},
			{"Find the adverb in: They arrived late.", "Late", "They", "Arrived", "They arrived", "A"},
			{"What kind of adverb is 'already'?", "Time", "Manner", "Place", "Frequency", "A"},
			
			{"Choose the correct form: She ______ finished the task.", "already", "alreadyed", "alreadying", "alreadyes", "A"},
			{"Pick the adverb of manner.", "Carelessly", "Man", "Student", "Window", "A"},
			{"What does 'soon' tell us?", "When", "How", "Where", "Why", "A"},
			{"Choose the adverb: They live nearby.", "Nearby", "They", "Live", "They live", "A"},
			{"Select the adverb of degree.", "Too", "Sharp", "Brown", "Table", "A"},
			{"Which is an adverb of time?", "Now", "Dog", "Walk", "Loud", "A"},
			{"What is the adverb in: She completely agreed.", "Completely", "Agreed", "She", "She agreed", "A"},
			{"Choose the adverb of place.", "Here", "There", "Everywhere", "All of the above", "D"},
			{"Select the adverb of manner.", "Quickly", "Door", "Color", "Sweet", "A"},
			{"What type of adverb is 'often'?", "Frequency", "Place", "Time", "Manner", "A"},
			
			{"Find the adverb: He answers questions politely.", "Politely", "Answers", "Questions", "He", "A"},
			{"Which is an adverb of time?", "Yesterday", "Eat", "Blue", "Tall", "A"},
			{"Choose the adverb: They often go to the park.", "Often", "Go", "They", "Park", "A"},
			{"Which one is not an adverb?", "Teacher", "Quickly", "Later", "Never", "A"},
			{"Identify the adverb: She rarely eats sweets.", "Rarely", "Eats", "She", "Sweets", "A"},
			{"Select the adverb of place.", "Outside", "Table", "Eat", "Fast", "A"},
			{"What type of adverb is 'very'?", "Degree", "Time", "Place", "Manner", "A"},
			{"Choose the adverb: He quietly left the room.", "Quietly", "Left", "Room", "He", "A"},
			{"Pick the sentence with an adverb of manner.", "She danced beautifully", "She dance", "She is dance", "She dancing", "A"},
			{"Which is an adverb?", "Sadly", "Sad", "Sadder", "Sadness", "A"},
			
			{"What does the adverb 'frequently' show?", "How often", "Where", "When", "How", "A"},
			{"Choose the adverb: The baby slept soundly.", "Soundly", "Baby", "Slept", "The", "A"},
			{"Which is an adverb of degree?", "Extremely", "Run", "Horse", "Book", "A"},
			{"What kind of adverb is 'there'?", "Place", "Manner", "Degree", "Time", "A"},
			{"Select the adverb: They walked slowly.", "Slowly", "They", "Walked", "They walked", "A"},
			{"Find the adverb of frequency.", "Usually", "Run", "Fast", "Red", "A"},
			{"Which adverb shows how something is done?", "Gently", "Ball", "Boy", "Table", "A"},
			{"Pick the adverb: The cat jumped high.", "High", "Jumped", "Cat", "The", "A"},
			{"Which word is an adverb of time?", "Now", "Walk", "Chair", "Shoes", "A"},
			{"Choose the adverb of place.", "Below", "Red", "Run", "Book", "A"},
			
			{"What is the adverb in: They rarely eat fish?", "Rarely", "Eat", "They", "Fish", "A"},
			{"Select the sentence with two adverbs.", "He ran quickly and quietly", "He run quick", "He is man", "He fast", "A"},
			{"Which is not an adverb?", "Book", "Fast", "Late", "Soon", "A"},
			{"Choose the correct form: She sings ______.", "sweetly", "sweet", "sweets", "sweeting", "A"},
			{"Pick the adverb: We always arrive early.", "Always", "Arrive", "We", "Early", "A"},
			{"Identify the adverb of degree.", "Almost", "Dog", "Car", "Chair", "A"},
			{"Which sentence uses an adverb of time?", "I will come tomorrow", "I will come", "I come man", "I student", "A"},
			{"Find the adverb in: She eats quickly.", "Quickly", "Eats", "She", "She eats", "A"},
			{"Which is an adverb of frequency?", "Never", "Man", "House", "Shoes", "A"},
			{"What type of adverb is 'soon'?", "Time", "Place", "Manner", "Degree", "A"},
			
			{"Choose the adverb: He speaks softly.", "Softly", "He", "Speaks", "He speaks", "A"},
			{"What does the adverb 'almost' show?", "Degree", "Place", "Time", "Manner", "A"},
			{"Pick the adverb: The children played outside.", "Outside", "Played", "Children", "The", "A"},
			{"Select the adverb: She wrote the letter neatly.", "Neatly", "Letter", "Wrote", "She", "A"},
			{"Which adverb tells us when?", "Later", "Strong", "Horse", "Book", "A"},
			{"What kind of adverb is 'upstairs'?", "Place", "Time", "Degree", "Manner", "A"},
			{"Identify the adverb: He drives carefully.", "Carefully", "Drives", "He", "He drives", "A"},
			{"Choose the adverb of manner.", "Calmly", "Window", "Dog", "Pen", "A"},
			{"Which word is an adverb of degree?", "So", "Run", "Desk", "Sit", "A"},
			{"What does the adverb 'barely' express?", "Degree", "Time", "Place", "Frequency", "A"},
			
			{"Find the adverb in: He went abroad.", "Abroad", "Went", "He", "He went", "A"},
			{"Which one is an adverb of frequency?", "Rarely", "Blue", "Eat", "Jump", "A"},
			{"Choose the sentence with an adverb of manner.", "He works hard", "He works", "He work", "He man", "A"},
			{"Pick the adverb: She speaks clearly.", "Clearly", "Speaks", "She", "She speaks", "A"},
			{"Select the adverb of place.", "There", "Bag", "Pen", "Book", "A"},
			{"What type of adverb is 'today'?", "Time", "Place", "Manner", "Degree", "A"},
			{"Choose the adverb: He arrived early.", "Early", "Arrived", "He", "He arrived", "A"},
			{"What kind of adverb is 'gently'?", "Manner", "Place", "Time", "Degree", "A"},
			{"Pick the adverb: They nearly won.", "Nearly", "They", "Won", "Win", "A"},
			{"Which word is not an adverb?", "Teacher", "Slowly", "Loudly", "Now", "A"}
		};
		
		final String[][] selectedQuestions;
		if ("Nouns".equals(topic)) {
			selectedQuestions = nounQuestions;
		} else if ("Verbs".equals(topic)) {
			selectedQuestions = verbQuestions;
		} else if ("Pronouns".equals(topic)) {
			selectedQuestions = pronounQuestions;
		} else if ("Adjectives".equals(topic)) {
			selectedQuestions = adjectiveQuestions;
		} else if ("Adverbs".equals(topic)) {
			selectedQuestions = adverbQuestions;
		} else if ("Tenses".equals(topic)) {
			selectedQuestions = tenseQuestions;
		} else {
			selectedQuestions = new String[0][0];
		}
		
		final List<Integer> randomIndices = new ArrayList<>();
		Random randGen = new Random();
		while (randomIndices.size() < 20 && randomIndices.size() < selectedQuestions.length) {
			int rand = randGen.nextInt(selectedQuestions.length);
			if (!randomIndices.contains(rand)) {
				randomIndices.add(rand);
			}
		}
		
		final int[] currentIndex = {0};
		final int[] score = {0};
		final List<String> userAnswers = new ArrayList<>();
		final List<String> correctAnswers = new ArrayList<>();
		
		// Fara da question na farko
		int qIndex = randomIndices.get(currentIndex[0]);
		String[] q = selectedQuestions[qIndex];
		
		txtQuestionNumber.setText("Question 1/20");
		txtQuestion.setText(q[0]);
		optionA.setText("A. " + q[1]);
		optionB.setText("B. " + q[2]);
		optionC.setText("C. " + q[3]);
		optionD.setText("D. " + q[4]);
		optionsGroup.clearCheck();
		
		btnNext.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v) {
				int selectedId = optionsGroup.getCheckedRadioButtonId();
				if (selectedId == -1) {
					Toast.makeText(getApplicationContext(), "Please select an answer", Toast.LENGTH_SHORT).show();
					return;
				}
				
				RadioButton selected = findViewById(selectedId);
				String answer = selected.getText().toString().substring(0, 1);
				String correct = selectedQuestions[randomIndices.get(currentIndex[0])][5];
				
				userAnswers.add(answer);
				correctAnswers.add(correct);
				
				if (answer.equals(correct)) score[0]++;
				
				currentIndex[0]++;
				if (currentIndex[0] < 20) {
					int qIndex = randomIndices.get(currentIndex[0]);
					String[] q = selectedQuestions[qIndex];
					
					txtQuestionNumber.setText("Question " + (currentIndex[0] + 1) + "/20");
					txtQuestion.setText(q[0]);
					optionA.setText("A. " + q[1]);
					optionB.setText("B. " + q[2]);
					optionC.setText("C. " + q[3]);
					optionD.setText("D. " + q[4]);
					optionsGroup.clearCheck();
				} else {
					StringBuilder result = new StringBuilder();
					result.append("Score: " + score[0] + "/20\n\n");
					for (int i = 0; i < 20; i++) {
						result.append("Q" + (i + 1) + ": Your answer: " + userAnswers.get(i) + ", Correct: " + correctAnswers.get(i) + "\n");
					}
					
					AlertDialog.Builder dlg = new AlertDialog.Builder(GrammarQuizActivity.this);
					dlg.setTitle("Quiz Completed");
					dlg.setMessage(result.toString());
					dlg.setPositiveButton("OK", null);
					dlg.show();
				}
			}
		});
	}
	
}