package com.mga.mobileguard;

import android.app.Activity;
import android.content.Intent;
import android.net.VpnService;

import androidx.activity.result.ActivityResult;

import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.ActivityCallback;
import com.getcapacitor.annotation.CapacitorPlugin;

@CapacitorPlugin(name = "VpnControl")
public class VpnControlPlugin extends Plugin {

    @PluginMethod
    public void requestPermission(PluginCall call) {
        Intent intent = VpnService.prepare(getContext());

        if (intent == null) {
            JSObject response = new JSObject();
            response.put("granted", true);
            call.resolve(response);
            return;
        }

        startActivityForResult(call, intent, "permissionResult");
    }

    @ActivityCallback
    private void permissionResult(
            PluginCall call,
            ActivityResult result
    ) {
        if (call == null) {
            return;
        }

        JSObject response = new JSObject();
        boolean granted =
                result.getResultCode() == Activity.RESULT_OK;

        response.put("granted", granted);
        call.resolve(response);
    }
}
