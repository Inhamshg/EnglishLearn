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

public class SentencesActivity extends AppCompatActivity {
	
	private ScrollView vscroll1;
	private LinearLayout linear1;
	private LinearLayout layoutSentences;
	private Button btnPrev;
	private Space space2;
	private Button btnNext;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.sentences);
		initialize(_savedInstanceState);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		vscroll1 = findViewById(R.id.vscroll1);
		linear1 = findViewById(R.id.linear1);
		layoutSentences = findViewById(R.id.layoutSentences);
		btnPrev = findViewById(R.id.btnPrev);
		space2 = findViewById(R.id.space2);
		btnNext = findViewById(R.id.btnNext);
	}
	
	private void initializeLogic() {
		LinearLayout layout = findViewById(R.id.layoutSentences);
		Button btnNext = findViewById(R.id.btnNext);
		Button btnPrev = findViewById(R.id.btnPrev);
		
		final String[][] sentences = {
			// Greetings
			{"Good morning", "Ina kwana", "Greetings"},
			{"Good afternoon", "Barka da rana", "Greetings"},
			{"Good evening", "Barka da yamma", "Greetings"},
			{"Good night", "Ina kwana da dare", "Greetings"},
			{"Hello", "Sannu", "Greetings"},
			{"Hi", "Sannu", "Greetings"},
			{"How are you?", "Lafiya lau?", "Greetings"},
			{"I'm fine", "Lafiya lau", "Greetings"},
			{"Nice to meet you", "Nagode da haduwa da kai", "Greetings"},
			{"See you later", "Sai anjima", "Greetings"},
			{"Welcome", "Barka da zuwa", "Greetings"},
			{"You're welcome", "Babu laifi", "Greetings"},
			{"Thank you", "Na gode", "Greetings"},
			{"Thanks a lot", "Na gode sosai", "Greetings"},
			{"Excuse me", "Gafara dai", "Greetings"},
			{"Sorry", "Yi hakuri", "Greetings"},
			{"Goodbye", "Sai anjima", "Greetings"},
			{"Take care", "Kula da kanka", "Greetings"},
			{"Have a nice day", "Yi rana mai kyau", "Greetings"},
			{"What’s your name?", "Menene sunanka?", "Greetings"},
			
			// Shopping
			{"How much is this?", "Nawa wannan?", "Shopping"},
			{"Too expensive", "Yana da tsada", "Shopping"},
			{"Can you reduce the price?", "Za ka rage farashin?", "Shopping"},
			{"I want to buy this", "Ina son siyan wannan", "Shopping"},
			{"Where is the market?", "Ina kasuwa take?", "Shopping"},
			{"Give me change", "Ka bani canji", "Shopping"},
			{"I don't have money", "Bana da kudi", "Shopping"},
			{"This is my money", "Ga kudina nan", "Shopping"},
			{"I will come back", "Zan dawo", "Shopping"},
			{"I’m just looking", "Ina kallo ne kawai", "Shopping"},
			{"Do you accept cash?", "Kana karɓar kudi kai tsaye?", "Shopping"},
			{"Do you accept card?", "Kana karɓar kati?", "Shopping"},
			{"Where can I find a shop?", "Ina zan sami shago?", "Shopping"},
			{"I need a bag", "Ina bukatar leda", "Shopping"},
			{"This is too small", "Wannan ya yi ƙanƙanta", "Shopping"},
			{"This is too big", "Wannan ya yi girma", "Shopping"},
			{"I like this", "Ina son wannan", "Shopping"},
			{"I don’t like this", "Ban son wannan", "Shopping"},
			{"Show me another one", "Ka nuna mini wani", "Shopping"},
			{"Where is the cashier?", "Ina mai karɓar kudi yake?", "Shopping"},
			
			// Family
			{"This is my father", "Wannan mahaifina ne", "Family"},
			{"This is my mother", "Wannan mahaifiyata ce", "Family"},
			{"I have two brothers", "Ina da ‘yan uwa maza biyu", "Family"},
			{"I have three sisters", "Ina da ‘yan uwa mata uku", "Family"},
			{"Where is your family?", "Ina iyalanka suke?", "Family"},
			{"Do you have children?", "Kana da yara?", "Family"},
			{"This is my son", "Wannan ɗana ne", "Family"},
			{"This is my daughter", "Wannan ‘yata ce", "Family"},
			{"My parents live in Kano", "Iyaye na suna Kano", "Family"},
			{"We are five in our family", "Mun kasance biyar a cikin iyali", "Family"},
			{"He is my uncle", "Shi ƙanwata ne", "Family"},
			{"She is my aunt", "Ita yayata ce", "Family"},
			{"I love my family", "Ina son iyalina", "Family"},
			{"Do you live with your family?", "Kana zaune da iyalinka?", "Family"},
			{"We visit our relatives", "Muna ziyartar dangi", "Family"},
			{"My family is big", "Iyalina suna da yawa", "Family"},
			{"My family is small", "Iyalina ba su da yawa", "Family"},
			{"This is my husband", "Wannan mijina ne", "Family"},
			{"This is my wife", "Wannan matata ce", "Family"},
			{"My children are at home", "Yara na suna gida", "Family"},
			
			// Travel
			{"Where are you going?", "Ina zaka?", "Travel"},
			{"I’m going to Abuja", "Zan Abuja", "Travel"},
			{"I need a taxi", "Ina bukatar tasi", "Travel"},
			{"Where is the bus station?", "Ina tashar mota take?", "Travel"},
			{"I missed the bus", "Na rasa motar", "Travel"},
			{"I want to travel tomorrow", "Ina son yin tafiya gobe", "Travel"},
			{"Do you have a ticket?", "Kana da tikiti?", "Travel"},
			{"How long is the journey?", "Nisan tafiyar nawa ne?", "Travel"},
			{"Where is the airport?", "Ina filin jirgin sama yake?", "Travel"},
			{"I am lost", "Na bace", "Travel"},
			{"Can you help me?", "Za ka taimake ni?", "Travel"},
			{"I need directions", "Ina bukatar hanyoyi", "Travel"},
			{"Turn left", "Juya hagu", "Travel"},
			{"Turn right", "Juya dama", "Travel"},
			{"Go straight", "Ci gaba kai tsaye", "Travel"},
			{"Is it far?", "Shin yana nesa?", "Travel"},
			{"Is it near?", "Shin yana kusa?", "Travel"},
			{"I’m at the hotel", "Ina otel", "Travel"},
			{"Where is the restroom?", "Ina bandaki yake?", "Travel"},
			{"Let’s go", "Mu tafi", "Travel"},
			
			// Health
			{"I feel sick", "Ina jin rashin lafiya", "Health"},
			{"Do you have a headache?", "Kana da ciwon kai?", "Health"},
			{"I have a fever", "Ina da zazzabi", "Health"},
			{"Where is the hospital?", "Ina asibiti yake?", "Health"},
			{"I need a doctor", "Ina bukatar likita", "Health"},
			{"My stomach hurts", "Cikina na ciwo", "Health"},
			{"I need medicine", "Ina bukatar magani", "Health"},
			{"Call the nurse", "Kira mai jinya", "Health"},
			{"Take this tablet", "Sha wannan kwaya", "Health"},
			{"You need to rest", "Kana bukatar hutu", "Health"},
			
			
			// School
			{"I go to school", "Ina zuwa makaranta", "School"},
			{"Where is your school?", "Ina makarantar ka?", "School"},
			{"I like reading", "Ina son karatu", "School"},
			{"This is my teacher", "Wannan malamina ne", "School"},
			{"I have homework", "Ina da aikin gida", "School"},
			{"What subject is this?", "Wane darasi ne wannan?", "School"},
			{"Do you like math?", "Kana son lissafi?", "School"},
			{"School starts at 8am", "Makaranta tana farawa da karfe 8 na safe", "School"},
			{"School ends at 2pm", "Makaranta tana ƙarewa da karfe 2 na rana", "School"},
			{"I learn English", "Ina koyo Turanci", "School"},
			
			// Work
			{"I go to work", "Ina zuwa aiki", "Work"},
			{"Where is your office?", "Ina ofishinka yake?", "Work"},
			{"What do you do?", "Me kake yi?", "Work"},
			{"I am a teacher", "Ni malami ne", "Work"},
			{"I am a student", "Ni ɗalibi ne", "Work"},
			{"This is my boss", "Wannan shugaban aiki na ne", "Work"},
			{"We have a meeting", "Muna da taro", "Work"},
			{"I am busy", "Ina da aiki", "Work"},
			{"I am free", "Ina da lokaci", "Work"},
			{"I work hard", "Ina yin aiki tukuru", "Work"},
			
			// Weather
			{"It is hot today", "Yau zafi ne", "Weather"},
			{"It is cold", "Sanyi ne", "Weather"},
			{"It is raining", "Ana ruwa", "Weather"},
			{"It is sunny", "Rana tana haskawa", "Weather"},
			{"It is cloudy", "Gajimare ne", "Weather"},
			{"The wind is strong", "Iska tana ƙarfi", "Weather"},
			{"It is stormy", "Guguwa ce", "Weather"},
			{"It is dry", "Bushewa ce", "Weather"},
			{"It is wet", "Danye ne", "Weather"},
			{"Nice weather today", "Yanayi mai kyau yau", "Weather"},
			
			// Food
			{"I am hungry", "Ina jin yunwa", "Food"},
			{"I am thirsty", "Ina jin ƙishirwa", "Food"},
			{"I want to eat", "Ina so in ci abinci", "Food"},
			{"I want to drink water", "Ina so in sha ruwa", "Food"},
			{"Where is the restaurant?", "Ina gidan abinci yake?", "Food"},
			{"This food is sweet", "Wannan abincin yana daɗi", "Food"},
			{"I like rice", "Ina son shinkafa", "Food"},
			{"I don’t eat meat", "Bana cin nama", "Food"},
			{"Give me more", "Ka ƙara mini", "Food"},
			{"I am full", "Na ƙoshi", "Food"},
			
			// Time
			{"What time is it?", "Karfe nawa ne?", "Time"},
			{"It is 8 o’clock", "Karfe 8 ne", "Time"},
			{"I woke up at 6", "Na tashi da safe karfe 6", "Time"},
			{"I sleep at 10", "Ina kwana karfe 10", "Time"},
			{"Come at 2pm", "Zo da karfe 2 na rana", "Time"},
			{"I will come tomorrow", "Zan zo gobe", "Time"},
			{"See you next week", "Zan gan ka mako mai zuwa", "Time"},
			{"I will call you later", "Zan kira ka daga baya", "Time"},
			{"It is too late", "Yayi dare sosai", "Time"},
			{"It is too early", "Yayi da wuri", "Time"},
			
			// Daily Life
			{"I wake up early", "Ina tashi da wuri", "Daily Life"},
			{"I brush my teeth", "Ina goge haƙorana", "Daily Life"},
			{"I take a shower", "Ina wanka", "Daily Life"},
			{"I go to work", "Ina zuwa aiki", "Daily Life"},
			{"I eat breakfast", "Ina cin karin kumallo", "Daily Life"},
			{"I eat lunch", "Ina cin abincin rana", "Daily Life"},
			{"I eat dinner", "Ina cin abincin dare", "Daily Life"},
			{"I rest", "Ina hutu", "Daily Life"},
			{"I read books", "Ina karanta littattafai", "Daily Life"},
			{"I sleep at night", "Ina kwana da dare", "Daily Life"},
			
			// Emotions
			{"I am happy", "Ina farin ciki", "Emotions"},
			{"I am sad", "Ina bakin ciki", "Emotions"},
			{"I am tired", "Ina gajiya", "Emotions"},
			{"I am angry", "Ina fushi", "Emotions"},
			{"I am scared", "Ina tsoro", "Emotions"},
			{"I am surprised", "Ina mamaki", "Emotions"},
			{"I am nervous", "Ina jin fargaba", "Emotions"},
			{"I am excited", "Ina cikin shauƙi", "Emotions"},
			{"I feel bad", "Ina jin ba daɗi", "Emotions"},
			{"I feel good", "Ina jin daɗi", "Emotions"},
			// Technology
			{"I have a phone", "Ina da waya", "Technology"},
			{"The internet is slow", "Intanet ɗin yana tafiya a hankali", "Technology"},
			{"My battery is low", "Batir na yana ƙarewa", "Technology"},
			{"Do you use email?", "Kana amfani da imel?", "Technology"},
			{"I lost my password", "Na manta kalmar sirrina", "Technology"},
			{"I am charging my phone", "Ina caji wayata", "Technology"},
			{"Turn on the computer", "Kunne kwamfuta", "Technology"},
			{"Download the app", "Sauke manhaja", "Technology"},
			{"Update the software", "Sabunta manhaja", "Technology"},
			{"Send me the file", "Aika mani da fayil ɗin", "Technology"},
			
			// Transport
			{"Where is the bus stop?", "Ina tasha?", "Transport"},
			{"I want a taxi", "Ina so taksi", "Transport"},
			{"How much to the market?", "Nawa zuwa kasuwa?", "Transport"},
			{"The bus is full", "Motar ta cika", "Transport"},
			{"I will walk", "Zan yi tafiya da ƙafa", "Transport"},
			{"Let’s go by bike", "Mu je da keke", "Transport"},
			{"I missed the train", "Na rasa jirgin ƙasa", "Transport"},
			{"This road is bad", "Wannan hanya bata da kyau", "Transport"},
			{"I am traveling today", "Zan tafi yau", "Transport"},
			{"Stop here please", "Dakatar anan don Allah", "Transport"},
			
			// Shopping Online
			{"I ordered online", "Na yi odar kaya ta intanet", "Shopping Online"},
			{"Where is my delivery?", "Ina kayan odata?", "Shopping Online"},
			{"Track my order", "Bibiya odar kaya ta", "Shopping Online"},
			{"Add to cart", "Saka a cikin kwando", "Shopping Online"},
			{"Check out now", "Biya yanzu", "Shopping Online"},
			{"Enter your address", "Shigar da adireshinka", "Shopping Online"},
			{"Payment successful", "Biyan ya yi nasara", "Shopping Online"},
			{"I need customer support", "Ina bukatar taimako daga sabis", "Shopping Online"},
			{"Return the item", "Mayar da kaya", "Shopping Online"},
			{"This item is out of stock", "Wannan kaya ya ƙare", "Shopping Online"},
			
			// Religion
			{"I am going to mosque", "Ina zuwa masallaci", "Religion"},
			{"I am going to church", "Ina zuwa coci", "Religion"},
			{"Let us pray", "Mu yi addu’a", "Religion"},
			{"God is great", "Allah mai girma ne", "Religion"},
			{"Peace be upon you", "Assalamu Alaikum", "Religion"},
			{"I believe in God", "Ina da imani da Allah", "Religion"},
			{"What is your religion?", "Wace addini kake bi?", "Religion"},
			{"Today is Friday", "Yau Jumma'a ce", "Religion"},
			{"We fast in Ramadan", "Muna azumi a Ramadan", "Religion"},
			{"We celebrate Christmas", "Muna bukin Kirsimeti", "Religion"},
			
			// Sports
			{"I like football", "Ina son ƙwallo", "Sports"},
			{"Who won the match?", "Wa ya ci wasan?", "Sports"},
			{"The game was exciting", "Wasan ya yi daɗi", "Sports"},
			{"I play basketball", "Ina buga kwallon kwando", "Sports"},
			{"Do you play tennis?", "Kana buga tanis?", "Sports"},
			{"Let’s go jogging", "Mu je gudu", "Sports"},
			{"My team lost", "Kungiyata ta sha kashi", "Sports"},
			{"She is a great player", "Ita ƙwararriyar 'yar wasa ce", "Sports"},
			{"We are training", "Muna yin atisaye", "Sports"},
			{"I scored a goal", "Na ci ƙwallo", "Sports"},
			
			// Nature
			{"The sky is blue", "Sama tana da shuɗi", "Nature"},
			{"The tree is tall", "Itacen yana da tsawo", "Nature"},
			{"I like flowers", "Ina son furanni", "Nature"},
			{"The river is wide", "Kogin yana da faɗi", "Nature"},
			{"I love nature", "Ina son yanayi", "Nature"},
			{"The mountain is high", "Dutsen yana da tsawo", "Nature"},
			{"Look at the sunset", "Duba faduwar rana", "Nature"},
			{"It is raining", "Ana ruwa", "Nature"},
			{"The stars are shining", "Taurari suna haskawa", "Nature"},
			{"Let’s go hiking", "Mu je hawan dutse", "Nature"},
			
			// Animals
			{"I have a dog", "Ina da kare", "Animals"},
			{"The cat is sleeping", "Mage tana barci", "Animals"},
			{"Do you like animals?", "Kana son dabbobi?", "Animals"},
			{"The cow is big", "Saniya tana da girma", "Animals"},
			{"The chicken ran away", "Kaza ta gudu", "Animals"},
			{"Horses are fast", "Dawakai suna sauri", "Animals"},
			{"Birds can fly", "Tsuntsaye na iya tashi", "Animals"},
			{"Goats eat grass", "Awaki suna cin ciyawa", "Animals"},
			{"Sheep are white", "Tumaki su fari ne", "Animals"},
			{"I saw a lion", "Na ga zaki", "Animals"},
			
			// Clothing
			{"I like your dress", "Ina son rigan ki", "Clothing"},
			{"This shirt is new", "Wannan riga sabuwa ce", "Clothing"},
			{"I need new shoes", "Ina bukatar sabbin takalma", "Clothing"},
			{"Where is my hat?", "Ina hulata?", "Clothing"},
			{"The cloth is clean", "Tufafin suna da tsabta", "Clothing"},
			{"Do you sew clothes?", "Kana dinki tufafi?", "Clothing"},
			{"My clothes are wet", "Tufafina sun jika", "Clothing"},
			{"This fabric is fine", "Wannan kayan yana da kyau", "Clothing"},
			{"Wear your jacket", "Saka rigar sanyi", "Clothing"},
			{"Take off your shoes", "Cire takalmanka", "Clothing"},
			
			// Music
			{"I like music", "Ina son kiɗa", "Music"},
			{"Do you play guitar?", "Kana kunna guitar?", "Music"},
			{"The song is beautiful", "Wakar tana da kyau", "Music"},
			{"I sing every day", "Ina raira waƙa kullum", "Music"},
			{"He plays the drum", "Yana buga ganga", "Music"},
			{"This is my favorite song", "Wannan waƙar da nake so ce", "Music"},
			{"Let’s dance!", "Mu yi rawa!", "Music"},
			{"The music is loud", "Kiɗan yana da ƙarfi", "Music"},
			{"She sings well", "Tana raira waƙa da kyau", "Music"},
			{"I listen to music", "Ina sauraron kiɗa", "Music"},
			
			// Holidays
			{"Happy New Year!", "Barka da Sabuwar Shekara!", "Holidays"},
			{"Merry Christmas!", "Barka da Kirsimeti!", "Holidays"},
			{"Happy Eid!", "Barka da Sallah!", "Holidays"},
			{"We travel during holidays", "Muna tafiye-tafiye a hutu", "Holidays"},
			{"School is closed", "An rufe makaranta", "Holidays"},
			{"Enjoy your holiday", "Yi hutun ka da daɗi", "Holidays"},
			{"Holiday is coming soon", "Hutu yana zuwa nan ba da jimawa ba", "Holidays"},
			{"We cook a lot", "Muna dafa abinci da yawa", "Holidays"},
			{"There is a party", "Akwai liyafa", "Holidays"},
			{"We visit family", "Muna ziyarar dangi", "Holidays"},
			
			// Environment
			{"Keep the environment clean", "Ka tsaftace muhalli", "Environment"},
			{"Do not litter", "Kada ka zubar da shara", "Environment"},
			{"Plant a tree", "Shuka itace", "Environment"},
			{"Save water", "Ajiye ruwa", "Environment"},
			{"Protect the earth", "Kare ƙasa", "Environment"},
			{"Air pollution is harmful", "Gurbatar iska na da illa", "Environment"},
			{"Recycle your waste", "Sake amfani da sharar ka", "Environment"},
			{"The river is dirty", "Kogin yana da datti", "Environment"},
			{"Let’s clean the street", "Mu tsabtace titi", "Environment"},
			{"We need fresh air", "Muna bukatar iska mai kyau", "Environment"},
			
			// Cooking
			{"Boil the water", "Dafa ruwan", "Cooking"},
			{"Add salt", "Ƙara gishiri", "Cooking"},
			{"Stir the soup", "Jujjuya miya", "Cooking"},
			{"Fry the meat", "Soyan naman", "Cooking"},
			{"Chop the onions", "Yanka albasa", "Cooking"},
			{"The food is ready", "Abincin ya shirya", "Cooking"},
			{"I like spicy food", "Ina son abinci mai yaji", "Cooking"},
			{"Taste the food", "Gwada abincin", "Cooking"},
			{"Cook with oil", "Dafta da mai", "Cooking"},
			{"Wash the rice", "Wanke shinkafa", "Cooking"},
			
			// Feelings
			{"I feel happy", "Ina jin farin ciki", "Feelings"},
			{"She is sad", "Tana cikin bakin ciki", "Feelings"},
			{"He is angry", "Yana fushi", "Feelings"},
			{"We are excited", "Muna cikin annashuwa", "Feelings"},
			{"They are afraid", "Suna cikin tsoro", "Feelings"},
			{"Are you nervous?", "Kana cikin damuwa?", "Feelings"},
			{"I am tired", "Na gaji", "Feelings"},
			{"I am surprised", "Na yi mamaki", "Feelings"},
			{"I feel lonely", "Ina jin kaɗaici", "Feelings"},
			{"She is in love", "Tana cikin soyayya", "Feelings"},
			
			// Safety
			{"Wear your seatbelt", "Saka bel ɗin tsaro", "Safety"},
			{"Lock the door", "Kulle ƙofa", "Safety"},
			{"Don’t touch fire", "Kada ka taɓa wuta", "Safety"},
			{"Be careful", "Yi hankali", "Safety"},
			{"Call the police", "Kira 'yan sanda", "Safety"},
			{"Close the gas", "Rufe gas ɗin", "Safety"},
			{"Wash your hands", "Wanke hannuwanka", "Safety"},
			{"Don’t run inside", "Kada ka gudu a ciki", "Safety"},
			{"Keep your phone safe", "Ajiye wayarka lafiya", "Safety"},
			{"Watch your step", "Kalli inda kake taka", "Safety"},
			
			// Colors
			{"The sky is blue", "Sama shuɗi ce", "Colors"},
			{"This car is red", "Wannan mota ja ce", "Colors"},
			{"I like green color", "Ina son kore", "Colors"},
			{"Her dress is yellow", "Rigarta rawaya ce", "Colors"},
			{"The book is black", "Littafin baki ne", "Colors"},
			{"My shoes are white", "Takalmina fari ne", "Colors"},
			{"What color is this?", "Wane launi ne wannan?", "Colors"},
			{"Orange is my favorite", "Ruwan dorawa launina ne", "Colors"},
			{"The bag is pink", "Jakarka ruwan hoda ce", "Colors"},
			{"Brown is beautiful", "Ruwan kasa yana da kyau", "Colors"},
			
			// Numbers
			{"One plus one is two", "Daya da daya biyu ne", "Numbers"},
			{"I have ten books", "Ina da littattafai goma", "Numbers"},
			{"Count to five", "Kirga zuwa biyar", "Numbers"},
			{"What is your number?", "Menene lambarka?", "Numbers"},
			{"There are three people", "Akwai mutane uku", "Numbers"},
			{"My class is twenty", "Aji na ashirin ne", "Numbers"},
			{"She scored ninety", "Ta ci maki tis'in", "Numbers"},
			{"I need two pens", "Ina bukatar fensir biyu", "Numbers"},
			{"Add these numbers", "Ƙara waɗannan lambobin", "Numbers"},
			{"Write number seven", "Rubuta lamba bakwai", "Numbers"},
			
			// House
			{"This is my house", "Wannan gidana ne", "House"},
			{"Open the window", "Buɗe taga", "House"},
			{"Sweep the floor", "Share kasa", "House"},
			{"Close the door", "Rufe ƙofa", "House"},
			{"Where is the kitchen?", "Ina ɗakin girki?", "House"},
			{"Clean the bathroom", "Tsabtace bandaki", "House"},
			{"Turn on the light", "Kunne fitila", "House"},
			{"Sleep in the bedroom", "Yi barci a ɗakin barci", "House"},
			{"Sit on the chair", "Zauna a kujera", "House"},
			{"Open the fridge", "Buɗe firiji", "House"},
			
			// Tools
			{"Give me the hammer", "Ka bani guduma", "Tools"},
			{"Use a screwdriver", "Yi amfani da madatsar murfi", "Tools"},
			{"Where is the spanner?", "Ina spana ɗin?", "Tools"},
			{"Hold the pliers", "Riƙe tangaran", "Tools"},
			{"Fix the pipe", "Gyara bututun", "Tools"},
			{"Drill the hole", "Haƙa ramin", "Tools"},
			{"Sharpen the knife", "Aske wuka", "Tools"},
			{"Cut the wood", "Yanka katako", "Tools"},
			{"Paint the wall", "Shafa bangon", "Tools"},
			{"Tighten the bolt", "Matse kusoshi", "Tools"},
			
			// Weather Changes
			{"It is cloudy", "Gajimare ne", "Weather Changes"},
			{"It is raining heavily", "Ana ruwa sosai", "Weather Changes"},
			{"The sun is hot", "Rana tana da zafi", "Weather Changes"},
			{"It is snowing", "Ana yin dusar ƙanƙara", "Weather Changes"},
			{"There is thunder", "Akwai tsawa", "Weather Changes"},
			{"The wind is strong", "Iska tana da ƙarfi", "Weather Changes"},
			{"It’s cold today", "Yau sanyi ne", "Weather Changes"},
			{"It’s hot outside", "A waje yana da zafi", "Weather Changes"},
			{"The weather is nice", "Yanayin yana da kyau", "Weather Changes"},
			{"It is foggy", "Gajimare ne sosai", "Weather Changes"},
			
			// Media
			{"I read the news", "Na karanta labarai", "Media"},
			{"Turn on the TV", "Kunne talabijin", "Media"},
			{"Change the channel", "Sauya tashar", "Media"},
			{"Listen to the radio", "Saurari rediyo", "Media"},
			{"Watch the movie", "Kalli fim ɗin", "Media"},
			{"Pause the video", "Dakatar da bidiyon", "Media"},
			{"Take a picture", "Dauki hoto", "Media"},
			{"Record the sound", "Dauki sauti", "Media"},
			{"Open the newspaper", "Buɗe jarida", "Media"},
			{"Read the headline", "Karanta taken labari", "Media"},
			
			// Communication
			{"I want to talk to you", "Ina son yin magana da kai", "Communication"},
			{"Can you hear me?", "Kana jinina?", "Communication"},
			{"Send me a message", "Aiko min da saƙo", "Communication"},
			{"Call me later", "Kira ni daga baya", "Communication"},
			{"I didn’t understand", "Ban gane ba", "Communication"},
			{"Speak slowly", "Yi magana a hankali", "Communication"},
			{"Repeat that please", "Maimaici hakan don Allah", "Communication"},
			{"I agree with you", "Na yarda da kai", "Communication"},
			{"Let’s have a meeting", "Mu yi taro", "Communication"},
			{"Tell me the truth", "Faɗa min gaskiya", "Communication"},
			
			// Finance
			{"I need a loan", "Ina bukatar bashi", "Finance"},
			{"I opened a bank account", "Na bude asusun ajiya", "Finance"},
			{"Where is the ATM?", "Ina injin cire kudi?", "Finance"},
			{"Transfer the money", "Canza kudin", "Finance"},
			{"How much is the interest?", "Nawa ne ribar?", "Finance"},
			{"I paid the debt", "Na biya bashi", "Finance"},
			{"This is my budget", "Ga kasafin kudina", "Finance"},
			{"I lost my wallet", "Na rasa walat dina", "Finance"},
			{"I received the payment", "Na karbi biyan", "Finance"},
			{"He is saving money", "Yana ajiye kudi", "Finance"},
			
			// Cleaning
			{"Clean the table", "Tsabtace teburi", "Cleaning"},
			{"Wash the clothes", "Wanke tufafi", "Cleaning"},
			{"Sweep the compound", "Share filin", "Cleaning"},
			{"Mop the floor", "Goge ƙasa", "Cleaning"},
			{"Dust the shelf", "Goge gangar jere", "Cleaning"},
			{"Wash the dishes", "Wanke kwanuka", "Cleaning"},
			{"Disinfect the toilet", "Fesa magani a bandaki", "Cleaning"},
			{"Clean the windows", "Tsabtace tagogi", "Cleaning"},
			{"Throw the trash", "Jefa shara", "Cleaning"},
			{"Use the broom", "Yi amfani da tsintsiya", "Cleaning"},
			
			// Farming
			{"Plant the seeds", "Shuka iri", "Farming"},
			{"Water the crops", "Shayar da amfanin gona", "Farming"},
			{"Harvest the maize", "Girbe masara", "Farming"},
			{"Feed the animals", "Ciyar da dabbobi", "Farming"},
			{"Weed the farm", "Cire ciyawa a gona", "Farming"},
			{"Plow the land", "Furza kasa", "Farming"},
			{"Spray the pesticides", "Fesa maganin kwari", "Farming"},
			{"Sell the produce", "Sayar da amfanin gona", "Farming"},
			{"Buy fertilizer", "Sayi taki", "Farming"},
			{"Milk the cow", "Shan nonon saniya", "Farming"},
			
			// Jobs
			{"I got a new job", "Na samu sabon aiki", "Jobs"},
			{"Where do you work?", "Ina kake aiki?", "Jobs"},
			{"I work at the office", "Ina aiki a ofis", "Jobs"},
			{"He is a teacher", "Shi malami ne", "Jobs"},
			{"She is a nurse", "Ita jinya ce", "Jobs"},
			{"We are engineers", "Mu injiniyoyi ne", "Jobs"},
			{"I want to apply", "Ina son neman aiki", "Jobs"},
			{"He was promoted", "An ɗaukaka shi", "Jobs"},
			{"The salary is good", "Albashin yana da kyau", "Jobs"},
			{"I resigned", "Na yi murabus", "Jobs"},
			
			// Internet
			{"Connect to Wi-Fi", "Haɗu da intanet", "Internet"},
			{"The internet is slow", "Intanet ɗin yana da jinkiri", "Internet"},
			{"Open the browser", "Buɗe burauza", "Internet"},
			{"Search on Google", "Bincika a Google", "Internet"},
			{"Download the file", "Sauke fayil", "Internet"},
			{"Upload the picture", "Dora hoto", "Internet"},
			{"Check your email", "Duba imel ɗinka", "Internet"},
			{"Create an account", "Ƙirƙiri asusu", "Internet"},
			{"Reset the password", "Sake kalmar sirri", "Internet"},
			{"Watch videos online", "Kalli bidiyo a layi", "Internet"},
			
			// Hospital
			{"I need a doctor", "Ina bukatar likita", "Hospital"},
			{"She is sick", "Tana da rashin lafiya", "Hospital"},
			{"Take the medicine", "Sha magani", "Hospital"},
			{"Go to the hospital", "Je zuwa asibiti", "Hospital"},
			{"I have a headache", "Ina da ciwon kai", "Hospital"},
			{"Check my blood pressure", "Duba matsin jini na", "Hospital"},
			{"Get some rest", "Yi hutawa", "Hospital"},
			{"I have a fever", "Ina da zazzabi", "Hospital"},
			{"Book an appointment", "Yi ajiyar ganawa", "Hospital"},
			{"He is recovering", "Yana murmurewa", "Hospital"},
			
			// Emergency
			{"Call an ambulance", "Kira motar asibiti", "Emergency"},
			{"Help me please", "Taimaka min don Allah", "Emergency"},
			{"There is a fire", "Wuta ta tashi", "Emergency"},
			{"He fainted", "Ya suma", "Emergency"},
			{"She is bleeding", "Tana zubar da jini", "Emergency"},
			{"Dial emergency number", "Kira lambar gaggawa", "Emergency"},
			{"Stay calm", "Zauna lafiya", "Emergency"},
			{"Run away", "Guje", "Emergency"},
			{"Close the gas", "Rufe gas ɗin", "Emergency"},
			{"He had an accident", "Ya yi haɗari", "Emergency"},
			
			// Classroom
			{"Open your books", "Buɗe littafinku", "Classroom"},
			{"Raise your hand", "Daga hannu", "Classroom"},
			{"Answer the question", "Amsa tambaya", "Classroom"},
			{"Do your homework", "Yi aikin gida", "Classroom"},
			{"Write on the board", "Rubuta a allo", "Classroom"},
			{"Stand up", "Tashi tsaye", "Classroom"},
			{"Sit down", "Zauna", "Classroom"},
			{"Listen carefully", "Saurara da kyau", "Classroom"},
			{"Time is up", "Lokaci ya ƙare", "Classroom"},
			{"Submit your work", "Mika aikin ka", "Classroom"},
			
			// Construction
			{"Lay the bricks", "Sanya tubali", "Construction"},
			{"Mix the cement", "Hade siminti", "Construction"},
			{"Carry the sand", "Dauki yashi", "Construction"},
			{"Build the wall", "Gina bango", "Construction"},
			{"Fix the roof", "Gyara rufin", "Construction"},
			{"Use the wheelbarrow", "Yi amfani da keken hannu", "Construction"},
			{"Level the ground", "Daidaita ƙasa", "Construction"},
			{"Measure the space", "Auna sarari", "Construction"},
			{"Cut the iron", "Yanka ƙarfe", "Construction"},
			{"Paint the building", "Shafa fenti a gini", "Construction"},
			
			// Polite Expressions
			{"Please", "Don Allah", "Polite Expressions"},
			{"Thank you", "Na gode", "Polite Expressions"},
			{"You're welcome", "Babu laifi", "Polite Expressions"},
			{"Excuse me", "Gafara dai", "Polite Expressions"},
			{"Sorry", "Yi hakuri", "Polite Expressions"},
			{"Yes", "Eh", "Polite Expressions"},
			{"No", "A’a", "Polite Expressions"},
			{"Maybe", "Watakila", "Polite Expressions"},
			{"I don’t know", "Ban sani ba", "Polite Expressions"},
			{"Can you help me?", "Za ka taimake ni?", "Polite Expressions"}
		};
		
		int pageSize = 10;
		final int total = sentences.length;
		final int[] start = {0};
		
		Runnable displayPage = new Runnable() {
			@Override
			public void run() {
				layout.removeAllViews();
				int end = Math.min(start[0] + pageSize, total);
				for (int i = start[0]; i < end; i++) {
					CardView card = new CardView(SentencesActivity.this);
					LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(
					LinearLayout.LayoutParams.MATCH_PARENT,
					LinearLayout.LayoutParams.WRAP_CONTENT
					);
					cardParams.setMargins(0, 0, 0, 16);
					card.setLayoutParams(cardParams);
					card.setRadius(12);
					card.setCardElevation(6);
					
					LinearLayout innerLayout = new LinearLayout(SentencesActivity.this);
					innerLayout.setOrientation(LinearLayout.VERTICAL);
					innerLayout.setPadding(24, 24, 24, 24);
					
					TextView topic = new TextView(SentencesActivity.this);
					topic.setText("Topic: " + sentences[i][2]);
					topic.setTextColor(Color.parseColor("#008577"));
					topic.setTextSize(14);
					
					TextView en = new TextView(SentencesActivity.this);
					en.setText("EN: " + sentences[i][0]);
					en.setTextSize(18);
					en.setTextColor(Color.BLACK);
					
					TextView ha = new TextView(SentencesActivity.this);
					ha.setText("HA: " + sentences[i][1]);
					ha.setTextSize(16);
					ha.setTextColor(Color.DKGRAY);
					
					innerLayout.addView(topic);
					innerLayout.addView(en);
					innerLayout.addView(ha);
					card.addView(innerLayout);
					layout.addView(card);
				}
			}
		};
		
		displayPage.run();
		
		btnNext.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v) {
				if (start[0] + pageSize < total) {
					start[0] += pageSize;
					displayPage.run();
				} else {
					Toast.makeText(SentencesActivity.this, "No more sentences", Toast.LENGTH_SHORT).show();
				}
			}
		});
		
		btnPrev.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v) {
				if (start[0] - pageSize >= 0) {
					start[0] -= pageSize;
					displayPage.run();
				} else {
					Toast.makeText(SentencesActivity.this, "This is the first page", Toast.LENGTH_SHORT).show();
				}
			}
		});
	}
	
}