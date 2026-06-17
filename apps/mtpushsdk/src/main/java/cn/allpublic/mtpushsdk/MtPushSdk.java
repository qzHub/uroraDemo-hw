package cn.allpublic.mtpushsdk;

import android.content.Context;

import cn.urora.core.api.MTCorePrivatesApi;
import cn.urora.push.api.MTPushPrivatesApi;

public class MtPushSdk {

    public static void init(Context context) {
        MTCorePrivatesApi.testConfigGoogle(context, true);
        MTCorePrivatesApi.configServiceNode(context, MTCorePrivatesApi.ServiceNode.REGION_OVERSEAS);
        MTCorePrivatesApi.setTcpSSl(context, false);
        MTCorePrivatesApi.configDebugMode(context, true);
        MTPushPrivatesApi.init(context);
    }
}
