package com.mga.mobileguard;

import android.app.Activity;
import android.content.Intent;
import android.net.VpnService;

import com.getcapacitor.ActivityResult;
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
            JSObject result = new JSObject();
            result.put("granted", true);
            call.resolve(result);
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
        boolean granted = result.getResultCode() == Activity.RESULT_OK;

        response.put("granted", granted);
        call.resolve(response);
    }
}
