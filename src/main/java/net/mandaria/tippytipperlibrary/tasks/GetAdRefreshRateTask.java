package net.mandaria.tippytipperlibrary.tasks;

import android.app.Application;
import android.content.Context;
import android.os.AsyncTask;
import android.util.Log;
import java.util.Locale;
import net.mandaria.tippytipperlibrary.TippyTipperApplication;
import net.mandaria.tippytipperlibrary.activities.Settings;
import org.ksoap2.SoapEnvelope;
import org.ksoap2.serialization.SoapObject;
import org.ksoap2.serialization.SoapPrimitive;
import org.ksoap2.serialization.SoapSerializationEnvelope;
import org.ksoap2.transport.HttpTransportSE;

/* loaded from: C:\Users\MUHD BABA ALIYU\OneDrive\Documents\School\400 lvl 1sm\sen404 reverse engineering\Project APKs\Project APKs\net.mandaria.tippytipper.apk\classes.dex */
public class GetAdRefreshRateTask extends AsyncTask<Void, Integer, Integer> {
    private static String TAG = "TippyTipper";
    private Application _application;
    private Context _context;
    private Locale _locale;
    private Exception ex;

    public GetAdRefreshRateTask(Application application, Context context, Locale locale) {
        this._context = context;
        this._locale = locale;
        this._application = application;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    public Integer doInBackground(Void... unused) throws NumberFormatException {
        int adRefreshRate = -1;
        try {
            int applicationID = TippyTipperApplication.getApplicationID(this._context);
            SoapObject request = new SoapObject("http://www.bryandenny.com/software/android/", "GetAdRefreshRateByApplicationID");
            request.addProperty("applicationID", Integer.valueOf(applicationID));
            SoapSerializationEnvelope envelope = new SoapSerializationEnvelope(SoapEnvelope.VER11);
            envelope.dotNet = true;
            envelope.setOutputSoapObject(request);
            HttpTransportSE androidHttpTransport = new HttpTransportSE("http://www.bryandenny.com/software/android/service.asmx");
            androidHttpTransport.call("http://www.bryandenny.com/software/android/GetAdRefreshRateByApplicationID", envelope);
            SoapPrimitive result = (SoapPrimitive) envelope.getResponse();
            adRefreshRate = Integer.parseInt(result.toString());
            Log.e(TAG, "New ad refresh rate: " + adRefreshRate);
        } catch (Exception e) {
            this.ex = e;
            Log.e(TAG, "FAIL: New ad refresh rate: " + e);
        }
        return Integer.valueOf(adRefreshRate);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    public void onProgressUpdate(Integer... item) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    public void onPostExecute(Integer result) {
        if (result.intValue() != -1) {
            Log.e(TAG, "Post execute: " + result);
            Settings.setAdRefreshRate(this._context, result.intValue());
        } else {
            Log.e(TAG, "FAIL: Post execute: " + result);
        }
        if (this.ex != null) {
            Log.e(TAG, "FAIL: EXCEPTION: Post execute: " + this.ex);
        }
    }
}
