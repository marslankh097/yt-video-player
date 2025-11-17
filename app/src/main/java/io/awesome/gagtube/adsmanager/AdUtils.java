package io.awesome.gagtube.adsmanager;

import android.app.Activity;
import android.content.Context;

import java.util.Date;

import io.awesome.gagtube.adsmanager.admob.AdMobInterstitialAd;
import io.awesome.gagtube.adsmanager.facebook.FbInterstitialAd;
import io.awesome.gagtube.util.SharedPrefsHelper;

public class AdUtils {

    public static final boolean ENABLE_ADMOB = true;
    public static final boolean ENABLE_FACEBOOK = false;

    public static boolean isReadyToShowAds(Context context) {
        // Last time show interstitial ads
        long lastTimeShowAds = SharedPrefsHelper.getLongPrefs(context, SharedPrefsHelper.Key.INTERSTITIAL_CAP_TIME.name());
        Date lastTimeDate = new Date(lastTimeShowAds);
        return new Date().getTime() - lastTimeDate.getTime() >= 2 * 60 * 1000; // 5 minutes
    }

    public static void updateTimeForNextAds(Context context) {
        SharedPrefsHelper.setLongPrefs(context, SharedPrefsHelper.Key.INTERSTITIAL_CAP_TIME.name(), new Date().getTime());
    }

    public static void initInterstitialAd(Activity activity) {
        if (ENABLE_ADMOB) {
            AdMobInterstitialAd.getInstance().init(activity);
        } else if (ENABLE_FACEBOOK) {
            FbInterstitialAd.getInstance().init(activity);
        }
    }

    public static void showInterstitialAd(Activity activity, Runnable callback) {
        if (ENABLE_ADMOB) {
            AdMobInterstitialAd.getInstance().showInterstitialAd(activity, callback::run);
        } else if (ENABLE_FACEBOOK) {
            FbInterstitialAd.getInstance().showInterstitialAd(activity, callback::run);
        } else {
            callback.run();
        }
    }
}
