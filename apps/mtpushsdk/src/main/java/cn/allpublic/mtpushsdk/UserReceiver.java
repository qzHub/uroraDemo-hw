package cn.allpublic.mtpushsdk;

import android.content.Context;
import android.util.Log;

import cn.urora.common.component.MTCommonReceiver;
import cn.urora.core.api.MTCorePrivatesApi;
import cn.urora.core.api.WakeMessage;
import cn.urora.push.api.AliasMessage;
import cn.urora.push.api.CustomMessage;
import cn.urora.push.api.InAppMessage;
import cn.urora.push.api.MobileNumberMessage;
import cn.urora.push.api.NotificationMessage;
import cn.urora.push.api.PlatformTokenMessage;
import cn.urora.push.api.TagMessage;

public class UserReceiver extends MTCommonReceiver {

    private static final String TAG = "UserReceiver";

    @Override
    public void onNotificationStatus(Context context, boolean enable) {
        Log.i(TAG, "onNotificationStatus:" + enable);
    }

    @Override
    public void onConnectStatus(Context context, boolean enable) {
        Log.i(TAG, "onConnectStatus:" + enable);
        if (enable) {
            String registrationId = MTCorePrivatesApi.getRegistrationId(context);
            Log.i(TAG, "registrationId:" + registrationId);
        }
    }

    @Override
    public void onNotificationArrived(Context context, NotificationMessage notificationMessage) {
        Log.i(TAG, "onNotificationArrived:" + notificationMessage.toString());
    }

    @Override
    public void onNotificationUnShow(Context context, NotificationMessage notificationMessage) {
        Log.i(TAG, "onNotificationUnShow:" + notificationMessage.toString());
    }

    @Override
    public void onNotificationClicked(Context context, NotificationMessage notificationMessage) {
        Log.i(TAG, "onNotificationClicked:" + notificationMessage.toString());
    }

    @Override
    public void onNotificationDeleted(Context context, NotificationMessage notificationMessage) {
        Log.i(TAG, "onNotificationDeleted:" + notificationMessage.toString());
    }

    @Override
    public void onCustomMessage(Context context, CustomMessage customMessage) {
        Log.i(TAG, "onCustomMessage:" + customMessage.toString());
    }

    @Override
    public void onTagMessage(Context context, TagMessage tagMessage) {
        Log.i(TAG, "onTagMessage:" + tagMessage.toString());
    }

    @Override
    public void onAliasMessage(Context context, AliasMessage aliasMessage) {
        Log.i(TAG, "onAliasMessage:" + aliasMessage.toString());
    }

    @Override
    public void onPlatformToken(Context context, PlatformTokenMessage platformTokenMessage) {
        Log.i(TAG, "onPlatformToken:" + platformTokenMessage.toString());
    }

    @Override
    public void onMobileNumber(Context context, MobileNumberMessage mobileNumberMessage) {
        Log.i(TAG, "onMobileNumber:" + mobileNumberMessage.toString());
    }

    @Override
    public void onWake(Context context, WakeMessage wakeMessage) {
        Log.i(TAG, "onWake:" + wakeMessage.toString());
    }

    @Override
    public void onInAppMessageShow(Context context, InAppMessage inAppMessage) {
        Log.i(TAG, "onInAppMessageShow:" + inAppMessage.toString());
    }

    @Override
    public void onInAppMessageClick(Context context, InAppMessage inAppMessage) {
        Log.i(TAG, "onInAppMessageClick:" + inAppMessage.toString());
    }
}
