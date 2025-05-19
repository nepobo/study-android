package mgks.os.swv;

import android.Manifest;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.app.DownloadManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.SearchManager;
import android.content.ActivityNotFoundException;
import android.content.ClipData;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.media.RingtoneManager;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.print.PrintAttributes;
import android.print.PrintDocumentAdapter;
import android.print.PrintJob;
import android.print.PrintManager;
import android.provider.MediaStore;
import android.provider.Settings;
import android.util.Log;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.webkit.CookieManager;
import android.webkit.DownloadListener;
import android.webkit.GeolocationPermissions;
import android.webkit.ServiceWorkerClient;
import android.webkit.ServiceWorkerController;
import android.webkit.SslErrorHandler;
import android.webkit.URLUtil;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.PermissionRequest;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.FrameLayout;
//
//import com.androidnetworking.AndroidNetworking;
//import com.androidnetworking.common.Priority;
//import com.androidnetworking.error.ANError;
//import com.androidnetworking.interfaces.JSONObjectRequestListener;

import org.json.JSONObject;
import org.json.JSONException;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.androidnetworking.AndroidNetworking;
import com.androidnetworking.common.Priority;
import com.androidnetworking.error.ANError;
import com.androidnetworking.interfaces.JSONObjectRequestListener;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.initialization.InitializationStatus;
import com.google.android.gms.ads.initialization.OnInitializationCompleteListener;
import com.google.android.material.navigation.NavigationView;
import com.google.firebase.messaging.FirebaseMessaging;

//import com.google.firebase.iid.FirebaseInstanceId;

