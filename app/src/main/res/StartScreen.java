package com.strangesmath;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.media.AudioManager;
import android.media.SoundPool;
import android.net.Uri;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.TextView;

import com.cocosw.bottomsheet.BottomSheet;


public class StartScreen extends Activity{

	public static Context context;
	public static int[] soundContainer;
	public static SoundPool sp;
	private Animation left_to_right, frombottom;
	private Button brate, bstart, bleaderboard, bsound;


	
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.startscreen);

		context = this.getApplicationContext();
		AppRater.app_launched(this);
		sp = new SoundPool(7, AudioManager.STREAM_MUSIC, 0);
		soundContainer = new int[4];
		soundContainer[0] = sp.load(context, R.raw.buttonclick, 1);
		soundContainer[1] = sp.load(context, R.raw.correct, 1);
		soundContainer[2] = sp.load(context, R.raw.wrong, 1);

		left_to_right = AnimationUtils.loadAnimation(this,
				R.anim.slide_left_to_right);
		frombottom = AnimationUtils.loadAnimation(this, R.anim.slide_bottom);

		brate = (Button) findViewById(R.id.brate);
		bstart = (Button) findViewById(R.id.bstart);
		bleaderboard = (Button) findViewById(R.id.bleaderboard);
		bsound = (Button) findViewById(R.id.bsound);

		brate.setAnimation(frombottom);
		bleaderboard.setAnimation(frombottom);
		bstart.setAnimation(left_to_right);
		bsound.setAnimation(left_to_right);

		((TextView) findViewById(R.id.tvname)).setAnimation(left_to_right);



		DisplayMetrics dm = context.getResources().getDisplayMetrics();
		DataHandler.setDeviceHeight(dm.heightPixels);
		DataHandler.setDeviceWidth(dm.widthPixels);


		((TextView) findViewById(R.id.tvname)).setTypeface(DataHandler
				.getFont(context));

		setSound();
	}

	private void submitScoreToLeaderboard() {

	}
	
	@SuppressWarnings("deprecation")
	private void setSound(){
	if (!PrefClass.getSound()) {
			bsound.setBackgroundDrawable(getResources().getDrawable(
					R.drawable.sound_off));
		} else {
			bsound.setBackgroundDrawable(getResources().getDrawable(
					R.drawable.sound_on));
		}
	}

	@SuppressWarnings("deprecation")
	private void toggleSound() {
		if (PrefClass.getSound()) {
			bsound.setBackgroundDrawable(getResources().getDrawable(
					R.drawable.sound_off));
			PrefClass.setSound(false);
		} else {
			bsound.setBackgroundDrawable(getResources().getDrawable(
					R.drawable.sound_on));
			PrefClass.setSound(true);
		}
	}

	public static Context getAppContext() {
		return context;
	}

	public static void correctSound() {
		if (PrefClass.getSound())
			sp.play(soundContainer[1], 100, 100, 1, 0, 1);
	}

	public static void wrongSound() {
		if (PrefClass.getSound())
			sp.play(soundContainer[2], 100, 100, 1, 0, 1);
	}

	public static void buttonClickSound() {
		if (PrefClass.getSound())
			sp.play(soundContainer[0], 100, 100, 1, 0, 1);
	}

	
	public void clicked(View v) {
		switch (v.getId()) {
		case R.id.bstart:
			buttonClickSound();
			startActivity(new Intent(context, GameScreen.class));
			break;
		case R.id.bleaderboard:
			new BottomSheet.Builder(this).title("").sheet(R.menu.list).listener(new DialogInterface.OnClickListener() {
				@Override
				public void onClick(DialogInterface dialog, int which) {
					switch (which) {
						case R.id.share:
							startActivity(new Intent(getApplicationContext(), Email.class));
							overridePendingTransition(R.anim.fadein, R.anim.fadeout);
							break;
						case R.id.call:
							Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse("http://studioapk.ir"));
							startActivity(browserIntent);
							overridePendingTransition(R.anim.fadein, R.anim.fadeout);
							break;
						case R.id.upload:
							startActivity(new Intent(getApplicationContext(), About.class));
							overridePendingTransition(R.anim.fadein, R.anim.fadeout);
							break;
						case R.id.help:
							Intent intent = new Intent(Intent.ACTION_EDIT);
							intent.setData(Uri.parse("bazaar://details?id=" + getPackageName()));
							intent.setPackage("com.farsitel.bazaar");
							startActivity(intent);
					}
				}
			}).show();
			break;
		case R.id.brate:
			try {
				Intent intent = new Intent(Intent.ACTION_EDIT);
				intent.setData(Uri.parse("bazaar://details?id=" + getPackageName()));
				intent.setPackage("com.farsitel.bazaar");
				startActivity(intent);
			} catch (android.content.ActivityNotFoundException excep) {
				startActivity(new Intent(Intent.ACTION_VIEW,
						Uri.parse("market://details?id=" + getPackageName())));
			}
			break;
		case R.id.bsound:
			toggleSound();
			break;
		}
	}


}
