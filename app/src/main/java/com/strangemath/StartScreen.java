package com.strangemath;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.media.SoundPool;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.webkit.MimeTypeMap;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.request.target.GlideDrawableImageViewTarget;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.InterstitialAd;
import com.google.android.gms.ads.MobileAds;

import org.apache.http.HttpResponse;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.util.EntityUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;


public class StartScreen extends Activity {

    public static Context context;
    public static int[] soundContainer;
    public static SoundPool sp;
    private Animation left_to_right, frombottom;
    private Button brate, bstart, bleaderboard, bsound;

    JSONObject json = null;
    String str = "";
    HttpResponse response;
    String image_url, site_url, type;
    int i1;
    Boolean state = false;
    Boolean timer_state = false;
    String ads_state = "";
    InterstitialAd mInterstitialAd;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.startscreen);
        initAds();


		/*if (isOnline())
		{
			try {
				new Thread() {
					@Override
					public void run() {
						String path = "http://studioapk.ir/ads.txt";
						URL u = null;
						try {
							u = new URL(path);
							HttpURLConnection c = (HttpURLConnection) u.openConnection();
							c.setRequestMethod("GET");
							c.connect();
							final InputStream in = c.getInputStream();
							final ByteArrayOutputStream bo = new ByteArrayOutputStream();
							byte[] buffer = new byte[1024];
							in.read(buffer); // Read from Buffer.
							bo.write(buffer); // Write Into Buffer.

							StartScreen.this.runOnUiThread(new Runnable() {
								@Override
								public void run() {
									TextView textss = (TextView) findViewById(R.id.textView15);
									textss.setText(bo.toString());
									ads_state = textss.getText().toString();
									try {
										bo.close();
									} catch (IOException e) {
										e.printStackTrace();
									}
								}
							});
						} catch (MalformedURLException e) {
							e.printStackTrace();
						} catch (ProtocolException e) {
							e.printStackTrace();
						} catch (IOException e) {
							e.printStackTrace();
						}
					}
				}.start();
			}catch (Exception e){

			}
		}*/


        Timer timers1 = new Timer();
        timers1.schedule(new TimerTask() {
            public void run() {
                StartScreen.this.runOnUiThread(new Runnable() {
                    public void run() {
                        if (isOnline() && ads_state.toString().trim().equals("yes")) {
                            try {
                                new GetTextViewData(StartScreen.this).execute();
                                timer_state = true;
                            } catch (Exception e) {
                            }
                        } else {
                        }
                    }
                });
            }
        }, 3000);

        Timer timers12 = new Timer();
        timers12.schedule(new TimerTask() {
            public void run() {
                StartScreen.this.runOnUiThread(new Runnable() {
                    public void run() {
                        if (timer_state == true) {
                            final int num = 1;
                            Timer timer = new Timer();
                            timer.schedule(new TimerTask() {
                                public void run() {
                                    StartScreen.this.runOnUiThread(new Runnable() {
                                        public void run() {
                                            int run = 1;
                                            if (isOnline() && run == num) {
                                                LinearLayout linearLayout = (LinearLayout) findViewById(R.id.linearLayout1);
                                                linearLayout.setVisibility(View.GONE);
                                                ImageView imageView1 = (ImageView) findViewById(R.id.ivcloud);
                                                imageView1.setVisibility(View.GONE);
                                                Button btn = (Button) findViewById(R.id.bsound);
                                                btn.setVisibility(View.GONE);
                                                TextView textView = (TextView) findViewById(R.id.tvname);
                                                textView.setVisibility(View.GONE);

                                                String types = getMimeType(image_url);
                                                getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,
                                                        WindowManager.LayoutParams.FLAG_FULLSCREEN);
                                                if (types == "image/png") {
                                                    ImageView image = (ImageView) findViewById(R.id.imageView3);
                                                    Glide.with(getApplicationContext())
                                                            .load(image_url)
                                                            .into(image);
                                                    image.setVisibility(View.VISIBLE);
                                                    Button close = (Button) findViewById(R.id.close);
                                                    close.setVisibility(View.VISIBLE);
                                                    image.setOnClickListener(new View.OnClickListener() {
                                                        @Override
                                                        public void onClick(View v) {

                                                            if (type.equals("website")) {
                                                                Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(site_url));
                                                                startActivity(browserIntent);
                                                            } else if (type.equals("instagram")) {
                                                                Uri uri = Uri.parse("https://instagram.com/_u/" + site_url);
                                                                Intent likeIng = new Intent(Intent.ACTION_VIEW, uri);

                                                                likeIng.setPackage("com.instagram.android");

                                                                try {
                                                                    startActivity(likeIng);
                                                                } catch (ActivityNotFoundException e) {
                                                                    startActivity(new Intent(Intent.ACTION_VIEW,
                                                                            Uri.parse("https://instagram.com/" + site_url)));
                                                                }
                                                            } else if (type.equals("telegram")) {
                                                                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("tg://resolve?domain=" + site_url));
                                                                startActivity(intent);
                                                            }
                                                            ImageView imageView = (ImageView) findViewById(R.id.imageView3);
                                                            imageView.setVisibility(View.GONE);
                                                            LinearLayout linearLayout = (LinearLayout) findViewById(R.id.linearLayout1);
                                                            linearLayout.setVisibility(View.VISIBLE);
                                                            ImageView imageView1 = (ImageView) findViewById(R.id.ivcloud);
                                                            imageView1.setVisibility(View.VISIBLE);
                                                            Button btn = (Button) findViewById(R.id.bsound);
                                                            btn.setVisibility(View.VISIBLE);
                                                            TextView textView = (TextView) findViewById(R.id.tvname);
                                                            textView.setVisibility(View.VISIBLE);
                                                            Button close = (Button) findViewById(R.id.close);
                                                            close.setVisibility(View.GONE);

                                                        }
                                                    });
                                                } else if (types == "image/gif") {
                                                    gif();
                                                } else if (types == "image/jpeg") {
                                                    ImageView image = (ImageView) findViewById(R.id.imageView3);
                                                    Glide.with(getApplicationContext())
                                                            .load(image_url)
                                                            .into(image);

                                                    image.setVisibility(View.VISIBLE);
                                                    final Button close = (Button) findViewById(R.id.close);
                                                    close.setVisibility(View.VISIBLE);
                                                    image.setOnClickListener(new View.OnClickListener() {
                                                        @Override
                                                        public void onClick(View v) {

                                                            if (type.equals("website")) {
                                                                Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(site_url));
                                                                startActivity(browserIntent);
                                                            } else if (type.equals("instagram")) {
                                                                Uri uri = Uri.parse("https://instagram.com/_u/" + site_url);
                                                                Intent likeIng = new Intent(Intent.ACTION_VIEW, uri);

                                                                likeIng.setPackage("com.instagram.android");

                                                                try {
                                                                    startActivity(likeIng);
                                                                } catch (ActivityNotFoundException e) {
                                                                    startActivity(new Intent(Intent.ACTION_VIEW,
                                                                            Uri.parse("https://instagram.com/" + site_url)));
                                                                }
                                                            } else if (type.equals("telegram")) {
                                                                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("tg://resolve?domain=" + site_url));
                                                                startActivity(intent);
                                                            }
                                                            ImageView imageView = (ImageView) findViewById(R.id.imageView3);
                                                            imageView.setVisibility(View.GONE);
                                                            LinearLayout linearLayout = (LinearLayout) findViewById(R.id.linearLayout1);
                                                            linearLayout.setVisibility(View.VISIBLE);
                                                            ImageView imageView1 = (ImageView) findViewById(R.id.ivcloud);
                                                            imageView1.setVisibility(View.VISIBLE);
                                                            Button btn = (Button) findViewById(R.id.bsound);
                                                            btn.setVisibility(View.VISIBLE);
                                                            TextView textView = (TextView) findViewById(R.id.tvname);
                                                            textView.setVisibility(View.VISIBLE);
                                                            close.setVisibility(View.GONE);

                                                        }
                                                    });
                                                }
                                                run++;
                                            }
                                        }

                                    });
                                }
                            }, 10000);
                        }
                    }
                });
            }
        }, 5000);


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


    @SuppressWarnings("deprecation")
    private void setSound() {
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


    public void initAds() {
        MobileAds.initialize(this, initializationStatus -> {
        });

        mInterstitialAd = new InterstitialAd(this);
        mInterstitialAd.setAdUnitId("ca-app-pub-7780947880080907/4321009222");
        mInterstitialAd.loadAd(new AdRequest.Builder().build());


        Handler handler = new Handler();
        handler.postDelayed(() -> {
            if (mInterstitialAd.isLoaded()) {
                mInterstitialAd.show();
            } else {
                Log.d("TAG", "The interstitial wasn't loaded yet.");
                //Toast.makeText(MainActivity.this, "didn't loaded", Toast.LENGTH_SHORT).show();
            }
        }, 10000);

        mInterstitialAd.setAdListener(new AdListener() {
            @Override
            public void onAdLoaded() {
                // Code to be executed when an ad finishes loading.
            }

            @Override
            public void onAdFailedToLoad(int errorCode) {
                // Code to be executed when an ad request fails.
                // Toast.makeText(MainActivity.this, "failed" + errorCode, Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onAdOpened() {
                // Code to be executed when the ad is displayed.
            }

            @Override
            public void onAdClicked() {
                // Code to be executed when the user clicks on an ad.
            }

            @Override
            public void onAdLeftApplication() {
                // Code to be executed when the user has left the app.
            }

            @Override
            public void onAdClosed() {
                // Code to be executed when the interstitial ad is closed.
            }
        });

    }

    public void clicked(View v) {
        switch (v.getId()) {
            case R.id.bstart:
                buttonClickSound();
                startActivity(new Intent(context, GameScreen.class));
                break;
            case R.id.bleaderboard:

                break;
            case R.id.brate:
                try {
                    Intent intent = new Intent(Intent.ACTION_EDIT);
                    intent.setData(Uri.parse("market://details?id=" + getPackageName()));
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

    public boolean isOnline() {
        ConnectivityManager cm =
                (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);
        NetworkInfo netInfo = cm.getActiveNetworkInfo();
        return netInfo != null && netInfo.isConnectedOrConnecting();
    }


    private class GetTextViewData extends AsyncTask<Void, Void, Void> {
        public Context context;


        public GetTextViewData(Context context) {
            this.context = context;
        }

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
        }

        @Override
        protected Void doInBackground(Void... arg0) {

            HttpClient myClient = new DefaultHttpClient();
            HttpPost myConnection = new HttpPost("http://studioapk.ir/ads/send-data.php");

            try {
                response = myClient.execute(myConnection);
                str = EntityUtils.toString(response.getEntity(), "UTF-8");

            } catch (ClientProtocolException e) {
                e.printStackTrace();
            } catch (IOException e) {
                e.printStackTrace();
            }

            try {
                JSONArray jArray = new JSONArray(str);
                int zero = 0;
                if (jArray.length() == zero) {
                    state = true;
                } else {
                    int length = jArray.length() - 1;
                    int min = 0;
                    int max = length;
                    Random r = new Random();
                    i1 = r.nextInt(max - min + 1) + min;
                    json = jArray.getJSONObject(i1);
                }


            } catch (JSONException e) {
                e.printStackTrace();
            } catch (Exception e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
            return null;
        }

        protected void onPostExecute(Void result) {
            try {
                image_url = json.getString("image-url");
                site_url = json.getString("site-url");
                type = json.getString("type");

            } catch (JSONException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }

            //Hiding progress bar after done loading TextView.

        }
    }

    public static String getMimeType(String url) {
        String type = null;
        String extension = MimeTypeMap.getFileExtensionFromUrl(url);
        if (extension != null) {
            type = MimeTypeMap.getSingleton().getMimeTypeFromExtension(extension);
        }
        return type;
    }

    public void gif() {
        final ImageView imageView = (ImageView) findViewById(R.id.imageView3);
        GlideDrawableImageViewTarget imageViewTarget = new GlideDrawableImageViewTarget(imageView);
        Glide.with(getApplicationContext()).load(image_url).into(imageViewTarget);
        imageView.setVisibility(View.VISIBLE);
        final Button close = (Button) findViewById(R.id.close);
        close.setVisibility(View.VISIBLE);
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (type.equals("website")) {
                    Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(site_url));
                    startActivity(browserIntent);
                } else if (type.equals("instagram")) {
                    Uri uri = Uri.parse("https://instagram.com/_u/" + site_url);
                    Intent likeIng = new Intent(Intent.ACTION_VIEW, uri);

                    likeIng.setPackage("com.instagram.android");

                    try {
                        startActivity(likeIng);
                    } catch (ActivityNotFoundException e) {
                        startActivity(new Intent(Intent.ACTION_VIEW,
                                Uri.parse("https://instagram.com/" + site_url)));
                    }
                } else if (type.equals("telegram")) {
                    Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("tg://resolve?domain=" + site_url));
                    startActivity(intent);
                }
                imageView.setVisibility(View.GONE);
                LinearLayout linearLayout = (LinearLayout) findViewById(R.id.linearLayout1);
                linearLayout.setVisibility(View.VISIBLE);
                ImageView imageView1 = (ImageView) findViewById(R.id.ivcloud);
                imageView1.setVisibility(View.VISIBLE);
                Button btn = (Button) findViewById(R.id.bsound);
                btn.setVisibility(View.VISIBLE);
                TextView textView = (TextView) findViewById(R.id.tvname);
                textView.setVisibility(View.VISIBLE);

                close.setVisibility(View.GONE);

            }
        });
    }

}