//import com.google.zxing.integration.android.IntentIntegrator;
//import com.google.zxing.integration.android.IntentResult;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.math.BigInteger;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class MainActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {

	static String LOG_TAG = "MainActivityLT";

	// permission variables

	static boolean ASWP_JSCRIPT = SmartWebView.ASWP_JSCRIPT;
	static boolean ASWP_FUPLOAD = SmartWebView.ASWP_FUPLOAD;
	static boolean ASWP_CAMUPLOAD = SmartWebView.ASWP_CAMUPLOAD;
	static boolean ASWP_ONLYCAM = SmartWebView.ASWP_ONLYCAM;
	static boolean ASWP_MULFILE = SmartWebView.ASWP_MULFILE;
	static boolean ASWP_LOCATION = SmartWebView.ASWP_LOCATION;
	static boolean ASWP_RATINGS = SmartWebView.ASWP_RATINGS;
	static boolean ASWP_PULLFRESH = SmartWebView.ASWP_PULLFRESH;
	static boolean ASWP_PBAR = SmartWebView.ASWP_PBAR;
	static boolean ASWP_ZOOM = SmartWebView.ASWP_ZOOM;
	static boolean ASWP_SFORM = SmartWebView.ASWP_SFORM;
	static boolean ASWP_OFFLINE = SmartWebView.ASWP_OFFLINE;
	static boolean ASWP_EXTURL = SmartWebView.ASWP_EXTURL;
	static boolean ASWP_ADMOB = SmartWebView.ASWP_ADMOB;
	static boolean ASWP_TAB = SmartWebView.ASWP_TAB;
	static boolean ASWP_EXITDIAL = SmartWebView.ASWP_EXITDIAL;
	static boolean ASWP_CP = SmartWebView.ASWP_CP;

	// security variables
	static boolean ASWP_CERT_VERIFICATION = SmartWebView.ASWP_CERT_VERI;

	// configuration variables
	private static String ASWV_URL = SmartWebView.ASWV_URL;
	private String CURR_URL = ASWV_URL;
	private static String ASWV_SEARCH = SmartWebView.ASWV_SEARCH;
	private static String ASWV_SHARE_URL = SmartWebView.ASWV_SHARE_URL;
	private static String ASWV_EXC_LIST = SmartWebView.ASWV_EXC_LIST;

	private static String ASWV_F_TYPE = SmartWebView.ASWV_F_TYPE;

	private static String ASWV_ADMOB = SmartWebView.ASWV_ADMOB;

	public static String ASWV_HOST = aswm_host(1, ASWV_URL);

	public static int ASWV_FCM_ID = aswm_fcm_id();
	public static int ASWV_LAYOUT = SmartWebView.ASWV_LAYOUT;

	// user agent variables
	static boolean POSTFIX_USER_AGENT = SmartWebView.POSTFIX_USER_AGENT;
	static boolean OVERRIDE_USER_AGENT = SmartWebView.OVERRIDE_USER_AGENT;
	private static String USER_AGENT_POSTFIX = SmartWebView.USER_AGENT_POSTFIX;
	private static String CUSTOM_USER_AGENT = SmartWebView.CUSTOM_USER_AGENT;

	// careful with these variable names if altering
	WebView asw_view;
	WebView print_view;
	AdView asw_ad_view;
	ProgressBar asw_progress;
	TextView asw_loading_text;
	NotificationManager asw_notification;
	Notification asw_notification_new;
	int asw_error_counter = 0;

	Boolean true_online = !ASWP_OFFLINE && !ASWV_URL.startsWith("file:///");

	private String asw_pcam_message, asw_vcam_message;
	private ValueCallback<Uri> asw_file_message;
	private ValueCallback<Uri[]> asw_file_path;
	private final static int asw_file_req = 1;

	private final static int loc_perm = 1;
	private final static int file_perm = 2;
	//private final static int mic_and_cam_perm = 3;

	public static String asw_fcm_channel = "1";
	public String fcm_token;

	private SecureRandom random = new SecureRandom();

	private static final String TAG = MainActivity.class.getSimpleName();

	@Override
	protected void onActivityResult(int requestCode, int resultCode, Intent intent) {
		super.onActivityResult(requestCode, resultCode, intent);

		if (Build.VERSION.SDK_INT >= 21) {
			getWindow().addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
			getWindow().setStatusBarColor(getResources().getColor(R.color.colorPrimary));
			Uri[] results = null;
			if (resultCode == Activity.RESULT_CANCELED) {
				if (requestCode == asw_file_req) {
					// If the file request was cancelled (i.e. user exited camera),
					// we must still send a null value in order to ensure that future attempts
					// to pick files will still work.
					asw_file_path.onReceiveValue(null);
					return;
				}
			}
			if (resultCode == Activity.RESULT_OK) {
				if (requestCode == asw_file_req) {
					if (null == asw_file_path) {
						return;
					}
					ClipData clipData;
					String stringData;
					try {
						clipData = intent.getClipData();
						stringData = intent.getDataString();
					} catch (Exception e) {
						clipData = null;
						stringData = null;
					}

					if (clipData == null && stringData == null && (asw_pcam_message != null || asw_vcam_message != null)) {
						results = new Uri[]{Uri.parse(asw_pcam_message != null ? asw_pcam_message : asw_vcam_message)};

					} else {
						if (null != clipData) { // checking if multiple files selected or not
							final int numSelectedFiles = clipData.getItemCount();
							results = new Uri[numSelectedFiles];
							for (int i = 0; i < clipData.getItemCount(); i++) {
								results[i] = clipData.getItemAt(i).getUri();
							}
						} else {
							try {
								Bitmap cam_photo = (Bitmap) intent.getExtras().get("data");
								ByteArrayOutputStream bytes = new ByteArrayOutputStream();
								cam_photo.compress(Bitmap.CompressFormat.JPEG, 100, bytes);
								stringData = MediaStore.Images.Media.insertImage(this.getContentResolver(), cam_photo, null, null);
							} catch (Exception ignored) {
							}
							results = new Uri[]{Uri.parse(stringData)};
						}
					}
				}
			}
			asw_file_path.onReceiveValue(results);
			asw_file_path = null;

		} else {
			if (requestCode == asw_file_req) {
				if (null == asw_file_message) return;
				Uri result = intent == null || resultCode != RESULT_OK ? null : intent.getData();
				asw_file_message.onReceiveValue(result);
				asw_file_message = null;
			}
		}
	}

	@SuppressLint({"SetJavaScriptEnabled", "WrongViewCast", "JavascriptInterface"})
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);

		// ------ PLAY AREA :: for debug purposes only ------ //

		// ------- PLAY AREA END ------ //

		// use Service Worker
		if (Build.VERSION.SDK_INT >= 24) {
			ServiceWorkerController swController = ServiceWorkerController.getInstance();
			swController.setServiceWorkerClient(new ServiceWorkerClient() {
				@Override
				public WebResourceResponse shouldInterceptRequest(WebResourceRequest request) {
					return null;
				}
			});
		}

		// prevent app from being started again when it is still alive in the background
		if (!isTaskRoot()) {
			finish();
			return;
		}

		if (ASWV_LAYOUT == 1) {
			setContentView(R.layout.drawer_main);
			findViewById(R.id.app_bar).setVisibility(View.VISIBLE);

			Toolbar toolbar = findViewById(R.id.toolbar);
			setSupportActionBar(toolbar);
			Objects.requireNonNull(getSupportActionBar()).setDisplayShowTitleEnabled(false);

			DrawerLayout drawer = findViewById(R.id.drawer_layout);
			ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(MainActivity.this, drawer, toolbar, R.string.open, R.string.close);
			drawer.addDrawerListener(toggle);
			toggle.syncState();

			NavigationView navigationView = findViewById(R.id.nav_view);
			navigationView.setNavigationItemSelectedListener(MainActivity.this);
		} else {
			setContentView(R.layout.activity_main);
		}

		asw_view = findViewById(R.id.msw_view);
		print_view = (WebView) findViewById(R.id.print_view); //view on which you want to take a printout
		//asw_view.addJavascriptInterface(new JSInterface(), "JSOUT");
		//asw_view.addJavascriptInterface(new MainActivity.WebViewJavaScriptInterface(this), "androidapp"); //
		// "androidapp is used to call methods exposed from javascript interface, in this example case print
		// method can be called by androidapp.print(String)"
		// load your data from the URL in web view

		// ask permission for post_notification
		if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
			if (ActivityCompat.checkSelfPermission(this,Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {

				requestPermissions(new String[] {Manifest.permission.POST_NOTIFICATIONS}, 1);

			}
			else {
				// repeat the permission or open app details
			}
		}

		// requesting new FCM token; updating final cookie variable
		fcm_token(1);
		Log_d(LOG_TAG, "onCreate---030:");
		// notification manager
		NotificationManager notificationManager = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);

		if (Build.VERSION.SDK_INT >= 26) {
			Log_d(LOG_TAG, "onCreate---031: Build.VERSION.SDK_INT >= 26");
			NotificationChannel notificationChannel = new NotificationChannel(asw_fcm_channel, String.valueOf(R.string.notification_channel_name), NotificationManager.IMPORTANCE_HIGH);
			notificationChannel.setDescription(String.valueOf(R.string.notification_channel_desc));
			notificationChannel.setLightColor(Color.RED);
			notificationChannel.enableVibration(true);
			notificationChannel.setShowBadge(true);
			assert notificationManager != null;
			notificationManager.createNotificationChannel(notificationChannel);
			notificationManager.createNotificationChannel(notificationChannel);
		}
		Log_d(LOG_TAG, "onCreate---035:");
		// swipe refresh
		final SwipeRefreshLayout pullfresh = findViewById(R.id.pullfresh);
		if (ASWP_PULLFRESH) {
			pullfresh.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
				@Override
				public void onRefresh() {
					pull_fresh();
					pullfresh.setRefreshing(false);
				}
			});
			asw_view.getViewTreeObserver().addOnScrollChangedListener(new ViewTreeObserver.OnScrollChangedListener() {
				@Override
				public void onScrollChanged() {
					if (asw_view.getScrollY() == 0) {
						pullfresh.setEnabled(true);
					} else {
						pullfresh.setEnabled(false);
					}
				}
			});
		} else {
			pullfresh.setRefreshing(false);
			pullfresh.setEnabled(false);
		}
		Log_d(LOG_TAG, "onCreate---040:");
		if (ASWP_PBAR) {
			asw_progress = findViewById(R.id.msw_progress);
		} else {
			findViewById(R.id.msw_progress).setVisibility(View.GONE);
		}
		asw_loading_text = findViewById(R.id.msw_loading_text);
		Handler handler = new Handler();

		//Launching app rating request
		if (ASWP_RATINGS) {
			handler.postDelayed(new Runnable() {
				public void run() {
					get_rating();
				}
			}, 1000 * 60); //running request after few moments
		}

		//Getting basic device information
		get_info();

		//if(!check_permission(3)){
		//	ActivityCompat.requestPermissions(MainActivity.this, new String[]{Manifest.permission.CAMERA}, loc_perm);
		//}

		//if(!check_permission(4)){
		//	ActivityCompat.requestPermissions(MainActivity.this, new String[]{Manifest.permission.RECORD_AUDIO}, loc_perm);
		//}

		//if(!check_permission(5)){
		//	ActivityCompat.requestPermissions(MainActivity.this, new String[]{Manifest.permission.MODIFY_AUDIO_SETTINGS}, loc_perm);
		//}

		//Getting GPS location of device if given permission
		if (ASWP_LOCATION && !check_permission(1)) {
			ActivityCompat.requestPermissions(MainActivity.this, new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, loc_perm);
		}
		get_location();
		Log_d(LOG_TAG, "onCreate---050:");
		//Webview settings; defaults are customized for best performance
		WebSettings webSettings = asw_view.getSettings();

		// setting custom user agent
		if (OVERRIDE_USER_AGENT || POSTFIX_USER_AGENT) {
			String userAgent = webSettings.getUserAgentString();
			if (OVERRIDE_USER_AGENT) {
				userAgent = CUSTOM_USER_AGENT;
			}
			if (POSTFIX_USER_AGENT) {
				userAgent = userAgent + " " + USER_AGENT_POSTFIX;
			}
			webSettings.setUserAgentString(userAgent);
		}

		if (!ASWP_OFFLINE) {
			webSettings.setJavaScriptEnabled(ASWP_JSCRIPT);
		}
		webSettings.setSaveFormData(ASWP_SFORM);
		webSettings.setSupportZoom(ASWP_ZOOM);
		webSettings.setGeolocationEnabled(ASWP_LOCATION);
		webSettings.setAllowFileAccess(true);
		webSettings.setAllowFileAccessFromFileURLs(true);
		webSettings.setAllowUniversalAccessFromFileURLs(true);
		webSettings.setUseWideViewPort(true);
		webSettings.setDomStorageEnabled(true);
		Log_d(LOG_TAG, "onCreate---060:");
		if (!ASWP_CP) {
			asw_view.setOnLongClickListener(new View.OnLongClickListener() {
				@Override
				public boolean onLongClick(View v) {
					return true;
				}
			});
		}
		asw_view.setHapticFeedbackEnabled(false);

		// download listener
		asw_view.setDownloadListener(new DownloadListener() {
			@Override
			public void onDownloadStart(String url, String userAgent, String contentDisposition, String mimeType, long contentLength) {

				if (!check_permission(2)) {
					ActivityCompat.requestPermissions(MainActivity.this, new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE, Manifest.permission.READ_EXTERNAL_STORAGE}, file_perm);
				} else {
					DownloadManager.Request request = new DownloadManager.Request(Uri.parse(url));

					request.setMimeType(mimeType);
					String cookies = CookieManager.getInstance().getCookie(url);
					request.addRequestHeader("cookie", cookies);
					request.addRequestHeader("User-Agent", userAgent);
					request.setDescription(getString(R.string.dl_downloading));
					request.setTitle(URLUtil.guessFileName(url, contentDisposition, mimeType));
					request.allowScanningByMediaScanner();
					request.setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED);
					request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, URLUtil.guessFileName(url, contentDisposition, mimeType));
					DownloadManager dm = (DownloadManager) getSystemService(DOWNLOAD_SERVICE);
					assert dm != null;
					dm.enqueue(request);
					Toast.makeText(getApplicationContext(), getString(R.string.dl_downloading2), Toast.LENGTH_LONG).show();
				}
			}
		});
		Log_d(LOG_TAG, "onCreate---080:");
		getWindow().addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
		getWindow().setStatusBarColor(getResources().getColor(R.color.colorPrimaryDark));
		webSettings.setMixedContentMode(WebSettings.MIXED_CONTENT_ALWAYS_ALLOW);
		asw_view.setLayerType(View.LAYER_TYPE_HARDWARE, null);
		asw_view.setVerticalScrollBarEnabled(false);
		asw_view.setWebViewClient(new Callback());

		 // Handle incoming intents
		handleIntent(getIntent());

		//Reading incoming intents
		Intent read_int = getIntent();
		Log.d("INTENT", read_int.toUri(0));
		String uri = read_int.getStringExtra("uri");
		String share = read_int.getStringExtra("s_uri");
		String share_img = read_int.getStringExtra("s_img");

		if (share != null) {
			Log_d(LOG_TAG, "onCreate---085:");
			//Processing shared content
			Log.d("SHARE INTENT", share);
			Matcher matcher = urlPattern.matcher(share);
			String urlStr = "";
			if (matcher.find()) {
				Log_d(LOG_TAG, "onCreate---090:");
				urlStr = matcher.group();
				if (urlStr.startsWith("(") && urlStr.endsWith(")")) {
					Log_d(LOG_TAG, "onCreate---095:");
					urlStr = urlStr.substring(1, urlStr.length() - 1);
				}
			}
			String red_url = ASWV_SHARE_URL + "?text=" + share + "&link=" + urlStr + "&image_url=";
			//Toast.makeText(MainActivity.this, "SHARE: "+red_url+"\nLINK: "+urlStr, Toast.LENGTH_LONG).show();
			Log_d(LOG_TAG, "onCreate---100:");
			aswm_view(red_url, false, asw_error_counter);

		} else if (share_img != null) {
			Log_d(LOG_TAG, "onCreate---105:");
			//Processing shared content
			Log.d("SHARE INTENT", share_img);
			Toast.makeText(MainActivity.this, share_img, Toast.LENGTH_LONG).show();
			aswm_view(ASWV_URL, false, asw_error_counter);

		} else if (uri != null) {
			//Opening notification
			Log_d(LOG_TAG, "onCreate---110: uri=" + uri);
			Log.d("NOTIFICATION INTENT", uri);
			aswm_view(uri, false, asw_error_counter);

		} else {
			//Rendering the default URL
			Log.d("MAIN INTENT", ASWV_URL);
			Log_d(LOG_TAG, "onCreate---115: ASWV_URL=" + ASWV_URL);
			aswm_view(ASWV_URL, false, asw_error_counter);
		}
		Log_d(LOG_TAG, "onCreate---120:");
		if (ASWP_ADMOB) {
			MobileAds.initialize(this, new OnInitializationCompleteListener() {
				@Override
				public void onInitializationComplete(InitializationStatus initializationStatus) {
				}
			});
			//List<String> testDeviceIds = Arrays.asList("4C304B10577C757E3A3C3B667FF84F8C");
			//RequestConfiguration configuration = new RequestConfiguration.Builder().setTestDeviceIds(testDeviceIds).build();
			//MobileAds.setRequestConfiguration(configuration);
			//MobileAds.setRequestConfiguration(new RequestConfiguration.Builder().setTestDeviceIds(Arrays.asList("4C304B10577C757E3A3C3B667FF84F8C")).build());
			asw_ad_view = findViewById(R.id.msw_ad_view);
			AdRequest adRequest = new AdRequest.Builder().build();
			asw_ad_view.loadAd(adRequest);
		}
		Log_d(LOG_TAG, "onCreate---150: asw_view.setWebChromeClient");
		//new WebChromeClient()
		asw_view.setWebChromeClient(new MyChrome() {
			// handling input[type="file"]
			public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> filePathCallback, FileChooserParams fileChooserParams) {
				boolean check_permission2 = check_permission(2);
				boolean check_permission3 = check_permission(3);
				Log_d(LOG_TAG, "onShowFileChooser---001: " + check_permission2 + " " + check_permission3);
				if (//check_permission2 &&
					check_permission3
					//	|| true
				) {


					Log_d(LOG_TAG, "onShowFileChooser---005: ASWP_FUPLOAD=" + ASWP_FUPLOAD);
					if (ASWP_FUPLOAD) {
						asw_file_path = filePathCallback;
						Intent takePictureIntent = null;
						Intent takeVideoIntent = null;
						if (ASWP_CAMUPLOAD) {
							boolean includeVideo = false;
							boolean includePhoto = false;

							// Check the accept parameter to determine which intent(s) to include.
							paramCheck:
							for (String acceptTypes : fileChooserParams.getAcceptTypes()) {
								// Although it's an array, it still seems to be the whole value.
								// Split it out into chunks so that we can detect multiple values.
								String[] splitTypes = acceptTypes.split(", ?+");
								for (String acceptType : splitTypes) {
									switch (acceptType) {
										case "*/*":
											includePhoto = true;
											includeVideo = true;
											break paramCheck;
										case "image/*":
											includePhoto = true;
											break;
										case "video/*":
											includeVideo = true;
											break;
									}
								}
							}

							// If no `accept` parameter was specified, allow both photo and video.
							if (fileChooserParams.getAcceptTypes().length == 0) {
								includePhoto = true;
								includeVideo = true;
							}

							if (includePhoto) {
								takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
								if (takePictureIntent.resolveActivity(MainActivity.this.getPackageManager()) != null) {
									File photoFile = null;
									try {
										photoFile = create_image();
										takePictureIntent.putExtra("PhotoPath", asw_pcam_message);
									} catch (IOException ex) {
										Log.e(TAG, "Image file creation failed", ex);
									}
									if (photoFile != null) {
										asw_pcam_message = "file:" + photoFile.getAbsolutePath();
										takePictureIntent.putExtra(MediaStore.EXTRA_OUTPUT, Uri.fromFile(photoFile));
									} else {
										takePictureIntent = null;
									}
								}
							}

							if (includeVideo) {
								takeVideoIntent = new Intent(MediaStore.ACTION_VIDEO_CAPTURE);
								if (takeVideoIntent.resolveActivity(MainActivity.this.getPackageManager()) != null) {
									File videoFile = null;
									try {
										videoFile = create_video();
									} catch (IOException ex) {
										Log.e(TAG, "Video file creation failed", ex);
									}
									if (videoFile != null) {
										asw_vcam_message = "file:" + videoFile.getAbsolutePath();
										takeVideoIntent.putExtra(MediaStore.EXTRA_OUTPUT, Uri.fromFile(videoFile));
									} else {
										takeVideoIntent = null;
									}
								}
							}
						}

						Intent contentSelectionIntent = new Intent(Intent.ACTION_GET_CONTENT);
						if (!ASWP_ONLYCAM) {
							contentSelectionIntent.addCategory(Intent.CATEGORY_OPENABLE);
							contentSelectionIntent.setType(ASWV_F_TYPE);
							if (ASWP_MULFILE) {
								contentSelectionIntent.putExtra(Intent.EXTRA_ALLOW_MULTIPLE, true);
							}
						}
						Intent[] intentArray;
						if (takePictureIntent != null && takeVideoIntent != null) {
							intentArray = new Intent[]{takePictureIntent, takeVideoIntent};
						} else if (takePictureIntent != null) {
							intentArray = new Intent[]{takePictureIntent};
						} else if (takeVideoIntent != null) {
							intentArray = new Intent[]{takeVideoIntent};
						} else {
							intentArray = new Intent[0];
						}

						Intent chooserIntent = new Intent(Intent.ACTION_CHOOSER);
						chooserIntent.putExtra(Intent.EXTRA_INTENT, contentSelectionIntent);
						chooserIntent.putExtra(Intent.EXTRA_TITLE, getString(R.string.fl_chooser));
						chooserIntent.putExtra(Intent.EXTRA_INITIAL_INTENTS, intentArray);
						startActivityForResult(chooserIntent, asw_file_req);
					}

					Log_d(LOG_TAG, "onShowFileChooser---800:");

					return true;
				} else {

					Log_d(LOG_TAG, "onShowFileChooser---900: НЕТ ПРАВ");
					get_file();
					Log_d(LOG_TAG, "onShowFileChooser---910:");
					return false;
				}
			}

			//Getting webview rendering progress
			@Override
			public void onProgressChanged(WebView view, int p) {

				Log_d(LOG_TAG, "onProgressChanged---005: ");

				if (ASWP_PBAR) {
					asw_progress.setProgress(p);
					if (p == 100) {
						asw_progress.setProgress(0);
					}
				}
			}

			// overload the geoLocations permissions prompt to always allow instantly as app permission was granted previously
			public void onGeolocationPermissionsShowPrompt(String origin, GeolocationPermissions.Callback callback) {
				Log_d(LOG_TAG, "onGeolocationPermissionsShowPrompt---005: origin=" + origin);
				if (Build.VERSION.SDK_INT < 23 || check_permission(1)) {
					// location permissions were granted previously so auto-approve
					callback.invoke(origin, true, false);
				} else {
					// location permissions not granted so request them
					ActivityCompat.requestPermissions(MainActivity.this, new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, loc_perm);
				}
			}

			// Grant permissions for cam and microphone
			@Override
			public void onPermissionRequest(final PermissionRequest request) {
				Log.d(TAG, "onPermissionRequest");
				Log_d(LOG_TAG, "onPermissionRequest---005:");
				MainActivity.this.runOnUiThread(new Runnable() {
					@TargetApi(Build.VERSION_CODES.M)
					@Override
					public void run() {
						Log.d(TAG, request.getOrigin().toString());
						if (request.getOrigin().toString().equals("https://meeting.altfay.com/")) {
							Log.d(TAG, "GRANTED");
							request.grant(request.getResources());
						} else {
							Log.d(TAG, "DENIED");
							request.deny();
						}
					}
				});
			}
		});
		Log_d(LOG_TAG, "onCreate---190:");

		if (getIntent().getData() != null) {
			String path = getIntent().getDataString();
            /*
            If you want to check or use specific directories or schemes or hosts

            Uri data        = getIntent().getData();
            String scheme   = data.getScheme();
            String host     = data.getHost();
            List<String> pr = data.getPathSegments();
            String param1   = pr.get(0);
            */
			Log_d(LOG_TAG, "onCreate---200: path=" + path);
			aswm_view(path, false, asw_error_counter);
		}

		Log_d(LOG_TAG, "onCreate---999:");
	}

	private static void Log_d(String logTag, String s) {
		Log.d(LOG_TAG, s);
	}

	private class MyChrome extends WebChromeClient {

		private View mCustomView;
		private WebChromeClient.CustomViewCallback mCustomViewCallback;
		//protected FrameLayout mFullscreenContainer;
		private int mOriginalOrientation;
		private int mOriginalSystemUiVisibility;

		MyChrome() {
		}

		public Bitmap getDefaultVideoPoster() {
			if (mCustomView == null) {
				return null;
			}
			return BitmapFactory.decodeResource(getApplicationContext().getResources(), 2130837573);
		}

		public void onHideCustomView() {
			((FrameLayout) getWindow().getDecorView()).removeView(this.mCustomView);
			this.mCustomView = null;
			getWindow().getDecorView().setSystemUiVisibility(this.mOriginalSystemUiVisibility);
			setRequestedOrientation(this.mOriginalOrientation);
			this.mCustomViewCallback.onCustomViewHidden();
			this.mCustomViewCallback = null;
		}

		public void onShowCustomView(View paramView, WebChromeClient.CustomViewCallback paramCustomViewCallback) {
			if (this.mCustomView != null) {
				onHideCustomView();
				return;
			}
			this.mCustomView = paramView;
			this.mOriginalSystemUiVisibility = getWindow().getDecorView().getSystemUiVisibility();
			this.mOriginalOrientation = getRequestedOrientation();
			this.mCustomViewCallback = paramCustomViewCallback;
			((FrameLayout) getWindow().getDecorView()).addView(this.mCustomView, new FrameLayout.LayoutParams(-1, -1));
			getWindow().getDecorView().setSystemUiVisibility(3846 | View.SYSTEM_UI_FLAG_LAYOUT_STABLE);
		}
	}

	public class WebViewJavaScriptInterface {
		WebViewJavaScriptInterface(Context context) {
			/*public void print(final String data){
				runOnUiThread(() -> doWebViewPrint(data));
			}*/
		}
	}

	private void doWebViewPrint(String ss) {
		print_view.setWebViewClient(new WebViewClient() {

			public boolean shouldOverrideUrlLoading(WebView view, String url) {
				return false;
			}

			//use Service Worker
			@Nullable
			@Override
			public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest request) {
				return super.shouldInterceptRequest(view, request);
			}

			@Override
			public void onPageFinished(WebView view, String url) {
				print_page(view, view.getTitle(), false);
				super.onPageFinished(view, url);
			}
		});
		// Generate an HTML document on the fly:
		print_view.loadDataWithBaseURL(null, ss, "text/html", "UTF-8", null);
	}

	@Override
	public void onPause() {
		super.onPause();
		asw_view.onPause();
	}

	@Override
	public void onResume() {
		super.onResume();
		asw_view.onResume();
		//Coloring the "recent apps" tab header; doing it onResume, as an insurance
		if (Build.VERSION.SDK_INT >= 23) {
			Bitmap bm = BitmapFactory.decodeResource(getResources(), R.mipmap.ic_launcher);
			ActivityManager.TaskDescription taskDesc;
			taskDesc = new ActivityManager.TaskDescription(getString(R.string.app_name), bm, getColor(R.color.colorPrimary));
			MainActivity.this.setTaskDescription(taskDesc);
		}
		get_location();


	}

	//Setting activity layout visibility
	private class Callback extends WebViewClient {
		public void onPageStarted(WebView view, String url, Bitmap favicon) {
			Log_d(LOG_TAG, "onPageStarted---005: " + url);

			get_location();
			Log_d(LOG_TAG, "onPageStarted---010: ");
			if (url.contains("meeting.altfay.com")) {
				String[] perms = {Manifest.permission.CAMERA, Manifest.permission.RECORD_AUDIO, Manifest.permission.MODIFY_AUDIO_SETTINGS};

				//Checking for mic and camera permissions
				if (!check_permission(3) || !check_permission(4) || !check_permission(5)) {
					ActivityCompat.requestPermissions(MainActivity.this, perms, file_perm);
				}
			}
			Log_d(LOG_TAG, "onPageStarted---999: ");
		}

		public void onPageFinished(WebView view, String url) {

			Log_d(LOG_TAG, "onPageFinished---005: " + url);

			findViewById(R.id.msw_welcome).setVisibility(View.GONE);
			findViewById(R.id.msw_view).setVisibility(View.VISIBLE);
		}

		//For android below API 23
		@Override
		public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
			Log_d(LOG_TAG, "onReceivedError---005: ");
			Toast.makeText(getApplicationContext(), getString(R.string.went_wrong), Toast.LENGTH_SHORT).show();
			aswm_view("file:///android_asset/error.html", false, asw_error_counter);
		}

		//Overriding webview URLs
		@Override
		public boolean shouldOverrideUrlLoading(WebView view, String url) {
			Log_d(LOG_TAG, "shouldOverrideUrlLoading---005: " + url);
			CURR_URL = url;
			return url_actions(1, view, url);
			//[INFO:CONSOLE(1)] "Uncaught jQuery not loaded!", source: https://studytool.ru/assets/inputmask-7b44695c22757a487f9f4d0397abf0c5114ce11fe4c70ade58e1bac2b1ac358f.js (1)

		}

		//Overriding webview URLs for API 23+ [suggested by github.com/JakePou]
		@TargetApi(Build.VERSION_CODES.N)
		@Override
		public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
			Log_d(LOG_TAG, "shouldOverrideUrlLoading---005: ");
			CURR_URL = request.getUrl().toString();
			return url_actions(2, view, request.getUrl().toString());
		}

		@Override
		public void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
			Log_d(LOG_TAG, "onReceivedSslError---005: ");
			if (ASWP_CERT_VERIFICATION) {
				super.onReceivedSslError(view, handler, error);
			} else {
				handler.proceed(); // Ignore SSL certificate errors
			}
			Log_d(LOG_TAG, "onReceivedSslError---999: ");
		}
	}

	//Random ID creation function to help get fresh cache every-time webview reloaded
	public String random_id() {
		return new BigInteger(130, random).toString(32);
	}

	//Opening URLs inside webview with request
	void aswm_view(String url, Boolean tab, int error_counter) {
		Log_d(LOG_TAG, "aswm_view---001: " + url + " " + tab + " " + error_counter);
		if (error_counter > 2) {
			asw_error_counter = 0;
			aswm_exit();
		} else {
			if (tab) {
				if (ASWP_TAB) {
					CustomTabsIntent.Builder intentBuilder = new CustomTabsIntent.Builder();
					intentBuilder.setToolbarColor(ContextCompat.getColor(this, R.color.colorPrimary));
					intentBuilder.setSecondaryToolbarColor(ContextCompat.getColor(this, R.color.colorPrimaryDark));
					intentBuilder.setStartAnimations(this, android.R.anim.slide_in_left, android.R.anim.slide_out_right);
					intentBuilder.setExitAnimations(this, android.R.anim.slide_in_left, android.R.anim.slide_out_right);
					CustomTabsIntent customTabsIntent = intentBuilder.build();
					try {
						customTabsIntent.launchUrl(MainActivity.this, Uri.parse(url));
					} catch (ActivityNotFoundException e) {
						Intent intent = new Intent(Intent.ACTION_VIEW);
						intent.setData(Uri.parse(url));
						startActivity(intent);
					}
				} else {
					Intent intent = new Intent(Intent.ACTION_VIEW);
					intent.setData(Uri.parse(url));
					startActivity(intent);
				}
			} else {
				if (url.contains("?")) { // check to see whether the url already has query parameters and handle appropriately.
					url += "&";
				} else {
					url += "?";
				}
				url += "rid=" + random_id();
				Log_d(LOG_TAG, "aswm_view---900: НАЧИНАЕМ ВЫПОЛНЯТЬ asw_view.loadUrl " + url + " " + tab + " " + error_counter);
				asw_view.loadUrl(url); //qqqqq
				Log_d(LOG_TAG, "aswm_view---950: ВЫПОЛНИЛИ asw_view.loadUrl" + url + " " + tab + " " + error_counter);
			}
		}
	}

	/*--- actions based on URL structure ---*/

	public boolean url_actions(int num, WebView view, String url) {
		boolean a = true;

		Log_d(LOG_TAG, "url_actions---005: num=" + num + " " + url);

		// show toast error if not connected to the network
		if (!ASWP_OFFLINE && !DetectConnection.isInternetAvailable(MainActivity.this)) {
			Toast.makeText(getApplicationContext(), getString(R.string.check_connection), Toast.LENGTH_SHORT).show();
			Log_d(LOG_TAG, "url_actions---010: " + url);
			// use this in a hyperlink to redirect back to default URL :: href="refresh:android"
		} else if (url.startsWith("refresh:")) {
			Log_d(LOG_TAG, "url_actions---015: ");
			String ref_sch = (Uri.parse(url).toString()).replace("refresh:", "");
			if (ref_sch.matches("URL")) {
				CURR_URL = ASWV_URL;
			}

			Log_d(LOG_TAG, "url_actions---020: ");
			pull_fresh();
			Log_d(LOG_TAG, "url_actions---025: ");
			// use this in a hyperlink to launch default phone dialer for specific number :: href="tel:+919876543210"
		} else if (url.startsWith("tel:")) {
			Log_d(LOG_TAG, "url_actions---030: ");
			Intent intent = new Intent(Intent.ACTION_DIAL, Uri.parse(url));
			startActivity(intent);
			Log_d(LOG_TAG, "url_actions---035: ");
		} else if (url.startsWith("print:")) {
			Log_d(LOG_TAG, "url_actions---035: ");
			print_page(view, view.getTitle(), true);
			Log_d(LOG_TAG, "url_actions---040: ");
			// use this to open your apps page on google play store app :: href="rate:android"
		} else if (url.startsWith("rate:")) {
			Log_d(LOG_TAG, "url_actions---045: ");
			final String app_package = getPackageName(); //requesting app package name from Context or Activity object
			try {
				Log_d(LOG_TAG, "url_actions---050: ");
				startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("market://details?id=" + app_package)));
			} catch (ActivityNotFoundException anfe) {
				Log_d(LOG_TAG, "url_actions---055: ");
				startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://play.google.com/store/apps/details?id=" + app_package)));

			}
			Log_d(LOG_TAG, "url_actions---060: ");
			// sharing content from your webview to external apps :: href="share:URL" and remember to place the URL you want to share after share:___
		} else if (url.startsWith("share:")) {
			Log_d(LOG_TAG, "url_actions---065: ");
			Intent intent = new Intent(Intent.ACTION_SEND);
			intent.setType("text/plain");
			intent.putExtra(Intent.EXTRA_SUBJECT, view.getTitle());
			intent.putExtra(Intent.EXTRA_TEXT, view.getTitle() + "\nVisit: " + (Uri.parse(url).toString()).replace("share:", ""));
			startActivity(Intent.createChooser(intent, getString(R.string.share_w_friends)));
			Log_d(LOG_TAG, "url_actions---070: ");
			// use this in a hyperlink to exit your app :: href="exit:android"
		} else if (url.startsWith("exit:")) {

			Log_d(LOG_TAG, "url_actions---075: ");
			aswm_exit();
			Log_d(LOG_TAG, "url_actions---080: ");
			// getting location for offline files
		} else if (url.startsWith("offloc:")) {
			Log_d(LOG_TAG, "url_actions---090: ");
			String offloc = ASWV_URL + "?loc=" + get_location();
			aswm_view(offloc, false, asw_error_counter);
			Log_d(LOG_TAG, "url_actions---095: ");
			Log.d("OFFLINE LOC REQ", offloc);

			// creating firebase notification for offline files
		} else if (url.startsWith("fcm:")) {
			Log_d(LOG_TAG, "url_actions---100: ");
			String fcm = ASWV_URL + "?fcm=" + fcm_token(2);
			aswm_view(fcm, false, asw_error_counter);
			Log.d("OFFLINE_FCM_TOKEN", fcm);
			Log_d(LOG_TAG, "url_actions---110: ");

			// opening external URLs in android default web browser
		} else if (ASWP_EXTURL && !aswm_host(2, url).equals(ASWV_HOST) && !ASWV_EXC_LIST.contains(aswm_host(3, url))) {


			Log_d(LOG_TAG, "url_actions---120: " + url + " " + " " + asw_error_counter);
			aswm_view(url, true, asw_error_counter);
			Log_d(LOG_TAG, "url_actions---130: ");
			// else return false for no special action
		} else {
			Log_d(LOG_TAG, "url_actions---140: ");
			a = false;
		}
		Log_d(LOG_TAG, "url_actions---999: ");
		return a;
	}

	//Getting host name
	public static String aswm_host(int num, String url) {
		Log_d(LOG_TAG, "aswm_host---005: num=" + num);
		if (url == null || url.length() == 0) {
			return "";
		}
		int dslash = url.indexOf("//");
		if (dslash == -1) {
			dslash = 0;
		} else {
			dslash += 2;
		}
		int end = url.indexOf('/', dslash);
		end = end >= 0 ? end : url.length();
		int port = url.indexOf(':', dslash);
		end = (port > 0 && port < end) ? port : end;
		Log.w("URL Host: ", url.substring(dslash, end));
		Log_d(LOG_TAG, "aswm_host---900: " + url.substring(dslash, end));
		return url.substring(dslash, end);
	}

	//Reloading current page
	public void pull_fresh() {
		Log_d(LOG_TAG, "pull_fresh---005:");
		aswm_view((!CURR_URL.equals("") ? CURR_URL : ASWV_URL), false, asw_error_counter);
	}

	//Getting device basic information
	public void get_info() {
		Log_d(LOG_TAG, "get_info---005:");
		if (true_online) {
			fcm_token(3);
			CookieManager cookieManager = CookieManager.getInstance();
			cookieManager.setAcceptCookie(true);
			cookieManager.setCookie(ASWV_URL, "DEVICE=android");
			DeviceDetails dv = new DeviceDetails();
			cookieManager.setCookie(ASWV_URL, "DEVICE_INFO=" + dv.pull());
			cookieManager.setCookie(ASWV_URL, "DEV_API=" + Build.VERSION.SDK_INT);
			cookieManager.setCookie(ASWV_URL, "APP_ID=" + BuildConfig.APPLICATION_ID);
			cookieManager.setCookie(ASWV_URL, "APP_VER=" + BuildConfig.VERSION_CODE + "/" + BuildConfig.VERSION_NAME);
			Log.d("COOKIES: ", cookieManager.getCookie(ASWV_URL));
		}
		Log_d(LOG_TAG, "get_info---999:");
	}

	//Checking permission for storage and camera for writing and uploading images
	public void get_file() {
		String[] perms = {Manifest.permission.WRITE_EXTERNAL_STORAGE, Manifest.permission.READ_EXTERNAL_STORAGE, Manifest.permission.CAMERA};

		//Checking for storage permission to write images for upload
		if (ASWP_FUPLOAD && ASWP_CAMUPLOAD && !check_permission(2) && !check_permission(3)) {
			ActivityCompat.requestPermissions(MainActivity.this, perms, file_perm);

			//Checking for WRITE_EXTERNAL_STORAGE permission
		} else if (ASWP_FUPLOAD && !check_permission(2)) {

			Log_d(LOG_TAG, "get_file---010: requestPermissions WRITE_EXTERNAL_STORAGE");
			ActivityCompat.requestPermissions(MainActivity.this, new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE, Manifest.permission.READ_EXTERNAL_STORAGE}, file_perm);
			Log_d(LOG_TAG, "get_file---015: requestPermissions WRITE_EXTERNAL_STORAGE");
			//Checking for CAMERA permissions
		} else if (ASWP_CAMUPLOAD && !check_permission(3)) {
			ActivityCompat.requestPermissions(MainActivity.this, new String[]{Manifest.permission.CAMERA}, file_perm);
		}
	}

	//Using cookies to update user locations
	public String get_location() {
		Log_d(LOG_TAG, "get_location---005: ");
		String newloc = "0,0";
		//Checking for location permissions
		if (ASWP_LOCATION && (Build.VERSION.SDK_INT < 23 || check_permission(1))) {
			Log_d(LOG_TAG, "get_location---010: ");
			GPSTrack gps;
			gps = new GPSTrack(MainActivity.this);
			double latitude = gps.getLatitude();
			double longitude = gps.getLongitude();

			Log_d(LOG_TAG, "get_location---020: latitude=" + latitude + " longitude" + longitude);

			if (gps.canGetLocation()) {
				Log_d(LOG_TAG, "get_location---025: latitude=" + latitude + " longitude" + longitude);

				if (latitude != 0 || longitude != 0) {

					Log_d(LOG_TAG, "get_location---030: latitude=" + latitude + " longitude" + longitude);


					if (true_online) {
						Log_d(LOG_TAG, "get_location---035: latitude=" + latitude + " longitude" + longitude);

						CookieManager cookieManager = CookieManager.getInstance();
						cookieManager.setAcceptCookie(true);
						cookieManager.setCookie(ASWV_URL, "lat=" + latitude);
						cookieManager.setCookie(ASWV_URL, "long=" + longitude);
						cookieManager.setCookie(ASWV_URL, "LATLANG=" + latitude + "x" + longitude);
					}
					Log_d(LOG_TAG, "get_location---040: latitude=" + latitude + " longitude" + longitude);

					//Log.w("New Updated Location:", latitude + "," + longitude);  //enable to test dummy latitude and longitude
					newloc = latitude + "," + longitude;
				} else {
					Log.w("New Updated Location:", "NULL");
					Log_d(LOG_TAG, "get_location---050: NULL");

				}
			} else {

				Log_d(LOG_TAG, "get_location---060: show_notification");
				show_notification(1, 1);
				Log.w("New Updated Location:", "FAIL");
			}
		}
		Log_d(LOG_TAG, "get_location---999: ");
		return newloc;
	}

	// get cookie value
	public String get_cookies(String cookie) {
		String value = "";
		CookieManager cookieManager = CookieManager.getInstance();
		String cookies = cookieManager.getCookie(ASWV_URL);
		String[] temp = cookies.split(";");
		for (String ar1 : temp) {
			if (ar1.contains(cookie)) {
				String[] temp1 = ar1.split("=");
				value = temp1[1];
				break;
			}
		}
		return value;
	}

	private static final Pattern urlPattern = Pattern.compile(
		"(?:^|[\\W])((ht|f)tp(s?):\\/\\/|www\\.)" + "(([\\w\\-]+\\.){1,}?([\\w\\-.~]+\\/?)*" + "[\\p{Alnum}.,%_=?&#\\-+()\\[\\]\\*$~@!:/{};']*)", Pattern.CASE_INSENSITIVE | Pattern.MULTILINE | Pattern.DOTALL);

	@SuppressLint("ResourceAsColor")
	@Override
	public boolean onCreateOptionsMenu(Menu menu) {
		// Inflate the menu; this adds items to the action bar if it is present.
		getMenuInflater().inflate(R.menu.main, menu);
		SearchManager searchManager = (SearchManager) getSystemService(Context.SEARCH_SERVICE);
		final SearchView searchView = (SearchView) menu.findItem(R.id.menu_search).getActionView();
		searchView.setSearchableInfo(searchManager.getSearchableInfo(getComponentName()));
		searchView.setQueryHint(getString(R.string.search_hint));
		searchView.setIconified(true);
		searchView.setIconifiedByDefault(true);
		searchView.clearFocus();

		searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
			@Override
			public boolean onQueryTextSubmit(String query) {
				searchView.clearFocus();
				aswm_view(ASWV_SEARCH + query, false, asw_error_counter);
				searchView.setQuery(query, false);
				return false;
			}

			@Override
			public boolean onQueryTextChange(String query) {
				return false;
			}
		});
		//searchView.setQuery(asw_view.getUrl(),false);
		return true;
	}

	@Override
	public boolean onOptionsItemSelected(MenuItem item) {
		int id = item.getItemId();
		if (id == R.id.action_exit) {
			aswm_exit();
			return true;
		}
		return super.onOptionsItemSelected(item);
	}

	public boolean onNavigationItemSelected(MenuItem item) {
		int id = item.getItemId();
		if (id == R.id.nav_home) {
			aswm_view("file:///android_asset/offline.html", false, asw_error_counter);
		} else if (id == R.id.nav_doc) {
			aswm_view("https://github.com/mgks/Android-SmartWebView/tree/master/documentation", false, asw_error_counter);
		} else if (id == R.id.nav_fcm) {
			aswm_view("https://github.com/mgks/Android-SmartWebView/blob/master/documentation/fcm.md", false, asw_error_counter);
		} else if (id == R.id.nav_admob) {
			aswm_view("https://github.com/mgks/Android-SmartWebView/blob/master/documentation/admob.md", false, asw_error_counter);
		} else if (id == R.id.nav_gps) {
			aswm_view("https://github.com/mgks/Android-SmartWebView/blob/master/documentation/gps.md", false, asw_error_counter);
		} else if (id == R.id.nav_share) {
			aswm_view("https://github.com/mgks/Android-SmartWebView/blob/master/documentation/share.md", false, asw_error_counter);
		} else if (id == R.id.nav_lay) {
			aswm_view("https://github.com/mgks/Android-SmartWebView/blob/master/documentation/layout.md", false, asw_error_counter);
		} else if (id == R.id.nav_support) {
			Intent intent = new Intent(Intent.ACTION_SENDTO);
			intent.setData(Uri.parse("mailto:welcome@studytool.ru"));
			intent.putExtra(Intent.EXTRA_SUBJECT, "StudyTool Help");
			startActivity(Intent.createChooser(intent, "Send Email"));
		}

		DrawerLayout drawer = findViewById(R.id.drawer_layout);
		drawer.closeDrawer(GravityCompat.START);
		return true;
	}

	public static int aswm_fcm_id() {
		//Date now = new Date();
		//Integer.parseInt(new SimpleDateFormat("ddHHmmss",  Locale.US).format(now));
		return 1;
	}

	public String fcm_token(int num) {
		//return "";
		Log_d(LOG_TAG, "fcm_token---005: num=" + num);
		FirebaseMessaging.getInstance().getToken().addOnSuccessListener(MainActivity.this, instanceIdResult -> {
			fcm_token = instanceIdResult;
			Log_d(LOG_TAG, "fcm_token---010: fcm_token=" + fcm_token);
			Log_d(LOG_TAG, "fcm_token---015: true_online=" + true_online);
			if (true_online) {
				CookieManager cookieManager = CookieManager.getInstance();
				cookieManager.setAcceptCookie(true);
				cookieManager.setCookie(ASWV_URL, "FCM_TOKEN=" + fcm_token);
				Log.d("FCM_BAKED", "YES");
				String remember_token = get_cookies("app_token");
				//Log.d("COOKIES: ", cookieManager.getCookie(ASWV_URL));
				Log.d("REMEMBER TOKEN", remember_token);
				Log_d(LOG_TAG, "fcm_token---020: remember_token=" + remember_token);
				if (!remember_token.isEmpty() && !fcm_token.isEmpty()) {
					Log_d(LOG_TAG, "fcm_token---025: sendRegistrationToServe");
					sendRegistrationToServer(fcm_token, remember_token);
				}
			}
			Log.d("REQ_FCM_TOKEN", fcm_token);
			Log_d(LOG_TAG, "fcm_token---030: fcm_token=" + fcm_token);
		}).addOnFailureListener(e -> Log.d("REQ_FCM_TOKEN", "FAILED"));
		Log_d(LOG_TAG, "fcm_token---999: fcm_token=" + fcm_token);
		return fcm_token;
	}

	private void sendRegistrationToServer(String fcm_token, String remember_token) {
		Log_d(LOG_TAG, "sendRegistrationToServer---005: fcm_token=" + fcm_token);
		Log_d(LOG_TAG, "sendRegistrationToServer---010: remember_token=" + remember_token);
		JSONObject jsonObject = new JSONObject();
		try {
			jsonObject.put("remember_token", remember_token);
			jsonObject.put("firebase_id", fcm_token);
		} catch (JSONException e) {
			e.printStackTrace();
		}

		AndroidNetworking.post("https://studytool.ru/api/v1/firebase_registrations.json")
			.addJSONObjectBody(jsonObject)
			.addHeaders("Authorization", "studytoolFirebase")
			.setContentType("application/json")
			.setPriority(Priority.MEDIUM)
			.build()
			.getAsJSONObject(new JSONObjectRequestListener() {
				@Override
				public void onResponse(JSONObject response) {
					Log.d("STUDYTOOL RESPONSE", "onResponse---001: " + response);
				}

				@Override
				public void onError(ANError error) {
					Log.d("STUDYTL RESPONSE ERROR", "onError---001: " + error);
				}
			});
	}

	//Checking if particular permission is given or not
	public boolean check_permission(int permission) {
		switch (permission) {
			case 1:
				Log_d(LOG_TAG, "check_permission---001:");
				return ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED;

			case 2:
				Log_d(LOG_TAG, "check_permission---005: Manifest.permission.WRITE_EXTERNAL_STORAGE");
				return ContextCompat.checkSelfPermission(this, Manifest.permission.WRITE_EXTERNAL_STORAGE) == PackageManager.PERMISSION_GRANTED;

			case 3:
				Log_d(LOG_TAG, "check_permission---010: Manifest.permission.CAMERA");
				return ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED;

			case 4:
				Log_d(LOG_TAG, "check_permission---015:");
				return ContextCompat.checkSelfPermission(this, Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED;

			case 5:
				Log_d(LOG_TAG, "check_permission---020:");
				return ContextCompat.checkSelfPermission(this, Manifest.permission.MODIFY_AUDIO_SETTINGS) == PackageManager.PERMISSION_GRANTED;
		}
		Log_d(LOG_TAG, "check_permission---025: нет прав");
		return false;
	}

	//Creating image file for upload
	private File create_image() throws IOException {
		@SuppressLint("SimpleDateFormat")
		String file_name = new SimpleDateFormat("yyyy_mm_ss").format(new Date());
		String new_name = "file_" + file_name + "_";
		File sd_directory = getExternalFilesDir(Environment.DIRECTORY_PICTURES);
		return File.createTempFile(new_name, ".jpg", sd_directory);
	}

	//Creating video file for upload
	private File create_video() throws IOException {
		@SuppressLint("SimpleDateFormat")
		String file_name = new SimpleDateFormat("yyyy_mm_ss").format(new Date());
		String new_name = "file_" + file_name + "_";
		File sd_directory = getExternalFilesDir(Environment.DIRECTORY_PICTURES);
		return File.createTempFile(new_name, ".3gp", sd_directory);
	}

	//Launching app rating dialoge [developed by github.com/hotchemi]
	public void get_rating() {
		if (DetectConnection.isInternetAvailable(MainActivity.this)) {
			AppRate.with(this)
				.setStoreType(StoreType.GOOGLEPLAY)     //default is Google Play, other option is Amazon App Store
				.setInstallDays(SmartWebView.ASWR_DAYS)
				.setLaunchTimes(SmartWebView.ASWR_TIMES)
				.setRemindInterval(SmartWebView.ASWR_INTERVAL)
				.setTitle(R.string.rate_dialog_title)
				.setMessage(R.string.rate_dialog_message)
				.setTextLater(R.string.rate_dialog_cancel)
				.setTextNever(R.string.rate_dialog_no)
				.setTextRateNow(R.string.rate_dialog_ok)
				.monitor();
			AppRate.showRateDialogIfMeetsConditions(this);
		}
		//for more customizations, look for AppRate and DialogManager
	}

	//Creating custom notifications with IDs
	public void show_notification(int type, int id) {
		Log_d(LOG_TAG, "show_notification---005: type=" + type + " id=" + id);
		long when = System.currentTimeMillis();
		asw_notification = (NotificationManager) MainActivity.this.getSystemService(Context.NOTIFICATION_SERVICE);
		Intent i = new Intent();
		if (type == 1) {
			Log_d(LOG_TAG, "show_notification---010: type=" + type + " id=" + id);
			i.setClass(MainActivity.this, MainActivity.class);
		} else if (type == 2) {
			Log_d(LOG_TAG, "show_notification---015: type=" + type + " id=" + id);
			i.setAction(Settings.ACTION_LOCATION_SOURCE_SETTINGS);
		} else {
			Log_d(LOG_TAG, "show_notification---020: type=" + type + " id=" + id);
			i.setAction(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
			i.addCategory(Intent.CATEGORY_DEFAULT);
			i.setData(Uri.parse("package:" + MainActivity.this.getPackageName()));
			i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
			i.addFlags(Intent.FLAG_ACTIVITY_NO_HISTORY);
			i.addFlags(Intent.FLAG_ACTIVITY_EXCLUDE_FROM_RECENTS);
		}
		Log_d(LOG_TAG, "show_notification---025: type=" + type + " id=" + id);
		i.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);

		PendingIntent pendingIntent = PendingIntent.getActivity(MainActivity.this, 0, i, PendingIntent.FLAG_UPDATE_CURRENT);

		Uri alarmSound = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION);

		NotificationCompat.Builder builder = new NotificationCompat.Builder(MainActivity.this, "");
		Log_d(LOG_TAG, "show_notification---030: type=" + type + " id=" + id);
		switch (type) {
			case 1:
				Log_d(LOG_TAG, "show_notification---035: type=" + type + " id=" + id);
				builder.setTicker(getString(R.string.app_name));
				builder.setContentTitle(getString(R.string.loc_fail));
				builder.setContentText(getString(R.string.loc_fail_text));
				builder.setStyle(new NotificationCompat.BigTextStyle().bigText(getString(R.string.loc_fail_more)));
				builder.setVibrate(new long[]{350, 350, 350, 350, 350});
				builder.setSmallIcon(R.drawable.ic_stat_name);//R.mipmap.ic_launcher
				break;

			case 2:
				Log_d(LOG_TAG, "show_notification---040: type=" + type + " id=" + id);
				builder.setTicker(getString(R.string.app_name));
				builder.setContentTitle(getString(R.string.loc_perm));
				builder.setContentText(getString(R.string.loc_perm_text));
				builder.setStyle(new NotificationCompat.BigTextStyle().bigText(getString(R.string.loc_perm_more)));
				builder.setVibrate(new long[]{350, 700, 350, 700, 350});
				builder.setSound(alarmSound);
				builder.setSmallIcon(R.drawable.ic_stat_name);
				break;
		}

		Log_d(LOG_TAG, "show_notification---050: type=" + type + " id=" + id);
		builder.setOngoing(false);
		builder.setAutoCancel(true);
		builder.setContentIntent(pendingIntent);
		builder.setWhen(when);
		builder.setContentIntent(pendingIntent);
		asw_notification_new = builder.build();
		asw_notification.notify(id, asw_notification_new);
		Log_d(LOG_TAG, "show_notification---999: type=" + type + " id=" + id);
	}

	//Printing pages
	private void print_page(WebView view, String print_name, boolean manual) {
		PrintManager printManager = (PrintManager) getSystemService(Context.PRINT_SERVICE);
		PrintDocumentAdapter printAdapter = view.createPrintDocumentAdapter(print_name);
		PrintAttributes.Builder builder = new PrintAttributes.Builder();
		builder.setMediaSize(PrintAttributes.MediaSize.ISO_A5);
		PrintJob printJob = printManager.print(print_name, printAdapter, builder.build());

		if (printJob.isCompleted()) {
			Toast.makeText(getApplicationContext(), R.string.print_complete, Toast.LENGTH_LONG).show();
		} else if (printJob.isFailed()) {
			Toast.makeText(getApplicationContext(), R.string.print_failed, Toast.LENGTH_LONG).show();
		}
	}

	//Checking if users allowed the requested permissions or not
	@Override
	public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
		super.onRequestPermissionsResult(requestCode, permissions, grantResults);
		if (requestCode == 1) {
			if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
				get_location();
			}
		}
	}

	//Action on back key tap/click
	@Override
	public boolean onKeyDown(int keyCode, @NonNull KeyEvent event) {
		if (event.getAction() == KeyEvent.ACTION_DOWN) {
			if (keyCode == KeyEvent.KEYCODE_BACK) {
				if (asw_view.canGoBack()) {
					asw_view.goBack();
				} else {
					if (ASWP_EXITDIAL) {
						ask_exit();
					} else {
						finish();
					}
				}
				return true;
			}
		}
		return super.onKeyDown(keyCode, event);
	}

	public void aswm_exit() {
		Intent intent = new Intent(Intent.ACTION_MAIN);
		intent.addCategory(Intent.CATEGORY_HOME);
		intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
		startActivity(intent);
	}

	// Creating exit dialogue
	public void ask_exit() {
		AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);

		//builder.setTitle(getString(R.string.exit_title));
		builder.setMessage(getString(R.string.exit_subtitle));
		builder.setCancelable(true);

		// Action if user selects 'yes'
		builder.setPositiveButton("Да", new DialogInterface.OnClickListener() {
			@Override
			public void onClick(DialogInterface dialogInterface, int i) {
				finish();
			}
		});

		// Actions if user selects 'no'
		builder.setNegativeButton("Нет", new DialogInterface.OnClickListener() {
			@Override
			public void onClick(DialogInterface dialogInterface, int i) {
			}
		});

		// Create the alert dialog using alert dialog builder
		AlertDialog dialog = builder.create();

		// Finally, display the dialog when user press back button
		dialog.show();
	}

	@Override
	protected void onStart() {
		super.onStart();
	}

	@Override
	protected void onStop() {
		super.onStop();
	}

	@Override
	public void onConfigurationChanged(Configuration newConfig) {
		super.onConfigurationChanged(newConfig);
	}

	@Override
	protected void onSaveInstanceState(Bundle outState) {
		super.onSaveInstanceState(outState);
		asw_view.saveState(outState);
	}

	@Override
	protected void onRestoreInstanceState(Bundle savedInstanceState) {
		super.onRestoreInstanceState(savedInstanceState);
		asw_view.restoreState(savedInstanceState);
	}

	@Override
	protected void onNewIntent(Intent intent) {
		super.onNewIntent(intent);
		setIntent(intent);
		handleIntent(intent);
	}

	private void handleIntent(Intent intent) {
		String action = intent.getAction();
		Uri data = intent.getData();

		if (Intent.ACTION_VIEW.equals(action) && data != null) {
			String url = data.toString();
			// Log the received URL
			Log.d("DeepLink", "Deep link received: " + url);

			// Load the URL in your WebView
			if (asw_view != null) {
				asw_view.loadUrl(url);
			}
		}
	}
}
