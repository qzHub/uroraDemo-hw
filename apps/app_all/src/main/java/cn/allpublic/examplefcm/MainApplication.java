package cn.allpublic.examplefcm;

import android.app.Application;

import cn.allpublic.mtpushsdk.MtPushSdk;

public class MainApplication extends Application {

    @Override
    public void onCreate() {
        super.onCreate();
        MtPushSdk.init(this);
    }
}
